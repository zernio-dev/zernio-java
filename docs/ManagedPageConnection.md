

# ManagedPageConnection

The Facebook Page step of a Meta ad account by Zernio: the Page its ads run as, shared with Zernio's business portfolio. Always `none` on Google and until a Meta account is open.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) | &#x60;approved&#x60; once ads can run as the Page; &#x60;pending&#x60; with the step left in &#x60;nextAction&#x60;. |  |
|**pageId** | **String** |  |  |
|**instagramAccountId** | **String** | The Instagram account linked to the Page, when there is one. |  |
|**waitingFor** | [**WaitingForEnum**](#WaitingForEnum) | What a &#x60;pending&#x60; share waits for. Null otherwise. |  |
|**nextAction** | [**ManagedPageConnectionNextAction**](ManagedPageConnectionNextAction.md) |  |  |
|**failureReason** | **String** |  |  |
|**approvedAt** | **OffsetDateTime** |  |  |
|**checkedAt** | **OffsetDateTime** |  |  |
|**pickedAutomatically** | **Boolean** | Zernio chose the Page (the only one connected, or the one the account posts as most) rather than you naming it. |  |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| PENDING | &quot;pending&quot; |
| APPROVED | &quot;approved&quot; |
| FAILED | &quot;failed&quot; |



## Enum: WaitingForEnum

| Name | Value |
|---- | -----|
| FACEBOOK_PERMISSION | &quot;facebook_permission&quot; |
| BUSINESS_SETTINGS_APPROVAL | &quot;business_settings_approval&quot; |
| PAGE_PORTFOLIO | &quot;page_portfolio&quot; |



