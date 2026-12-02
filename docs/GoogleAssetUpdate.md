

# GoogleAssetUpdate

Supply fields for exactly one asset type per update. finalUrls may accompany sitelinkAsset. Sitelink text goes inside sitelinkAsset: a top-level linkText, description1, description2 or any other unknown field returns 400 naming where it belongs. Shared asset edits affect every attachment using the asset.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**assetResourceName** | **String** | Asset resource name returned by a list operation. Must belong to the selected customer. |  |
|**sitelinkAsset** | [**GoogleAssetUpdateSitelinkAsset**](GoogleAssetUpdateSitelinkAsset.md) |  |  [optional] |
|**finalUrls** | **List&lt;URI&gt;** |  |  [optional] |
|**calloutAsset** | [**UpdateAccountCalloutsRequestUpdatesInnerCalloutAsset**](UpdateAccountCalloutsRequestUpdatesInnerCalloutAsset.md) |  |  [optional] |
|**structuredSnippetAsset** | [**GoogleStructuredSnippet**](GoogleStructuredSnippet.md) |  |  [optional] |
|**callAsset** | [**GoogleCallAsset**](GoogleCallAsset.md) |  |  [optional] |



