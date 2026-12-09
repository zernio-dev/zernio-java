

# OAuthClientRegistration


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**clientId** | **String** | Starts with late_cid_. |  |
|**clientName** | **String** |  |  |
|**clientSecret** | **String** | Shown once. Enforced at the token and revocation endpoints when token_endpoint_auth_method is client_secret_post or client_secret_basic. For a public client (none) it is returned for compatibility and never checked: do not rely on it. |  |
|**clientIdIssuedAt** | **Integer** | Unix seconds. |  |
|**clientSecretExpiresAt** | **Integer** | 0 (never expires). |  |
|**redirectUris** | **List&lt;URI&gt;** |  |  |
|**grantTypes** | [**List&lt;GrantTypesEnum&gt;**](#List&lt;GrantTypesEnum&gt;) |  |  |
|**responseTypes** | [**List&lt;ResponseTypesEnum&gt;**](#List&lt;ResponseTypesEnum&gt;) |  |  |
|**tokenEndpointAuthMethod** | [**TokenEndpointAuthMethodEnum**](#TokenEndpointAuthMethodEnum) |  |  |
|**scope** | **String** | Space-separated scopes the client may request. |  |
|**logoUri** | **URI** | Present when the logo was kept (see the request field). |  [optional] |
|**registrationAccessToken** | **String** | Shown once. Authenticates DELETE on registration_client_uri (RFC 7592). Absent on a shared client. |  [optional] |
|**registrationClientUri** | **URI** | https://zernio.com/api/oauth/register/{client_id}. Absent on a shared client. |  [optional] |



## Enum: List&lt;GrantTypesEnum&gt;

| Name | Value |
|---- | -----|
| AUTHORIZATION_CODE | &quot;authorization_code&quot; |
| REFRESH_TOKEN | &quot;refresh_token&quot; |



## Enum: List&lt;ResponseTypesEnum&gt;

| Name | Value |
|---- | -----|
| CODE | &quot;code&quot; |



## Enum: TokenEndpointAuthMethodEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| CLIENT_SECRET_POST | &quot;client_secret_post&quot; |
| CLIENT_SECRET_BASIC | &quot;client_secret_basic&quot; |



