

# CreateCreatorCampaignRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**profileId** | **String** | Profile the campaign lives in. Creator accounts connect into the same workspace. |  |
|**name** | **String** |  |  |
|**brandName** | **String** |  |  |
|**economics** | [**CreatorCampaignEconomics**](CreatorCampaignEconomics.md) |  |  |
|**caps** | [**CreatorCampaignCapsInput**](CreatorCampaignCapsInput.md) | Omitted, the campaign starts with authenticityThreshold 40 and no other caps. Sent without &#x60;authenticityThreshold&#x60;, that one starts at 40 too. |  [optional] |
|**platforms** | [**List&lt;PlatformsEnum&gt;**](#List&lt;PlatformsEnum&gt;) | Platforms creators may post on. At least one is needed to activate. &#x60;twitter&#x60; (X) needs usage-based billing: X reads are billed at cost, up to &#x60;caps.maxXReadSpendCents&#x60;, and X views are the post&#39;s impressions. &#x60;facebook&#x60; takes Page reels and videos only. |  [optional] |
|**contentRules** | **String** |  |  [optional] |
|**startsAt** | **OffsetDateTime** |  |  [optional] |
|**endsAt** | **OffsetDateTime** |  |  [optional] |
|**trackingDays** | **Integer** |  |  [optional] |
|**trackingFrom** | [**TrackingFromEnum**](#TrackingFromEnum) | &#x60;submission&#x60; (the default) counts &#x60;trackingDays&#x60; from when a post is submitted. &#x60;publish&#x60; counts them from when it went live: later views never count, and an older post is refused. |  [optional] |
|**holdDays** | **Integer** |  |  [optional] |
|**maxPostAgeMinutes** | **Integer** | Optional maximum age in minutes of a post when it is submitted. Null or omitted (the default) accepts any age. Posts published before the campaign started are always refused. |  [optional] |
|**settlement** | [**SettlementEnum**](#SettlementEnum) |  |  [optional] |
|**branding** | [**CreatorCampaignBranding**](CreatorCampaignBranding.md) |  |  [optional] |
|**landingUrl** | **URI** | The page creator tracking links open. Required unless &#x60;attribution&#x60; is &#x60;code&#x60;. |  [optional] |
|**codeDiscountPercent** | **Integer** | What each creator&#39;s discount code takes off an order. Required unless &#x60;attribution&#x60; is &#x60;link&#x60;. |  [optional] |
|**autoPayout** | [**CreatorCampaignAutoPayout**](CreatorCampaignAutoPayout.md) |  |  [optional] |
|**joinApproval** | [**JoinApprovalEnum**](#JoinApprovalEnum) | manual holds creators who join through the open link as &#x60;pending&#x60; until you approve them. Personal invites are never held. |  [optional] |
|**requireDraftApproval** | **Boolean** | Creators upload a draft for review before publishing, and each submitted post must name an approved draft. |  [optional] |
|**storeAccountId** | **String** | A connected Shopify or WooCommerce store account. On &#x60;commission&#x60; and smart &#x60;retainer&#x60; economics its orders pay commission: required there, and fixed once such a campaign leaves draft.  On any campaign creators can ask for free samples of its products (&#x60;sampleProductIds&#x60;). Changing it without &#x60;sampleProductIds&#x60; clears the sample products; null removes the store and the products.  |  [optional] |
|**sampleProductIds** | **List&lt;String&gt;** | Product ids in the store that creators can ask a free sample of. Each is read from the store and saved as &#x60;sampleProducts&#x60;; an unknown product answers 404 &#x60;product_not_found&#x60;. Needs a store, otherwise 400 &#x60;missing_required_field&#x60; (&#x60;param: storeAccountId&#x60;). |  [optional] |
|**sampleContentDueDays** | **Integer** | Days after a sample is approved before a creator with no post since shows as owing content. |  [optional] |
|**creatorReturnOrigins** | **List&lt;String&gt;** | Up to 5 origins a creator may be sent back to after connecting an account or setting up payouts (&#x60;returnUrl&#x60; on the creator portal endpoints).  Each is &#x60;https://&#x60; plus a host and an optional port, with no path, for example &#x60;https://app.brand.com&#x60;. A &#x60;returnUrl&#x60; must match one exactly: same scheme, host and port. IP addresses, wildcards, usernames and &#x60;localhost&#x60; are refused.  |  [optional] |
|**hostedJoinPage** | **Boolean** | Set false when you run your own creator area. Our join and link recovery pages then only say the campaign runs on your site, linking to &#x60;creatorPortalUrl&#x60;, so creators cannot connect, submit or set up payouts there. The creator portal endpoints keep working. |  [optional] |
|**creatorPortalUrl** | **URI** | Your creator area, linked from our join pages while &#x60;hostedJoinPage&#x60; is false. Must be on one of &#x60;creatorReturnOrigins&#x60;, otherwise 400 &#x60;invalid_field_value&#x60; (&#x60;param: creatorPortalUrl&#x60;). |  [optional] |



## Enum: List&lt;PlatformsEnum&gt;

| Name | Value |
|---- | -----|
| TIKTOK | &quot;tiktok&quot; |
| INSTAGRAM | &quot;instagram&quot; |
| YOUTUBE | &quot;youtube&quot; |
| THREADS | &quot;threads&quot; |
| PINTEREST | &quot;pinterest&quot; |
| FACEBOOK | &quot;facebook&quot; |
| TWITTER | &quot;twitter&quot; |



## Enum: TrackingFromEnum

| Name | Value |
|---- | -----|
| SUBMISSION | &quot;submission&quot; |
| PUBLISH | &quot;publish&quot; |



## Enum: SettlementEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| EXTERNAL | &quot;external&quot; |
| TREASURY | &quot;treasury&quot; |



## Enum: JoinApprovalEnum

| Name | Value |
|---- | -----|
| AUTO | &quot;auto&quot; |
| MANUAL | &quot;manual&quot; |



