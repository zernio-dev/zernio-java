

# WebhookPayloadManagedAdsApplication

managed_ads.application.* only.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) |  |  [optional] |
|**legalName** | **String** |  |  [optional] |
|**needs** | [**List&lt;NeedsEnum&gt;**](#List&lt;NeedsEnum&gt;) |  |  [optional] |
|**decidedAt** | **OffsetDateTime** |  |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| PENDING | &quot;pending&quot; |
| AWAITING_EMAIL_VERIFICATION | &quot;awaiting_email_verification&quot; |
| APPROVED | &quot;approved&quot; |
| REJECTED | &quot;rejected&quot; |



## Enum: List&lt;NeedsEnum&gt;

| Name | Value |
|---- | -----|
| CONFIRM_CONTACT_EMAIL | &quot;confirm_contact_email&quot; |
| ANSWER_REVIEW_QUESTION | &quot;answer_review_question&quot; |



