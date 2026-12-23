

# GetAdSpendStatement200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**currency** | [**CurrencyEnum**](#CurrencyEnum) |  |  |
|**from** | **OffsetDateTime** |  |  |
|**to** | **OffsetDateTime** |  |  |
|**feeBps** | **Integer** | The Zernio fee on media spend, in basis points. Current managed ad spend has no platform fee. |  |
|**spendCents** | **Integer** | Media spend charged in the period. |  |
|**feeCents** | **Integer** | Zernio fee charged in the period. |  |
|**accounts** | [**List&lt;GetAdSpendStatement200ResponseAccountsInner&gt;**](GetAdSpendStatement200ResponseAccountsInner.md) |  |  |
|**businesses** | [**List&lt;GetAdSpendStatement200ResponseBusinessesInner&gt;**](GetAdSpendStatement200ResponseBusinessesInner.md) | The same charges added up per business (application): one balance pays for every business of the workspace. |  |
|**owedCurrency** | [**OwedCurrencyEnum**](#OwedCurrencyEnum) | Only with &#x60;currency: usd&#x60;. |  [optional] |
|**owedCents** | **Integer** | Only with &#x60;currency: usd&#x60;: what the balance is below zero now. |  [optional] |
|**owedExplanation** | **String** | Only with &#x60;currency: usd&#x60;: the sentence to show while something is owed. |  [optional] |
|**pagination** | [**GetManagedAdsEnrollment200ResponsePagination**](GetManagedAdsEnrollment200ResponsePagination.md) |  |  [optional] |



## Enum: CurrencyEnum

| Name | Value |
|---- | -----|
| USD | &quot;usd&quot; |
| EUR | &quot;eur&quot; |



## Enum: OwedCurrencyEnum

| Name | Value |
|---- | -----|
| USD | &quot;usd&quot; |



