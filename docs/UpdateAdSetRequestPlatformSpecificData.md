

# UpdateAdSetRequestPlatformSpecificData

Platform-specific post-launch delivery settings. The platform is implied by the `platform` body param. Meta, TikTok (`placements` only) and Apple Ads (`searchMatch`, `devices` and `customerType` only); other platforms return 400. Unknown keys are rejected. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**searchMatch** | **Boolean** | Apple Ads only. Turns Search Match on or off: Apple then also matches the ad group to searches from the app&#39;s metadata. |  [optional] |
|**devices** | [**List&lt;DevicesEnum&gt;**](#List&lt;DevicesEnum&gt;) | Apple Ads only. The devices the ad group shows on. |  [optional] |
|**customerType** | [**CustomerTypeEnum**](#CustomerTypeEnum) | Apple Ads only. Who the ad group reaches: &#x60;all&#x60;, &#x60;new&#x60; (people who never downloaded the campaign&#39;s app) or &#x60;returning&#x60; (people who already did). |  [optional] |
|**placements** | [**List&lt;PlacementsEnum&gt;**](#List&lt;PlacementsEnum&gt;) | TikTok only. Changes the ad group&#39;s placements with TikTok&#39;s &#x60;/adgroup/update/&#x60;.  - **A list:** the ad group delivers only on those apps (&#x60;placement_type: PLACEMENT_TYPE_NORMAL&#x60;). Send &#x60;[\&quot;PLACEMENT_TIKTOK\&quot;, \&quot;PLACEMENT_GLOBAL_APP_BUNDLE\&quot;]&#x60; to drop TikTok Ad Network (Pangle). - **&#x60;null&#x60;:** returns the ad group to automatic placements. - **Omitted:** placements are left as they are.  A 400 on a Smart+ ad group, whose placements are only set when it is created. The response echoes it as &#x60;placements&#x60;. TikTok refuses placements other than TikTok alone on an ad group with behavior targeting; its error is returned as is. Read the current value from &#x60;nativeSettings&#x60; on &#x60;GET /v1/ads/ad-sets?adSetId&#x3D;...&amp;live&#x3D;true&#x60;.  |  [optional] |
|**optimizationGoal** | **String** | Meta ad-set optimization_goal (e.g. OFFSITE_CONVERSIONS, LANDING_PAGE_VIEWS).  Meta fixes an ad set&#39;s attribution window (&#x60;attribution_spec&#x60;) at creation. A goal that needs another window cannot be set here:  - OFFSITE_CONVERSIONS to LANDING_PAGE_VIEWS needs a 1-day click window. - Meta answers subcode 1885560, and this returns 400 with &#x60;param: platformSpecificData.optimizationGoal&#x60;. - Instead, create a new ad set with POST /v1/ads/create, sending the new &#x60;optimizationGoal&#x60; and its &#x60;attributionSpec&#x60;, and pause this one.  &#x60;attributionSpec&#x60; is not accepted here for the same reason (400 with &#x60;param: platformSpecificData.attributionSpec&#x60;).  |  [optional] |
|**billingEvent** | **String** | Meta ad-set billing_event (e.g. IMPRESSIONS, LINK_CLICKS, THRUPLAY). |  [optional] |
|**startDate** | **String** | Ad set start_time (ISO 8601). A value without an offset (&#x60;YYYY-MM-DD&#x60;, &#x60;YYYY-MM-DD HH:MM:SS&#x60; or &#x60;YYYY-MM-DDTHH:MM:SS&#x60;) is read in the ad account timezone. |  [optional] |
|**endDate** | **String** | Ad set end_time (ISO 8601). A value without an offset (&#x60;YYYY-MM-DD&#x60;, &#x60;YYYY-MM-DD HH:MM:SS&#x60; or &#x60;YYYY-MM-DDTHH:MM:SS&#x60;) is read in the ad account timezone.  &#x60;null&#x60; removes the end date, so the ad set runs until it is paused. Meta allows that only on a daily budget.  A lifetime budget needs an end date: the ad set&#39;s own, its campaign&#39;s under Advantage campaign budget, or one sent in the same request. &#x60;null&#x60; with one returns 400 with &#x60;param: platformSpecificData.endDate&#x60; and nothing is written.  |  [optional] |
|**dailyMinSpendTarget** | **BigDecimal** | Meta &#x60;daily_min_spend_target&#x60;: the least this ad set should spend per day, in whole currency units of the ad account.  It reserves a share of a CAMPAIGN budget for one ad set, so the campaign must use Advantage campaign budget (CBO). On an ad set that owns its budget (ABO) it returns 409; move the budget to the campaign with &#x60;PUT /v1/ads/campaigns/{campaignId}&#x60; first.  Meta treats it as a target, not a guarantee, and rejects a combined minimum of a campaign&#39;s ad sets above the campaign budget.  Mutually exclusive with &#x60;lifetimeMinSpendTarget&#x60; (400): the flavour must match the campaign budget type, so a daily budget takes a daily target.  Read it back with &#x60;GET /v1/ads/ad-sets/{adSetId}?fields&#x3D;daily_min_spend_target&#x60;.  |  [optional] |
|**lifetimeMinSpendTarget** | **BigDecimal** | Meta &#x60;lifetime_min_spend_target&#x60;: the lifetime-budget flavour of &#x60;dailyMinSpendTarget&#x60;, in whole currency units. Send this one when the campaign budget is a lifetime budget. Same rules and same rejections.  |  [optional] |
|**customerLifecycle** | [**MetaCustomerLifecycle**](MetaCustomerLifecycle.md) |  |  [optional] |
|**adSchedule** | [**List&lt;MetaAdScheduleInner&gt;**](MetaAdScheduleInner.md) | Replaces the ad set&#39;s dayparting (Meta &#x60;adset_schedule&#x60;, &#x60;pacing_type: [\&quot;day_parting\&quot;]&#x60;). An empty array removes the schedule (&#x60;pacing_type: [\&quot;standard\&quot;]&#x60;).  Meta runs a schedule only on a lifetime budget. Before writing anything, Zernio takes &#x60;budget.type&#x60; from the same request or reads the ad set&#39;s budget (or its campaign&#39;s under Advantage campaign budget). A daily one is a 400 with &#x60;param: platformSpecificData.adSchedule&#x60;.  After the write, Zernio reads &#x60;adset_schedule&#x60; back:  - Meta can answer success yet keep the previous schedule on some ad sets (seen on delivering ad sets built in Ads Manager). - That is a 502 &#x60;platform_error&#x60; with &#x60;param: platformSpecificData.adSchedule&#x60; naming the schedule Meta kept, not a silent 200. - Other fields in the same request are already saved. - Change the schedule in Ads Manager, or create a new ad set with it.  Read it back with &#x60;GET /v1/ads/ad-sets/{adSetId}&#x60; (&#x60;adset_schedule&#x60;, &#x60;pacing_type&#x60;) or as &#x60;adSchedule&#x60; on &#x60;GET /v1/ads/accounts/live&#x60;.  |  [optional] |
|**promotedObject** | [**UpdateAdSetRequestPlatformSpecificDataPromotedObject**](UpdateAdSetRequestPlatformSpecificDataPromotedObject.md) |  |  [optional] |



## Enum: List&lt;DevicesEnum&gt;

| Name | Value |
|---- | -----|
| IPHONE | &quot;IPHONE&quot; |
| IPAD | &quot;IPAD&quot; |



## Enum: CustomerTypeEnum

| Name | Value |
|---- | -----|
| ALL | &quot;all&quot; |
| NEW | &quot;new&quot; |
| RETURNING | &quot;returning&quot; |



## Enum: List&lt;PlacementsEnum&gt;

| Name | Value |
|---- | -----|
| PLACEMENT_TIKTOK | &quot;PLACEMENT_TIKTOK&quot; |
| PLACEMENT_PANGLE | &quot;PLACEMENT_PANGLE&quot; |
| PLACEMENT_GLOBAL_APP_BUNDLE | &quot;PLACEMENT_GLOBAL_APP_BUNDLE&quot; |



