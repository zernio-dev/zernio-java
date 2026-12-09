

# WebhookPayloadBlogArticleFailed

Webhook payload for blog.article.failed events.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Webhook event ID: the dedupe key, also sent as the X-Zernio-Event-Id header. |  |
|**profiles** | [**List&lt;WebhookProfilesInner&gt;**](WebhookProfilesInner.md) | The profiles this event belongs to, each with the externalId you set on it (null when none is set). Use it to route the event to your tenant without storing Zernio profile ids.  Present on every event tied to a profile, absent on events that belong to none. Events spanning several profiles (a post published to accounts of different profiles) list each once.  |  [optional] |
|**test** | **Boolean** | Always true when present: only a sample sent by POST /v1/webhooks/test with an event carries it. Real deliveries never do. |  [optional] |
|**truncated** | **Boolean** | Always true when present: the payload was over the delivery size limit (about 125 KB), so its longest text fields, such as an email body, were cut to fit. Fetch the full resource by its id for the cut text. |  [optional] |
|**event** | [**EventEnum**](#EventEnum) |  |  |
|**article** | [**WebhookBlogArticle**](WebhookBlogArticle.md) |  |  |
|**account** | [**WebhookPayloadBlogArticlePublishedAccount**](WebhookPayloadBlogArticlePublishedAccount.md) |  |  |
|**profileId** | **String** | The account&#39;s profile. Null when the account was disconnected. |  |
|**failure** | [**WebhookPayloadBlogArticleFailedFailure**](WebhookPayloadBlogArticleFailedFailure.md) |  |  |
|**timestamp** | **OffsetDateTime** | UTC time at which Zernio generated this event (set once when the event payload is built, before delivery is queued). Retries and redeliveries keep the original value, so it reflects the event, not the delivery attempt. |  |



## Enum: EventEnum

| Name | Value |
|---- | -----|
| BLOG_ARTICLE_FAILED | &quot;blog.article.failed&quot; |



