

# DeleteLead200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | **String** |  |  |
|**deleted** | [**DeleteLead200ResponseDeleted**](DeleteLead200ResponseDeleted.md) |  |  |
|**metaDeletion** | [**MetaDeletionEnum**](#MetaDeletionEnum) |  |  |
|**metaError** | **String** | Why Meta could not be reached. Only when metaDeletion is failed. |  [optional] |



## Enum: MetaDeletionEnum

| Name | Value |
|---- | -----|
| DELETED | &quot;deleted&quot; |
| NOT_FOUND | &quot;not_found&quot; |
| KEPT | &quot;kept&quot; |
| FAILED | &quot;failed&quot; |



