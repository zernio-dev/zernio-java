

# GetEventsOverviewDaily200ResponseDuplicatesRemoved

Copies of the period's events that would have counted twice, narrowed by the same filters. Null when they could not be read.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**repeatsNotSent** | **Integer** | Repeats of an event a destination had already accepted, which Zernio did not send again (once per event and destination). |  [optional] |
|**pixelCopiesMerged** | **Integer** | Website conversions Zernio sent to a platform whose browser pixel also fired with the same event id, so the platform kept one (once per event and platform). |  [optional] |



