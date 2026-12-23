

# GetAdSpendStatement200ResponseAccountsInnerDaysInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**day** | **LocalDate** | The account&#39;s local day the charge is for. |  |
|**spendCents** | **Integer** |  |  |
|**feeCents** | **Integer** |  |  |
|**_final** | **Boolean** | True once the charge will not move; false while a true-up may still adjust it. |  |
|**heldSpendCents** | **Integer** | Google: spend Google served above what can be billed so far. Cost above 2x the daily budget is never charged; other excess may be charged later in the month. |  [optional] |
|**accountCurrency** | **String** | Non-USD accounts only: ISO 4217 currency of the ad account (&#x60;EUR&#x60; or &#x60;GBP&#x60;). |  [optional] |
|**nativeSpendCents** | **Integer** | Non-USD accounts only: cumulative day spend in the account&#39;s native currency cents. |  [optional] |
|**fxRate** | **BigDecimal** | Non-USD accounts only: locked daily ECB reference rate (USD per 1 unit of &#x60;accountCurrency&#x60;, 0% pass-through). |  [optional] |
|**fxRateDate** | **LocalDate** | Non-USD accounts only: ECB publication date in force on the day. |  [optional] |



