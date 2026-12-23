

# WebhookPayloadManagedAdsVerification

managed_ads.verification.* only.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**state** | [**StateEnum**](#StateEnum) |  |  [optional] |
|**action** | [**ActionEnum**](#ActionEnum) |  |  [optional] |
|**actionUrl** | **String** | Where the end business acts: Google&#39;s verification link, or the Zernio dashboard page to upload documents. |  [optional] |
|**documents** | [**List&lt;DocumentsEnum&gt;**](#List&lt;DocumentsEnum&gt;) |  |  [optional] |
|**deadline** | **OffsetDateTime** |  |  [optional] |



## Enum: StateEnum

| Name | Value |
|---- | -----|
| ACTION_NEEDED | &quot;action_needed&quot; |
| IN_REVIEW | &quot;in_review&quot; |
| VERIFIED | &quot;verified&quot; |
| FAILED | &quot;failed&quot; |



## Enum: ActionEnum

| Name | Value |
|---- | -----|
| VERIFY_WITH_GOOGLE | &quot;verify_with_google&quot; |
| UPLOAD_DOCUMENTS | &quot;upload_documents&quot; |



## Enum: List&lt;DocumentsEnum&gt;

| Name | Value |
|---- | -----|
| REGISTRATION_DOCUMENT | &quot;registration_document&quot; |
| REPRESENTATIVE_ID | &quot;representative_id&quot; |



