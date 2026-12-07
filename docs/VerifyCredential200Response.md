

# VerifyCredential200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**valid** | **Boolean** |  |  [optional] |
|**userId** | **String** |  |  [optional] |
|**name** | **String** | Display name of the credential&#39;s owner. |  [optional] |
|**email** | **String** | Email of the credential&#39;s owner. Null for an OAuth token whose grant lacks the email scope, unless the user approved it before 16 December 2026. Use GET /api/oauth/userinfo with the email scope to read it. |  [optional] |
|**authType** | [**AuthTypeEnum**](#AuthTypeEnum) |  |  [optional] |
|**scope** | **String** | Granted OAuth scopes, space-separated. Null for API keys. |  [optional] |
|**audience** | **String** | Resource the OAuth token was issued for (RFC 8707), for example https://mcp.zernio.com/mcp. Null for API keys and for tokens issued without one. |  [optional] |
|**clientId** | **String** | OAuth client the token was issued to (its client_id). Null for API keys. |  [optional] |
|**workspaceId** | **String** | The workspace the credential acts in: for an OAuth token, the one the user picked on the consent screen. Key your stored connection on userId and workspaceId. Null for a credential of an account with no workspace yet. |  [optional] |



## Enum: AuthTypeEnum

| Name | Value |
|---- | -----|
| API_KEY | &quot;api_key&quot; |
| OAUTH | &quot;oauth&quot; |
| SESSION | &quot;session&quot; |



