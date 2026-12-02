

# GoogleRsaHeadline


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**text** | **String** | 30 characters at most as Google counts them: a {KeyWord:default}, {LOCATION(City):default} or {CUSTOMIZER.name:default} tag counts its default text, an {&#x3D;IF(...,text):default} function its longer branch, and a {COUNTDOWN(...)} 8 characters. |  |
|**pinnedField** | [**PinnedFieldEnum**](#PinnedFieldEnum) | Optional fixed headline position. Omit to leave the asset unpinned. |  [optional] |



## Enum: PinnedFieldEnum

| Name | Value |
|---- | -----|
| HEADLINE_1 | &quot;HEADLINE_1&quot; |
| HEADLINE_2 | &quot;HEADLINE_2&quot; |
| HEADLINE_3 | &quot;HEADLINE_3&quot; |



