

# AdRuleAutomationCheck

One check of an ad rule.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  |
|**automationId** | **String** |  |  |
|**checkedAt** | **OffsetDateTime** |  |  |
|**outcome** | [**OutcomeEnum**](#OutcomeEnum) |  |  |
|**evaluated** | **Integer** | Objects judged. |  |
|**oldNumbersFrom** | **OffsetDateTime** | When the numbers were last read from the ad network. Present only when that was over 24 hours before the check: such numbers count as unknown, except for a pause on spend, impressions or clicks already past their limit. |  [optional] |
|**subjects** | [**List&lt;AdRuleAutomationCheckSubjectsInner&gt;**](AdRuleAutomationCheckSubjectsInner.md) |  |  |
|**actions** | [**List&lt;AdRuleAutomationCheckActionsInner&gt;**](AdRuleAutomationCheckActionsInner.md) |  |  |
|**notification** | [**AdRuleAutomationCheckNotification**](AdRuleAutomationCheckNotification.md) |  |  |
|**error** | **String** |  |  |



## Enum: OutcomeEnum

| Name | Value |
|---- | -----|
| TRIGGERED | &quot;triggered&quot; |
| COOLDOWN | &quot;cooldown&quot; |
| DAILY_LIMIT | &quot;daily_limit&quot; |
| NO_MATCH | &quot;no_match&quot; |
| FAILED | &quot;failed&quot; |
| PAUSED | &quot;paused&quot; |



