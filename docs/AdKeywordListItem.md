

# AdKeywordListItem

A keyword as the listing returns it: an AdKeyword whose metrics also carry RevenueCat revenue, trials and paid subscriptions on Apple Ads bidding keywords.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Zernio keyword ID. Accepted as &#x60;keywordId&#x60; by PATCH/DELETE /v1/ads/keywords/{keywordId}. |  [optional] |
|**platformCriterionId** | **String** | Google ad_group_criterion.criterion_id. Unique only within its ad group (&#x60;adSetId&#x60;), not across the account. |  [optional] |
|**resourceName** | **String** | Google resource name, customers/{adAccountId}/adGroupCriteria/{adSetId}~{platformCriterionId}. |  [optional] |
|**accountId** | **String** | Account ID owning the sync |  [optional] |
|**profileId** | **String** | Profile the row belongs to: the profile of its owning connection (&#x60;accountId&#x60;); when that connection no longer exists, the requested profile (&#x60;profileId&#x60; filter) that reaches the row ad account, else the profile of the oldest connection of the row owner that reaches it. |  [optional] |
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  [optional] |
|**adAccountId** | **String** | Google customer ID |  [optional] |
|**campaignId** | **String** |  |  [optional] |
|**campaignName** | **String** |  |  [optional] |
|**campaignStatus** | **String** |  |  [optional] |
|**adSetId** | **String** | Google ad group ID |  [optional] |
|**adSetName** | **String** |  |  [optional] |
|**adSetStatus** | **String** |  |  [optional] |
|**keyword** | **String** |  |  [optional] |
|**matchType** | [**MatchTypeEnum**](#MatchTypeEnum) |  |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) |  |  [optional] |
|**negative** | **Boolean** |  |  [optional] |
|**cpcBid** | **BigDecimal** | Max CPC bid set on this keyword, in the ad account currency. Null when the keyword uses its ad group bid. Takes effect only under Manual CPC bidding. |  [optional] |
|**qualityScore** | **Integer** | Deprecated, use &#x60;quality.score&#x60;. Google Quality Score, 1-10. Null when unrated. |  [optional] |
|**quality** | [**AdKeywordQuality**](AdKeywordQuality.md) |  |  [optional] |
|**syncedAt** | **OffsetDateTime** | When Zernio last read this keyword from Google: the last successful keyword sync of its ad account, or a later edit through Zernio. |  [optional] |
|**metrics** | [**AdKeywordListItemAllOfMetrics**](AdKeywordListItemAllOfMetrics.md) |  |  [optional] |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| GOOGLE | &quot;google&quot; |



## Enum: MatchTypeEnum

| Name | Value |
|---- | -----|
| EXACT | &quot;exact&quot; |
| PHRASE | &quot;phrase&quot; |
| BROAD | &quot;broad&quot; |
| UNKNOWN | &quot;unknown&quot; |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| ACTIVE | &quot;active&quot; |
| PAUSED | &quot;paused&quot; |



