

# CreateManagedAdsDocumentUpload201Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**uploadUrl** | **String** | PUT the file here with the &#x60;Content-Type&#x60; header set to &#x60;contentType&#x60;. |  |
|**documentKey** | **String** | Send this to &#x60;POST&#x60; or &#x60;PATCH /v1/ads/managed/enrollment&#x60; once uploaded. |  |
|**contentType** | **String** |  |  |
|**maxBytes** | **Integer** | The largest file accepted, in bytes (10 MB). |  |
|**expiresIn** | **Integer** | Seconds the link stays valid. |  |



