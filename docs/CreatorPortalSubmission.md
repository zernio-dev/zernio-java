

# CreatorPortalSubmission


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  |
|**platform** | **String** |  |  |
|**postId** | **String** |  |  |
|**hasSparkCode** | **Boolean** | A TikTok post whose Spark code the creator pasted, so the brand can run it as a Spark Ad. The code itself is never returned. |  |
|**url** | **String** |  |  |
|**status** | [**StatusEnum**](#StatusEnum) |  |  |
|**submittedAt** | **OffsetDateTime** |  |  |
|**publishedAt** | **OffsetDateTime** |  |  |
|**views** | **Integer** | Latest view count read for the post. |  |
|**engagements** | **Integer** | The campaign engagement types summed at the latest read. Null until the post is read. |  |
|**viewsFromAds** | **Integer** | Views that came from ads the creator ran, on YouTube and X. Null where the platform does not report them or before the first read. |  |
|**earnedCents** | **Integer** |  |  |
|**viewBonusCents** | **Integer** | The part of &#x60;earnedCents&#x60; that view bonuses paid. |  |
|**rejectReason** | **String** |  |  |
|**flags** | [**List&lt;FlagsEnum&gt;**](#List&lt;FlagsEnum&gt;) | Creator-safe flags only. Every other review flag shows as &#x60;under_review&#x60;. |  |
|**trackingEndsAt** | **OffsetDateTime** |  |  |
|**draftId** | **String** | The approved draft this post publishes. |  |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| RECEIVED | &quot;received&quot; |
| TRACKING | &quot;tracking&quot; |
| PENDING_REVIEW | &quot;pending_review&quot; |
| APPROVED | &quot;approved&quot; |
| REJECTED | &quot;rejected&quot; |
| EXPIRED | &quot;expired&quot; |
| WITHDRAWN | &quot;withdrawn&quot; |



## Enum: List&lt;FlagsEnum&gt;

| Name | Value |
|---- | -----|
| UNREACHABLE | &quot;unreachable&quot; |
| POST_DELETED | &quot;post_deleted&quot; |
| DUPLICATE_POST | &quot;duplicate_post&quot; |
| UNDER_REVIEW | &quot;under_review&quot; |



