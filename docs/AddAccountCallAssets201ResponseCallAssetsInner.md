

# AddAccountCallAssets201ResponseCallAssetsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**countryCode** | **String** | Two-letter ISO 3166-1 alpha-2 country code of the phone number, such as US. Sent to Google in upper case. |  |
|**phoneNumber** | **String** | The phone number people call, as you would dial it. Digits, spaces, +, -, . and parentheses. |  |
|**conversionReportingState** | [**ConversionReportingStateEnum**](#ConversionReportingStateEnum) | How calls from this asset count as conversions: the account&#39;s call conversion setting, the conversion action in conversionAction, or not at all. Google uses the account setting when omitted. |  [optional] |
|**conversionAction** | **String** | Conversion action resource name that counts calls from this asset. Required when conversionReportingState is USE_RESOURCE_LEVEL_CALL_CONVERSION_ACTION, and only allowed then. |  [optional] |
|**adSchedule** | [**List&lt;GoogleCallAssetScheduleWindow&gt;**](GoogleCallAssetScheduleWindow.md) | When the call asset can show. It shows at all times when omitted. |  [optional] |
|**assetId** | **String** |  |  [optional] |



## Enum: ConversionReportingStateEnum

| Name | Value |
|---- | -----|
| USE_ACCOUNT_LEVEL_CALL_CONVERSION_ACTION | &quot;USE_ACCOUNT_LEVEL_CALL_CONVERSION_ACTION&quot; |
| USE_RESOURCE_LEVEL_CALL_CONVERSION_ACTION | &quot;USE_RESOURCE_LEVEL_CALL_CONVERSION_ACTION&quot; |
| DISABLED | &quot;DISABLED&quot; |



