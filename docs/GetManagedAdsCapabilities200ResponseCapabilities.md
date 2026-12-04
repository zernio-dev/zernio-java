

# GetManagedAdsCapabilities200ResponseCapabilities


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**unavailableSpecialAdCategories** | **List&lt;String&gt;** | Meta special ad categories refused (400) on an ad account by Zernio. |  [optional] |
|**unavailableSpecialAdCategoriesMessage** | **String** |  |  [optional] |
|**unavailableCountries** | [**List&lt;GetManagedAdsCapabilities200ResponseCapabilitiesUnavailableCountriesInner&gt;**](GetManagedAdsCapabilities200ResponseCapabilitiesUnavailableCountriesInner.md) |  |  [optional] |
|**unavailableCountryGroups** | **List&lt;String&gt;** | Meta country groups that take in an unavailable country. |  [optional] |
|**unavailableCountriesMessage** | **String** |  |  [optional] |
|**unavailableCampaignTypes** | **List&lt;String&gt;** |  |  [optional] |
|**unavailableCampaignTypesMessage** | **String** |  |  [optional] |
|**unavailableMerchantCenter** | **Boolean** | True: use the Merchant Center Zernio sets up (&#x60;POST /v1/connect/googleads/zernio-managed/{managedAdAccountId}/merchant-center&#x60;), not your own. |  [optional] |
|**reservedBuying** | [**GetManagedAdsCapabilities200ResponseCapabilitiesReservedBuying**](GetManagedAdsCapabilities200ResponseCapabilitiesReservedBuying.md) |  |  [optional] |
|**checkedChanges** | **List&lt;String&gt;** | The kinds of ad changes the Zernio check reviews before they go live. |  [optional] |



