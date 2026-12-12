import importlib.util
import pathlib
import unittest

spec = importlib.util.spec_from_file_location(
    "insert_readme_v2", pathlib.Path(__file__).with_name("insert-readme-v2.py")
)
insert_readme = importlib.util.module_from_spec(spec)
spec.loader.exec_module(insert_readme)

GENERATED_README = """# zernio-sdk

## Requirements

1. Java 11+

## Installation

### Maven users

```xml
<dependency>
  <groupId>dev.zernio</groupId>
  <artifactId>zernio-sdk</artifactId>
  <version>1.20261212.63233</version>
</dependency>
```

## Getting Started

Hello world.
"""

V2_SECTION = "## v2\n\nv2 body.\n"


class InsertReadmeV2Test(unittest.TestCase):
    def test_replaces_generator_installation_with_jitpack_first_and_inserts_v2(self):
        result = insert_readme.update_readme(GENERATED_README, V2_SECTION, "v0.1.234")
        self.assertNotIn("<groupId>dev.zernio</groupId>", result)
        self.assertIn("https://jitpack.io", result)
        self.assertIn("<groupId>com.github.zernio-dev</groupId>", result)
        self.assertIn("<artifactId>zernio-java</artifactId>", result)
        self.assertIn("<version>v0.1.234</version>", result)
        self.assertIn("implementation 'com.github.zernio-dev:zernio-java:v0.1.234'", result)
        self.assertIn("com.zernio:zernio-sdk", result)
        self.assertIn("2027-01-01", result)
        self.assertLess(result.index("com.github.zernio-dev"), result.index("com.zernio</groupId>"))
        self.assertLess(result.index("## Installation"), result.index("## v2"))
        self.assertLess(result.index("## v2"), result.index("## Getting Started"))

    def test_update_readme_is_idempotent(self):
        once = insert_readme.update_readme(GENERATED_README, V2_SECTION, "v0.1.234")
        twice = insert_readme.update_readme(once, V2_SECTION, "v0.1.234")
        self.assertEqual(once, twice)

    def test_read_pom_version_reads_project_version(self):
        root = pathlib.Path(__file__).resolve().parent.parent
        version = insert_readme.read_pom_version(root / "pom.xml")
        self.assertRegex(version, r"^\d+\.\d+\.\d+")


if __name__ == "__main__":
    unittest.main()
