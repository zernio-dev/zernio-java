

# RevokeOAuthTokenRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**token** | **String** |  |  |
|**tokenTypeHint** | [**TokenTypeHintEnum**](#TokenTypeHintEnum) | Accepted and ignored. |  [optional] |
|**clientId** | **String** |  |  |
|**clientSecret** | **String** | Confidential clients using client_secret_post. |  [optional] |



## Enum: TokenTypeHintEnum

| Name | Value |
|---- | -----|
| ACCESS_TOKEN | &quot;access_token&quot; |
| REFRESH_TOKEN | &quot;refresh_token&quot; |



