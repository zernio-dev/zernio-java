

# PerPost


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**perApprovedPostCents** | **Integer** |  |  |
|**maxPostsPerParticipant** | **Integer** |  |  [optional] |
|**maxPostsPeriod** | [**MaxPostsPeriodEnum**](#MaxPostsPeriodEnum) | What &#x60;maxPostsPerParticipant&#x60; counts over. Unset means &#x60;campaign&#x60;. |  [optional] |
|**viewBonuses** | [**CreatorCampaignViewBonuses**](CreatorCampaignViewBonuses.md) |  |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| PER_POST | &quot;per_post&quot; |



## Enum: MaxPostsPeriodEnum

| Name | Value |
|---- | -----|
| CAMPAIGN | &quot;campaign&quot; |
| WEEK | &quot;week&quot; |



