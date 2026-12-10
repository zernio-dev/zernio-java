

# WebhookPayloadWhatsAppAccountHealthUpdatedHealth


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**source** | [**SourceEnum**](#SourceEnum) | &#x60;status_check&#x60; is Zernio&#39;s periodic read of every number (each number about every 16 hours). &#x60;number_info&#x60; is a live read of the number&#39;s info through the API. |  |
|**changed** | [**List&lt;ChangedEnum&gt;**](#List&lt;ChangedEnum&gt;) | Which parts of the health changed in this event. |  |
|**sendBlocked** | **Boolean** | True when Meta blocks the number from starting new conversations (&#x60;health_status.can_send_message&#x60; is BLOCKED). A limited number is not blocked. |  |
|**previousSendBlocked** | **Boolean** |  |  |
|**sendBlockReasons** | **List&lt;String&gt;** | The reasons Meta gives for the block. Empty when the number is not blocked. |  |
|**sendBlockSolution** | **String** | Meta&#39;s suggested fix for the block. Null when the number is not blocked or Meta gives none. |  |
|**phoneStatus** | **String** | The number&#39;s status on Meta, for example CONNECTED, FLAGGED, RESTRICTED, BANNED, DISCONNECTED. |  |
|**previousPhoneStatus** | **String** |  |  |
|**inboundReachesZernio** | **Boolean** | False when Meta reports that incoming messages for this number no longer reach Zernio&#39;s app. |  |
|**previousInboundReachesZernio** | **Boolean** |  |  |
|**displayPhoneNumber** | **String** |  |  |



## Enum: SourceEnum

| Name | Value |
|---- | -----|
| STATUS_CHECK | &quot;status_check&quot; |
| NUMBER_INFO | &quot;number_info&quot; |



## Enum: List&lt;ChangedEnum&gt;

| Name | Value |
|---- | -----|
| SEND_BLOCK | &quot;send_block&quot; |
| PHONE_STATUS | &quot;phone_status&quot; |
| INBOUND | &quot;inbound&quot; |



