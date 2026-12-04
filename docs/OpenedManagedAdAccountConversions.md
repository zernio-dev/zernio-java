

# OpenedManagedAdAccountConversions

Whether Zernio connected the profile's conversion tracking to the new account.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**state** | [**StateEnum**](#StateEnum) |  |  [optional] |
|**automatic** | **Boolean** |  |  [optional] |
|**destinations** | [**List&lt;OpenedManagedAdAccountConversionsDestinationsInner&gt;**](OpenedManagedAdAccountConversionsDestinationsInner.md) |  |  [optional] |
|**reason** | **String** | With &#x60;not_connected&#x60;: why. |  [optional] |



## Enum: StateEnum

| Name | Value |
|---- | -----|
| CONNECTED | &quot;connected&quot; |
| NEEDS_TAG | &quot;needs_tag&quot; |
| NOT_CONNECTED | &quot;not_connected&quot; |



