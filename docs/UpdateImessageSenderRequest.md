

# UpdateImessageSenderRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**displayName** | **String** |  |  [optional] |
|**contact** | [**UpdateImessageSenderRequestContact**](UpdateImessageSenderRequestContact.md) |  |  [optional] |
|**callForwardingNumber** | **String** | E.164 number (leading +) that calls to this sender ring through to, in the same country as the sender. null turns forwarding off. |  [optional] |
|**autoPresence** | [**AutoPresenceEnum**](#AutoPresenceEnum) | What a contact sees as soon as their message arrives: off (nothing), read, or typing, which also marks the conversation read. |  [optional] |



## Enum: AutoPresenceEnum

| Name | Value |
|---- | -----|
| OFF | &quot;off&quot; |
| READ | &quot;read&quot; |
| TYPING | &quot;typing&quot; |



