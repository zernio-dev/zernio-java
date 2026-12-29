

# SendInboxMessage400Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**error** | **String** |  |  [optional] |
|**type** | [**TypeEnum**](#TypeEnum) | Present on Meta and TikTok pass-through rejections: platform_error when the platform rejected the send (see platform/platformError below), invalid_request_error for validation failures. |  [optional] |
|**code** | [**CodeEnum**](#CodeEnum) | Stable machine-readable reason.  - PLATFORM_LIMITATION: a capability the platform does not offer (e.g. Bluesky and Reddit DMs reject media). - MISSING_PARTICIPANT: the stored conversation has no recipient to send to. - DIRECT_SEND_NOT_ELIGIBLE and DIRECT_SEND_BLOCKED: the WhatsApp Business Account needs Meta to grant or restore Direct Send access. - DIRECT_SEND_LIMITED: temporary; Meta lifts it on its own. - platform_api_error: the platform itself rejected the send (see platformError). - invalid_field_value: a field of the request is not valid (see param), such as a TikTok image whose attachmentUrl cannot be downloaded. Nothing was sent.  |  [optional] |
|**param** | **String** | The request field at fault, when one is (e.g. attachmentUrl). |  [optional] |
|**platform** | **String** | Present alongside code platform_api_error. The platform that rejected the send (e.g. instagram, facebook, whatsapp, tiktok). |  [optional] |
|**platformError** | [**SendInboxMessage400ResponsePlatformError**](SendInboxMessage400ResponsePlatformError.md) |  |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| PLATFORM_ERROR | &quot;platform_error&quot; |
| INVALID_REQUEST_ERROR | &quot;invalid_request_error&quot; |



## Enum: CodeEnum

| Name | Value |
|---- | -----|
| INVALID_FIELD_VALUE | &quot;invalid_field_value&quot; |
| PLATFORM_LIMITATION | &quot;PLATFORM_LIMITATION&quot; |
| MISSING_PARTICIPANT | &quot;MISSING_PARTICIPANT&quot; |
| INVALID_TEMPLATE_HEADER | &quot;INVALID_TEMPLATE_HEADER&quot; |
| DIRECT_SEND_NOT_ELIGIBLE | &quot;DIRECT_SEND_NOT_ELIGIBLE&quot; |
| DIRECT_SEND_LIMITED | &quot;DIRECT_SEND_LIMITED&quot; |
| DIRECT_SEND_BLOCKED | &quot;DIRECT_SEND_BLOCKED&quot; |
| PLATFORM_API_ERROR | &quot;platform_api_error&quot; |



