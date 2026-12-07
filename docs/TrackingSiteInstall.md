

# TrackingSiteInstall


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**method** | [**MethodEnum**](#MethodEnum) | How the tag is installed. &#x60;snippet&#x60; means you paste it; &#x60;googletagmanager&#x60; means it is published in a Google Tag Manager container. |  [optional] |
|**storeAccountId** | **String** |  |  [optional] |
|**tagManagerContainer** | **String** | The Google Tag Manager container the tag is published in (&#x60;accounts/{id}/containers/{id}&#x60;), when installed through Tag Manager. |  [optional] |
|**snippet** | **String** | The script tag to paste, already pointing at the custom subdomain once it is active. |  [optional] |



## Enum: MethodEnum

| Name | Value |
|---- | -----|
| SHOPIFY | &quot;shopify&quot; |
| WORDPRESS | &quot;wordpress&quot; |
| WIX | &quot;wix&quot; |
| WEBFLOW | &quot;webflow&quot; |
| GOOGLETAGMANAGER | &quot;googletagmanager&quot; |
| SNIPPET | &quot;snippet&quot; |



