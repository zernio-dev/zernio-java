

# WebhookPayloadManagedAdsBalance

managed_ads.balance.low only. Amounts in US cents.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**level** | [**LevelEnum**](#LevelEnum) |  |  [optional] |
|**remainingUsdCents** | **Integer** |  |  [optional] |
|**runwayDays** | **BigDecimal** |  |  [optional] |
|**runLineUsdCents** | **Integer** | Ads pause when the balance reaches it. |  [optional] |
|**autoTopUp** | **Boolean** |  |  [optional] |
|**autoTopUpBelowUsdCents** | **Integer** |  |  [optional] |



## Enum: LevelEnum

| Name | Value |
|---- | -----|
| LOW | &quot;low&quot; |
| CRITICAL | &quot;critical&quot; |



