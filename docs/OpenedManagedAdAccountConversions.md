

# OpenedManagedAdAccountConversions

Whether Zernio connected the profile's conversion tracking to the new account.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**state** | [**StateEnum**](#StateEnum) |  |  [optional] |
|**automatic** | **Boolean** |  |  [optional] |
|**destinations** | [**List&lt;OpenedManagedAdAccountConversionsDestinationsInner&gt;**](OpenedManagedAdAccountConversionsDestinationsInner.md) |  |  [optional] |
|**missedEvents** | [**List&lt;OpenedManagedAdAccountConversionsMissedEventsInner&gt;**](OpenedManagedAdAccountConversionsMissedEventsInner.md) | With &#x60;connected&#x60;: events the network refused while the others connected. Set them up from Conversions. |  [optional] |
|**reason** | **String** | With &#x60;not_connected&#x60;: why. |  [optional] |



## Enum: StateEnum

| Name | Value |
|---- | -----|
| CONNECTED | &quot;connected&quot; |
| NEEDS_TAG | &quot;needs_tag&quot; |
| NOT_CONNECTED | &quot;not_connected&quot; |



