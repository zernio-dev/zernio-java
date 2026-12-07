

# GetAutomationCatalog200ResponseSubjectsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**each** | [**EachEnum**](#EachEnum) |  |  [optional] |
|**platforms** | **List&lt;String&gt;** |  |  [optional] |
|**compareTo** | **List&lt;String&gt;** | The only baselines a condition on this subject may compare with, when it is restricted (keyword and search-term rules compare with their campaign). |  [optional] |
|**metrics** | [**List&lt;GetAutomationCatalog200ResponseSubjectsInnerMetricsInner&gt;**](GetAutomationCatalog200ResponseSubjectsInnerMetricsInner.md) |  |  [optional] |
|**steps** | [**List&lt;GetAutomationCatalog200ResponseSubjectsInnerStepsInner&gt;**](GetAutomationCatalog200ResponseSubjectsInnerStepsInner.md) |  |  [optional] |



## Enum: EachEnum

| Name | Value |
|---- | -----|
| CAMPAIGN | &quot;campaign&quot; |
| ADSET | &quot;adset&quot; |
| AD | &quot;ad&quot; |
| KEYWORD | &quot;keyword&quot; |
| SEARCH_TERM | &quot;search_term&quot; |



