

# SendEvents200ResponseDestinationsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**accountId** | **String** |  |  [optional] |
|**destinationId** | **String** |  |  [optional] |
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  [optional] |
|**eventsSent** | **Integer** | Events the platform accepted. |  [optional] |
|**eventsFailed** | **Integer** |  |  [optional] |
|**eventsDropped** | **Integer** | Events this destination did not get because the visitor did not consent (see Consent above). |  [optional] |
|**drops** | [**List&lt;ConsentDrop&gt;**](ConsentDrop.md) |  |  [optional] |
|**eventsSkipped** | **Integer** | Events not sent to this destination: already accepted (same eventId and eventName within 48 hours), being sent by another request, or repeated earlier in this request. With &#x60;testCode&#x60;, also those of a platform without a test mode (&#x60;TEST_MODE_UNSUPPORTED&#x60;). |  [optional] |
|**skipped** | [**List&lt;SendEvents200ResponseDestinationsInnerSkippedInner&gt;**](SendEvents200ResponseDestinationsInnerSkippedInner.md) |  |  [optional] |
|**failures** | [**List&lt;SendEvents200ResponseDestinationsInnerFailuresInner&gt;**](SendEvents200ResponseDestinationsInnerFailuresInner.md) |  |  [optional] |
|**retryingEventIds** | **List&lt;String&gt;** | Events refused only for now that were queued again on their own; their outcome shows on GET /v1/events/{eventId}. |  [optional] |
|**processingRequests** | [**List&lt;SendEvents200ResponseDestinationsInnerProcessingRequestsInner&gt;**](SendEvents200ResponseDestinationsInnerProcessingRequestsInner.md) | Google Ads only: requests Google accepted to process later, with the events of each. Their final outcome shows on GET /v1/events/{eventId}. |  [optional] |
|**error** | **String** | Set when the destination could not be reached at all (account disconnected, unsupported platform, platform error). |  [optional] |
|**retrying** | **Boolean** | The destination failed for now (platform error, timeout, rate limit) and the send is queued for retries; its outcome shows on GET /v1/events/{eventId}. |  [optional] |
|**traceId** | **String** | The platform trace ID of the send (Meta &#x60;fbtrace_id&#x60;, Google &#x60;requestId&#x60;, TikTok &#x60;request_id&#x60;), to quote to the platform support. Absent when the platform returns none. |  [optional] |
|**platformMessages** | **List&lt;String&gt;** | Meta&#39;s &#x60;messages&#x60; (warnings about the events it accepted), each distinct one once, at most 20. Absent when the platform sent none. |  [optional] |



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



