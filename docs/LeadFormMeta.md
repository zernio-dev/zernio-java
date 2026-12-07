

# LeadFormMeta

The connection and the Page or ad account the lead form answer comes from.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  [optional] |
|**accountId** | **String** | The Zernio account id the request named. |  [optional] |
|**pageId** | **String** | Meta only: the Facebook Page of the forms. |  [optional] |
|**adAccountId** | **String** | LinkedIn only: the ad account of the forms. |  [optional] |
|**formId** | **String** | Test leads only: the form the test lead was sent to. |  [optional] |
|**lastUpdated** | **OffsetDateTime** |  |  [optional] |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| FACEBOOK | &quot;facebook&quot; |
| LINKEDIN | &quot;linkedin&quot; |



