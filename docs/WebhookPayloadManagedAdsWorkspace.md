

# WebhookPayloadManagedAdsWorkspace

Webhook payload for the managed_ads.application.* and managed_ads.balance.low events. They belong to the workspace rather than a profile, so they carry no `profiles`. Otherwise the same as WebhookPayloadManagedAds.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Stable webhook event ID: the dedupe key, also sent as the X-Zernio-Event-Id header. It follows the entity and the state the event reports, so the same state is never sent under two ids. |  |
|**test** | **Boolean** | Always true when present: only a sample sent by POST /v1/webhooks/test with an event carries it. Real deliveries never do. |  [optional] |
|**event** | [**EventEnum**](#EventEnum) |  |  |
|**workspaceId** | **String** |  |  |
|**enrollmentId** | **String** | The business&#39;s application (enrollment) for ad accounts by Zernio. A workspace can hold several businesses. |  |
|**managedAdAccountId** | **String** | The ad account by Zernio. Null for application and balance events. |  |
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  |
|**platformAdAccountId** | **String** | The ad account&#39;s id at Google (customer id) or Meta (&#x60;act_&#x60; id). |  |
|**accountId** | **String** | The connected Zernio ads account, once the ad account is connected. |  |
|**profileId** | **String** |  |  |
|**reason** | **String** | What happened and what to do, in a sentence for people. |  |
|**application** | [**WebhookPayloadManagedAdsApplication**](WebhookPayloadManagedAdsApplication.md) |  |  [optional] |
|**account** | [**WebhookPayloadManagedAdsAccount**](WebhookPayloadManagedAdsAccount.md) |  |  [optional] |
|**pauseReason** | [**PauseReasonEnum**](#PauseReasonEnum) | managed_ads.account.paused only. |  [optional] |
|**pauseReasons** | [**List&lt;PauseReasonsEnum&gt;**](#List&lt;PauseReasonsEnum&gt;) | managed_ads.account.paused only: every reason that applied. |  [optional] |
|**resumedFrom** | [**ResumedFromEnum**](#ResumedFromEnum) | managed_ads.account.resumed only. |  [optional] |
|**verification** | [**WebhookPayloadManagedAdsVerification**](WebhookPayloadManagedAdsVerification.md) |  |  [optional] |
|**balance** | [**WebhookPayloadManagedAdsBalance**](WebhookPayloadManagedAdsBalance.md) |  |  [optional] |
|**fundingUrl** | **String** | managed_ads.balance.low only: where to add funds. |  [optional] |
|**ad** | [**WebhookPayloadManagedAdsAd**](WebhookPayloadManagedAdsAd.md) |  |  [optional] |
|**review** | [**WebhookPayloadManagedAdsReview**](WebhookPayloadManagedAdsReview.md) |  |  [optional] |
|**timestamp** | **OffsetDateTime** | UTC time at which Zernio generated this event (set once when the event payload is built, before delivery is queued). Retries and redeliveries keep the original value, so it reflects the event, not the delivery attempt. |  |



## Enum: EventEnum

| Name | Value |
|---- | -----|
| MANAGED_ADS_APPLICATION_SUBMITTED | &quot;managed_ads.application.submitted&quot; |
| MANAGED_ADS_APPLICATION_NEEDS_INFO | &quot;managed_ads.application.needs_info&quot; |
| MANAGED_ADS_APPLICATION_APPROVED | &quot;managed_ads.application.approved&quot; |
| MANAGED_ADS_APPLICATION_REJECTED | &quot;managed_ads.application.rejected&quot; |
| MANAGED_ADS_ACCOUNT_OPENED | &quot;managed_ads.account.opened&quot; |
| MANAGED_ADS_ACCOUNT_READY | &quot;managed_ads.account.ready&quot; |
| MANAGED_ADS_ACCOUNT_PAUSED | &quot;managed_ads.account.paused&quot; |
| MANAGED_ADS_ACCOUNT_RESUMED | &quot;managed_ads.account.resumed&quot; |
| MANAGED_ADS_VERIFICATION_ACTION_NEEDED | &quot;managed_ads.verification.action_needed&quot; |
| MANAGED_ADS_VERIFICATION_VERIFIED | &quot;managed_ads.verification.verified&quot; |
| MANAGED_ADS_BALANCE_LOW | &quot;managed_ads.balance.low&quot; |
| MANAGED_ADS_AD_REVIEW | &quot;managed_ads.ad.review&quot; |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| GOOGLEADS | &quot;googleads&quot; |
| METAADS | &quot;metaads&quot; |



## Enum: PauseReasonEnum

| Name | Value |
|---- | -----|
| BALANCE | &quot;balance&quot; |
| CAP | &quot;cap&quot; |
| INSTANT_RAMP | &quot;instant_ramp&quot; |
| FLEET_LIMIT | &quot;fleet_limit&quot; |
| GUARD | &quot;guard&quot; |
| POLICY | &quot;policy&quot; |
| CUSTOMER | &quot;customer&quot; |
| SUSPENDED | &quot;suspended&quot; |



## Enum: List&lt;PauseReasonsEnum&gt;

| Name | Value |
|---- | -----|
| BALANCE | &quot;balance&quot; |
| CAP | &quot;cap&quot; |
| INSTANT_RAMP | &quot;instant_ramp&quot; |
| FLEET_LIMIT | &quot;fleet_limit&quot; |
| GUARD | &quot;guard&quot; |
| POLICY | &quot;policy&quot; |
| CUSTOMER | &quot;customer&quot; |
| SUSPENDED | &quot;suspended&quot; |



## Enum: ResumedFromEnum

| Name | Value |
|---- | -----|
| BALANCE | &quot;balance&quot; |
| CAP | &quot;cap&quot; |
| INSTANT_RAMP | &quot;instant_ramp&quot; |
| FLEET_LIMIT | &quot;fleet_limit&quot; |
| GUARD | &quot;guard&quot; |
| POLICY | &quot;policy&quot; |
| CUSTOMER | &quot;customer&quot; |
| SUSPENDED | &quot;suspended&quot; |



