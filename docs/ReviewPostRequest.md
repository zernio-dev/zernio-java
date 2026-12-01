

# ReviewPostRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**decision** | [**DecisionEnum**](#DecisionEnum) | approve schedules the post; reject returns it to draft. |  |
|**comment** | **String** | Optional note for the post author, for example what to change. Stored as metadata.review.comment. |  [optional] |



## Enum: DecisionEnum

| Name | Value |
|---- | -----|
| APPROVE | &quot;approve&quot; |
| REJECT | &quot;reject&quot; |



