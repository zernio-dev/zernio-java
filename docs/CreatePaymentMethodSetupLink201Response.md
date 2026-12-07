

# CreatePaymentMethodSetupLink201Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**url** | **URI** | Stripe&#39;s page where the person saves the card. |  |
|**sessionId** | **String** | The Stripe Checkout Session (&#x60;cs_...&#x60;). Read where it stands with &#x60;GET /v1/billing/payment-methods/setup-link/{sessionId}&#x60;. |  |
|**expiresAt** | **OffsetDateTime** | When the link stops working. |  |
|**makeDefault** | **Boolean** | Whether the saved card will become the default card. |  |



