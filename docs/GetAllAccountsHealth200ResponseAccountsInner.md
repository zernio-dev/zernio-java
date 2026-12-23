

# GetAllAccountsHealth200ResponseAccountsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**accountId** | **String** |  |  [optional] |
|**platform** | **String** |  |  [optional] |
|**username** | **String** |  |  [optional] |
|**displayName** | **String** |  |  [optional] |
|**profileId** | **String** |  |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) |  |  [optional] |
|**canPost** | **Boolean** |  |  [optional] |
|**canFetchAnalytics** | **Boolean** |  |  [optional] |
|**analyticsSupported** | **Boolean** | Whether analytics is in scope for this account at all (the platform offers analytics and it was requested at connect). False means canFetchAnalytics is not a problem to fix; true with canFetchAnalytics false means analytics needs a reconnect. |  [optional] |
|**scopeAreas** | [**Map&lt;String, InnerEnum&gt;**](#Map&lt;String, InnerEnum&gt;) | Present when the account connected with &#x60;scopes&#x60; or through your own OAuth app: each permission area the platform splits, as granted, missing or not_requested. An area never requested does not make the account unhealthy. |  [optional] |
|**tokenValid** | **Boolean** |  |  [optional] |
|**tokenExpiresAt** | **OffsetDateTime** | When the stored access token expires. Zernio renews most tokens itself, so a near or past date alone does not mean the account must be reconnected: read &#x60;needsReconnect&#x60;. |  [optional] |
|**needsReconnect** | **Boolean** | True when the token is expired or revoked, permissions are missing, the account is inactive, or the platform rejected its stored credentials (the same flag the account listing reports as needsReconnection). |  [optional] |
|**issues** | **List&lt;String&gt;** |  |  [optional] |
|**ownerUserId** | **String** | User id of the profile owner, not necessarily the team member who connected the account. |  [optional] |
|**disconnectReason** | **String** | Why the connection is broken or its token refresh is failing, from the most recent current cause. Null when the connection is healthy, including when the account is unhealthy for another reason (analytics, messaging restriction, missing analytics scopes), or when no cause is stored. |  [optional] |
|**disconnectionType** | [**DisconnectionTypeEnum**](#DisconnectionTypeEnum) | intentional: deliberately disconnected by the user or by Zernio (for example a plan downgrade), not a token failure. unintentional: token expired or revoked, or an auth failure. Null when disconnectReason is null. |  [optional] |
|**unhealthySince** | **OffsetDateTime** | When the earliest current stored cause was recorded (the start of the outage); for an intentional disconnect, when it was disconnected. Null when the connection is healthy, including when the account is unhealthy for another reason (analytics, messaging restriction, missing analytics scopes), or when the time is unknown. |  [optional] |
|**providerError** | [**AuthProviderError**](AuthProviderError.md) |  |  [optional] |
|**analyticsSync** | [**GetAllAccountsHealth200ResponseAccountsInnerAnalyticsSync**](GetAllAccountsHealth200ResponseAccountsInnerAnalyticsSync.md) |  |  [optional] |
|**analyticsOff** | [**AnalyticsOff**](AnalyticsOff.md) |  |  [optional] |
|**inboundActivity** | [**InboundActivity**](InboundActivity.md) |  |  [optional] |
|**coexistenceHistorySync** | [**CoexistenceHistorySync**](CoexistenceHistorySync.md) |  |  [optional] |
|**publishingRestriction** | [**GetAllAccountsHealth200ResponseAccountsInnerPublishingRestriction**](GetAllAccountsHealth200ResponseAccountsInnerPublishingRestriction.md) |  |  [optional] |
|**messagingRestriction** | [**GetAllAccountsHealth200ResponseAccountsInnerMessagingRestriction**](GetAllAccountsHealth200ResponseAccountsInnerMessagingRestriction.md) |  |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| HEALTHY | &quot;healthy&quot; |
| WARNING | &quot;warning&quot; |
| ERROR | &quot;error&quot; |



## Enum: Map&lt;String, InnerEnum&gt;

| Name | Value |
|---- | -----|
| GRANTED | &quot;granted&quot; |
| MISSING | &quot;missing&quot; |
| NOT_REQUESTED | &quot;not_requested&quot; |



## Enum: DisconnectionTypeEnum

| Name | Value |
|---- | -----|
| INTENTIONAL | &quot;intentional&quot; |
| UNINTENTIONAL | &quot;unintentional&quot; |



