

# GetCampaignTargeting200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**devices** | [**List&lt;GetCampaignTargeting200ResponseDevicesInner&gt;**](GetCampaignTargeting200ResponseDevicesInner.md) |  |  [optional] |
|**locations** | [**List&lt;GetCampaignTargeting200ResponseLocationsInner&gt;**](GetCampaignTargeting200ResponseLocationsInner.md) |  |  [optional] |
|**excludedLocations** | [**List&lt;GetCampaignTargeting200ResponseExcludedLocationsInner&gt;**](GetCampaignTargeting200ResponseExcludedLocationsInner.md) | The negative (excluded) location criteria, same item shape as &#x60;locations&#x60; with &#x60;negative: true&#x60;. |  [optional] |
|**excludedLocationsEditable** | **Boolean** | Whether PUT accepts &#x60;excludedLocations&#x60; for this campaign. False on Demand Gen, which returns 400 for any exclusion. |  [optional] |
|**languages** | [**List&lt;GetCampaignTargeting200ResponseLanguagesInner&gt;**](GetCampaignTargeting200ResponseLanguagesInner.md) |  |  [optional] |
|**locationTargetingType** | [**LocationTargetingTypeEnum**](#LocationTargetingTypeEnum) | Who the location targeting reaches, see GoogleLocationTargetingType. Null when Google reports a legacy value (SEARCH_INTEREST) this API does not set. |  [optional] |
|**audienceInclude** | **List&lt;String&gt;** | Google Ads user list ids the campaign includes (the value PUT &#x60;audienceInclude&#x60; replaces). |  [optional] |
|**audienceExclude** | **List&lt;String&gt;** | Google Ads user list ids the campaign excludes (the value PUT &#x60;audienceExclude&#x60; replaces). |  [optional] |
|**audienceMode** | [**AudienceModeEnum**](#AudienceModeEnum) | How the included user lists act: observation (bid only, the campaign keeps its reach) or targeting (the campaign shows only to people on them). Null when the campaign has no audience setting. |  [optional] |
|**audienceModeEditable** | **Boolean** | Whether PUT accepts &#x60;audienceMode&#x60; for this campaign. False on Performance Max, Demand Gen, App, Smart, Local, Local Services, Hotel and Travel campaigns, which have no audience setting. |  [optional] |
|**cachedAt** | **OffsetDateTime** | When this targeting was fetched from Google. Null when it was never served from cache. |  [optional] |
|**stale** | **Boolean** | True when Google&#39;s daily API quota was exhausted and this is the last successful fetch, not a live read. |  [optional] |



## Enum: LocationTargetingTypeEnum

| Name | Value |
|---- | -----|
| PRESENCE | &quot;presence&quot; |
| PRESENCE_OR_INTEREST | &quot;presence_or_interest&quot; |



## Enum: AudienceModeEnum

| Name | Value |
|---- | -----|
| OBSERVATION | &quot;observation&quot; |
| TARGETING | &quot;targeting&quot; |



