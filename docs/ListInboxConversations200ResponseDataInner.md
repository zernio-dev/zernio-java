

# ListInboxConversations200ResponseDataInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Opaque conversation identifier. Pass it back verbatim to any /v1/inbox/conversations/{conversationId} route; do not assume a fixed format. |  [optional] |
|**platform** | **String** |  |  [optional] |
|**accountId** | **String** |  |  [optional] |
|**accountUsername** | **String** |  |  [optional] |
|**pageId** | **String** | The bare Facebook Page id behind the account, for Facebook and Instagram connected through Facebook Login. Null when the account has no Facebook Page. |  [optional] |
|**participantId** | **String** |  |  [optional] |
|**participantName** | **String** |  |  [optional] |
|**contentNotRetained** | **Boolean** | True when this team does not retain content, so the content fields of this row are null. Identifiers and metadata stay. |  [optional] |
|**participantPicture** | **String** | Avatar URL, or null when none is known. Instagram serves a signed CDN link that expires after a few days. An expired or missing Instagram picture is re-fetched when the conversation is listed (at most every 6 hours per participant), so a refreshed link may appear on the next read. |  [optional] |
|**participantVerifiedType** | [**ParticipantVerifiedTypeEnum**](#ParticipantVerifiedTypeEnum) | X verified badge type. Only present for X conversations. |  [optional] |
|**businessScopedUserId** | **String** | WhatsApp only. Meta business-scoped user ID (BSUID), the stable identity anchor; present when Meta has sent it for this participant. |  [optional] |
|**whatsappUsername** | **String** | WhatsApp only. The participant&#39;s WhatsApp username (e.g. &#x60;jane.shop&#x60;, no leading @). Not a stable identifier, because users can change it: useful for display, not recommended as an identity anchor. Captured from inbound messages, so older threads fill in on their next inbound. |  [optional] |
|**lastMessage** | **String** |  |  [optional] |
|**updatedTime** | **OffsetDateTime** |  |  [optional] |
|**updatedAt** | **OffsetDateTime** | When Zernio last wrote this conversation (a new message, a status change, participant details). The key &#x60;updatedSince&#x60; filters and orders on. Absent on a conversation read live from the platform. |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) |  |  [optional] |
|**unreadCount** | **Integer** | Number of unread incoming messages, capped at 1000. Read from a replica, so it can trail a conversation you just marked read by a few seconds. |  [optional] |
|**threadControl** | [**ThreadControlEnum**](#ThreadControlEnum) | Present once a handover has touched the thread (WhatsApp, Facebook, Instagram). ai_agent: Meta Business Agent answers (WhatsApp) and new inbound arrive flagged metadata.standby; app: you hold control; other: another app does (a WhatsApp partner, or a Messenger / Instagram receiver such as Page Inbox). Change it with POST /v1/inbox/conversations/{conversationId}/thread-control. |  [optional] |
|**folder** | [**FolderEnum**](#FolderEnum) | Present only on items listed with folder&#x3D;requests: a Message Request the account has not accepted yet. |  [optional] |
|**isGroup** | **Boolean** | iMessage only, true for a group thread. Manage it through the /v1/imessage/groups/{conversationId} endpoints. |  [optional] |
|**url** | **String** | Direct link to open the conversation on the platform (if available) |  [optional] |
|**instagramProfile** | [**ListInboxConversations200ResponseDataInnerInstagramProfile**](ListInboxConversations200ResponseDataInnerInstagramProfile.md) |  |  [optional] |
|**metadata** | [**InboxConversationAdMetadata**](InboxConversationAdMetadata.md) |  |  [optional] |
|**adAttribution** | [**ConversationAdAttribution**](ConversationAdAttribution.md) |  |  [optional] |



## Enum: ParticipantVerifiedTypeEnum

| Name | Value |
|---- | -----|
| BLUE | &quot;blue&quot; |
| GOVERNMENT | &quot;government&quot; |
| BUSINESS | &quot;business&quot; |
| NONE | &quot;none&quot; |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| ACTIVE | &quot;active&quot; |
| ARCHIVED | &quot;archived&quot; |



## Enum: ThreadControlEnum

| Name | Value |
|---- | -----|
| APP | &quot;app&quot; |
| AI_AGENT | &quot;ai_agent&quot; |
| OTHER | &quot;other&quot; |



## Enum: FolderEnum

| Name | Value |
|---- | -----|
| REQUESTS | &quot;requests&quot; |



