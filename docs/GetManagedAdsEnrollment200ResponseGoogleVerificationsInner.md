

# GetManagedAdsEnrollment200ResponseGoogleVerificationsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**managedAdAccountId** | **String** |  |  |
|**enrollmentId** | **String** | The business the account was opened for: Google verifies that business. |  [optional] |
|**name** | **String** |  |  |
|**platformAdAccountId** | **String** | The Google Ads customer id. |  |
|**display** | [**DisplayEnum**](#DisplayEnum) | &#x60;handled&#x60;: Zernio completes the verification, nothing for you to do unless &#x60;missingDetails&#x60; lists something. &#x60;documents_needed&#x60;: upload what &#x60;needs&#x60; lists. &#x60;verify_with_google&#x60;: verify at Google, at &#x60;link&#x60;, which Zernio shared (usually for an individual applicant). |  |
|**verified** | **Boolean** | With &#x60;handled&#x60;: whether Google verified the advertiser. |  [optional] |
|**stage** | [**StageEnum**](#StageEnum) | With &#x60;handled&#x60;: &#x60;not_asked&#x60; while Google has not asked for verification, &#x60;in_progress&#x60; once it has, &#x60;verified&#x60; once Google confirmed the advertiser. |  [optional] |
|**missingDetails** | [**List&lt;MissingDetailsEnum&gt;**](#List&lt;MissingDetailsEnum&gt;) | With &#x60;handled&#x60;: what the application still lacks for Google to verify the business. Send it with &#x60;PATCH /v1/ads/managed/enrollment&#x60;, as &#x60;registeredAddress&#x60; and &#x60;registrationDocumentKey&#x60;. Absent when nothing is missing. |  [optional] |
|**link** | **String** | With &#x60;verify_with_google&#x60;: Google&#39;s verification page. |  [optional] |
|**needs** | [**List&lt;NeedsEnum&gt;**](#List&lt;NeedsEnum&gt;) | With &#x60;documents_needed&#x60;: the documents still missing. |  [optional] |
|**deadline** | **OffsetDateTime** | With &#x60;documents_needed&#x60; or &#x60;verify_with_google&#x60;: Google&#39;s deadline. |  [optional] |



## Enum: DisplayEnum

| Name | Value |
|---- | -----|
| HANDLED | &quot;handled&quot; |
| DOCUMENTS_NEEDED | &quot;documents_needed&quot; |
| VERIFY_WITH_GOOGLE | &quot;verify_with_google&quot; |



## Enum: StageEnum

| Name | Value |
|---- | -----|
| NOT_ASKED | &quot;not_asked&quot; |
| IN_PROGRESS | &quot;in_progress&quot; |
| VERIFIED | &quot;verified&quot; |



## Enum: List&lt;MissingDetailsEnum&gt;

| Name | Value |
|---- | -----|
| REGISTERED_ADDRESS | &quot;registered_address&quot; |
| REGISTRATION_DOCUMENT | &quot;registration_document&quot; |



## Enum: List&lt;NeedsEnum&gt;

| Name | Value |
|---- | -----|
| REPRESENTATIVE_ID | &quot;representative_id&quot; |
| REGISTRATION_DOCUMENT | &quot;registration_document&quot; |



