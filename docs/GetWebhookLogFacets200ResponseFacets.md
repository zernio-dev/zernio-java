

# GetWebhookLogFacets200ResponseFacets


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | **Map&lt;String, Integer&gt;** | Deliveries per outcome (&#x60;success&#x60;, &#x60;failed&#x60;). An outcome with no deliveries is absent. |  |
|**event** | **Map&lt;String, Integer&gt;** | Deliveries per event type (e.g. &#x60;post.published&#x60;). An event with no deliveries is absent. |  |
|**latencyAvgMs** | **Integer** | Average response time of your endpoints in milliseconds, over deliveries with a recorded response time. 0 when there are none. |  |
|**latencyP95Ms** | **Integer** | 95th-percentile response time in milliseconds. 0 when there are none. |  |



