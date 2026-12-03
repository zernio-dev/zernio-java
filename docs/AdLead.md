

# AdLead


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Zernio lead id. |  [optional] |
|**platform** | [**PlatformEnum**](#PlatformEnum) | The ad network the lead came from. &#x60;web&#x60; is a lead from your own form: a tracked website with lead capture on, or &#x60;POST /v1/leads&#x60;. |  [optional] |
|**leadgenId** | **String** | Meta lead id. On Google, the lead form submission id; on LinkedIn, the leadFormResponse id. |  [optional] |
|**formId** | **String** |  |  [optional] |
|**formName** | **String** |  |  [optional] |
|**accountId** | **String** |  |  [optional] |
|**adId** | **String** |  |  [optional] |
|**adsetId** | **String** |  |  [optional] |
|**campaignId** | **String** | On LinkedIn, this is the LinkedIn Campaign id, which corresponds to platformAdSetId on GET /v1/ads (LinkedIn&#39;s Campaign Group is Zernio&#39;s campaign). |  [optional] |
|**publisherPlatform** | [**PublisherPlatformEnum**](#PublisherPlatformEnum) | Meta leads only: where the lead was submitted, read from the platform field of Meta&#39;s lead (&#x60;fb&#x60; or &#x60;ig&#x60;). Null for other networks, for leads stored before 2026-12-03, and when Meta does not return it. |  [optional] |
|**isOrganic** | **Boolean** |  |  [optional] |
|**createdTime** | **String** | ISO 8601. |  [optional] |
|**fields** | **Map&lt;String, String&gt;** | Question key → answer. On LinkedIn, the key is the lowercased predefinedField, else the question name, else the numeric questionId; multiple-choice values are option labels (unlike Meta, which returns the option key). |  [optional] |
|**fieldData** | **List&lt;Object&gt;** | Raw Meta field_data. |  [optional] |
|**consents** | [**List&lt;AdLeadConsent&gt;**](AdLeadConsent.md) | Meta lead forms only: the answer to every custom disclaimer checkbox, required or optional. Empty when the form has none, and may be empty on leads stored before 2026-10-22. LinkedIn leads do not carry the field. |  [optional] |
|**contentNotRetained** | **Boolean** | True when this team does not retain content, so the content fields of this row are null. Identifiers and metadata stay. |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) | Meta leads only. &#x60;contacted&#x60; is set when the first WhatsApp message of a lead_received workflow is delivered, &#x60;unreachable&#x60; when it fails or the phone number is not valid. |  [optional] |
|**statusChangedAt** | **OffsetDateTime** |  |  [optional] |
|**value** | **BigDecimal** |  |  [optional] |
|**currency** | **String** |  |  [optional] |
|**contactId** | **String** | The contact a lead_received workflow created or matched for this lead. |  [optional] |
|**firstContactedAt** | **OffsetDateTime** | When the first WhatsApp message to the lead was delivered. |  [optional] |
|**conversationId** | **String** | The Inbox conversation a lead_received workflow opened with the lead. |  [optional] |
|**webhookDeliveredAt** | **OffsetDateTime** | Meta leads only. When the &#x60;lead.received&#x60; webhook was delivered; null while it has not been. |  [optional] |
|**attribution** | [**AdLeadAttribution**](AdLeadAttribution.md) |  |  [optional] |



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



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| NEW | &quot;new&quot; |
| CONTACTED | &quot;contacted&quot; |
| UNREACHABLE | &quot;unreachable&quot; |
| QUALIFIED | &quot;qualified&quot; |
| CONVERTED | &quot;converted&quot; |
| DISQUALIFIED | &quot;disqualified&quot; |



