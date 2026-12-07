

# CreateBroadcastRequestTemplate

WhatsApp template (required when platform is whatsapp)

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** |  |  [optional] |
|**language** | **String** |  |  [optional] |
|**components** | **List&lt;Map&lt;String, Object&gt;&gt;** | Optional. Without it, variableMapping fills the template body. In send shape, a parameter text of \&quot;{{1}}\&quot; is filled per recipient from variableMapping position \&quot;1\&quot;. An unmapped {{n}} is refused with 400. |  [optional] |
|**variableMapping** | [**Map&lt;String, CreateBroadcastRequestTemplateVariableMappingValue&gt;**](CreateBroadcastRequestTemplateVariableMappingValue.md) | Maps template variable positions (\&quot;1\&quot;, \&quot;2\&quot;) to contact fields or static values. Resolved per recipient at send time: {\&quot;1\&quot;: {\&quot;field\&quot;: \&quot;name\&quot;}} fills {{1}} with each contact name (or \&quot;there\&quot; when it has none). |  [optional] |



