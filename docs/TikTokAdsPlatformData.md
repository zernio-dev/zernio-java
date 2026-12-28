

# TikTokAdsPlatformData

TikTok options for platformSpecificData on POST /v1/ads/boost and /v1/ads/create. Unknown keys are rejected, not dropped.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**placements** | [**List&lt;PlacementsEnum&gt;**](#List&lt;PlacementsEnum&gt;) | The apps the new ad group delivers on (TikTok &#x60;placement_type: PLACEMENT_TYPE_NORMAL&#x60; with these &#x60;placements&#x60;). Omit it for automatic placements, the default.  - &#x60;PLACEMENT_TIKTOK&#x60;: TikTok. - &#x60;PLACEMENT_PANGLE&#x60;: TikTok Ad Network (formerly Pangle). Leave it out to keep ads off third-party apps. - &#x60;PLACEMENT_GLOBAL_APP_BUNDLE&#x60;: News Feed App Series (CapCut, Fizzo).  Rules:  - With &#x60;smartPlus: true&#x60;, omitting it runs &#x60;conversions&#x60; on TikTok only and leaves the other goals to TikTok. - A 400 with &#x60;adSetId&#x60; (change an existing ad group with PUT /v1/ads/ad-sets/{adSetId}). - &#x60;targeting.behaviors&#x60; works only with TikTok as the sole placement, so it takes only &#x60;[\&quot;PLACEMENT_TIKTOK\&quot;]&#x60; (400 otherwise). Without this field, behaviors still pin the ad group to TikTok. - TikTok may refuse a placement for an objective (Product Sales runs on TikTok only); its error is returned as is.  |  [optional] |



## Enum: List&lt;PlacementsEnum&gt;

| Name | Value |
|---- | -----|
| PLACEMENT_TIKTOK | &quot;PLACEMENT_TIKTOK&quot; |
| PLACEMENT_PANGLE | &quot;PLACEMENT_PANGLE&quot; |
| PLACEMENT_GLOBAL_APP_BUNDLE | &quot;PLACEMENT_GLOBAL_APP_BUNDLE&quot; |



