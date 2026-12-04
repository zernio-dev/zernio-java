

# GetManagedAdsEnrollment200ResponseGoogleVerificationsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**managedAdAccountId** | **String** |  |  |
|**name** | **String** |  |  |
|**platformAdAccountId** | **String** | The Google Ads customer id. |  |
|**display** | [**DisplayEnum**](#DisplayEnum) | &#x60;handled&#x60;: Zernio completes the verification, nothing for you to do. &#x60;documents_needed&#x60;: upload what &#x60;needs&#x60; lists. |  |
|**verified** | **Boolean** | With &#x60;handled&#x60;: whether Google verified the advertiser. |  [optional] |
|**needs** | [**List&lt;NeedsEnum&gt;**](#List&lt;NeedsEnum&gt;) | With &#x60;documents_needed&#x60;: the documents still missing. |  [optional] |
|**deadline** | **OffsetDateTime** | With &#x60;documents_needed&#x60;: Google&#39;s deadline. |  [optional] |



## Enum: DisplayEnum

| Name | Value |
|---- | -----|
| HANDLED | &quot;handled&quot; |
| DOCUMENTS_NEEDED | &quot;documents_needed&quot; |



## Enum: List&lt;NeedsEnum&gt;

| Name | Value |
|---- | -----|
| REPRESENTATIVE_ID | &quot;representative_id&quot; |
| REGISTRATION_DOCUMENT | &quot;registration_document&quot; |



