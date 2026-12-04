

# ManagedMerchantCenter

The Merchant Center Zernio set up for a Google ad account by Zernio.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**merchantId** | **String** |  |  |
|**websiteUrl** | **String** |  |  |
|**status** | [**StatusEnum**](#StatusEnum) | &#x60;verify_website&#x60; until the website carries the meta tag or the DNS record, &#x60;linking&#x60; while Zernio finishes the setup, &#x60;ready&#x60; once products can be advertised. |  |
|**verification** | [**ManagedMerchantCenterVerification**](ManagedMerchantCenterVerification.md) |  |  |
|**feedUrl** | **String** | Where Merchant Center reads the products. |  |
|**lastError** | **String** |  |  |
|**oneClick** | [**ManagedMerchantCenterOneClick**](ManagedMerchantCenterOneClick.md) |  |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| VERIFY_WEBSITE | &quot;verify_website&quot; |
| LINKING | &quot;linking&quot; |
| READY | &quot;ready&quot; |



