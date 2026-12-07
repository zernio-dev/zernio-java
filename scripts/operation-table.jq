.paths | to_entries[] | .key as $path | .value | to_entries[]
| select(.key | IN("get", "put", "post", "delete", "patch", "head", "options"))
| .value as $op
| (if $op["x-pagination"] != "cursor" then "NONE"
   elif (($op.parameters // []) | any(.in == "query" and .name == "cursor")) then "QUERY"
   else "BODY" end) as $cursor
| [$op.operationId, (.key | ascii_upcase), $path, ($op["x-idempotency"] == "required" | tostring), $cursor]
| @tsv
