import pathlib
import re
import sys

root = pathlib.Path(__file__).resolve().parent.parent
readme_path = root / "README.md"
section = (root / "scripts" / "readme-v2.md").read_text().rstrip() + "\n\n"
readme = readme_path.read_text()
readme = re.sub(r"\n## v2\n.*?(?=\n## )", "\n", readme, flags=re.DOTALL)
installation = readme.find("## Installation")
match = re.search(r"\n## (?!Installation)", readme[installation:]) if installation >= 0 else None
if match is None:
    sys.exit("README.md has no Installation section followed by another section")
insert_at = installation + match.start() + 1
readme_path.write_text(readme[:insert_at] + section + readme[insert_at:])
