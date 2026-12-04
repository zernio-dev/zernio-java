

# CreateManagedAdsEnrollmentRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**legalName** | **String** | The business&#39;s registered name. |  |
|**website** | **URI** | The business&#39;s website (http or https). |  |
|**industry** | [**IndustryEnum**](#IndustryEnum) | The business&#39;s industry. &#x60;crypto&#x60;, &#x60;gambling&#x60;, &#x60;finance&#x60;, &#x60;health&#x60;, &#x60;weight_loss&#x60;, &#x60;political&#x60;, &#x60;dating&#x60;, &#x60;adult&#x60;, &#x60;weapons&#x60; and &#x60;tobacco&#x60; are refused (400): Meta and Google restrict them. |  |
|**vatId** | **String** | An EU VAT number (checked with VIES), or the business&#39;s tax id elsewhere. |  |
|**country** | **String** | Two-letter country code of the business. |  |
|**currency** | [**CurrencyEnum**](#CurrencyEnum) | Only USD for now (the default). |  [optional] |
|**contactName** | **String** |  |  |
|**contactEmail** | **String** | An address on the website&#39;s domain. A code to confirm it is emailed to it. |  |
|**contactPhone** | **String** |  |  [optional] |
|**registeredAddress** | **String** | The registered address. Defaults to the workspace&#39;s billing address. |  [optional] |
|**acceptFee** | **Boolean** | Must be true: accepts the Zernio fee on media spend. |  |
|**switchBilling** | **Boolean** | True to switch a per-seat workspace to usage-based billing in the same request. |  [optional] |



## Enum: IndustryEnum

| Name | Value |
|---- | -----|
| ECOMMERCE | &quot;ecommerce&quot; |
| SOFTWARE | &quot;software&quot; |
| AGENCY | &quot;agency&quot; |
| PROFESSIONAL_SERVICES | &quot;professional_services&quot; |
| EDUCATION | &quot;education&quot; |
| HOSPITALITY | &quot;hospitality&quot; |
| LOCAL_SERVICES | &quot;local_services&quot; |
| MEDIA | &quot;media&quot; |
| REAL_ESTATE | &quot;real_estate&quot; |
| NONPROFIT | &quot;nonprofit&quot; |
| OTHER | &quot;other&quot; |
| CRYPTO | &quot;crypto&quot; |
| GAMBLING | &quot;gambling&quot; |
| FINANCE | &quot;finance&quot; |
| HEALTH | &quot;health&quot; |
| WEIGHT_LOSS | &quot;weight_loss&quot; |
| POLITICAL | &quot;political&quot; |
| DATING | &quot;dating&quot; |
| ADULT | &quot;adult&quot; |
| WEAPONS | &quot;weapons&quot; |
| TOBACCO | &quot;tobacco&quot; |



## Enum: CurrencyEnum

| Name | Value |
|---- | -----|
| USD | &quot;USD&quot; |



