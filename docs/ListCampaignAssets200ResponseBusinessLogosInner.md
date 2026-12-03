

# ListCampaignAssets200ResponseBusinessLogosInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**primaryStatus** | **String** | Serving state of the campaign link (&#x60;campaign_asset.primary_status&#x60;): ELIGIBLE, LIMITED, NOT_ELIGIBLE, PENDING, PAUSED, REMOVED or UNKNOWN. |  [optional] |
|**primaryStatusReasons** | **List&lt;String&gt;** | Why it is not serving at full capacity (&#x60;campaign_asset.primary_status_reasons&#x60;): ASSET_UNDER_REVIEW, ASSET_DISAPPROVED, ASSET_APPROVED_LABELED, ASSET_LINK_PAUSED or ASSET_LINK_REMOVED. |  [optional] |
|**approvalStatus** | **String** | Policy approval of the asset (&#x60;asset.policy_summary.approval_status&#x60;): APPROVED, APPROVED_LIMITED, AREA_OF_INTEREST_ONLY, DISAPPROVED or UNKNOWN. |  [optional] |
|**reviewStatus** | **String** | Policy review progress (&#x60;asset.policy_summary.review_status&#x60;): REVIEW_IN_PROGRESS, REVIEWED, UNDER_APPEAL, ELIGIBLE_MAY_SERVE or UNKNOWN. |  [optional] |
|**assetResourceName** | **String** |  |  [optional] |
|**campaignAssetResourceName** | **String** |  |  [optional] |
|**imageUrl** | **URI** | Google-hosted copy of the logo. |  [optional] |
|**width** | **Integer** |  |  [optional] |
|**height** | **Integer** |  |  [optional] |



