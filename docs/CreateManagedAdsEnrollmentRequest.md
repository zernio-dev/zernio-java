

# CreateManagedAdsEnrollmentRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**entityType** | [**EntityTypeEnum**](#EntityTypeEnum) | Who applies: a &#x60;business&#x60;, or an &#x60;individual&#x60; (a sole trader, for example). |  [optional] |
|**profileId** | **String** | A profile of the workspace to link the business to (404 when it is not one). |  [optional] |
|**legalName** | **String** | The business&#39;s registered name, or the person&#39;s full legal name with &#x60;entityType: individual&#x60;. |  |
|**website** | **URI** | The business&#39;s website (http or https). |  |
|**industry** | [**IndustryEnum**](#IndustryEnum) | The business&#39;s industry. &#x60;crypto&#x60;, &#x60;gambling&#x60;, &#x60;finance&#x60;, &#x60;health&#x60;, &#x60;weight_loss&#x60;, &#x60;political&#x60;, &#x60;dating&#x60;, &#x60;adult&#x60;, &#x60;weapons&#x60; and &#x60;tobacco&#x60; are refused (400): Meta and Google restrict them. |  |
|**vatId** | **String** | An EU VAT number (checked with VIES), or the business&#39;s tax id elsewhere. Required of a business; optional with &#x60;entityType: individual&#x60;, where an application without it waits for review. |  [optional] |
|**country** | **String** | Two-letter country code of the business. |  |
|**currency** | [**CurrencyEnum**](#CurrencyEnum) | Only USD for now (the default). |  [optional] |
|**contactName** | **String** |  |  |
|**contactEmail** | **String** | An address on the website&#39;s domain. A code to confirm it is emailed to it. |  |
|**contactPhone** | **String** |  |  [optional] |
|**registeredAddress** | **String** | The registered address. Defaults to the workspace&#39;s billing address. |  [optional] |
|**registrationDocumentKey** | **String** | A business only: the &#x60;documentKey&#x60; of its company registration document, uploaded with &#x60;POST /v1/ads/managed/enrollment/document&#x60;. A document of another kind, or issued in another country than &#x60;country&#x60;, is refused (400) unless it could not be read clearly. |  [optional] |
|**brandName** | **String** | The brand or trading name the ads and the website show, when it differs from the legal name. |  [optional] |
|**applyingFor** | [**ApplyingForEnum**](#ApplyingForEnum) | &#x60;own&#x60; for your own business, &#x60;client&#x60; when you apply for a client&#39;s business (an agency or freelancer). |  [optional] |
|**clientNote** | **String** | Required with &#x60;applyingFor: client&#x60;: how you work with that client, in a sentence. |  [optional] |
|**acceptFee** | **Boolean** | Must be true to confirm that ad spend is charged to your balance at the amount the ad platforms bill. |  |
|**switchBilling** | **Boolean** | True to switch a per-seat workspace to usage-based billing in the same request. |  [optional] |



## Enum: EntityTypeEnum

| Name | Value |
|---- | -----|
| BUSINESS | &quot;business&quot; |
| INDIVIDUAL | &quot;individual&quot; |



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



## Enum: ApplyingForEnum

| Name | Value |
|---- | -----|
| OWN | &quot;own&quot; |
| CLIENT | &quot;client&quot; |



