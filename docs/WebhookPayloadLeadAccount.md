

# WebhookPayloadLeadAccount


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Zernio id of what received the lead: the connected account (the Facebook account owning the Page, or the Google Ads, LinkedIn Ads or TikTok Ads connection), or for a web lead the tracking site, or the profile for POST /v1/leads. |  |
|**accountId** | **String** | Account ID (same as id); canonical field for account filtering. |  [optional] |
|**platform** | [**PlatformEnum**](#PlatformEnum) | The connection platform behind &#x60;account.id&#x60;: &#x60;facebook&#x60; (Meta), &#x60;googleads&#x60;, &#x60;linkedinads&#x60;, &#x60;tiktokads&#x60;, or &#x60;web&#x60; for a tracked website form or POST /v1/leads. |  |
|**profileId** | **String** | Profile ID of the account that received the lead. Null when the lead has no profile on record. |  |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| FACEBOOK | &quot;facebook&quot; |
| GOOGLEADS | &quot;googleads&quot; |
| LINKEDINADS | &quot;linkedinads&quot; |
| TIKTOKADS | &quot;tiktokads&quot; |
| WEB | &quot;web&quot; |



