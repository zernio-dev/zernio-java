

# ConnectWhopAdsCredentials200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**accountId** | **String** | The Zernio account id (platform &#x60;whopads&#x60;) to use as &#x60;{accountId}&#x60; on the tracking-tags routes. |  [optional] |
|**whopAccountId** | **String** | The Whop account id (&#x60;biz_...&#x60;), which is also the tracking tag id. |  [optional] |
|**accountName** | **String** |  |  [optional] |
|**salesWebhookRegistered** | **Boolean** | Whether Zernio registered its sales webhook on the account. False when the key lacks the developer:manage_webhook permission: the pixel works and sales are not counted. |  [optional] |
|**redirectUrl** | **String** |  |  [optional] |



