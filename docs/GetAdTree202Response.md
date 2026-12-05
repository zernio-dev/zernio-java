

# GetAdTree202Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**campaigns** | [**List&lt;AdTreeCampaign&gt;**](AdTreeCampaign.md) |  |  [optional] |
|**pagination** | [**Pagination**](Pagination.md) |  |  [optional] |
|**syncedAt** | **OffsetDateTime** | When the most recently synced ad on this page was last read from the platform, or a later metrics refresh of an ad account on the page. UTC ending in Z, such as 2026-12-05T03:05:00.000Z. Other ads on the page can have older reads. Null before the first sync. |  [optional] |
|**previousRange** | [**AdTreeResponsePreviousRange**](AdTreeResponsePreviousRange.md) |  |  [optional] |
|**resultMetrics** | [**List&lt;CampaignResultMetric&gt;**](CampaignResultMetric.md) | Only with &#x60;results&#x3D;true&#x60;. Your metrics and formulas, to label each campaign&#39;s &#x60;results&#x60;. |  [optional] |
|**backfillPending** | **Boolean** | Always true on this response. Part of the requested range is still being backfilled; retry until the request returns 200. |  |
|**depth** | [**DepthEnum**](#DepthEnum) | The &#x60;depth&#x60; this answer was built at (the request&#39;s, or &#x60;ad&#x60; by default). At &#x60;campaign&#x60; every &#x60;adSets[]&#x60; is empty and at &#x60;adset&#x60; every &#x60;ads[]&#x60; is empty, while the counts still count them. |  [optional] |
|**depthNote** | **String** | Only when &#x60;depth&#x60; cut a level: what was left out and the &#x60;depth&#x60; that returns it, for example &#x60;adSets omitted at depth&#x3D;campaign; pass depth&#x3D;adset for ad sets or depth&#x3D;ad for ad sets and ads.&#x60; |  [optional] |



## Enum: DepthEnum

| Name | Value |
|---- | -----|
| CAMPAIGN | &quot;campaign&quot; |
| ADSET | &quot;adset&quot; |
| AD | &quot;ad&quot; |



