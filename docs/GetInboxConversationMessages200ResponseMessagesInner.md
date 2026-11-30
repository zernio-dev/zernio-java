

# GetInboxConversationMessages200ResponseMessagesInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The platform&#39;s own message id: the &#x60;wamid&#x60; on WhatsApp, the &#x60;mid&#x60; on Instagram and Facebook Messenger.  It is what &#x60;metadata.quotedMessageId&#x60; points at, the value to pass as &#x60;replyTo&#x60; on platforms that support quote-replies, and the &#x60;{messageId}&#x60; segment of the attachment-resolve URL.  Webhooks deliver the same value as &#x60;message.platformMessageId&#x60;; this response has no field by that name.  |  [optional] |
|**conversationId** | **String** |  |  [optional] |
|**accountId** | **String** |  |  [optional] |
|**platform** | **String** |  |  [optional] |
|**message** | **String** |  |  [optional] |
|**contentNotRetained** | **Boolean** | True when this team does not retain content, so the content fields of this row are null. Identifiers and metadata stay. |  [optional] |
|**senderId** | **String** |  |  [optional] |
|**senderName** | **String** |  |  [optional] |
|**senderVerifiedType** | [**SenderVerifiedTypeEnum**](#SenderVerifiedTypeEnum) | X verified badge type. Only present for X messages. |  [optional] |
|**direction** | [**DirectionEnum**](#DirectionEnum) |  |  [optional] |
|**createdAt** | **OffsetDateTime** |  |  [optional] |
|**attachments** | [**List&lt;GetInboxConversationMessages200ResponseMessagesInnerAttachmentsInner&gt;**](GetInboxConversationMessages200ResponseMessagesInnerAttachmentsInner.md) |  |  [optional] |
|**subject** | **String** | Reddit message subject |  [optional] |
|**storyReply** | [**GetInboxConversationMessages200ResponseMessagesInnerStoryReply**](GetInboxConversationMessages200ResponseMessagesInnerStoryReply.md) |  |  [optional] |
|**isStoryMention** | **Boolean** | Instagram only. True when the message is the user mentioning the account in their own story. The story itself is the &#x60;share&#x60; attachment with &#x60;originalType: \&quot;story_mention\&quot;&#x60;. Also set on imported history, read off Meta&#39;s &#x60;story.mention&#x60;. |  [optional] |
|**noRenderableContent** | **Boolean** | Instagram and Facebook Messenger only; absent on other platforms. True when Meta withholds the content of this message from the API (its &#x60;is_unsupported&#x60; flag): &#x60;message&#x60; is empty, &#x60;attachments&#x60; is empty, and there is nothing to fetch, now or later.  Also set on an Instagram story reply delivered by webhook with neither text nor attachments, since Meta strips its media without setting &#x60;is_unsupported&#x60;.  |  [optional] |
|**isEdited** | **Boolean** | True if the sender has edited this message at least once. |  [optional] |
|**editedAt** | **OffsetDateTime** | When the most recent edit happened. |  [optional] |
|**editCount** | **Integer** | Total number of edits applied. |  [optional] |
|**editHistory** | [**List&lt;InboxMessageEditHistoryEntry&gt;**](InboxMessageEditHistoryEntry.md) | Every prior version of the message, oldest first. |  [optional] |
|**isDeleted** | **Boolean** | True if the sender has deleted (unsent) this message. The original message and attachments fields remain populated. |  [optional] |
|**deletedAt** | **OffsetDateTime** |  |  [optional] |
|**deliveryStatus** | [**DeliveryStatusEnum**](#DeliveryStatusEnum) | Lifecycle status for outgoing messages. Not all platforms emit every state (see webhook support matrix). |  [optional] |
|**deliveredAt** | **OffsetDateTime** |  |  [optional] |
|**readAt** | **OffsetDateTime** |  |  [optional] |
|**sentAt** | **OffsetDateTime** | Original send time for outgoing messages (used for Messenger watermark queries). |  [optional] |
|**deliveryError** | [**GetInboxConversationMessages200ResponseMessagesInnerDeliveryError**](GetInboxConversationMessages200ResponseMessagesInnerDeliveryError.md) |  |  [optional] |
|**reactions** | [**List&lt;GetInboxConversationMessages200ResponseMessagesInnerReactionsInner&gt;**](GetInboxConversationMessages200ResponseMessagesInnerReactionsInner.md) | Emoji reactions on this message (WhatsApp / Telegram). At most one per party in a 1:1 thread. |  [optional] |
|**metadata** | **Map&lt;String, Object&gt;** | Platform-specific extras. Free-form, but commonly includes:  - &#x60;quotedMessageId&#x60;: the &#x60;id&#x60; of the message this one replies to (delivered as &#x60;message.platformMessageId&#x60; on webhooks). - &#x60;waInteractive&#x60;: a compact descriptor of WhatsApp interactive content sent (buttons / list / cta_url / flow / location_request). - &#x60;metaInteractive&#x60;: outgoing Instagram/Facebook buttons, quickReplies and template, as sent. - &#x60;templateName&#x60; / &#x60;templateLanguage&#x60; / &#x60;templateHeader&#x60; / &#x60;templateFooter&#x60; / &#x60;templateButtons&#x60;: on a WhatsApp template send, the template identity plus its rendered header (&#x60;{ format, text?, mediaUrl? }&#x60;), footer and buttons (&#x60;[{ type, text?, url?, phoneNumber? }]&#x60;); &#x60;text&#x60; is the body only. - &#x60;interactiveType&#x60; / &#x60;interactiveId&#x60;: for inbound interactive taps. - &#x60;source&#x60;: where the message reached us from, not who produced it (read &#x60;sentVia&#x60; for that). &#x60;whatsapp_business_app&#x60; / &#x60;coexistence_history&#x60; on a WhatsApp Coexistence number, &#x60;bulk-api&#x60; on a POST /v1/whatsapp/bulk send. - &#x60;deliveryChannel&#x60;: on an outgoing iMessage, the channel of the latest delivery status (&#x60;imessage&#x60;, &#x60;sms&#x60;, &#x60;rcs&#x60; or &#x60;whatsapp&#x60;). A message delivered on &#x60;imessage&#x60; turns &#x60;failed&#x60; when the provider then reports its &#x60;sms&#x60; fallback failed.  |  [optional] |
|**sentVia** | [**SentViaEnum**](#SentViaEnum) | Which Zernio surface produced this outgoing message: &#x60;human&#x60; (an operator in the Zernio inbox), &#x60;api&#x60; (a call to this API), &#x60;broadcast&#x60;, &#x60;sequence&#x60;, &#x60;workflow&#x60;, &#x60;comment_automation&#x60;, or &#x60;bulk-api&#x60; (POST /v1/whatsapp/bulk). Same vocabulary as the &#x60;source&#x60; filter on the inbox analytics endpoints.  Always present, and &#x60;null&#x60; whenever the lineage is unknown: every incoming message, any outgoing message sent from the platform&#39;s own app, and every message stored before this field shipped (2026-08). Existing messages are NOT backfilled, so treat &#x60;null&#x60; as \&quot;unknown\&quot;, never as \&quot;sent by a human\&quot;.  |  [optional] |



## Enum: SenderVerifiedTypeEnum

| Name | Value |
|---- | -----|
| BLUE | &quot;blue&quot; |
| GOVERNMENT | &quot;government&quot; |
| BUSINESS | &quot;business&quot; |
| NONE | &quot;none&quot; |



## Enum: DirectionEnum

| Name | Value |
|---- | -----|
| INCOMING | &quot;incoming&quot; |
| OUTGOING | &quot;outgoing&quot; |



## Enum: DeliveryStatusEnum

| Name | Value |
|---- | -----|
| SENT | &quot;sent&quot; |
| DELIVERED | &quot;delivered&quot; |
| READ | &quot;read&quot; |
| PLAYED | &quot;played&quot; |
| FAILED | &quot;failed&quot; |
| DELETED | &quot;deleted&quot; |



## Enum: SentViaEnum

| Name | Value |
|---- | -----|
| HUMAN | &quot;human&quot; |
| API | &quot;api&quot; |
| BROADCAST | &quot;broadcast&quot; |
| SEQUENCE | &quot;sequence&quot; |
| WORKFLOW | &quot;workflow&quot; |
| COMMENT_AUTOMATION | &quot;comment_automation&quot; |
| BULK_API | &quot;bulk-api&quot; |



