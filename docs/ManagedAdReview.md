

# ManagedAdReview

Only on an ad account by Zernio. The Zernio check of the new ads: they stay paused until they pass it.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) | Always &#x60;pending&#x60; here: the decision arrives as &#x60;ad.review.approved&#x60; or &#x60;ad.review.rejected&#x60; and in GET /v1/ads/managed/reviews. |  [optional] |
|**reason** | **String** |  |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| PENDING | &quot;pending&quot; |



