

# CallRecord

One call on a number you own, either channel. `channel` tells you which lane it took: `whatsapp` (WhatsApp Business Calling) or `pstn` (a regular phone call). List endpoints omit `transcript`; use `lastTranscriptSnippet` for a preview and the detail endpoint for the full transcript. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  [optional] |
|**accountId** | **String** | Owning account. The unified /v1/calls/{id} detail + recording endpoints work for any channel; the channel-specific endpoints remain for account-scoped access. |  [optional] |
|**conversationId** | **String** | Inbox conversation with the counterparty, when one exists. |  [optional] |
|**contactId** | **String** | CRM Contact for the counterparty, when resolved. |  [optional] |
|**channel** | [**ChannelEnum**](#ChannelEnum) |  |  [optional] |
|**direction** | [**DirectionEnum**](#DirectionEnum) |  |  [optional] |
|**from** | **String** | Caller number (E.164). |  [optional] |
|**to** | **String** | Callee number (E.164). |  [optional] |
|**forwardTo** | **String** | Destination the call was routed to (tel:/sip:/wss:), snapshotted at routing time. |  [optional] |
|**greeting** | **String** | Outbound PSTN only. Message spoken to the callee on answer. |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) |  |  [optional] |
|**isVoicemail** | **Boolean** | True when an inbound call went to voicemail. |  [optional] |
|**amd** | **Boolean** | Outbound answering-machine detection was requested for this call. |  [optional] |
|**answeredMachine** | **Boolean** | With &#x60;amd&#x60;, whether a machine (vs a human) answered. |  [optional] |
|**forwardCallerId** | [**ForwardCallerIdEnum**](#ForwardCallerIdEnum) | Caller ID presented on the forwarded leg. |  [optional] |
|**recordingEnabled** | **Boolean** | Effective flag for THIS call (number default + per-call override, resolved at create time). |  [optional] |
|**transcriptionEnabled** | **Boolean** |  |  [optional] |
|**transcriptionLanguage** | [**TranscriptionLanguageEnum**](#TranscriptionLanguageEnum) |  |  [optional] |
|**startedAt** | **OffsetDateTime** |  |  [optional] |
|**answeredAt** | **OffsetDateTime** | Outbound calls: when the person answered. With &#x60;amd&#x60;, when the detection result arrived, so it is later than the pickup, and null if the call ended first. Always null on inbound calls. |  [optional] |
|**bridgeStartedAt** | **OffsetDateTime** | When Zernio started connecting the two sides, after any greeting or recording notice. Null if the call ended before that, and on inbound WhatsApp calls without a notice. It can be set on a call whose connection failed, whose forward destination did not pick up, or that went to voicemail.  Outbound calls without a greeting or notice: set once the connection request succeeds, null if it fails. Browser calls: when the person answered, or when the greeting or notice ended; null if the call ended before that. |  [optional] |
|**transferStartedAt** | **OffsetDateTime** | Internal marker, not a transfer you asked for (that is &#x60;transferredAt&#x60;). Outbound calls: the same moment as &#x60;answeredAt&#x60;, or when your browser joined on a browser call. Inbound calls: set only when one of several ringing browsers picks up. Use &#x60;bridgeStartedAt&#x60; for when the bridge started. |  [optional] |
|**endedAt** | **OffsetDateTime** |  |  [optional] |
|**transferredAt** | **OffsetDateTime** | When the call was blind-transferred (POST /v1/voice/calls/{id}/transfer). |  [optional] |
|**durationSeconds** | **Integer** |  |  [optional] |
|**endReason** | [**EndReasonEnum**](#EndReasonEnum) | Why the call ended. &#x60;rejected&#x60;: the other party declined or was busy. &#x60;meta_rejected&#x60;: WhatsApp refused to place an outbound WhatsApp call before the person was rung, usually because they have not allowed calls from your business or the number cannot take business calls. |  [optional] |
|**hangupCause** | **String** | The specific reason the call ended, such as normal_clearing, not_found or time_limit. Use it when endReason is too general. |  [optional] |
|**sipHangupCause** | **String** | SIP response code that ended the call, when SIP-signalled (e.g. &#39;403&#39;, &#39;488&#39;). The real failure reason for SIP legs. |  [optional] |
|**callErrors** | [**List&lt;CallRecordCallErrorsInner&gt;**](CallRecordCallErrorsInner.md) | Per-call failure log (dial failed, bridge failed, recording error). |  [optional] |
|**recordingUrl** | **String** | May be expired. Resolve a fresh playable URL via GET /v1/calls/{id}/recording (any channel). |  [optional] |
|**lastTranscriptSnippet** | **String** | Most recent transcript segment, for list previews. |  [optional] |
|**contentNotRetained** | **Boolean** | True when this team does not retain content and the call asked for a recording, a transcript or a voicemail. Use the &#x60;call.transcript_segment&#x60; and &#x60;call.recording_ready&#x60; webhooks. |  [optional] |
|**transcript** | [**List&lt;CallRecordTranscriptInner&gt;**](CallRecordTranscriptInner.md) | Full transcript segments (detail endpoint only; omitted from lists). |  [optional] |
|**billing** | [**CallRecordBilling**](CallRecordBilling.md) |  |  [optional] |
|**createdAt** | **OffsetDateTime** |  |  [optional] |
|**updatedAt** | **OffsetDateTime** |  |  [optional] |



## Enum: ChannelEnum

| Name | Value |
|---- | -----|
| WHATSAPP | &quot;whatsapp&quot; |
| PSTN | &quot;pstn&quot; |



## Enum: DirectionEnum

| Name | Value |
|---- | -----|
| INBOUND | &quot;inbound&quot; |
| OUTBOUND | &quot;outbound&quot; |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| RINGING | &quot;ringing&quot; |
| ANSWERED | &quot;answered&quot; |
| ENDED | &quot;ended&quot; |
| FAILED | &quot;failed&quot; |



## Enum: ForwardCallerIdEnum

| Name | Value |
|---- | -----|
| BUSINESS | &quot;business&quot; |
| CALLER | &quot;caller&quot; |



## Enum: TranscriptionLanguageEnum

| Name | Value |
|---- | -----|
| AUTO | &quot;auto&quot; |
| EN | &quot;en&quot; |
| ES | &quot;es&quot; |



## Enum: EndReasonEnum

| Name | Value |
|---- | -----|
| HANGUP | &quot;hangup&quot; |
| NO_ANSWER | &quot;no_answer&quot; |
| REJECTED | &quot;rejected&quot; |
| META_REJECTED | &quot;meta_rejected&quot; |
| ERROR | &quot;error&quot; |



