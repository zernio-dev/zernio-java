

# GetAdBudget200ResponseAdBudgetAccountsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**state** | [**StateEnum**](#StateEnum) | &#x60;requested&#x60; while it opens (see &#x60;waitingFor&#x60;), &#x60;open&#x60; once ads can run, &#x60;failed&#x60; when it could not be opened, &#x60;paused&#x60; while you paused it, &#x60;suspended&#x60; while the network disabled it, &#x60;settling&#x60; from a close until its final charge, &#x60;closed&#x60; after. |  |
|**waitingFor** | [**WaitingForEnum**](#WaitingForEnum) | While &#x60;requested&#x60;: &#x60;enrollment&#x60; (the workspace&#39;s application is not approved yet), &#x60;funding&#x60; (add the amount in &#x60;message&#x60; to open the saved request), &#x60;capacity&#x60; (queued, nothing needed now) or &#x60;provisioning&#x60; (being created, usually minutes). Null otherwise.  Without enough balance, &#x60;capacity&#x60; can change to &#x60;funding&#x60; when its turn comes. |  |
|**reason** | **String** | The sentence to show. Null while open with nothing to say. |  |
|**message** | **String** | Same as &#x60;reason&#x60;. |  |
|**takingLonger** | **Boolean** | True when opening takes longer than usual; &#x60;message&#x60; says so. |  |
|**platformStatus** | **String** | The network&#39;s own status of the account (for example &#x60;active&#x60;, &#x60;disabled&#x60;, &#x60;unsettled&#x60;). Null before the first check. |  |
|**settlesAt** | **OffsetDateTime** | When the final charge of a settling account runs. |  |
|**closesUnusedAt** | **OffsetDateTime** | When Zernio closes the account for having no campaigns and no spend. Null unless you were warned. |  |
|**canKeep** | **Boolean** | Whether &#x60;POST /v1/ads/accounts/{accountId}/keep&#x60; works now: only while warned, once per account. |  |
|**canPause** | **Boolean** | Whether &#x60;POST /v1/ads/accounts/{accountId}/pause&#x60; works now. |  |
|**canResume** | **Boolean** | Whether &#x60;POST /v1/ads/accounts/{accountId}/resume&#x60; works now. |  |
|**id** | **String** | The ad account by Zernio&#39;s id (&#x60;managedAdAccountId&#x60;). |  |
|**enrollmentId** | **String** | The business (application) the account was opened for. |  [optional] |
|**accountId** | **String** | The ads account id to use with the other ads endpoints. Null until the account is open, and once it is closed. |  |
|**profileId** | **String** |  |  |
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  |
|**name** | **String** |  |  |
|**currency** | **String** | Account billing currency (&#x60;USD&#x60;, &#x60;EUR&#x60;, or &#x60;GBP&#x60;). |  |
|**platformAdAccountId** | **String** |  |  |
|**status** | **ManagedAdAccountStatus** |  |  |
|**replacementStatus** | [**ReplacementStatusEnum**](#ReplacementStatusEnum) | Progress of an automatic replacement for this account, when one was started. |  [optional] |
|**pause** | [**GetAdBudget200ResponseAdBudgetAccountsInnerAllOfPause**](GetAdBudget200ResponseAdBudgetAccountsInnerAllOfPause.md) |  |  |
|**monthlyCapCents** | **Integer** | Your own monthly cap on the account, in USD cents. Null when none. |  |
|**spendMonthCents** | **Integer** | The account&#39;s media spend charged this calendar month (UTC), in USD cents. |  |
|**nativeSpendMonthCents** | **Integer** | Non-USD accounts only: media spend charged this calendar month in the account&#39;s native currency cents. |  [optional] |
|**resumedAt** | **OffsetDateTime** | When Zernio last switched the account&#39;s campaigns back on after a pause. |  |
|**dailyBudgetLimit** | [**GetAdBudget200ResponseAdBudgetAccountsInnerAllOfDailyBudgetLimit**](GetAdBudget200ResponseAdBudgetAccountsInnerAllOfDailyBudgetLimit.md) |  |  [optional] |
|**createdAt** | **OffsetDateTime** | When the account was asked for. |  |
|**conversions** | [**ManagedConversions**](ManagedConversions.md) |  |  |
|**transition** | [**TransitionEnum**](#TransitionEnum) | Zernio is switching the account back on (&#x60;switching_on&#x60;: paused for the balance, now above &#x60;resumesAboveCents&#x60;) or off (&#x60;switching_off&#x60;: while its pause call runs). Set until the network confirms, a minute at most; read the budget again until it is null. |  |



## Enum: StateEnum

| Name | Value |
|---- | -----|
| REQUESTED | &quot;requested&quot; |
| OPEN | &quot;open&quot; |
| FAILED | &quot;failed&quot; |
| PAUSED | &quot;paused&quot; |
| SUSPENDED | &quot;suspended&quot; |
| SETTLING | &quot;settling&quot; |
| CLOSED | &quot;closed&quot; |



## Enum: WaitingForEnum

| Name | Value |
|---- | -----|
| ENROLLMENT | &quot;enrollment&quot; |
| CAPACITY | &quot;capacity&quot; |
| PROVISIONING | &quot;provisioning&quot; |
| FUNDING | &quot;funding&quot; |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| METAADS | &quot;metaads&quot; |
| GOOGLEADS | &quot;googleads&quot; |



## Enum: ReplacementStatusEnum

| Name | Value |
|---- | -----|
| OPENING | &quot;opening&quot; |
| MIGRATING | &quot;migrating&quot; |
| CLONING | &quot;cloning&quot; |
| LIVE | &quot;live&quot; |
| BLOCKED | &quot;blocked&quot; |
| FAILED | &quot;failed&quot; |



## Enum: TransitionEnum

| Name | Value |
|---- | -----|
| SWITCHING_ON | &quot;switching_on&quot; |
| SWITCHING_OFF | &quot;switching_off&quot; |



