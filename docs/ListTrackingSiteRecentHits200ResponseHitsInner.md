

# ListTrackingSiteRecentHits200ResponseHitsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The hit&#39;s event id. |  |
|**receivedAt** | **OffsetDateTime** |  |  |
|**eventName** | **String** | Such as &#x60;PageView&#x60;, &#x60;Purchase&#x60;, or a name the site pushed. |  |
|**pagePath** | **String** | The page&#39;s path, without its query. |  |
|**pixels** | **List&lt;String&gt;** | The ad pixels that fired for this hit. |  |
|**adStorage** | **Boolean** | Whether the visitor allowed ad storage. |  |
|**bot** | **Boolean** | Whether the hit came from a bot. |  |
|**unmapped** | **Boolean** | An event name the site sent that neither its &#x60;customEvents&#x60; nor the standard names match. It is recorded but not stored as a conversion or forwarded. |  |



