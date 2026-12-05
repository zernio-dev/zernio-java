

# GetBalance200ResponseNegativeBreakdown

Only while availableCents is below zero (absent otherwise): what made it negative. Counts the latest charges back to when the balance was last at or above $0; a payment into the balance pays the oldest charges first. The two parts add up to minus availableCents.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**adSpendCents** | **Integer** | Spend of ad accounts by Zernio and its fee, in USD cents, including spend the ad network reported after your ads paused. |  |
|**otherUsageCents** | **Integer** | Everything else, in USD cents: pay-per-use such as X API, SMS, calls and phone numbers, and any refunded or disputed payment into the balance. |  |



