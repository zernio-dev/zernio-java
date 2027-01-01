

# CampaignSubmissionDetail


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**pinMetric** | [**PinMetricEnum**](#PinMetricEnum) | Pinterest counting unit. Unknown counts zero until Pinterest confirms the type. |  [optional] |
|**impressions** | [**CampaignSubmissionImpressions**](CampaignSubmissionImpressions.md) |  |  [optional] |
|**id** | **String** |  |  |
|**campaignId** | **String** |  |  |
|**participantId** | **String** |  |  |
|**creatorId** | **String** |  |  |
|**accountId** | **String** | The creator account the post was published from. |  |
|**hasSparkCode** | **Boolean** | The creator pasted a TikTok Spark code for this post, so it can launch as a Spark Ad. The code itself is never returned. |  [optional] |
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  |
|**platformPostId** | **String** |  |  |
|**platformPostUrl** | **String** |  |  |
|**externalPostId** | **String** | The tracked external post (see /v1/external-posts). |  |
|**trackingWindowId** | **String** |  |  |
|**mediaHash** | **String** |  |  |
|**submittedAt** | **OffsetDateTime** |  |  |
|**postPublishedAt** | **OffsetDateTime** |  |  |
|**status** | [**StatusEnum**](#StatusEnum) |  |  |
|**rejectReason** | **String** |  |  |
|**reviewRound** | **Integer** | How many times the post was reopened after a reject. 0 until the first reopen. |  |
|**reviewedBy** | **String** | User id of the reviewer. |  |
|**reviewedAt** | **OffsetDateTime** |  |  |
|**viewsAtSubmission** | **Integer** | Views when the post was submitted. They count toward earnings like every later view. |  |
|**viewsLatest** | **Integer** | Latest view count read for the post, frozen at the tracking window end. |  |
|**viewsEligible** | **Integer** | Views that count toward earnings: every view the platform reports for the post, including those before submission, read at the tracking window end at the latest: once the window completes or is cancelled, the last read at or before its end is final and this value stops moving. |  |
|**engagementsLatest** | **Integer** | The campaign engagement types summed at the latest read (all four on a views campaign), frozen at the tracking window end like &#x60;viewsEligible&#x60;. An &#x60;engagements&#x60; campaign earns on this count. |  |
|**viewsPaid** | **Integer** | Views from ads the creator ran: YouTube views from the advertising traffic source, X impressions beyond the organic ones. Null on other platforms and before the first read. On an organic-only campaign &#x60;viewsEligible&#x60; is the latest views minus these. |  |
|**paidViewsReadAt** | **OffsetDateTime** | When &#x60;viewsPaid&#x60; was last read. YouTube refreshes every 6 hours and reports ad views up to 2 days late; X about once a day while the post is under 30 days old. |  |
|**lastAccruedViews** | **Integer** |  |  |
|**accruedCents** | **Integer** |  |  |
|**approvedCents** | **Integer** |  |  |
|**viewBonusCents** | **Integer** | The part of &#x60;accruedCents&#x60; that view bonus tiers paid (see &#x60;viewBonuses&#x60; on per-post economics). |  |
|**authenticityScore** | **Integer** |  |  |
|**authenticityConfidence** | **BigDecimal** |  |  |
|**flags** | [**List&lt;CampaignSubmissionFlag&gt;**](CampaignSubmissionFlag.md) |  |  |
|**draftId** | **String** | The approved draft this post publishes, on a campaign with &#x60;requireDraftApproval&#x60;. |  |
|**createdAt** | **OffsetDateTime** |  |  |
|**updatedAt** | **OffsetDateTime** |  |  |
|**creator** | [**CreatorCampaignAdResultsSubmissionsInnerCreator**](CreatorCampaignAdResultsSubmissionsInnerCreator.md) |  |  |
|**authenticity** | [**CampaignSubmissionAuthenticity**](CampaignSubmissionAuthenticity.md) |  |  |
|**earnedCents** | **Integer** | approvedCents once approved, otherwise accruedCents. |  |
|**releasedCents** | **Integer** | Approved cents whose hold is over, so payable or already paid out. 0 unless approved. |  |
|**paidOutCents** | **Integer** | What rejecting this post could not take back now: releasedCents beyond the creator&#39;s payable balance. It stays paid; the dashboard warns before such a reject. |  |
|**window** | [**CampaignSubmissionWindow**](CampaignSubmissionWindow.md) |  |  |
|**post** | [**CampaignSubmissionPost**](CampaignSubmissionPost.md) |  |  |
|**samples** | [**List&lt;CampaignSubmissionDetailAllOfSamples&gt;**](CampaignSubmissionDetailAllOfSamples.md) | Counters per sync, newest first, up to 500. |  |



## Enum: PinMetricEnum

| Name | Value |
|---- | -----|
| VIEWS | &quot;views&quot; |
| IMPRESSIONS | &quot;impressions&quot; |
| UNKNOWN | &quot;unknown&quot; |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| TIKTOK | &quot;tiktok&quot; |
| INSTAGRAM | &quot;instagram&quot; |
| YOUTUBE | &quot;youtube&quot; |
| THREADS | &quot;threads&quot; |
| PINTEREST | &quot;pinterest&quot; |
| FACEBOOK | &quot;facebook&quot; |
| TWITTER | &quot;twitter&quot; |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| RECEIVED | &quot;received&quot; |
| TRACKING | &quot;tracking&quot; |
| PENDING_REVIEW | &quot;pending_review&quot; |
| APPROVED | &quot;approved&quot; |
| REJECTED | &quot;rejected&quot; |
| EXPIRED | &quot;expired&quot; |
| WITHDRAWN | &quot;withdrawn&quot; |



