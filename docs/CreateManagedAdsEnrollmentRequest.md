

# CreateManagedAdsEnrollmentRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**entityType** | [**EntityTypeEnum**](#EntityTypeEnum) | Optional: inferred from &#x60;legalName&#x60; and &#x60;contactName&#x60; when omitted (&#x60;business&#x60; by default). |  [optional] |
|**profileId** | **String** | A profile of the workspace to link the business to (404 when it is not one). |  [optional] |
|**legalName** | **String** | The business&#39;s registered name, or the person&#39;s full legal name with &#x60;entityType: individual&#x60;. |  |
|**website** | **URI** | The business&#39;s website (http or https). |  |
|**industry** | [**IndustryEnum**](#IndustryEnum) | Optional: inferred from the website when omitted. Network-certified verticals (&#x60;crypto&#x60;, &#x60;gambling&#x60;, &#x60;finance&#x60;, &#x60;health&#x60;) require Meta or Google advertiser certification before ad launch. |  [optional] |
|**vatId** | **String** | Optional VAT ID, EIN or national tax ID. Add it later with &#x60;PATCH /v2/ads/managed-businesses/{enrollmentId}&#x60;, even after approval. If Google asks and we cannot retrieve the document without it, send the number or a registration document by the deadline when Google provides one (usually about 30 days). |  [optional] |
|**country** | **String** | Optional: two-letter country code of the business. Derived from &#x60;vatId&#x60; prefix, address, website ccTLD or workspace billing when omitted. |  [optional] |
|**currency** | [**CurrencyEnum**](#CurrencyEnum) | Only USD for now (the default). |  [optional] |
|**contactName** | **String** | Optional: defaults to the workspace owner&#39;s name when omitted. |  [optional] |
|**contactEmail** | **String** | Optional: defaults to the platform workspace&#39;s own email when omitted. |  [optional] |
|**contactPhone** | **String** | Deprecated: optional and ignored. Phone numbers are not collected for enrollment. |  [optional] |
|**registeredAddress** | **String** | Optional: registered address. Defaults to the workspace&#39;s billing address. |  [optional] |
|**registrationDocumentKey** | **String** | Deprecated: optional. Documents are requested later via PATCH only if Google advertiser verification asks. |  [optional] |
|**brandName** | **String** | The brand or trading name the ads and the website show, when it differs from the legal name. |  [optional] |
|**applyingFor** | [**ApplyingForEnum**](#ApplyingForEnum) | &#x60;own&#x60; for your own business, &#x60;client&#x60; when you apply for a client&#39;s business (an agency or platform). |  [optional] |
|**clientNote** | **String** | Optional: note on how an agency or platform works with the client (never required). |  [optional] |
|**acceptFee** | **Boolean** | Deprecated: optional and ignored. Consent to pass-through ad spend billing is implied under the Terms of Service. |  [optional] |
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



