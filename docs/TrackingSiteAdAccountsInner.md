

# TrackingSiteAdAccountsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**accountId** | **String** | The connected ad platform account (&#x60;accountId&#x60; from the ad accounts list). |  |
|**adAccountId** | **String** | &#x60;adAccountId&#x60; from the ad accounts list (null where it is null there). |  |
|**destinationId** | **String** | One of the ad account&#39;s &#x60;destinations&#x60;. Left out: its purchase destination, else one Zernio creates. |  [optional] |
|**eventNames** | **List&lt;String&gt;** | Event names to forward; null or left out forwards every event. |  [optional] |



