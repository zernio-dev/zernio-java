

# AppleAdsPlatformData

Apple Ads options in platformSpecificData on POST /v1/ads/create. `appId`, `frenchBusiness` and `invoiceDetail` belong to a new campaign and are refused with `existingCampaignId`, whose campaign keeps its own; the other fields set the new ad group.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**appId** | **String** | The App Store id of the app: the digits after &#x60;id&#x60; in its App Store URL. Required for a new campaign. |  [optional] |
|**defaultBid** | **BigDecimal** | The ad group&#39;s max cost per tap (CPT), in the ad account currency. |  |
|**searchMatch** | **Boolean** | Lets Apple match the ad group to searches from the app&#39;s metadata. Off when omitted. |  [optional] |
|**devices** | [**List&lt;DevicesEnum&gt;**](#List&lt;DevicesEnum&gt;) | The devices the ad group shows on. |  [optional] |
|**customerType** | [**CustomerTypeEnum**](#CustomerTypeEnum) | Who the new ad group reaches: &#x60;all&#x60; (the default), &#x60;new&#x60; (people who never downloaded the campaign&#39;s app) or &#x60;returning&#x60; (people who already did). |  [optional] |
|**frenchBusiness** | **Boolean** | The new campaign&#39;s Sapin Law answer: &#x60;true&#x60; when the advertiser is a French business, &#x60;false&#x60; when not, unanswered when omitted. Apple may limit or pause delivery in France while it is unanswered, and takes it only at creation (change it later in Apple Ads). |  [optional] |
|**invoiceDetail** | [**AppleAdsInvoiceDetail**](AppleAdsInvoiceDetail.md) |  |  [optional] |



## Enum: List&lt;DevicesEnum&gt;

| Name | Value |
|---- | -----|
| IPHONE | &quot;IPHONE&quot; |
| IPAD | &quot;IPAD&quot; |



## Enum: CustomerTypeEnum

| Name | Value |
|---- | -----|
| ALL | &quot;all&quot; |
| NEW | &quot;new&quot; |
| RETURNING | &quot;returning&quot; |



