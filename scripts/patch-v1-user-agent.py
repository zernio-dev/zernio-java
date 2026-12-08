import pathlib
import sys

# The generated v1 ApiClient sends no SDK User-Agent. Route the request interceptor
# through the hand-written SdkUserAgent so every v1 request sends zernio-java/<version>.
# Runs after each v1 generation (generate.yml); idempotent.
path = pathlib.Path(__file__).resolve().parent.parent / "src/main/java/dev/zernio/ApiClient.java"
source = path.read_text()
original = "  public Consumer<HttpRequest.Builder> getRequestInterceptor() {\n    return interceptor;\n  }\n"
patched = "  public Consumer<HttpRequest.Builder> getRequestInterceptor() {\n    return SdkUserAgent.withUserAgent(interceptor);\n  }\n"
if patched in source:
    sys.exit(0)
if source.count(original) != 1:
    sys.exit("ApiClient.java: getRequestInterceptor() not found as expected; update scripts/patch-v1-user-agent.py")
path.write_text(source.replace(original, patched))
print("Patched ApiClient.getRequestInterceptor() to send the zernio-java User-Agent")
