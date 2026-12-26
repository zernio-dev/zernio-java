import os
import pathlib
import re
import sys
import xml.etree.ElementTree as ET

POM_NS = "{http://maven.apache.org/POM/4.0.0}"
CENTRAL_PINNED_VERSION = "0.1.24"


def read_pom_version(pom_path: pathlib.Path) -> str:
    tree = ET.parse(pom_path)
    project = tree.getroot()
    version_el = project.find(f"{POM_NS}version")
    if version_el is None:
        version_el = project.find("version")
    if version_el is None or not (version_el.text and version_el.text.strip()):
        sys.exit(f"Could not find project <version> in {pom_path}")
    return version_el.text.strip()


def resolve_release_tag(root: pathlib.Path) -> str:
    raw = os.environ.get("SDK_VERSION", "").strip() or read_pom_version(root / "pom.xml")
    return raw if raw.startswith("v") else f"v{raw}"


def render_installation(tag: str) -> str:
    return (
        "## Installation\n\n"
        "Latest releases publish immediately via [JitPack](https://jitpack.io/#zernio-dev/zernio-java); "
        f"[Maven Central](https://central.sonatype.com/artifact/com.zernio/zernio-sdk) (`com.zernio:zernio-sdk`, currently `{CENTRAL_PINNED_VERSION}`) "
        "resumes daily publishing on `2027-01-01`.\n\n"
        "### Maven\n\n"
        "Add the JitPack repository and dependency to your `pom.xml`:\n\n"
        "```xml\n"
        "<repositories>\n"
        "  <repository>\n"
        "    <id>jitpack.io</id>\n"
        "    <url>https://jitpack.io</url>\n"
        "  </repository>\n"
        "</repositories>\n\n"
        "<dependency>\n"
        "  <groupId>com.github.zernio-dev</groupId>\n"
        "  <artifactId>zernio-java</artifactId>\n"
        f"  <version>{tag}</version>\n"
        "</dependency>\n"
        "```\n\n"
        "### Gradle\n\n"
        "Add the JitPack repository and dependency to your `build.gradle`:\n\n"
        "```groovy\n"
        "repositories {\n"
        "  maven { url 'https://jitpack.io' }\n"
        "}\n\n"
        "dependencies {\n"
        f"  implementation 'com.github.zernio-dev:zernio-java:{tag}'\n"
        "}\n"
        "```\n\n"
        "### Maven Central\n\n"
        f"For the `{CENTRAL_PINNED_VERSION}` release (or daily releases once publishing resumes on `2027-01-01`):\n\n"
        "```xml\n"
        "<dependency>\n"
        "  <groupId>com.zernio</groupId>\n"
        "  <artifactId>zernio-sdk</artifactId>\n"
        f"  <version>{CENTRAL_PINNED_VERSION}</version>\n"
        "</dependency>\n"
        "```\n\n"
    )


def update_readme(readme_text: str, v2_section: str, tag: str) -> str:
    readme = re.sub(r"^## v2\n.*?(?=^## )", "", readme_text, flags=re.DOTALL | re.MULTILINE)
    # The upstream generator writes the v1 spec description and example.
    if "## Requirements" in readme:
        readme = "# zernio-sdk\n\nUse [API v2](https://api.zernio.com/v2) for new integrations. See the [v2 operations](https://zernio.com/openapi-v2.json).\n\n" + readme[readme.index("## Requirements"):]
    readme = readme.replace("## Getting Started\n", "## Getting Started with the legacy v1 client\n")
    readme = readme.replace("## Documentation for API Endpoints\n", "## API v1 endpoints\n")
    match = re.search(r"^## Installation\n.*?(?=^## )", readme, flags=re.DOTALL | re.MULTILINE)
    if match is None:
        sys.exit("README.md has no Installation section followed by another section")
    replacement = render_installation(tag) + v2_section.strip() + "\n\n"
    return readme[: match.start()] + replacement + readme[match.end() :]


def main() -> None:
    root = pathlib.Path(__file__).resolve().parent.parent
    readme_path = root / "README.md"
    v2_section = (root / "scripts" / "readme-v2.md").read_text()
    tag = resolve_release_tag(root)
    updated = update_readme(readme_path.read_text(), v2_section, tag)
    readme_path.write_text(updated)


if __name__ == "__main__":
    main()
