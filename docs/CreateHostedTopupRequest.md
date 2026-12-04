

# CreateHostedTopupRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**fundingKey** | **String** | One per payment attempt. Resend the same body with the same key to read where it stands. |  |
|**amountCents** | **Integer** | Amount to credit to your balance, in cents: $5 to $100,000. Tax is charged on top. |  |
|**expectedTotalCents** | **Integer** | The &#x60;totalCents&#x60; from &#x60;POST /v1/balance/top-ups/preview&#x60;. |  |



