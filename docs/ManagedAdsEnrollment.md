

# ManagedAdsEnrollment

One business's application for ad accounts by Zernio (Zernio-managed ad accounts), as the applicant sees it. A workspace (an agency, or a platform for its customers) holds one per business.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  |
|**status** | [**StatusEnum**](#StatusEnum) | &#x60;approved&#x60; when the checks passed, &#x60;pending&#x60; while Zernio reviews it, or &#x60;rejected&#x60; with &#x60;decisionReason&#x60;. &#x60;awaiting_email_verification&#x60; is a legacy status only. |  |
|**review** | [**ReviewEnum**](#ReviewEnum) | While pending: &#x60;automatic&#x60; (the automatic check, usually a few minutes) or &#x60;person&#x60; (a person at Zernio, usually within a business day: for example a contact email at a public provider). Null once decided. |  [optional] |
|**entityType** | [**EntityTypeEnum**](#EntityTypeEnum) | Who applied: a business, or a person (a sole trader, for example). |  |
|**verifiesWithGoogle** | **Boolean** | True when the applicant verifies their own identity at Google through a client link Zernio shares: an individual, or a sole trader who applied as a business. False otherwise: Zernio sets up the payments profile. |  [optional] |
|**legalName** | **String** |  |  |
|**website** | **String** |  |  |
|**industry** | **String** | One of the industry ids &#x60;POST /v1/ads/managed/enrollment&#x60; accepts. |  |
|**vatId** | **String** | The tax id applied with: an EU VAT number, or the business&#39;s tax id elsewhere. An empty string when an individual applied without one. |  |
|**country** | **String** | Two-letter country code. |  |
|**currency** | **String** | Always &#x60;USD&#x60; for now. |  |
|**contactName** | **String** |  |  |
|**contactEmail** | **String** | Contact email for the application, defaulting to the workspace email when omitted; null when neither is available. |  |
|**contactEmailVerified** | **Boolean** |  |  |
|**contactEmailVerificationSentAt** | **String** | Legacy field; always null for new enrollments (no email verification code is sent). |  |
|**contactEmailVerificationExpiresAt** | **String** | Legacy field; always null for new enrollments (no email verification code is sent). |  |
|**contactPhone** | **String** |  |  |
|**registeredAddress** | **String** | The registered address. Null when none was sent; the workspace&#39;s billing address stands in. |  |
|**registrationDocumentUploaded** | **Boolean** | Whether the company registration document is on file. |  |
|**representativeIdUploaded** | **Boolean** | Whether the photo ID of the business&#39;s authorized representative is on file. |  |
|**brandName** | **String** | The brand or trading name the ads show, when it differs from the legal name. Null when not given. |  [optional] |
|**applyingFor** | [**ApplyingForEnum**](#ApplyingForEnum) | &#x60;own&#x60;: the applicant&#39;s own business; &#x60;client&#x60;: an agency or freelancer applying for a client&#39;s business. Null on applications made before it was asked. |  [optional] |
|**replaceOnSuspension** | **Boolean** | Whether a Meta or Google account closed for inactivity should be replaced automatically. |  |
|**clientNote** | **String** | With &#x60;applyingFor: client&#x60;: how the applicant works with that client. |  [optional] |
|**infoRequest** | [**ManagedAdsEnrollmentInfoRequest**](ManagedAdsEnrollmentInfoRequest.md) |  |  [optional] |
|**dnsProof** | [**ManagedAdsEnrollmentDnsProof**](ManagedAdsEnrollmentDnsProof.md) |  |  [optional] |
|**feeBps** | **Integer** | The Zernio fee on media spend the applicant accepted, in basis points. Current managed ad spend has no platform fee. |  |
|**feeAcceptedAt** | **OffsetDateTime** |  |  |
|**decisionReason** | **String** | Why the application was rejected. Null otherwise. |  |
|**decidedAt** | **OffsetDateTime** |  |  |
|**createdAt** | **OffsetDateTime** |  |  |
|**profileId** | **String** | The profile the business is linked to, if any. Set when the business applies (&#x60;profileId&#x60;). |  [optional] |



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



## Enum: EntityTypeEnum

| Name | Value |
|---- | -----|
| BUSINESS | &quot;business&quot; |
| INDIVIDUAL | &quot;individual&quot; |



## Enum: ApplyingForEnum

| Name | Value |
|---- | -----|
| OWN | &quot;own&quot; |
| CLIENT | &quot;client&quot; |



