

# SendEvents202Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**eventsReceived** | **Integer** |  |  [optional] |
|**stored** | **Boolean** |  |  [optional] |
|**queuedDestinations** | **Integer** | Destinations whose sends were queued. |  [optional] |
|**destinations** | **List&lt;Object&gt;** |  |  [optional] |
|**testCode** | **String** | Always &#x60;null&#x60;: requests with a test code send now and answer 200. |  [optional] |
|**warnings** | [**List&lt;EventSendWarning&gt;**](EventSendWarning.md) | Left out when there is nothing to warn about; see the 200 answer. |  [optional] |



