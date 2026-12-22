

# GetEvent200ResponseDeliveriesInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**accountId** | **String** |  |  [optional] |
|**destinationId** | **String** |  |  [optional] |
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) | &#x60;dropped&#x60;: not sent; &#x60;errorCode&#x60; says why (&#x60;consent_denied&#x60; or &#x60;consent_missing&#x60;; Google also &#x60;click_expired&#x60; or &#x60;braid_one_per_click&#x60;). |  [optional] |
|**attempt** | **Integer** | Send attempt (1 &#x3D; the first). |  [optional] |
|**error** | **String** |  |  [optional] |
|**errorCode** | **String** |  |  [optional] |
|**sentAt** | **OffsetDateTime** |  |  [optional] |
|**valueSent** | **BigDecimal** | The value this destination got, after its forwarding rule&#39;s &#x60;eventValues&#x60; or &#x60;valueOverride&#x60;. Null when it got none, and on sends before 2026-11-24. |  [optional] |
|**currencySent** | **String** | The currency sent with &#x60;valueSent&#x60;. |  [optional] |
|**eventNameSent** | **String** | The event name this destination got when its forwarding rule&#39;s &#x60;eventNameMap&#x60; renamed the event. Null when it got the name the event arrived with, and on sends logged before Zernio recorded it. |  [optional] |
|**sentPayload** | **Map&lt;String, Object&gt;** | What this destination got for the event, without personal data: identifiers show as present, hashes and click ids as their first 8 characters, and fields Zernio does not know to be safe as &#x60;[redacted]&#x60;. Long lists and texts are shortened. Null when not sent, and on older sends. |  [optional] |
|**platformReply** | **Map&lt;String, Object&gt;** | What the platform answered to that send, when it says more than accepted or refused (Meta, Google Ads, Campaign Manager 360, TikTok, Pinterest, Snapchat): counts, codes, statuses and trace ids, with its messages as &#x60;[redacted]&#x60;. Null otherwise. |  [optional] |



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



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| SENT | &quot;sent&quot; |
| RETRYING | &quot;retrying&quot; |
| FAILED | &quot;failed&quot; |
| DROPPED | &quot;dropped&quot; |



