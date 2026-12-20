

# ApiKey


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**keyPreview** | **String** |  |  [optional] |
|**expiresAt** | **OffsetDateTime** |  |  [optional] |
|**createdAt** | **OffsetDateTime** |  |  [optional] |
|**key** | **String** | Returned only once, on creation |  [optional] |
|**scope** | [**ScopeEnum**](#ScopeEnum) | &#39;full&#39; grants access to all profiles, &#39;profiles&#39; restricts to specific profiles |  [optional] |
|**profileIds** | [**List&lt;ApiKeyProfileIdsInner&gt;**](ApiKeyProfileIdsInner.md) | Profiles this key can access (populated with name and color). Only present when scope is &#39;profiles&#39;. |  [optional] |
|**canCreateProfiles** | **Boolean** | Additional creation permission for keys limited to selected profiles. Full-access keys do not need this permission. |  [optional] |
|**deletedProfileCount** | **Integer** | Listed keys only. How many of the profiles this key is limited to were deleted: they are left out of profileIds but still limit the key, so a key with scope &#39;profiles&#39; and an empty profileIds reaches no profile. |  [optional] |
|**permission** | [**PermissionEnum**](#PermissionEnum) | &#39;read-write&#39; allows all operations, &#39;read&#39; restricts to GET requests only |  [optional] |
|**disabledResourceGroups** | [**List&lt;DisabledResourceGroupsEnum&gt;**](#List&lt;DisabledResourceGroupsEnum&gt;) | Resource groups this key can NOT access (opt-out denylist). Absent or empty means legacy full access. Each operation&#39;s group is published as x-resource-group.  A key with any group disabled is a restricted key (zrk_ prefix) and can never manage API keys, invites, or member identity.  With &#39;messages&#39; disabled, the key cannot read or send direct messages through any API surface. It also cannot create or edit a webhook subscription broader than itself: no subscribing to, test-firing, redelivering, or reading delivery logs for message events.  Subscriptions created earlier, from the dashboard, or with a full-access key keep delivering whatever their own &#x60;disabledResourceGroups&#x60; allows. To restrict an existing integration end to end, restrict the subscription too.  OAuth connector tokens (AI assistants and MCP clients) resolve against the same registry, but their groups are not settable yet: treat an authorized connector as full access.  |  [optional] |
|**createdBy** | [**ApiKeyCreatedBy**](ApiKeyCreatedBy.md) |  |  [optional] |
|**isActive** | **Boolean** | Whether the key can currently authenticate requests. |  [optional] |
|**revokedReason** | [**RevokedReasonEnum**](#RevokedReasonEnum) | Why the key was revoked, or null if not revoked. |  [optional] |
|**revokedAt** | **OffsetDateTime** | Timestamp when the key was revoked, or null if not revoked. |  [optional] |
|**revokedBy** | [**ApiKeyRevokedBy**](ApiKeyRevokedBy.md) |  |  [optional] |



## Enum: ScopeEnum

| Name | Value |
|---- | -----|
| FULL | &quot;full&quot; |
| PROFILES | &quot;profiles&quot; |



## Enum: PermissionEnum

| Name | Value |
|---- | -----|
| READ_WRITE | &quot;read-write&quot; |
| READ | &quot;read&quot; |



## Enum: List&lt;DisabledResourceGroupsEnum&gt;

| Name | Value |
|---- | -----|
| PUBLISHING | &quot;publishing&quot; |
| ENGAGEMENT | &quot;engagement&quot; |
| MESSAGES | &quot;messages&quot; |
| CONTACTS | &quot;contacts&quot; |
| ANALYTICS | &quot;analytics&quot; |
| ADS | &quot;ads&quot; |
| TELEPHONY | &quot;telephony&quot; |
| ACCOUNTS | &quot;accounts&quot; |
| BILLING | &quot;billing&quot; |
| WEBHOOKS | &quot;webhooks&quot; |
| COMMERCE | &quot;commerce&quot; |
| CREATOR_CAMPAIGNS | &quot;creator_campaigns&quot; |
| MONEY | &quot;money&quot; |
| CALENDAR | &quot;calendar&quot; |
| FILES | &quot;files&quot; |



## Enum: RevokedReasonEnum

| Name | Value |
|---- | -----|
| USER | &quot;user&quot; |
| LEFT | &quot;left&quot; |
| REMOVED | &quot;removed&quot; |
| ADMIN | &quot;admin&quot; |
| SECURITY | &quot;security&quot; |



