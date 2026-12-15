

# BulkDeletePostsRequestFilters

Delete the posts that match, as `GET /v1/posts` filters them.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | **String** | A post status, such as &#x60;draft&#x60;, &#x60;scheduled&#x60; or &#x60;failed&#x60;, or a comma-separated list of them. |  [optional] |
|**platform** | **String** |  |  [optional] |
|**profileId** | **String** | A profile id, or a comma-separated list of them. |  [optional] |
|**createdBy** | **String** | The user ID that created the posts. |  [optional] |
|**dateFrom** | **String** | Scheduled on or after this date (&#x60;YYYY-MM-DD&#x60; or ISO 8601). |  [optional] |
|**dateTo** | **String** | Scheduled on or before this date (&#x60;YYYY-MM-DD&#x60; or ISO 8601). |  [optional] |
|**timezone** | **String** | IANA timezone for &#x60;dateFrom&#x60; and &#x60;dateTo&#x60;. |  [optional] |



