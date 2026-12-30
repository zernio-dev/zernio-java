

# UpdateAdAccount200ResponseSettings

Present when name, spendCap or resetAmountSpent was passed.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** |  |  [optional] |
|**currency** | **String** |  |  [optional] |
|**balance** | **BigDecimal** |  |  [optional] |
|**amountSpent** | **BigDecimal** |  |  [optional] |
|**spendCap** | **BigDecimal** |  |  [optional] |
|**fundingSource** | [**UpdateAdAccount200ResponseSettingsFundingSource**](UpdateAdAccount200ResponseSettingsFundingSource.md) |  |  [optional] |
|**unavailableFields** | [**List&lt;UnavailableFieldsEnum&gt;**](#List&lt;UnavailableFieldsEnum&gt;) | Fields Meta refused to show this connection, so their value is unknown. Absent when everything was read. |  [optional] |



## Enum: List&lt;UnavailableFieldsEnum&gt;

| Name | Value |
|---- | -----|
| FUNDING_SOURCE | &quot;fundingSource&quot; |



