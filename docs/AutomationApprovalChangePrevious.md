

# AutomationApprovalChangePrevious

The value before the change, under one of `dailyBudget`, `name`, `bidAmount`, `targetCpa`, `targetRoas` or `status`. Null when the change moves no value.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**dailyBudget** | **BigDecimal** |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**bidAmount** | **BigDecimal** |  |  [optional] |
|**targetCpa** | **BigDecimal** |  |  [optional] |
|**targetRoas** | **BigDecimal** |  |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) | The on or off switch of the object, on a pause or an activation. |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| ACTIVE | &quot;active&quot; |
| PAUSED | &quot;paused&quot; |



