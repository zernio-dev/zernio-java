

# CommerceMessageRefOneOf2


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**storeAccountId** | **String** | Connected commerce store account ID (Shopify or WooCommerce). |  |
|**cartId** | **String** | Cart ID to convert into a checkout when checkoutUrl is not already provided. |  [optional] |
|**checkoutId** | **String** | Optional checkout identifier from the store. |  [optional] |
|**checkoutUrl** | **URI** | Direct checkout or continue URL returned by the store. Sent verbatim, never rewritten or wrapped. |  [optional] |
|**title** | **String** | Optional card headline (max 80 characters). |  [optional] |
|**subtitle** | **String** | Optional card subtitle or total summary (max 80 characters). |  [optional] |
|**imageUrl** | **URI** | Optional product or checkout header image URL. |  [optional] |
|**ctaLabel** | **String** | Button label shown on the card (max 20 characters). |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| CHECKOUT | &quot;checkout&quot; |



