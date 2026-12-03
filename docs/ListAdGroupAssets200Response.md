

# ListAdGroupAssets200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**adGroupId** | **String** |  |  [optional] |
|**sitelinks** | [**List&lt;ListAdGroupAssets200ResponseSitelinksInner&gt;**](ListAdGroupAssets200ResponseSitelinksInner.md) |  |  [optional] |
|**callouts** | [**List&lt;ListAdGroupAssets200ResponseCalloutsInner&gt;**](ListAdGroupAssets200ResponseCalloutsInner.md) |  |  [optional] |
|**structuredSnippets** | [**List&lt;ListAdGroupAssets200ResponseStructuredSnippetsInner&gt;**](ListAdGroupAssets200ResponseStructuredSnippetsInner.md) |  |  [optional] |
|**callAssets** | [**List&lt;ListAdGroupAssets200ResponseCallAssetsInner&gt;**](ListAdGroupAssets200ResponseCallAssetsInner.md) |  |  [optional] |
|**images** | [**List&lt;ListAdGroupAssets200ResponseImagesInner&gt;**](ListAdGroupAssets200ResponseImagesInner.md) |  |  [optional] |
|**otherAssets** | [**List&lt;ListAdGroupAssets200ResponseOtherAssetsInner&gt;**](ListAdGroupAssets200ResponseOtherAssetsInner.md) | Every other linked asset, such as ones Google added automatically. Detach one with DELETE using its adGroupAssetResourceName. |  [optional] |
|**cachedAt** | **OffsetDateTime** | Time of the cached Google read. Null when no cache was used. |  [optional] |
|**stale** | **Boolean** | True when exhausted quota required returning the last successful read. |  [optional] |



