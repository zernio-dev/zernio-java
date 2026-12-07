

# UpdateAdCampaign200Response

Echoes back only the fields you sent, plus `updated`.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**updated** | **Integer** | Local Ad documents mirrored. 0 on the empty-campaign path. |  [optional] |
|**name** | **String** | The new campaign name, when the request renamed it. |  [optional] |
|**budget** | [**AdCampaignBudget**](AdCampaignBudget.md) |  |  [optional] |
|**budgetLevel** | [**BudgetLevelEnum**](#BudgetLevelEnum) |  |  [optional] |
|**bidStrategy** | **BidStrategy** |  |  [optional] |
|**bidAmount** | **BigDecimal** |  |  [optional] |
|**roasAverageFloor** | **BigDecimal** |  |  [optional] |
|**portfolioBidStrategyId** | **String** | Google only. Echoed back, but NOT mirrored onto local Ad documents (no column for it yet). |  [optional] |
|**targetImpressionShare** | [**GoogleTargetImpressionShare**](GoogleTargetImpressionShare.md) |  |  [optional] |
|**manualCpc** | [**GoogleManualCpc**](GoogleManualCpc.md) |  |  [optional] |
|**networkSettings** | [**GoogleNetworkSettings**](GoogleNetworkSettings.md) |  |  [optional] |
|**trackingUrlTemplate** | **String** |  |  [optional] |
|**finalUrlSuffix** | **String** |  |  [optional] |
|**sharedBudgetId** | **String** | Google only. Echoed back when the campaign moved budgets; &#x60;budget&#x60; is then the budget it now uses. |  [optional] |
|**platformSpecificData** | **Object** |  |  [optional] |



## Enum: BudgetLevelEnum

| Name | Value |
|---- | -----|
| CAMPAIGN | &quot;campaign&quot; |



