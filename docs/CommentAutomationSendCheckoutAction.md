

# CommentAutomationSendCheckoutAction

Send a product checkout card DM using the connected store's untouched checkout URL. Mutually exclusive with buttons, template, and quickReplies.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**storeAccountId** | **String** | Connected commerce store account ID (Shopify or WooCommerce) on the same profile. |  |
|**productId** | **String** | Product ID from the connected store. |  |
|**variantId** | **String** | Optional variant ID. Defaults to the product&#39;s first available variant. |  [optional] |
|**quantity** | **Integer** | Quantity to add to the checkout cart. |  [optional] |
|**buttonLabel** | **String** | Checkout button label on the DM card (max 20 characters, defaults to Checkout). |  [optional] |



