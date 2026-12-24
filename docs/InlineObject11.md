

# InlineObject11


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**error** | **String** | Human-readable error message. |  |
|**type** | **String** | Error class. Absent with &#x60;PAYMENT_REQUIRED&#x60;. |  [optional] |
|**code** | [**CodeEnum**](#CodeEnum) |  |  |
|**reason** | **String** | Only with &#x60;PAYMENT_REQUIRED&#x60;: &#x60;workspace_billing_required&#x60; when the workspace has no billing set up. |  [optional] |
|**platform** | **String** | Only with &#x60;platform_api_error&#x60;: &#x60;twitter&#x60;. |  [optional] |
|**billingUrl** | **URI** | Only with &#x60;PAYMENT_REQUIRED&#x60;: the billing page where the overdue bill is paid. |  [optional] |
|**fundingUrl** | **URI** | Only with &#x60;insufficient_balance&#x60;, &#x60;usage_limit_reached&#x60; and &#x60;account_deletion_scheduled&#x60;: the dashboard Billing page that adds funds. |  [optional] |



## Enum: CodeEnum

| Name | Value |
|---- | -----|
| PAYMENT_REQUIRED | &quot;PAYMENT_REQUIRED&quot; |
| WORKSPACE_BILLING_REQUIRED | &quot;workspace_billing_required&quot; |
| INSUFFICIENT_BALANCE | &quot;insufficient_balance&quot; |
| USAGE_LIMIT_REACHED | &quot;usage_limit_reached&quot; |
| ACCOUNT_DELETION_SCHEDULED | &quot;account_deletion_scheduled&quot; |
| PLATFORM_API_ERROR | &quot;platform_api_error&quot; |



