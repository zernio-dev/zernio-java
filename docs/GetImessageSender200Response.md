

# GetImessageSender200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**success** | **Boolean** |  |  [optional] |
|**sender** | [**ImessageSenderLifecycle**](ImessageSenderLifecycle.md) |  |  [optional] |
|**health** | [**GetImessageSender200ResponseHealth**](GetImessageSender200ResponseHealth.md) |  |  [optional] |
|**imessageLink** | **String** | Provider-hosted opt-in page for this sender (opens Messages on any Apple device); null until the sender is active or when the provider cannot report it. |  [optional] |
|**autoPresence** | [**AutoPresenceEnum**](#AutoPresenceEnum) | What a contact sees as soon as their message arrives: off (nothing), read, or typing, which also marks the conversation read. |  [optional] |



## Enum: AutoPresenceEnum

| Name | Value |
|---- | -----|
| OFF | &quot;off&quot; |
| READ | &quot;read&quot; |
| TYPING | &quot;typing&quot; |



