

# ListAdPresets200ResponsePresetsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**preset** | [**PresetEnum**](#PresetEnum) |  |  |
|**destination** | [**DestinationEnum**](#DestinationEnum) |  |  |
|**optimizationGoal** | [**OptimizationGoalEnum**](#OptimizationGoalEnum) |  |  |
|**whatsappPhoneNumber** | **String** | The connected WhatsApp number the ad opens, in E.164. |  |
|**linkedBy** | [**LinkedByEnum**](#LinkedByEnum) | &#x60;page&#x60;: the number is linked to the Page. &#x60;business&#x60;: its WhatsApp Business Account is in the Business Manager of the ad account or the Page. |  |
|**welcomeMessage** | [**ListAdPresets200ResponsePresetsInnerWelcomeMessage**](ListAdPresets200ResponsePresetsInnerWelcomeMessage.md) |  |  |



## Enum: PresetEnum

| Name | Value |
|---- | -----|
| CLICK_TO_WHATSAPP | &quot;click_to_whatsapp&quot; |



## Enum: DestinationEnum

| Name | Value |
|---- | -----|
| WHATSAPP | &quot;whatsapp&quot; |



## Enum: OptimizationGoalEnum

| Name | Value |
|---- | -----|
| CONVERSATIONS | &quot;CONVERSATIONS&quot; |



## Enum: LinkedByEnum

| Name | Value |
|---- | -----|
| PAGE | &quot;page&quot; |
| BUSINESS | &quot;business&quot; |



