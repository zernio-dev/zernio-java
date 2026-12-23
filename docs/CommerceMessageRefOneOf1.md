

# CommerceMessageRefOneOf1


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**storeAccountId** | **String** | Connected commerce store account ID (Shopify or WooCommerce). |  |
|**cartId** | **String** | Cart ID from the store UCP cart endpoint. Zernio creates a checkout and renders a link card with the untouched checkoutUrl. |  |
|**ctaLabel** | **String** | Button label shown on the card (max 20 characters). |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| CART | &quot;cart&quot; |



