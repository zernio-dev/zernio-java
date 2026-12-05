

# RegisterOAuthClientRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**clientName** | **String** | Shown on the consent screen and in Connected apps. Cut to 200 characters. |  |
|**redirectUris** | **List&lt;URI&gt;** |  |  |
|**tokenEndpointAuthMethod** | [**TokenEndpointAuthMethodEnum**](#TokenEndpointAuthMethodEnum) |  |  [optional] |
|**grantTypes** | [**List&lt;GrantTypesEnum&gt;**](#List&lt;GrantTypesEnum&gt;) | Unknown values are ignored. Default [authorization_code]; refresh works either way. |  [optional] |
|**responseTypes** | [**List&lt;ResponseTypesEnum&gt;**](#List&lt;ResponseTypesEnum&gt;) |  |  [optional] |
|**scope** | **String** | Space-separated scopes. Unknown scopes are refused. |  [optional] |
|**logoUri** | **URI** |  |  [optional] |



## Enum: TokenEndpointAuthMethodEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| CLIENT_SECRET_POST | &quot;client_secret_post&quot; |
| CLIENT_SECRET_BASIC | &quot;client_secret_basic&quot; |



## Enum: List&lt;GrantTypesEnum&gt;

| Name | Value |
|---- | -----|
| AUTHORIZATION_CODE | &quot;authorization_code&quot; |
| REFRESH_TOKEN | &quot;refresh_token&quot; |



## Enum: List&lt;ResponseTypesEnum&gt;

| Name | Value |
|---- | -----|
| CODE | &quot;code&quot; |



