

# ExchangeOAuthTokenRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**grantType** | [**GrantTypeEnum**](#GrantTypeEnum) |  |  |
|**clientId** | **String** |  |  |
|**clientSecret** | **String** | Confidential clients using client_secret_post. |  [optional] |
|**code** | **String** | authorization_code only. |  [optional] |
|**redirectUri** | **String** | authorization_code only. Must equal the one sent to /oauth/authorize. |  [optional] |
|**codeVerifier** | **String** | authorization_code only. The PKCE verifier whose S256 hash was the code_challenge. |  [optional] |
|**refreshToken** | **String** | refresh_token only. |  [optional] |
|**scope** | **String** | refresh_token only. A subset of the granted scope. |  [optional] |
|**resource** | **String** | Optional RFC 8707 resource indicator. Must match the one sent to /oauth/authorize, if any. |  [optional] |



## Enum: GrantTypeEnum

| Name | Value |
|---- | -----|
| AUTHORIZATION_CODE | &quot;authorization_code&quot; |
| REFRESH_TOKEN | &quot;refresh_token&quot; |



