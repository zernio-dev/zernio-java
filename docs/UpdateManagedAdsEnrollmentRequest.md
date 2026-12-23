

# UpdateManagedAdsEnrollmentRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**enrollmentId** | **String** | Which business, when several wait (the &#x60;id&#x60; from &#x60;GET /v1/ads/managed/enrollment&#x60;, &#x60;enrollments&#x60;). Optional with one. |  [optional] |
|**registeredAddress** | **String** |  |  [optional] |
|**registrationDocumentKey** | **String** | The &#x60;documentKey&#x60; of an uploaded company registration document. |  [optional] |
|**representativeIdDocumentKey** | **String** | The &#x60;documentKey&#x60; of an uploaded photo ID (passport, ID card or driving licence) of the authorized representative. |  [optional] |
|**sectorLicenceDocumentKey** | **String** | The &#x60;documentKey&#x60; of an uploaded sector licence or network certification for regulated verticals (pharma, online gambling, financial products, political ads). Await Zernio staff approval before launching ads. |  [optional] |
|**replaceOnSuspension** | **Boolean** | Whether a Meta or Google account closed for inactivity should be replaced automatically. |  [optional] |



