

# GetAdBudget200ResponseAdBudget


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**state** | [**StateEnum**](#StateEnum) | &#x60;not_enrolled&#x60; before applying, &#x60;in_review&#x60; while the application is reviewed, &#x60;rejected&#x60;, then &#x60;active&#x60;, &#x60;low&#x60; (the balance runs out soon), &#x60;empty&#x60; (nothing left) or &#x60;paused&#x60; (an account is paused for the budget). |  |
|**currency** | **String** |  |  |
|**balanceCents** | **Integer** | The balance available, in cents. Negative while something is owed. |  |
|**owedCents** | **Integer** | What the balance is below zero (usually ad spend reported late); the next top-up pays it first. 0 when nothing is owed. |  |
|**owedExplanation** | **String** | The sentence to show while something is owed. |  |
|**negativeBreakdown** | [**GetAdBudget200ResponseAdBudgetNegativeBreakdown**](GetAdBudget200ResponseAdBudgetNegativeBreakdown.md) |  |  [optional] |
|**feeBps** | **Integer** | The Zernio fee on media spend, in basis points (500 &#x3D; 5%). |  |
|**spendTodayCents** | **Integer** |  |  |
|**feeTodayCents** | **Integer** |  |  |
|**spendMonthCents** | **Integer** |  |  |
|**feeMonthCents** | **Integer** |  |  |
|**runwayDays** | **Integer** | Whole days of spend the balance covers at the last 7 days&#39; rate. Null without spend. |  |
|**lowBalance** | [**LowBalanceEnum**](#LowBalanceEnum) | &#x60;low&#x60; under 2 days of spend, &#x60;critical&#x60; under 6 hours. |  |
|**runsAboveCents** | **Integer** | Ads run only while the balance is above this, in cents. At or under it, Zernio pauses ads at the next spend check. It comes from the spend guard and rises with fast spend or a large past balance. Null when the balance does not pay ads. |  |
|**resumesAboveCents** | **Integer** | Ads Zernio paused for the balance switch back on once it is above this, in cents: about twice &#x60;runsAboveCents&#x60;, so they do not switch off again right away. Null when the balance does not pay the ads. |  |
|**enrollment** | [**GetAdBudget200ResponseAdBudgetEnrollment**](GetAdBudget200ResponseAdBudgetEnrollment.md) |  |  |
|**accounts** | [**List&lt;GetAdBudget200ResponseAdBudgetAccountsInner&gt;**](GetAdBudget200ResponseAdBudgetAccountsInner.md) |  |  |



## Enum: StateEnum

| Name | Value |
|---- | -----|
| NOT_ENROLLED | &quot;not_enrolled&quot; |
| IN_REVIEW | &quot;in_review&quot; |
| REJECTED | &quot;rejected&quot; |
| ACTIVE | &quot;active&quot; |
| LOW | &quot;low&quot; |
| EMPTY | &quot;empty&quot; |
| PAUSED | &quot;paused&quot; |



## Enum: LowBalanceEnum

| Name | Value |
|---- | -----|
| LOW | &quot;low&quot; |
| CRITICAL | &quot;critical&quot; |



