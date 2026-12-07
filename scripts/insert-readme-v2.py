import pathlib
import re
import sys

root = pathlib.Path(__file__).resolve().parent.parent
readme_path = root / "README.md"
section = (root / "scripts" / "readme-v2.md").read_text().strip() + "\n\n"
readme = re.sub(r"^## v2\n.*?(?=^## )", "", readme_path.read_text(), flags=re.DOTALL | re.MULTILINE)
installation = readme.find("## Installation")
match = re.search(r"^## (?!Installation)", readme[installation:], flags=re.MULTILINE) if installation >= 0 else None
if match is None:
    sys.exit("README.md has no Installation section followed by another section")
insert_at = installation + match.start()
readme_path.write_text(readme[:insert_at] + section + readme[insert_at:])
