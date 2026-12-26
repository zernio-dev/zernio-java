#!/usr/bin/env python3
"""Rewrite anyOf/oneOf unions openapi-generator cannot express in Java.

The Java generator emits a wrapper class per composed schema whose branch types
are pasted into identifiers (`getList<String>()`, `List<String>.class`), so any
branch that maps to a generic Java type produces source that does not parse.
Branches that map to a plain class are fine, and so is the `type: "null"` branch
every nullable field uses, which the generator strips.

Such unions are collapsed to a free-form schema (Java `Object`, which Jackson
still deserializes into the right runtime shape) instead of failing the build.
"""

import json
import sys

import yaml

COMPOSED_KEYWORDS = ("anyOf", "oneOf")


def maps_to_generic_java_type(branch):
    if not isinstance(branch, dict):
        return False
    types = branch.get("type")
    types = types if isinstance(types, list) else [types]
    additional = branch.get("additionalProperties", False)
    return "array" in types or additional is not False


def is_null_branch(branch):
    return isinstance(branch, dict) and branch.get("type") == "null"


def is_integral_number(value):
    return isinstance(value, (int, float)) and not isinstance(value, bool) and value == int(value)


def type_integral_number_literals_as_integer(node):
    if node.get("type") != "number":
        return
    literals = list(node.get("enum") or []) + ([node["const"]] if "const" in node else [])
    if literals and all(is_integral_number(value) for value in literals):
        node["type"] = "integer"


def collapse_unexpressible_unions(node, path, collapsed):
    if isinstance(node, list):
        for index, item in enumerate(node):
            # Keep null branches so the generator recognizes nullable unions.
            if is_null_branch(item):
                continue
            collapse_unexpressible_unions(item, f"{path}[{index}]", collapsed)
        return

    if not isinstance(node, dict):
        return

    if is_null_branch(node):
        # A standalone null would reference a nonexistent ModelNull class.
        del node["type"]
        node["nullable"] = True

    items = node.get("items")
    if node.get("uniqueItems") and isinstance(items, dict) and "enum" in items:
        # native Java's Set<Enum> addItem helper constructs HashSet<String>.
        # Use List<Enum>; the API still enforces uniqueness on the wire.
        del node["uniqueItems"]

    type_integral_number_literals_as_integer(node)

    # Normalize inside out so a collapsed union inside a nullable wrapper
    # does not leave anyOf: [{}, {type: null}] referencing a missing AnyOf.
    for key, value in node.items():
        collapse_unexpressible_unions(value, f"{path}.{key}", collapsed)

    for keyword in COMPOSED_KEYWORDS:
        branches = node.get(keyword)
        if not isinstance(branches, list):
            continue
        typed = [b for b in branches if not is_null_branch(b)]
        if len(typed) < len(branches) and typed == [{}]:
            del node[keyword]
            # Native Java maps this to JsonNullable<Object>. An untyped
            # nullable schema defaults to explicit null, clearing PATCH fields.
            node["type"] = ["object", "null"]
        elif (len(typed) > 1 and isinstance(node.get("default"), str)
              and all(b.get("type") == "string" and "format" not in b for b in branches)):
            # Use a Java String so literal defaults like NONE are quoted.
            del node[keyword]
            node["type"] = "string"
        elif len(typed) > 1 and any(maps_to_generic_java_type(b) for b in typed):
            del node[keyword]
            collapsed.append(f"{path}.{keyword}")


def main():
    source, destination = sys.argv[1], sys.argv[2]
    with open(source) as stream:
        spec = json.load(stream) if source.endswith(".json") else yaml.safe_load(stream)

    collapsed = []
    collapse_unexpressible_unions(spec, "$", collapsed)

    # JSON, not YAML: swagger-parser's SnakeYAML rejects YAML over 3,145,728
    # code points, and the spec outgrew that on 2026-09-09.
    with open(destination, "w") as out:
        json.dump(spec, out, ensure_ascii=False, default=str)

    for location in collapsed:
        print(f"collapsed to free-form (unexpressible in Java): {location}")
    print(f"{len(collapsed)} union(s) collapsed -> {destination}")


if __name__ == "__main__":
    main()
