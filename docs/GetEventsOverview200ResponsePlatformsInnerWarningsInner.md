

# GetEventsOverview200ResponsePlatformsInnerWarningsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**code** | [**CodeEnum**](#CodeEnum) |  |  [optional] |
|**events** | **Integer** | Events affected today. |  [optional] |
|**message** | **String** | What happened and how to fix it. |  [optional] |
|**fixUrl** | **String** | Where to fix it, or &#x60;null&#x60;. |  [optional] |



## Enum: CodeEnum

| Name | Value |
|---- | -----|
| CONSENT_MISSING | &quot;consent_missing&quot; |
| AD_ACCOUNT_NOT_SELECTED | &quot;ad_account_not_selected&quot; |
| INVALID | &quot;invalid&quot; |
| REFUSED | &quot;refused&quot; |



