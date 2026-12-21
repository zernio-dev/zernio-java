

# WebhookPayloadConversationStarted

Fired once when a new conversation begins, in either direction: the first time an account and a contact exchange a message on any DM platform (Instagram, Messenger/Facebook, Telegram connected channels and groups, WhatsApp, X, Reddit, Bluesky, SMS, TikTok). One subscription covers every DM platform.  **Ad attribution**: `conversation.metadata` (the referral as Meta sent it) and `conversation.adAttribution` (the ad, campaign and ad set from your synced ads) are filled only when the message that created the conversation carried Meta's referral.  - WhatsApp Click-to-WhatsApp, Facebook Messenger Click-to-Message, and ig.me / m.me ref links: it does. - Instagram Click-to-Direct: it usually does NOT. Meta creates the thread with the ad post itself (an attachment-only `share` / `ig_post` message with no referral) and attaches the referral to the next message, so this event has `adAttribution` null and no `metadata`.  For Instagram, read the click from `metadata.ad` and `metadata.referral` on the following `message.received`, or from `adAttribution` on `GET /v1/inbox/conversations` and `GET /v1/inbox/conversations/{conversationId}`, which carry it once the referral is stored. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**test** | **Boolean** | Always true when present: only a sample sent by POST /v1/webhooks/test with an event carries it. Real deliveries never do. |  [optional] |
|**truncated** | **Boolean** | Always true when present: the payload was over the delivery size limit (about 125 KB), so its longest text fields, such as an email body, were cut to fit. Fetch the full resource by its id for the cut text. |  [optional] |
|**id** | **String** | Stable webhook event ID: the dedupe key, also sent as the X-Zernio-Event-Id header and identical on every retry and redelivery. It identifies the event only, never an account or other resource. |  |
|**profiles** | [**List&lt;WebhookProfilesInner&gt;**](WebhookProfilesInner.md) | The profiles this event belongs to, each with the externalId you set on it (null when none is set). Use it to route the event to your tenant without storing Zernio profile ids.  Present on every event tied to a profile, absent on events that belong to none. Events spanning several profiles (a post published to accounts of different profiles) list each once.  |  [optional] |
|**event** | [**EventEnum**](#EventEnum) |  |  |
|**conversation** | [**WebhookPayloadConversationStartedConversation**](WebhookPayloadConversationStartedConversation.md) |  |  |
|**account** | [**InboxWebhookAccount**](InboxWebhookAccount.md) |  |  |
|**startedAt** | **OffsetDateTime** | When the conversation document was created. |  |
|**timestamp** | **OffsetDateTime** | UTC time at which Zernio generated this event (set once when the event payload is built, before delivery is queued). Retries and redeliveries keep the original value, so it reflects the event, not the delivery attempt. |  |



## Enum: EventEnum

| Name | Value |
|---- | -----|
| CONVERSATION_STARTED | &quot;conversation.started&quot; |



