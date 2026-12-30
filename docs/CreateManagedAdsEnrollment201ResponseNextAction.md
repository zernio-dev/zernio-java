

# CreateManagedAdsEnrollment201ResponseNextAction

Returned when funding is needed before the approved account can open. Omitted for already-funded owners, internal-billing workspaces, and rejected applications. The one-day link is bound to the enrollment and billing owner; one top-up is accepted, with same-payment retries safe.  Also omitted while new accounts are paused on every network the business asked for. The ad account's `message` then says it waits.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) | Action needed so the ad account opens straight away on approval. |  |
|**url** | **URI** | Hosted Zernio Billing funding link. Expires after 24 hours, is bound to this enrollment and billing owner, and accepts one top-up attempt. |  |
|**reason** | **String** | Plain-English explanation of why funding is needed and the refund-if-not-approved guarantee. |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| FUND_ACCOUNT | &quot;fund_account&quot; |



