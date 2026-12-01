

# TrackingSitePeriodTotals

A tracking site's page views over a period, as approximate distinct counts.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**visits** | **Integer** | Page views without bots or hits held as suspicious. |  [optional] |
|**bots** | **Integer** | Page views from bots. |  [optional] |
|**held** | **Integer** | Hits of any event held as suspicious (an automated browser, or a form bot that filled a hidden field), bots aside: stored, never sent to ad platforms and never counted in &#x60;visits&#x60;, &#x60;purchases&#x60;, &#x60;leads&#x60; or &#x60;checkouts&#x60;. |  [optional] |
|**consented** | **Integer** | Page views with ad storage consent, at most &#x60;visits&#x60;. |  [optional] |
|**purchases** | **Integer** | Purchases recorded on the site without hits held as suspicious. |  [optional] |
|**recovered** | **Integer** | Purchases with ad consent for which no browser pixel fired, so only the server reported them. |  [optional] |
|**leads** | **Integer** | Leads recorded on the site without bots or hits held as suspicious. |  [optional] |
|**checkouts** | **Integer** | Checkouts started on the site without bots or hits held as suspicious. |  [optional] |



