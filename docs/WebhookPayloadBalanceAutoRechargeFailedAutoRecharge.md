

# WebhookPayloadBalanceAutoRechargeFailedAutoRecharge


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**attempt** | **Integer** | Zero-based attempt counter for this auto top-up charge. |  |
|**failureKind** | [**FailureKindEnum**](#FailureKindEnum) | Category of card failure: declined, no_card, or card_verification. |  |
|**declineCode** | **String** | Stripe decline code when available (null for missing card or fraud blocks). |  |
|**reason** | **String** | Human-readable summary of why the charge failed. |  |
|**retryCount** | **Integer** | Consecutive failed card attempts in this streak. |  |
|**nextRetryAt** | **OffsetDateTime** | UTC time of the next scheduled backoff retry, or null when auto top-up was turned off. |  |
|**disabled** | **Boolean** | True when this failure turned auto top-up off (&#x60;payment_failed&#x60;), false while backoff retries remain. |  |



## Enum: FailureKindEnum

| Name | Value |
|---- | -----|
| DECLINED | &quot;declined&quot; |
| NO_CARD | &quot;no_card&quot; |
| CARD_VERIFICATION | &quot;card_verification&quot; |



