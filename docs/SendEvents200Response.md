

# SendEvents200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**eventsReceived** | **Integer** | Events in the request. |  [optional] |
|**stored** | **Boolean** | Whether the events were stored for reporting (always false with testCode). |  [optional] |
|**testCode** | **String** | The test code forwarded to every destination, or &#x60;null&#x60; when the request carried none. |  [optional] |
|**warnings** | [**List&lt;SendEvents200ResponseWarningsInner&gt;**](SendEvents200ResponseWarningsInner.md) | Left out when there is nothing to warn about.  - &#x60;no_destination&#x60;: no forwarding rule took the events, so they were stored but sent to no platform. - &#x60;consent_missing&#x60;: events whose visitor is in the EEA, UK or Switzerland were not sent to some platforms because the request does not grant consent. Send &#x60;consent.adUserData&#x60; \&quot;GRANTED\&quot; (&#x60;consent.analyticsStorage&#x60; for Google Analytics), on the request or on each event, when the visitor agreed. |  [optional] |
|**destinations** | [**List&lt;SendEvents200ResponseDestinationsInner&gt;**](SendEvents200ResponseDestinationsInner.md) |  |  [optional] |
|**queuedDestinations** | **Integer** | Destinations whose sends were queued (all of them with &#x60;mode: async&#x60;, retries with &#x60;sync&#x60;). |  [optional] |



