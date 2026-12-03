

# WebhookPayloadLeadLead


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Zernio lead ID (AdLead document ID) |  |
|**platform** | [**PlatformEnum**](#PlatformEnum) | The ad network the lead came from, or &#x60;web&#x60; for a tracked website form or a lead sent to POST /v1/leads. |  [optional] |
|**leadgenId** | **String** | The source&#39;s lead id: Meta&#39;s leadgen_id, the Google, LinkedIn or TikTok form submission id, or for a web lead the tracking hit id or the leadId sent to POST /v1/leads |  |
|**formId** | **String** | ID of the form the lead was submitted against: the network&#39;s lead form ID, or for a web lead the website form&#39;s id (&#x60;form&#x60; when it has none) or the formId sent to POST /v1/leads (&#x60;api&#x60; when omitted) |  |
|**formName** | **String** | Human-readable form name (best-effort; may be null) |  [optional] |
|**adId** | **String** | The network&#39;s ad ID that drove the lead (null for organic, test and web leads) |  [optional] |
|**adsetId** | **String** |  |  [optional] |
|**campaignId** | **String** |  |  [optional] |
|**fields** | **Map&lt;String, String&gt;** | Flattened question key -&gt; answer map. For multiple-choice questions the value is the option key (e.g. \&quot;k1\&quot;), not the display label.  |  |
|**consents** | [**List&lt;AdLeadConsent&gt;**](AdLeadConsent.md) | Sent on every delivery since 2026-10-25. Absent when an older event is redelivered, since redeliveries replay the stored payload. |  [optional] |
|**publisherPlatform** | [**PublisherPlatformEnum**](#PublisherPlatformEnum) | Meta leads only: where the lead was submitted, read from the platform field of Meta&#39;s lead (&#x60;fb&#x60; or &#x60;ig&#x60;). Null for other networks and when Meta does not return it. Absent on redeliveries of events sent before 2026-12-03. |  [optional] |
|**isOrganic** | **Boolean** | True when the lead came from an organic post rather than a paid ad |  |
|**createdAt** | **OffsetDateTime** | When the lead was submitted, as the source reports it (ISO 8601). For POST /v1/leads, the submittedAt sent, or when Zernio received the lead. |  |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| META | &quot;meta&quot; |
| GOOGLE | &quot;google&quot; |
| LINKEDIN | &quot;linkedin&quot; |
| TIKTOK | &quot;tiktok&quot; |
| WEB | &quot;web&quot; |



## Enum: PublisherPlatformEnum

| Name | Value |
|---- | -----|
| FACEBOOK | &quot;facebook&quot; |
| INSTAGRAM | &quot;instagram&quot; |



