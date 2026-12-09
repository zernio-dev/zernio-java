

# CreatePost409Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**error** | **String** |  |  [optional] |
|**code** | [**CodeEnum**](#CodeEnum) |  |  [optional] |
|**details** | [**CreatePost409ResponseDetails**](CreatePost409ResponseDetails.md) |  |  [optional] |



## Enum: CodeEnum

| Name | Value |
|---- | -----|
| DUPLICATE_CONTENT | &quot;duplicate_content&quot; |
| IDEMPOTENCY_CONFLICT | &quot;idempotency_conflict&quot; |
| ACCOUNT_PARKED | &quot;account_parked&quot; |



