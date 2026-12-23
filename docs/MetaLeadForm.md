

# MetaLeadForm

A Meta Lead Gen form as Graph returns it, in Meta's own snake_case. Read through GET /v1/ads/lead-forms/{formId}.  You can diff a form against what was created and detect drift from edits made in Meta's form builder. Meta does not return two create settings: SMS phone verification and the work email requirement.  A compound field is omitted entirely when the form has no value for it, and `fields` narrows the selection. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  |
|**name** | **String** |  |  [optional] |
|**status** | **String** | One of ACTIVE, ARCHIVED, DELETED or DRAFT. |  [optional] |
|**locale** | **String** |  |  [optional] |
|**createdTime** | **OffsetDateTime** |  |  [optional] |
|**pageId** | **String** | Owning Facebook Page. A form on any other Page is a 404, whether read or archived. |  [optional] |
|**leadsCount** | **Integer** |  |  [optional] |
|**organicLeadsCount** | **Integer** |  |  [optional] |
|**expiredLeadsCount** | **Integer** | Leads Meta has aged out of the retention window. |  [optional] |
|**privacyPolicy** | [**MetaLeadFormPrivacyPolicy**](MetaLeadFormPrivacyPolicy.md) |  |  [optional] |
|**customDisclaimer** | **Object** | Only when &#x60;fields&#x60; asks for it by this name. The default answer has it inside &#x60;legal_content&#x60;. |  [optional] |
|**privacyPolicyUrl** | **URI** |  |  [optional] |
|**followUpActionUrl** | **URI** |  |  [optional] |
|**followUpActionText** | **String** |  |  [optional] |
|**questionPageCustomHeadline** | **String** |  |  [optional] |
|**isOptimizedForQuality** | **Boolean** |  |  [optional] |
|**blockDisplayForNonTargetedViewer** | **Boolean** |  |  [optional] |
|**allowOrganicLead** | **Boolean** | Whether the form can also be submitted from an organic Page post. |  [optional] |
|**trackingParameters** | [**List&lt;BoostPostRequestTrackingUrlTagsInner&gt;**](BoostPostRequestTrackingUrlTagsInner.md) | Custom key/value pairs attached to every lead of this form. |  [optional] |
|**legalContent** | [**MetaLeadFormLegalContent**](MetaLeadFormLegalContent.md) |  |  [optional] |
|**contextCard** | [**MetaLeadFormContextCard**](MetaLeadFormContextCard.md) |  |  [optional] |
|**thankYouPage** | [**MetaLeadFormThankYouPage**](MetaLeadFormThankYouPage.md) |  |  [optional] |
|**questions** | [**List&lt;MetaLeadFormQuestionsInner&gt;**](MetaLeadFormQuestionsInner.md) |  |  [optional] |



