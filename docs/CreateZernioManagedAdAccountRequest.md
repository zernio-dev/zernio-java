

# CreateZernioManagedAdAccountRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**profileId** | **String** | The profile to open the account in. |  |
|**timeZone** | **String** | IANA time zone of the account, for example &#x60;Europe/Madrid&#x60;. Days of spend are counted in it. |  |
|**enrollmentId** | **String** | The business the account is for: the &#x60;id&#x60; of one of the workspace&#39;s applications (&#x60;GET /v1/ads/managed/enrollment&#x60;, &#x60;enrollments&#x60;). Optional when the workspace has one business. |  [optional] |
|**customerLegalName** | **String** | The legal name of the business the ads are for. Without &#x60;enrollmentId&#x60;, it picks the business whose legal name matches exactly (case, punctuation and legal suffix aside). Required before the workspace has applied. |  [optional] |
|**name** | **String** | The account&#39;s name. |  [optional] |
|**endAdvertiserId** | **String** | Meta: the numeric id of your Facebook Page the ads are for. |  [optional] |
|**dsaPayor** | **String** | Meta: who pays for the ads, as the EU Digital Services Act asks. |  [optional] |
|**alertEmail** | **String** | Where account alerts are emailed. |  [optional] |



