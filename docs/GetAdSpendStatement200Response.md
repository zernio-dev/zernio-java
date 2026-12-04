

# GetAdSpendStatement200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**currency** | [**CurrencyEnum**](#CurrencyEnum) |  |  |
|**from** | **OffsetDateTime** |  |  |
|**to** | **OffsetDateTime** |  |  |
|**feeBps** | **Integer** | The Zernio fee on media spend, in basis points. |  |
|**spendCents** | **Integer** | Media spend charged in the period. |  |
|**feeCents** | **Integer** | Zernio fee charged in the period. |  |
|**accounts** | [**List&lt;GetAdSpendStatement200ResponseAccountsInner&gt;**](GetAdSpendStatement200ResponseAccountsInner.md) |  |  |
|**owedCurrency** | [**OwedCurrencyEnum**](#OwedCurrencyEnum) | Only with &#x60;currency: usd&#x60;. |  [optional] |
|**owedCents** | **Integer** | Only with &#x60;currency: usd&#x60;: what the balance is below zero now. |  [optional] |
|**owedExplanation** | **String** | Only with &#x60;currency: usd&#x60;: the sentence to show while something is owed. |  [optional] |



## Enum: CurrencyEnum

| Name | Value |
|---- | -----|
| USD | &quot;usd&quot; |
| EUR | &quot;eur&quot; |



## Enum: OwedCurrencyEnum

| Name | Value |
|---- | -----|
| USD | &quot;usd&quot; |



