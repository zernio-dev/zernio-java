

# LinkedInLeadForm

A LinkedIn lead form as LinkedIn's leadForms API returns it, in LinkedIn's own shape. Read through GET /v1/ads/lead-forms/{formId}.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | [**LinkedInLeadFormId**](LinkedInLeadFormId.md) |  |  |
|**owner** | [**LinkedInLeadFormOwner**](LinkedInLeadFormOwner.md) |  |  |
|**name** | **String** |  |  |
|**state** | **String** | One of DRAFT, PUBLISHED or ARCHIVED. |  |
|**versionTag** | **String** |  |  [optional] |
|**creationLocale** | [**LinkedInLeadFormPlatformDataLocale**](LinkedInLeadFormPlatformDataLocale.md) |  |  [optional] |
|**content** | **Object** | The form&#39;s questions, legal disclaimer and post-submission page, in LinkedIn&#39;s shape. |  [optional] |
|**hiddenFields** | **List&lt;Object&gt;** |  |  [optional] |



