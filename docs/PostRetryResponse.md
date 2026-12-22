

# PostRetryResponse


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**message** | **String** |  |  [optional] |
|**error** | **String** | Present on a 207 only: summary of why the retry did not fully succeed. |  [optional] |
|**platformResults** | [**List&lt;PostRetryPlatformResult&gt;**](PostRetryPlatformResult.md) | One entry per platform of the post, in &#x60;post.platforms[]&#x60; order. |  [optional] |
|**warnings** | **List&lt;String&gt;** | What a retried platform leaves out, such as every video after the first on Facebook. Absent when there is nothing to say. |  [optional] |
|**post** | [**Post**](Post.md) |  |  [optional] |



