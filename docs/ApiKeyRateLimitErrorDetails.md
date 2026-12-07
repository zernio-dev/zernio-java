

# ApiKeyRateLimitErrorDetails


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**currentCount** | **Integer** | Requests counted in the current window. |  |
|**limit** | **Integer** | Requests allowed in the window. |  |
|**retryAfterSeconds** | **Integer** | The same value as &#x60;Retry-After&#x60;. |  |
|**scope** | **String** | The route limit that was reached, when it is tighter than the key limit. |  [optional] |
|**window** | **String** | That route limit&#39;s window, for example &#x60;1 m&#x60;. |  [optional] |



