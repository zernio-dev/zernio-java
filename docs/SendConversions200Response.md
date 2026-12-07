

# SendConversions200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  [optional] |
|**eventsReceived** | **Integer** | Events accepted by the platform. |  [optional] |
|**eventsFailed** | **Integer** | Events rejected (see failures). Events the platform refused only for now are queued instead (see &#x60;queued&#x60;). |  [optional] |
|**eventsDropped** | **Integer** | Events not sent because the visitor did not consent (see &#x60;consent&#x60;). |  [optional] |
|**warnings** | [**List&lt;SendConversions200ResponseWarningsInner&gt;**](SendConversions200ResponseWarningsInner.md) | Left out when there is nothing to warn about. &#x60;consent_missing&#x60;: events whose visitor is in the EEA, UK or Switzerland were not sent because the request carries no consent; send &#x60;consent.adUserData&#x60; \&quot;GRANTED\&quot; when the visitor agreed to ads (&#x60;consent.analyticsStorage&#x60; for Google Analytics). |  [optional] |
|**eventsQueued** | **Integer** | Events the platform refused only for now (rate limit, quota, an outage), which Zernio queued and sends again on its own. Do not resend them: a resend is not sent twice. |  [optional] |
|**queued** | [**List&lt;SendConversions200ResponseQueuedInner&gt;**](SendConversions200ResponseQueuedInner.md) | The queued events, with the reason the platform gave for now. Their final outcome shows on &#x60;GET /v1/events/{id}&#x60;. |  [optional] |
|**drops** | [**List&lt;ConsentDrop&gt;**](ConsentDrop.md) |  |  [optional] |
|**failures** | [**List&lt;SendConversions200ResponseFailuresInner&gt;**](SendConversions200ResponseFailuresInner.md) |  |  [optional] |
|**traceId** | **String** | Platform trace ID for debugging. fbtrace_id for Meta, requestId for Google, request_id for TikTok. Absent for LinkedIn (LinkedIn&#39;s conversionEvents endpoint does not surface a trace ID), OpenAI Ads and Reddit (no trace ID surfaced).  |  [optional] |
|**platformMessages** | **List&lt;String&gt;** | Meta only. Meta&#39;s &#x60;messages&#x60; (warnings about the events it accepted), each distinct one once, at most 20. Absent when Meta sent none. |  [optional] |
|**testCode** | **String** | The test code sent to the platform, as received (from &#x60;testCode&#x60; or &#x60;test_event_code&#x60;). &#x60;null&#x60; when the request carried none, so the events were sent as production events. |  [optional] |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| METAADS | &quot;metaads&quot; |
| GOOGLEADS | &quot;googleads&quot; |
| LINKEDINADS | &quot;linkedinads&quot; |
| TIKTOKADS | &quot;tiktokads&quot; |
| OPENAIADS | &quot;openaiads&quot; |
| PINTERESTADS | &quot;pinterestads&quot; |
| REDDITADS | &quot;redditads&quot; |
| APPLOVINADS | &quot;applovinads&quot; |
| MICROSOFTADS | &quot;microsoftads&quot; |
| XADS | &quot;xads&quot; |
| SNAPCHATADS | &quot;snapchatads&quot; |
| TABOOLAADS | &quot;taboolaads&quot; |
| OUTBRAINADS | &quot;outbrainads&quot; |
| CRITEOADS | &quot;criteoads&quot; |
| SPOTIFYADS | &quot;spotifyads&quot; |
| QUORAADS | &quot;quoraads&quot; |
| NEXTDOORADS | &quot;nextdoorads&quot; |
| ADROLLADS | &quot;adrollads&quot; |
| GOOGLEANALYTICS | &quot;googleanalytics&quot; |
| KLAVIYO | &quot;klaviyo&quot; |
| ATTENTIVE | &quot;attentive&quot; |
| IMPACT | &quot;impact&quot; |
| AWIN | &quot;awin&quot; |
| CAMPAIGNMANAGER360 | &quot;campaignmanager360&quot; |
| TRADEDESKADS | &quot;tradedeskads&quot; |
| AMAZONADS | &quot;amazonads&quot; |
| HUBSPOT | &quot;hubspot&quot; |
| SALESFORCE | &quot;salesforce&quot; |
| MAILCHIMP | &quot;mailchimp&quot; |
| CUSTOMENDPOINT | &quot;customendpoint&quot; |



