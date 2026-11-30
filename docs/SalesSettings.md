

# SalesSettings


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Zernio account ID of the billing connection (Paddle, Whop or Chargebee). |  |
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  |
|**forwardSales** | **Boolean** | Whether the account&#39;s sales go to the profile&#39;s forwarding rules. |  |
|**forwardSalesSince** | **OffsetDateTime** | When forwarding was turned on. Only sales paid from then on are sent; null while it is off. |  |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| PADDLE | &quot;paddle&quot; |
| WHOPADS | &quot;whopads&quot; |
| CHARGEBEE | &quot;chargebee&quot; |



