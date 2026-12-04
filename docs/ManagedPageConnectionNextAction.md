

# ManagedPageConnectionNextAction

The one step left for a `pending` share. `type` is `reconnect_facebook` (reconnect the Facebook account `accountId`), `approve_in_business_settings` or `add_page_to_business_portfolio` (open `url`), or `create_business_portfolio` (send `request` with the customer's consent, `consent` being the sentence to show, or do it in Meta at `fallbackUrl`).

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**accountId** | **String** |  |  [optional] |
|**connect** | **String** |  |  [optional] |
|**url** | **String** |  |  [optional] |
|**request** | **String** |  |  [optional] |
|**consent** | **String** |  |  [optional] |
|**fallbackUrl** | **String** |  |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| RECONNECT_FACEBOOK | &quot;reconnect_facebook&quot; |
| APPROVE_IN_BUSINESS_SETTINGS | &quot;approve_in_business_settings&quot; |
| ADD_PAGE_TO_BUSINESS_PORTFOLIO | &quot;add_page_to_business_portfolio&quot; |
| CREATE_BUSINESS_PORTFOLIO | &quot;create_business_portfolio&quot; |



