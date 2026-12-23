

# GetAdBudget200ResponseAdBudget


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**state** | [**StateEnum**](#StateEnum) | &#x60;not_enrolled&#x60; before applying, &#x60;in_review&#x60; while the application is reviewed, &#x60;rejected&#x60;, then &#x60;active&#x60;, &#x60;low&#x60; (the balance runs out soon), &#x60;empty&#x60; (nothing left) or &#x60;paused&#x60; (an account is paused for the budget). |  |
|**currency** | **String** |  |  |
|**balanceCents** | **Integer** | The balance available, in cents. Negative while something is owed. |  |
|**owedCents** | **Integer** | What the balance is below zero (usually ad spend reported late); the next top-up pays it first. 0 when nothing is owed. |  |
|**owedExplanation** | **String** | The sentence to show while something is owed. |  |
|**totalBalanceCents** | **Integer** | The whole balance, as Billing shows it: balanceCents plus promo and bonus credit, less usage not posted yet. Absent before billing is set up. |  [optional] |
|**creditCents** | **Integer** | Promo and bonus credit in totalBalanceCents. Ad spend never uses it; only balanceCents pays ads. 0 when there is none. |  [optional] |
|**internalBilling** | **Boolean** | True for a Zernio internal-testing workspace, whose ads are not paid from the balance. |  [optional] |
|**adsEverSpent** | **Boolean** | Whether these ad accounts by Zernio have spent anything yet. False for new accounts with no spend. |  [optional] |
|**negativeBreakdown** | [**GetAdBudget200ResponseAdBudgetNegativeBreakdown**](GetAdBudget200ResponseAdBudgetNegativeBreakdown.md) |  |  [optional] |
|**feeBps** | **Integer** | The Zernio fee on media spend, in basis points. Current managed ad spend has no platform fee. |  |
|**spendTodayCents** | **Integer** |  |  |
|**feeTodayCents** | **Integer** |  |  |
|**spendMonthCents** | **Integer** |  |  |
|**feeMonthCents** | **Integer** |  |  |
|**runwayDays** | **Integer** | Whole days of spend the balance covers at the last 7 days&#39; rate. Null without spend. |  |
|**lowBalance** | [**LowBalanceEnum**](#LowBalanceEnum) | &#x60;low&#x60; under 2 days of spend, &#x60;critical&#x60; under 6 hours. |  |
|**runsAboveCents** | **Integer** | Ads run only while the balance is above this, in cents. At or under it, Zernio pauses ads at the next spend check. It comes from the spend guard and rises with fast spend or a large past balance. Null when the balance does not pay ads. |  |
|**resumesAboveCents** | **Integer** | Ads Zernio paused for the balance switch back on once it is above this, in cents. On Google accounts it equals &#x60;runsAboveCents&#x60;; elsewhere it is about twice it. Null when the balance does not pay the ads. |  |
|**fullSpeedAboveCents** | **Integer** | Google: above this balance, in cents, your campaigns run at your own daily budgets. Under it, Zernio lowers them on Google so a day at twice the budget plus the fee fits the balance. Null where Zernio does not size budgets. |  [optional] |
|**firstAdRunsAboveCents** | **Integer** | Google, before any campaign has a budget: the balance, in cents, above which a first $1/day ad runs. Null otherwise. |  [optional] |
|**liveDailyBudgetCents** | **Integer** | Google: the sum of the daily budgets that can deliver now on your accounts by Zernio, in cents before the fee, as they run on Google. The runway counts at least this plus the fee a day. 0 when none are known (Meta, or not synced yet). |  [optional] |
|**enrollment** | [**GetAdBudget200ResponseAdBudgetEnrollment**](GetAdBudget200ResponseAdBudgetEnrollment.md) |  |  |
|**accounts** | [**List&lt;GetAdBudget200ResponseAdBudgetAccountsInner&gt;**](GetAdBudget200ResponseAdBudgetAccountsInner.md) |  |  |
|**pagination** | [**GetManagedAdsEnrollment200ResponsePagination**](GetManagedAdsEnrollment200ResponsePagination.md) |  |  [optional] |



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



