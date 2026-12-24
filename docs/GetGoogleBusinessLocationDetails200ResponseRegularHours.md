

# GetGoogleBusinessLocationDetails200ResponseRegularHours

Google sends `openTime` and `closeTime` as objects, not strings: `{ \"hours\": 9, \"minutes\": 30 }` is 09:30. A zero part is omitted, so midnight is `{}`.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**periods** | [**List&lt;GetGoogleBusinessLocationDetails200ResponseRegularHoursPeriodsInner&gt;**](GetGoogleBusinessLocationDetails200ResponseRegularHoursPeriodsInner.md) |  |  [optional] |



