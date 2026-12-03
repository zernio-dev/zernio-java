

# WebhookPayloadReviewUpdated

Webhook payload for the review.updated event. Same shape as review.new.  Fired when the reviewer edits their text or rating, or when a reply is added, edited or removed.  A reply posted through POST /v1/inbox/reviews/{reviewId}/reply fires immediately. The periodic check then reports it again with the full review payload, so expect a second delivery.   Replies written or removed in Google's own interface, and replies removed through the API, are reported by the periodic check.   For replies written in Google, that is usually within 6 hours for reviews updated in the last 30 days, and usually within about 7 days for older ones.   Only teams with a webhook subscribed to review.updated are checked. A removed reply fires with hasReply false.  When a reply is present, review.hasReply is true and review.reply is populated.  On Facebook Pages it fires when the reviewer edits their review and when anyone adds, edits or removes a comment on it (the Page's replies and the reviewer's answers alike), with the review read live from the Page.  review.replies carries the whole thread.  It fires only when the review as sent changed (the reviewer photo, a signed URL, does not count), and its id names that change, so a retried delivery keeps its id. A reply sent through the API produces only the review.updated from Meta's webhook, with no immediate delivery. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Stable webhook event ID: the dedupe key, also sent as the X-Zernio-Event-Id header and identical on every retry and redelivery. It identifies the event only, never an account or other resource. |  |
|**profiles** | [**List&lt;WebhookProfilesInner&gt;**](WebhookProfilesInner.md) | The profiles this event belongs to, each with the externalId you set on it (null when none is set). Use it to route the event to your tenant without storing Zernio profile ids.  Present on every event tied to a profile, absent on events that belong to none. Events spanning several profiles (a post published to accounts of different profiles) list each once.  |  [optional] |
|**test** | **Boolean** | Always true when present: only a sample sent by POST /v1/webhooks/test with an event carries it. Real deliveries never do. |  [optional] |
|**truncated** | **Boolean** | Always true when present: the payload was over the delivery size limit (about 125 KB), so its longest text fields, such as an email body, were cut to fit. Fetch the full resource by its id for the cut text. |  [optional] |
|**event** | [**EventEnum**](#EventEnum) |  |  |
|**review** | [**ReviewWebhookReview**](ReviewWebhookReview.md) |  |  |
|**account** | [**WebhookPayloadReviewNewAccount**](WebhookPayloadReviewNewAccount.md) |  |  |
|**timestamp** | **OffsetDateTime** | UTC time at which Zernio generated this event (set once when the event payload is built, before delivery is queued). Retries and redeliveries keep the original value, so it reflects the event, not the delivery attempt. |  |



## Enum: EventEnum

| Name | Value |
|---- | -----|
| REVIEW_UPDATED | &quot;review.updated&quot; |



