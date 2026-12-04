

# CreateHostedTopup200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**topupId** | **String** |  |  |
|**status** | [**StatusEnum**](#StatusEnum) |  |  |
|**pageUrl** | **String** | Stripe&#39;s page to pay on. Null once the top-up is credited, or while its invoice is still being made. |  |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| PROCESSING | &quot;processing&quot; |
| PAID | &quot;paid&quot; |
| CREDITED | &quot;credited&quot; |
| REQUIRES_ACTION | &quot;requires_action&quot; |



