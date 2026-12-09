

# ConnectedStore


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**profileId** | **String** |  |  |
|**storeAccountId** | **String** | A Shopify, WordPress, Wix, Webflow or Google Tag Manager account connected to the profile. |  |
|**url** | **URI** | The store&#39;s public address, when it differs from the one the store reports. Required with a Google Tag Manager connection. |  [optional] |
|**tagManagerContainer** | **String** | With a Google Tag Manager connection (required there, refused with any other store): the container the tag is published in, as &#x60;accounts/{accountId}/containers/{containerId}&#x60; (&#x60;path&#x60; from the containers list). |  [optional] |
|**adAccounts** | [**List&lt;TrackingSiteAdAccountsInner&gt;**](TrackingSiteAdAccountsInner.md) | The ad accounts the new site sends its conversions to, named as &#x60;POST /v1/tracking-sites/ad-accounts/link&#x60; names them (from the ad accounts list). Each one is linked to this site only; each ad account and destination may appear once. |  [optional] |



