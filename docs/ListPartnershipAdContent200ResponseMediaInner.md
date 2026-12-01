

# ListPartnershipAdContent200ResponseMediaInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  [optional] |
|**permalink** | **String** |  |  [optional] |
|**ownerId** | **String** |  |  [optional] |
|**hasPermissionForPartnershipAd** | **Boolean** | True when Meta reports the post as AD_READY or NEEDS_ATTENTION, false for INELIGIBLE or EXCLUDED. Absent when Meta reports no eligibility for the post. |  [optional] |
|**adEligibility** | **String** | Meta&#39;s eligibility for the post: AD_READY, NEEDS_ATTENTION, INELIGIBLE or EXCLUDED. |  [optional] |
|**eligibilityErrors** | **List&lt;String&gt;** | Why Meta will not run the post, or what needs attention. |  [optional] |



