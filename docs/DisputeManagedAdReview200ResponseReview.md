

# DisputeManagedAdReview200ResponseReview


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**adId** | **String** |  |  |
|**status** | [**StatusEnum**](#StatusEnum) |  |  |
|**reason** | **String** | Why the ad did not pass or was paused. |  |
|**stage** | [**StageEnum**](#StageEnum) | &#x60;checking&#x60; while the automatic check runs (seconds to minutes), &#x60;staff_review&#x60; while a person checks it, then the decision: &#x60;passed&#x60;, &#x60;not_passed&#x60; or &#x60;paused&#x60;. |  |
|**message** | **String** | The sentence to show. |  |
|**expectedBy** | **OffsetDateTime** | When a person should have checked the ad. Only on &#x60;staff_review&#x60;. |  |
|**disputedAt** | **OffsetDateTime** |  |  |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| PENDING | &quot;pending&quot; |
| APPROVED | &quot;approved&quot; |
| REJECTED | &quot;rejected&quot; |
| PAUSED | &quot;paused&quot; |



## Enum: StageEnum

| Name | Value |
|---- | -----|
| CHECKING | &quot;checking&quot; |
| STAFF_REVIEW | &quot;staff_review&quot; |
| PASSED | &quot;passed&quot; |
| NOT_PASSED | &quot;not_passed&quot; |
| PAUSED | &quot;paused&quot; |



