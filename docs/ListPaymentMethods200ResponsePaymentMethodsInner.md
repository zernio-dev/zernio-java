

# ListPaymentMethods200ResponsePaymentMethodsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The payment method (&#x60;pm_...&#x60;). Pass it as &#x60;paymentMethodId&#x60; to &#x60;POST /v1/balance/top-ups&#x60;. |  |
|**brand** | **String** | Card brand, for example &#x60;visa&#x60;. &#x60;link&#x60; for a Stripe Link wallet. |  |
|**last4** | **String** |  |  |
|**expMonth** | **Integer** |  |  |
|**expYear** | **Integer** |  |  |
|**linkEmail** | **String** | The email of a Stripe Link wallet. Absent or null for a card. |  [optional] |
|**isDefault** | **Boolean** | The card charged when no &#x60;paymentMethodId&#x60; is given. |  |
|**payerWallet** | **Boolean** | True for the card on the payer&#39;s own wallet that pays a workspace paid from it. |  [optional] |



