

# ListSipTrunks200ResponseTrunksInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  [optional] |
|**label** | **String** |  |  [optional] |
|**sipHost** | **String** |  |  [optional] |
|**sipPort** | **Integer** |  |  [optional] |
|**transport** | [**TransportEnum**](#TransportEnum) |  |  [optional] |
|**termination** | [**ListSipTrunks200ResponseTrunksInnerTermination**](ListSipTrunks200ResponseTrunksInnerTermination.md) |  |  [optional] |
|**numbersAttached** | **Integer** |  |  [optional] |
|**outboundStatus** | [**OutboundStatusEnum**](#OutboundStatusEnum) | Whether the trunk can place outbound calls. paused_billing: billing is stopped on the paying account (empty balance, overdue payment or account hold); outbound resumes once that is cleared. disabled: switched off by Zernio support. Null when it could not be read. Inbound calls ring in every state. |  [optional] |
|**createdAt** | **OffsetDateTime** |  |  [optional] |



## Enum: TransportEnum

| Name | Value |
|---- | -----|
| TLS | &quot;tls&quot; |
| TCP | &quot;tcp&quot; |
| UDP | &quot;udp&quot; |



## Enum: OutboundStatusEnum

| Name | Value |
|---- | -----|
| ACTIVE | &quot;active&quot; |
| PAUSED_BILLING | &quot;paused_billing&quot; |
| DISABLED | &quot;disabled&quot; |



