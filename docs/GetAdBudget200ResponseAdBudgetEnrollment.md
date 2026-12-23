

# GetAdBudget200ResponseAdBudgetEnrollment

The application. Null before applying.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) | &#x60;approved&#x60; when the checks passed, &#x60;pending&#x60; while Zernio reviews it, or &#x60;rejected&#x60; with &#x60;reason&#x60;. &#x60;awaiting_email_verification&#x60; is a legacy status only; no email verification code is sent or required. |  [optional] |
|**reason** | **String** |  |  [optional] |
|**legalName** | **String** |  |  [optional] |
|**feeAcceptedAt** | **OffsetDateTime** |  |  [optional] |
|**review** | [**ReviewEnum**](#ReviewEnum) | While &#x60;pending&#x60;: &#x60;automatic&#x60; while the automatic check decides it (usually a few minutes), &#x60;person&#x60; once a person at Zernio reviews it (usually within a business day). Null once decided. |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| AWAITING_EMAIL_VERIFICATION | &quot;awaiting_email_verification&quot; |
| PENDING | &quot;pending&quot; |
| APPROVED | &quot;approved&quot; |
| REJECTED | &quot;rejected&quot; |



## Enum: ReviewEnum

| Name | Value |
|---- | -----|
| AUTOMATIC | &quot;automatic&quot; |
| PERSON | &quot;person&quot; |



