

# BulkUpdateAdCampaignStatus200ResponseResultsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**platformCampaignId** | **String** |  |  [optional] |
|**platform** | **String** |  |  [optional] |
|**updated** | [**UpdatedEnum**](#UpdatedEnum) |  |  [optional] |
|**skipped** | [**SkippedEnum**](#SkippedEnum) |  |  [optional] |
|**platformCampaignStatus** | **String** | The campaign&#39;s own switch read back from the platform; null when it could not be read. |  [optional] |
|**error** | **String** |  |  [optional] |
|**errorCode** | **String** | Stable machine-readable reason for &#x60;error&#x60;, present on failed rows: &#x60;rate_limited&#x60; when the platform throttled the change, &#x60;not_found&#x60;, &#x60;reconnect_required&#x60;, &#x60;platform_api_error&#x60;, or &#x60;update_failed&#x60; when no finer code applies. New values may be added. |  [optional] |
|**retryAfterSeconds** | **Integer** | Seconds to wait before resending this row. Present on throttled rows (&#x60;errorCode: rate_limited&#x60;) and other retryable failures. |  [optional] |



## Enum: UpdatedEnum

| Name | Value |
|---- | -----|
| NUMBER_0 | 0 |
| NUMBER_1 | 1 |



## Enum: SkippedEnum

| Name | Value |
|---- | -----|
| NUMBER_0 | 0 |
| NUMBER_1 | 1 |



