def java_string: "\"" + . + "\"";

.paths | to_entries[] | .key as $path | .value | to_entries[]
| select(.key | IN("get", "put", "post", "delete", "patch", "head", "options"))
| .value as $op
| (if $op["x-pagination"] != "cursor" then "CursorLocation.NONE"
   elif (($op.parameters // []) | any(.in == "query" and .name == "cursor")) then "CursorLocation.QUERY"
   else "CursorLocation.BODY" end) as $cursor
| "      new Operation(\($op.operationId | java_string), \(.key | ascii_upcase | java_string), \($path | java_string), \($op["x-idempotency"] == "required"), \($cursor)),"
