

# UpdateCampaignTargetingRequestTargeting


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**devices** | [**List&lt;UpdateCampaignTargetingRequestTargetingDevicesInner&gt;**](UpdateCampaignTargetingRequestTargetingDevicesInner.md) | Devices to include. Devices not listed become excluded (negative) criteria, same contract as the existing devices-only edit. |  [optional] |
|**locations** | **Object** |  |  [optional] |
|**languages** | **List&lt;String&gt;** | Google&#39;s language codes (ISO 639-1, plus variants such as &#x60;zh_CN&#x60;), e.g. [\&quot;en\&quot;, \&quot;de\&quot;]. |  [optional] |
|**excludedLocations** | **Object** |  |  [optional] |
|**locationTargetingType** | **GoogleLocationTargetingType** |  |  [optional] |
|**audienceInclude** | **List&lt;String&gt;** | Google Ads user list ids the campaign includes. Replaces the included set; [] or null clears it. |  [optional] |
|**audienceExclude** | **List&lt;String&gt;** | Google Ads user list ids the campaign excludes. Replaces the excluded set; [] or null clears it. |  [optional] |



