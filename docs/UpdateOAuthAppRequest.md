

# UpdateOAuthAppRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**label** | **String** |  |  [optional] |
|**clientSecret** | **String** |  |  [optional] |
|**metaAppId** | **String** | Instagram only: the numeric ID of the Meta app your Instagram app lives in. Zernio uses it with &#x60;metaAppSecret&#x60; to register the webhook. Send both or neither. |  [optional] |
|**metaAppSecret** | **String** | Instagram only: the secret of that Meta app. Never returned. |  [optional] |
|**slackSigningSecret** | **String** | Slack only: saves or replaces the signing secret from the app&#39;s Basic Information page; any other platform is a 400. |  [optional] |
|**scopeAreas** | [**List&lt;ScopeAreasEnum&gt;**](#List&lt;ScopeAreasEnum&gt;) | Replaces the areas new connects request. Accounts already connected keep what they were granted until they reconnect. |  [optional] |
|**callbackOnConnectDomain** | **Boolean** | Move the OAuth callback to your active connect domain (true) or back to zernio.com (false). Allow the new &#x60;redirectUri&#x60; in your app&#39;s settings first, or connects fail. |  [optional] |



## Enum: List&lt;ScopeAreasEnum&gt;

| Name | Value |
|---- | -----|
| POSTING | &quot;posting&quot; |
| ANALYTICS | &quot;analytics&quot; |
| COMMENTS | &quot;comments&quot; |
| MESSAGING | &quot;messaging&quot; |



