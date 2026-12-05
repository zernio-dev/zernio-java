

# OAuthTokenResponse


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**accessToken** | **String** | Send as Authorization: Bearer. Starts with late_at_. |  |
|**tokenType** | [**TokenTypeEnum**](#TokenTypeEnum) |  |  |
|**expiresIn** | **Integer** | Seconds until the access token expires (3600). |  |
|**refreshToken** | **String** | Starts with late_rt_. Lasts 30 days and is replaced by a new one on every refresh. |  |
|**scope** | **String** | Space-separated scopes the tokens carry. |  |



## Enum: TokenTypeEnum

| Name | Value |
|---- | -----|
| BEARER | &quot;bearer&quot; |



