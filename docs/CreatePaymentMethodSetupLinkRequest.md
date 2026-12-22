

# CreatePaymentMethodSetupLinkRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**makeDefault** | **Boolean** | Make the new card the default one. False keeps the current default and saves the new card as a backup. |  [optional] |
|**successUrl** | **URI** | HTTPS URL where Stripe sends the person after saving a card. Defaults to the Zernio Billing page. Supports Stripe&#39;s &#x60;{CHECKOUT_SESSION_ID}&#x60; placeholder. |  [optional] |
|**cancelUrl** | **URI** | HTTPS URL where Stripe sends the person if they cancel without saving a card. Defaults to the Zernio Billing page. |  [optional] |



