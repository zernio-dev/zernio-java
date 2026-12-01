

# AutomationOneOf


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** |  |  |
|**status** | [**StatusEnum**](#StatusEnum) | Only a sequence or a flow can be a draft. |  |
|**trigger** | [**AutomationScheduleTrigger**](AutomationScheduleTrigger.md) |  |  |
|**subjects** | [**AutomationSubjects**](AutomationSubjects.md) |  |  |
|**conditions** | [**AdRuleConditions**](AdRuleConditions.md) |  |  |
|**alert** | [**AutomationAlert**](AutomationAlert.md) |  |  [optional] |
|**steps** | [**List&lt;AutomationStep&gt;**](AutomationStep.md) |  |  |
|**limits** | [**AutomationLimits**](AutomationLimits.md) |  |  [optional] |
|**id** | **String** |  |  |
|**kind** | [**KindEnum**](#KindEnum) |  |  |
|**version** | **String** | Send it back as &#x60;If-Match&#x60; when editing, so an edit made after someone else saved is refused. |  |
|**lastCheckAt** | **OffsetDateTime** | Null until an ad rule first checks. Always null for every other kind; the checks of event and scheduled automations list when they ran. |  |
|**nextCheckAt** | **OffsetDateTime** | Null while paused. Always null for every kind but ad rules. |  |
|**createdAt** | **OffsetDateTime** |  |  |
|**updatedAt** | **OffsetDateTime** |  |  |
|**template** | [**AutomationRecordTemplate**](AutomationRecordTemplate.md) |  |  [optional] |
|**graph** | [**AutomationGraph**](AutomationGraph.md) |  |  [optional] |
|**timezone** | **String** | The IANA timezone &#x60;trigger.times&#x60; and &#x60;trigger.quietHours&#x60; run in. &#x60;UTC&#x60; when the ad account has no stored timezone. Null when the trigger has neither (an interval alone). |  |
|**timezoneSource** | [**TimezoneSourceEnum**](#TimezoneSourceEnum) | &#x60;ad_account&#x60; when &#x60;timezone&#x60; is the ad account&#39;s own timezone, &#x60;default_utc&#x60; when the ad account has none stored so the schedule runs in UTC. Null with a null &#x60;timezone&#x60;. |  |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| DRAFT | &quot;draft&quot; |
| ACTIVE | &quot;active&quot; |
| PAUSED | &quot;paused&quot; |



## Enum: KindEnum

| Name | Value |
|---- | -----|
| AD_RULE | &quot;ad_rule&quot; |



## Enum: TimezoneSourceEnum

| Name | Value |
|---- | -----|
| AD_ACCOUNT | &quot;ad_account&quot; |
| DEFAULT_UTC | &quot;default_utc&quot; |



