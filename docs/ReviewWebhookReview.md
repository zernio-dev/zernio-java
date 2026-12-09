

# ReviewWebhookReview

Review data shared by review.new, review.updated and review.restored payloads.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Platform review ID (e.g. \&quot;accounts/123/locations/456/reviews/789\&quot; for Google Business Profile). |  |
|**platform** | [**PlatformEnum**](#PlatformEnum) | Platform the review originated on (Google Business Profile or Facebook Pages). |  |
|**rating** | **Integer** | Star rating the reviewer gave. Null for a Facebook recommendation without stars. |  |
|**recommendationType** | [**RecommendationTypeEnum**](#RecommendationTypeEnum) | Facebook only. Whether the reviewer recommended the Page. |  [optional] |
|**text** | **String** | Review text content. May be empty if the reviewer left only a rating. |  |
|**reviewer** | [**ReviewWebhookReviewReviewer**](ReviewWebhookReviewReviewer.md) |  |  |
|**createdAt** | **OffsetDateTime** |  |  |
|**hasReply** | **Boolean** | Whether the connected account has replied to this review. |  |
|**reply** | [**ReviewWebhookReviewReply**](ReviewWebhookReviewReply.md) |  |  [optional] |
|**replies** | [**List&lt;ReviewWebhookReviewRepliesInner&gt;**](ReviewWebhookReviewRepliesInner.md) | Facebook only: every comment on the review, the Page&#39;s own replies and the reviewer&#39;s answers alike, in thread order (each top-level comment, oldest first, followed by its answers).  Up to 25 top-level comments and 25 answers to each. reply is the first top-level comment of the Page. Empty on review.new. Absent on Google Business Profile. |  [optional] |
|**reviewUrl** | **String** | Same link as reviewUrl in GET /v1/inbox/reviews. Facebook: the review itself. Google Business Profile: a Google Maps search for the location&#39;s name, the same for every review of the location, because Google gives no link to one review. Absent when Google Business Profile has no location name. |  [optional] |
|**photos** | [**List&lt;ReviewWebhookReviewPhotosInner&gt;**](ReviewWebhookReviewPhotosInner.md) | Google Business Profile only, absent on Facebook. Photos the reviewer attached (videos are left out), the same list as photos in GET /v1/inbox/reviews. Empty when there are none. |  [optional] |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| GOOGLEBUSINESS | &quot;googlebusiness&quot; |
| FACEBOOK | &quot;facebook&quot; |



## Enum: RecommendationTypeEnum

| Name | Value |
|---- | -----|
| POSITIVE | &quot;positive&quot; |
| NEGATIVE | &quot;negative&quot; |



