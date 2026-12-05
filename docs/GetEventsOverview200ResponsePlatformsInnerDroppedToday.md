

# GetEventsOverview200ResponsePlatformsInnerDroppedToday

Today's events the destination did not get, by reason.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**consentDenied** | **Integer** | The visitor denied a consent signal the platform needs. |  [optional] |
|**consentMissing** | **Integer** | A visitor in the EEA, UK or CH with no consent given. |  [optional] |
|**clickExpired** | **Integer** | Google: the ad click is older than the conversion action&#39;s click-through window. |  [optional] |
|**braidOnePerClick** | **Integer** | Google: a gbraid or wbraid was the only click id, and the action counts one conversion per click, which takes neither. |  [optional] |
|**invalid** | **Integer** | Refused before sending as invalid (also counted in &#x60;failedToday&#x60;). |  [optional] |



