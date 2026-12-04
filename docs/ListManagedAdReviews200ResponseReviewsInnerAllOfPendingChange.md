

# ListManagedAdReviews200ResponseReviewsInnerAllOfPendingChange

An edit of the ad waiting for its own check (`pending`) or refused (`rejected`). Null when none.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) |  |  [optional] |
|**reason** | **String** |  |  [optional] |
|**submittedAt** | **OffsetDateTime** |  |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| PENDING | &quot;pending&quot; |
| REJECTED | &quot;rejected&quot; |



