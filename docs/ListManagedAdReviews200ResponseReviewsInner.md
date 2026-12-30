

# ListManagedAdReviews200ResponseReviewsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**adId** | **String** |  |  |
|**status** | [**StatusEnum**](#StatusEnum) |  |  |
|**reason** | **String** | Why the ad did not pass or was paused. |  |
|**stage** | [**StageEnum**](#StageEnum) | &#x60;checking&#x60; while the automatic check runs (seconds to minutes), &#x60;staff_review&#x60; while a person checks it, then the decision: &#x60;passed&#x60;, &#x60;not_passed&#x60; or &#x60;paused&#x60;. |  |
|**message** | **String** | The sentence to show. |  |
|**expectedBy** | **OffsetDateTime** | When a person should have checked the ad. Only on &#x60;staff_review&#x60;. |  |
|**name** | **String** | The ad&#39;s name. |  |
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  |
|**managedAdAccountId** | **String** |  |  |
|**pauseReason** | [**PauseReasonEnum**](#PauseReasonEnum) | Set when a vehicle ad is paused for something you fix in Merchant Center: &#x60;merchant_link_gone&#x60;, &#x60;vehicle_store_changed&#x60;, &#x60;vehicle_store_unreadable&#x60; or &#x60;vehicle_store_empty&#x60;. Null for any other pause and stage. |  [optional] |
|**canEdit** | **Boolean** | Whether customer edits to reviewed fields are allowed on this ad. |  [optional] |
|**createdAt** | **OffsetDateTime** |  |  |
|**decidedAt** | **OffsetDateTime** |  |  |
|**disputedAt** | **OffsetDateTime** | When the customer asked a person to review a rejection. Null otherwise. |  [optional] |
|**requestedStatus** | [**RequestedStatusEnum**](#RequestedStatusEnum) | What the create asked for: &#x60;active&#x60; switches the ad on when the Zernio check passes; &#x60;paused&#x60; (\&quot;Create as paused\&quot;) leaves it off. Null on older reviews. |  [optional] |
|**pendingChange** | [**ListManagedAdReviews200ResponseReviewsInnerAllOfPendingChange**](ListManagedAdReviews200ResponseReviewsInnerAllOfPendingChange.md) |  |  |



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



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| METAADS | &quot;metaads&quot; |
| GOOGLEADS | &quot;googleads&quot; |



## Enum: PauseReasonEnum

| Name | Value |
|---- | -----|
| MERCHANT_LINK_GONE | &quot;merchant_link_gone&quot; |
| VEHICLE_STORE_CHANGED | &quot;vehicle_store_changed&quot; |
| VEHICLE_STORE_UNREADABLE | &quot;vehicle_store_unreadable&quot; |
| VEHICLE_STORE_EMPTY | &quot;vehicle_store_empty&quot; |



## Enum: RequestedStatusEnum

| Name | Value |
|---- | -----|
| ACTIVE | &quot;active&quot; |
| PAUSED | &quot;paused&quot; |



