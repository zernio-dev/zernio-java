

# GetAdSpendStatement200ResponseAccountsInnerDaysInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**day** | **LocalDate** | The account&#39;s local day the charge is for. |  |
|**spendCents** | **Integer** |  |  |
|**feeCents** | **Integer** |  |  |
|**_final** | **Boolean** | True once the charge will not move; false while a true-up may still adjust it. |  |
|**heldSpendCents** | **Integer** | Google: spend Google served above what can be billed so far. Cost above 2x the daily budget is never charged; other excess may be charged later in the month. |  [optional] |



