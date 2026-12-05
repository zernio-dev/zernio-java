

# CampaignManagerReportMeta


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**accountId** | **String** |  |  [optional] |
|**cmProfileId** | **String** | The CM360 user profile the report runs as. |  [optional] |
|**kind** | [**KindEnum**](#KindEnum) |  |  [optional] |
|**advertiserId** | **String** | Standard reports only. |  [optional] |
|**floodlightConfigurationId** | **String** | Floodlight reports only. |  [optional] |
|**fromDate** | **LocalDate** |  |  [optional] |
|**toDate** | **LocalDate** |  |  [optional] |



## Enum: KindEnum

| Name | Value |
|---- | -----|
| STANDARD | &quot;standard&quot; |
| FLOODLIGHT | &quot;floodlight&quot; |



