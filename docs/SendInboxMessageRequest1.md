

# SendInboxMessageRequest1


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**accountId** | **String** | Account ID |  |
|**message** | **String** | Message text (optional when sending attachment) |  [optional] |
|**attachment** | **File** | File attachment (images, videos, documents). Supported formats: JPEG, PNG, GIF, MP4, AAC, WAV. Max 25MB. On WhatsApp, combining an image, video, or document upload with buttons renders the upload as the interactive message header; audio plus buttons is rejected. |  [optional] |
|**quickReplies** | **String** | JSON string of quick replies array (same schema as application/json body) |  [optional] |
|**buttons** | **String** | JSON string of buttons array (same schema as application/json body). On WhatsApp, an accompanying image, video, or document attachment becomes the interactive message header. |  [optional] |
|**template** | **String** | JSON string of template object (same schema as application/json body) |  [optional] |
|**replyMarkup** | **String** | JSON string of replyMarkup object (same schema as application/json body) |  [optional] |
|**messagingType** | [**MessagingTypeEnum**](#MessagingTypeEnum) | Facebook and Instagram. Send MESSAGE_TAG whenever you send messageTag: either one without the other is a 400. |  [optional] |
|**messageTag** | [**MessageTagEnum**](#MessageTagEnum) | Facebook and Instagram. HUMAN_AGENT replies after the 24h window, up to 7 days after the last message, for replies typed by a person only. Same as the application/json field. |  [optional] |
|**replyTo** | **String** | Platform message ID to quote-reply to.  - WhatsApp: pass the wamid. - Telegram: the Telegram message ID (delivered as message.platformMessageId on webhooks, and as &#x60;id&#x60; on each entry of the list-messages endpoint). - Slack: threads the reply (thread_ts) instead of quoting. - Google Chat: answers in the thread of that message instead of quoting. - Facebook Messenger: the mid of the message to quote (message.platformMessageId), sent as Meta&#39;s reply_to. It can be a message the Page or the person sent. - Instagram: no send-side quote replies. The message is sent without a quote, and the successful response includes a warnings entry with code ignored_field and param replyTo. - Other platforms without send-side reply support ignore this field.  |  [optional] |
|**voiceNote** | [**VoiceNoteEnum**](#VoiceNoteEnum) | WhatsApp-only. Set to \&quot;true\&quot; when the audio attachment is an in-browser voice recording; the server transcodes it to a WhatsApp-native container (ogg/Opus). Omit for regular audio file uploads. |  [optional] |



## Enum: MessagingTypeEnum

| Name | Value |
|---- | -----|
| RESPONSE | &quot;RESPONSE&quot; |
| UPDATE | &quot;UPDATE&quot; |
| MESSAGE_TAG | &quot;MESSAGE_TAG&quot; |



## Enum: MessageTagEnum

| Name | Value |
|---- | -----|
| CONFIRMED_EVENT_UPDATE | &quot;CONFIRMED_EVENT_UPDATE&quot; |
| POST_PURCHASE_UPDATE | &quot;POST_PURCHASE_UPDATE&quot; |
| ACCOUNT_UPDATE | &quot;ACCOUNT_UPDATE&quot; |
| HUMAN_AGENT | &quot;HUMAN_AGENT&quot; |



## Enum: VoiceNoteEnum

| Name | Value |
|---- | -----|
| TRUE | &quot;true&quot; |



