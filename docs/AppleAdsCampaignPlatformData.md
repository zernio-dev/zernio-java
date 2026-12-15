

# AppleAdsCampaignPlatformData

Apple Ads options in platformSpecificData on POST /v1/ads/campaigns: the app the campaign promotes, its Sapin Law answer and its invoice contacts. The ad group fields (`defaultBid`, `searchMatch`, `devices`, `customerType`) belong to POST /v1/ads/create.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**appId** | **String** | The App Store id of the app: the digits after &#x60;id&#x60; in its App Store URL. |  |
|**frenchBusiness** | **Boolean** | The new campaign&#39;s Sapin Law answer: &#x60;true&#x60; when the advertiser is a French business, &#x60;false&#x60; when not, unanswered when omitted. Apple may limit or pause delivery in France while it is unanswered, and takes it only at creation (change it later in Apple Ads). |  [optional] |
|**invoiceDetail** | [**AppleAdsInvoiceDetail**](AppleAdsInvoiceDetail.md) |  |  [optional] |



