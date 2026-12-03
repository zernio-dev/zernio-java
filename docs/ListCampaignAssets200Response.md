

# ListCampaignAssets200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**campaignId** | **String** |  |  [optional] |
|**sitelinks** | [**List&lt;ListCampaignAssets200ResponseSitelinksInner&gt;**](ListCampaignAssets200ResponseSitelinksInner.md) |  |  [optional] |
|**callouts** | [**List&lt;ListCampaignAssets200ResponseCalloutsInner&gt;**](ListCampaignAssets200ResponseCalloutsInner.md) |  |  [optional] |
|**structuredSnippets** | [**List&lt;ListCampaignAssets200ResponseStructuredSnippetsInner&gt;**](ListCampaignAssets200ResponseStructuredSnippetsInner.md) |  |  [optional] |
|**callAssets** | [**List&lt;ListCampaignAssets200ResponseCallAssetsInner&gt;**](ListCampaignAssets200ResponseCallAssetsInner.md) |  |  [optional] |
|**images** | [**List&lt;ListCampaignAssets200ResponseImagesInner&gt;**](ListCampaignAssets200ResponseImagesInner.md) |  |  [optional] |
|**businessNames** | [**List&lt;ListCampaignAssets200ResponseBusinessNamesInner&gt;**](ListCampaignAssets200ResponseBusinessNamesInner.md) | The campaign&#39;s business name (Search), with its approval. Usually one. |  [optional] |
|**businessLogos** | [**List&lt;ListCampaignAssets200ResponseBusinessLogosInner&gt;**](ListCampaignAssets200ResponseBusinessLogosInner.md) | The campaign&#39;s business logo (Search), with its approval. Usually one. |  [optional] |
|**otherAssets** | [**List&lt;ListCampaignAssets200ResponseOtherAssetsInner&gt;**](ListCampaignAssets200ResponseOtherAssetsInner.md) | Every other linked asset, such as logos or promotions Google added automatically. Detach one with DELETE using its campaignAssetResourceName. |  [optional] |
|**cachedAt** | **OffsetDateTime** | Time of the cached Google read. Null when no cache was used. |  [optional] |
|**stale** | **Boolean** | True when exhausted quota required returning the last successful read. |  [optional] |



