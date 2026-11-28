

# ListWhatsAppConversions200ResponseEventsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**timestamp** | **OffsetDateTime** | When the event was sent to Meta. |  [optional] |
|**eventName** | **String** | One of LeadSubmitted, QualifiedLead, Purchase, AddToCart, InitiateCheckout, ViewContent, OrderCreated, OrderCanceled, OrderReturned. |  [optional] |
|**eventId** | **String** | The eventId sent on the POST. Null for events sent before it was recorded. |  [optional] |
|**hasClickId** | **Boolean** | Whether the event carried a ctwa_clid. Null for events sent before it was recorded. |  [optional] |
|**conversationId** | **String** |  |  [optional] |
|**eventsReceived** | **Integer** | Number of events Meta accepted on this send (usually 1). |  [optional] |
|**eventsFailed** | **Integer** | Number of events Meta rejected (usually 0). |  [optional] |
|**traceId** | **String** | Meta fbtrace_id for cross-referencing in Events Manager. |  [optional] |
|**durationMs** | **Integer** |  |  [optional] |



