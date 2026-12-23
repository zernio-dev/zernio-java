

# GetPhoneNumber200ResponsePhoneNumber


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  [optional] |
|**phoneNumber** | **String** |  |  [optional] |
|**label** | **String** | Optional label set by the user to organize numbers (up to 64 characters). Absent when unset. |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) |  |  [optional] |
|**country** | **String** |  |  [optional] |
|**metaPreverifiedId** | **String** |  |  [optional] |
|**metaVerificationStatus** | **String** |  |  [optional] |
|**onfidoVerificationUrl** | **String** | For a regulated number with an Onfido ID step: the link to forward to the end user. Appears once the order is placed; null otherwise. |  [optional] |
|**endUserFirstName** | **String** |  |  [optional] |
|**endUserLastName** | **String** |  |  [optional] |
|**regulatoryDeclineReason** | **String** | Reviewer rejection reason when status is regulatory_declined. |  [optional] |
|**provisionedAt** | **OffsetDateTime** |  |  [optional] |
|**sipTrunkId** | **String** | SIP trunk the number is attached to; null when not trunked. While attached, enabling Calls or WhatsApp calling, requesting WhatsApp verification, and releasing the number all return 409. |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| PENDING_PAYMENT | &quot;pending_payment&quot; |
| PENDING_REGULATORY | &quot;pending_regulatory&quot; |
| REGULATORY_DECLINED | &quot;regulatory_declined&quot; |
| PROVISIONING | &quot;provisioning&quot; |
| VERIFYING | &quot;verifying&quot; |
| ACTIVE | &quot;active&quot; |
| SUSPENDED | &quot;suspended&quot; |
| RELEASING | &quot;releasing&quot; |
| RELEASED | &quot;released&quot; |



