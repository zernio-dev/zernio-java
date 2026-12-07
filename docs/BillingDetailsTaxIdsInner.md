

# BillingDetailsTaxIdsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | **String** | Stripe tax id type, for example eu_vat. |  |
|**value** | **String** |  |  |
|**verification** | [**VerificationEnum**](#VerificationEnum) | Stripe&#39;s check of the number (VIES for an EU VAT number). Null when Stripe does not check this type. |  |



## Enum: VerificationEnum

| Name | Value |
|---- | -----|
| PENDING | &quot;pending&quot; |
| VERIFIED | &quot;verified&quot; |
| UNVERIFIED | &quot;unverified&quot; |
| UNAVAILABLE | &quot;unavailable&quot; |



