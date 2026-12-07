

# GetAdSpendStatement200ResponseAccountsInnerDaysInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**day** | **LocalDate** | The account&#39;s local day the charge is for. |  |
|**spendCents** | **Integer** |  |  |
|**feeCents** | **Integer** |  |  |
|**_final** | **Boolean** | True once the charge will not move; false while a true-up may still adjust it. |  |
|**heldSpendCents** | **Integer** | Google: cost Google served that day above what it bills (past twice the daily budget, or the month&#39;s limit). Google covers it, so it is never charged to your balance. |  [optional] |



