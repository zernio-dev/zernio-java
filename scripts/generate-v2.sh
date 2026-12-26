#!/usr/bin/env bash
set -euo pipefail

repo_root="$(cd "$(dirname "$0")/.." && pwd)"
spec="${1:-$repo_root/openapi-v2.sdk.json}"
jar="${OPENAPI_GENERATOR_JAR:?set OPENAPI_GENERATOR_JAR to the openapi-generator-cli 7.23.0 jar}"
java_bin="${JAVA_BIN:-java}"
python_bin="${PYTHON_BIN:-python3}"
work="$(mktemp -d)"
trap 'rm -rf "$work"' EXIT

"$python_bin" "$repo_root/scripts/normalize-spec-for-java.py" "$spec" "$work/openapi-v2-java.json" > "$work/normalize.log"
tail -1 "$work/normalize.log"

${GENERATOR_LOCK:+flock "$GENERATOR_LOCK"} "$java_bin" ${GENERATOR_JAVA_OPTS:--Xmx2500m} -jar "$jar" generate \
  -i "$work/openapi-v2-java.json" \
  -g java \
  -o "$work/out" \
  --skip-validate-spec \
  --global-property apiTests=false,modelTests=false,apiDocs=false,modelDocs=false,skipFormModel=false \
  --additional-properties=artifactId=zernio-sdk,groupId=com.zernio,apiPackage=dev.zernio.v2.api,modelPackage=dev.zernio.v2.model,invokerPackage=dev.zernio.v2,library=native,hideGenerationTimestamp=true \
  > "$work/generate.log" 2>&1 || { tail -50 "$work/generate.log"; exit 1; }

target="$repo_root/src/main/java/dev/zernio/v2"
mkdir -p "$target"
rm -rf "$target/api" "$target/model"
find "$target" -maxdepth 1 -name '*.java' -delete
cp -R "$work/out/src/main/java/dev/zernio/v2/." "$target/"

# Retain the original listAccounts call when the spec adds optional filters.
# Forward by parameter name so new filters cannot shift existing arguments.
"$python_bin" - "$target/api/AccountsApi.java" <<'PYTHON'
import re
import sys
from pathlib import Path

api = Path(sys.argv[1])
source = api.read_text()
method = re.search(r"  public ListAccounts200Response listAccounts\(([^)]*)\)", source)
if not method:
    raise SystemExit("Cannot locate the generated listAccounts method")
params = [arg.split()[-1] for arg in method[1].split(",")]
original = ["limit", "cursor", "profileId", "platform", "status", "includeOverLimit", "include"]
if params != original:
    if not set(original).issubset(params):
        raise SystemExit("listAccounts lost a parameter from the original Java SDK")
    args = ", ".join(name if name in original else "null" for name in params)
    overload = f"""  public ListAccounts200Response listAccounts(Integer limit, String cursor, String profileId,
      String platform, String status, Boolean includeOverLimit, String include) throws ApiException {{
    return listAccounts({args});
  }}

"""
    end = source.rindex("}")
    api.write_text(source[:end] + overload + source[end:])
PYTHON

table="$repo_root/src/main/resources/dev/zernio/v2/client/operations.tsv"
mkdir -p "$(dirname "$table")"
jq -r -f "$repo_root/scripts/operation-table.jq" "$spec" > "$table"

echo "v2 generated from $(jq -r '.info.version' "$spec"): $(ls "$target/api" | wc -l) api classes, $(ls "$target/model" | wc -l) models, $(wc -l < "$table") operations"
