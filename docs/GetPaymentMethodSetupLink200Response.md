

# GetPaymentMethodSetupLink200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**sessionId** | **String** |  |  |
|**status** | [**StatusEnum**](#StatusEnum) |  |  |
|**expiresAt** | **OffsetDateTime** |  |  |
|**paymentMethodId** | **String** | The saved card (&#x60;pm_...&#x60;) once &#x60;status&#x60; is &#x60;complete&#x60;. |  |
|**verification** | [**GetPaymentMethodSetupLink200ResponseVerification**](GetPaymentMethodSetupLink200ResponseVerification.md) |  |  |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| OPEN | &quot;open&quot; |
| COMPLETE | &quot;complete&quot; |
| EXPIRED | &quot;expired&quot; |



