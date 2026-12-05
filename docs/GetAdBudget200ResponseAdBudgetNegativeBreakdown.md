

# GetAdBudget200ResponseAdBudgetNegativeBreakdown

Only while owedCents is above 0 (absent otherwise): how much of what is owed is ad spend and how much other usage. Counts the latest charges back to when the balance was last at or above $0. The two parts add up to owedCents.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**adSpendCents** | **Integer** | Spend of ad accounts by Zernio and its fee, including spend the ad network reported after your ads paused. |  |
|**otherUsageCents** | **Integer** | Everything else: pay-per-use such as X API, SMS, calls and phone numbers, and any refunded or disputed payment into the balance. |  |



