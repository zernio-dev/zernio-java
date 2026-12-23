

# CommerceMessageRefOneOf


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**storeAccountId** | **String** | Connected commerce store account ID (Shopify or WooCommerce). |  |
|**productId** | **String** | Single product ID from the connected store. Mutually exclusive with productIds. |  [optional] |
|**productIds** | **List&lt;String&gt;** | Up to 10 product IDs for a WhatsApp product_list or carousel, or an Instagram/Facebook link-card carousel. Mutually exclusive with productId. |  [optional] |
|**variantId** | **String** | Optional variant ID for single-product sends. Defaults to the first available variant. |  [optional] |
|**quantity** | **Integer** | Quantity used when creating a checkout for a single product (defaults to 1). |  [optional] |
|**createCheckout** | **Boolean** | When true on a single-product send, creates a live cart and checkout and links directly to the untouched checkoutUrl. |  [optional] |
|**headerText** | **String** | WhatsApp product_list header text (max 60 characters). |  [optional] |
|**sectionTitle** | **String** | WhatsApp product_list section title (max 24 characters). |  [optional] |
|**ctaLabel** | **String** | Button label shown on the card (max 20 characters). |  [optional] |
|**catalogId** | **String** | WhatsApp only: Meta Commerce Catalog ID linked to the WABA. When omitted, Zernio matches catalogs synced from the store and linked to the WABA. |  [optional] |
|**preferNativeCatalog** | **Boolean** | WhatsApp only: when true, renders a native product or product_list message when a Meta catalog is linked; set false to always render a cta_url card. |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| PRODUCT | &quot;product&quot; |



