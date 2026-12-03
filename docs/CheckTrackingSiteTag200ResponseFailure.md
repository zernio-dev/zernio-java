

# CheckTrackingSiteTag200ResponseFailure

Why the page did not load. Null unless `result` is `unreachable`.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**reason** | [**ReasonEnum**](#ReasonEnum) | &#x60;status&#x60;: the page answered with an error status. &#x60;timeout&#x60;: no answer within 8 seconds. &#x60;off-site-redirect&#x60;: the page redirects to another domain. &#x60;unreachable&#x60;: no answer at all. |  |
|**status** | **Integer** | The HTTP status for &#x60;status&#x60;. |  |
|**redirectHost** | **String** | The host the page redirects to for &#x60;off-site-redirect&#x60;. |  |



## Enum: ReasonEnum

| Name | Value |
|---- | -----|
| STATUS | &quot;status&quot; |
| TIMEOUT | &quot;timeout&quot; |
| OFF_SITE_REDIRECT | &quot;off-site-redirect&quot; |
| UNREACHABLE | &quot;unreachable&quot; |



