

# DeleteAccount200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**message** | **String** |  |  [optional] |
|**purged** | **Boolean** | Present with purge&#x3D;true. True if this request deleted the connection. Retained records and files can remain. |  [optional] |
|**gracePeriodEndsAt** | **OffsetDateTime** | When the grace period ends. Cleanup can delete the connection after this time unless you reconnect. Absent with purge&#x3D;true. |  [optional] |
|**warning** | [**DeleteAccount200ResponseWarning**](DeleteAccount200ResponseWarning.md) |  |  [optional] |



