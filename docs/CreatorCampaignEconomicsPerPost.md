

# CreatorCampaignEconomicsPerPost


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**countPinImpressions** | **Boolean** | Count image and carousel pin impressions at the video view rate. Applies to view CPM, post bonuses and pool shares. Defaults to false. |  [optional] |
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**perApprovedPostCents** | **Integer** | Base pay per approved post in cents. May be 0 when &#x60;viewBonuses&#x60; is set (view-bonus-only per-post campaign). |  |
|**maxPostsPerParticipant** | **Integer** | The most posts per participant that earn &#x60;perApprovedPostCents&#x60;. Posts past it can still be approved: they earn no base pay, but still earn view bonuses. |  [optional] |
|**maxPostsPeriod** | [**MaxPostsPeriodEnum**](#MaxPostsPeriodEnum) | What &#x60;maxPostsPerParticipant&#x60; counts over. &#x60;campaign&#x60; (the default when left out) counts every approved post of the participant.  &#x60;week&#x60; counts approved posts published in the same Monday-to-Sunday UTC week, by publish time (submission time when the platform reports none). It needs &#x60;maxPostsPerParticipant&#x60;.  |  [optional] |
|**viewBonuses** | [**CreatorCampaignViewBonuses**](CreatorCampaignViewBonuses.md) |  |  [optional] |
|**budgetCents** | **Integer** |  |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| PER_POST | &quot;per_post&quot; |



## Enum: MaxPostsPeriodEnum

| Name | Value |
|---- | -----|
| CAMPAIGN | &quot;campaign&quot; |
| WEEK | &quot;week&quot; |



