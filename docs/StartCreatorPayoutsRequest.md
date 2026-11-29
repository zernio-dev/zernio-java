

# StartCreatorPayoutsRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**action** | [**ActionEnum**](#ActionEnum) |  |  |
|**country** | **String** | ISO 3166-1 alpha-2 country the creator lives in. Required on the first call. |  [optional] |
|**returnUrl** | **String** | Where to send the creator after Stripe: a URL on one of the campaign&#39;s &#x60;creatorReturnOrigins&#x60;, which gets &#x60;zernio_payouts&#x3D;complete&#x60; (details submitted) or &#x60;zernio_payouts&#x3D;pending&#x60;. Stripe itself returns to Zernio first, which renews an expired link and checks the origin again. Any other URL answers 400 &#x60;invalid_field_value&#x60; (&#x60;param: returnUrl&#x60;). |  [optional] |



## Enum: ActionEnum

| Name | Value |
|---- | -----|
| ONBOARD | &quot;onboard&quot; |



