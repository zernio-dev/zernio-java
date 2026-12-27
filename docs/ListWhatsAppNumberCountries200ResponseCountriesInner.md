

# ListWhatsAppNumberCountries200ResponseCountriesInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**code** | **String** | ISO 3166-1 alpha-2 |  [optional] |
|**tier** | [**TierEnum**](#TierEnum) |  |  [optional] |
|**monthlyCents** | **Integer** | Monthly price in cents for a new number of the default (first) type. See types for each option. Prices range from $3 to $30 per month. |  [optional] |
|**needsKyc** | **Boolean** |  |  [optional] |
|**outboundCallingAvailable** | **Boolean** |  |  [optional] |



## Enum: TierEnum

| Name | Value |
|---- | -----|
| NUMBER_1 | 1 |
| NUMBER_2 | 2 |
| NUMBER_3 | 3 |
| NUMBER_4 | 4 |



