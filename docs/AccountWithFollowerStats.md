

# AccountWithFollowerStats


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  |
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  |
|**profileId** | [**SocialAccountProfileId**](SocialAccountProfileId.md) |  |  |
|**username** | **String** |  |  [optional] |
|**displayName** | **String** |  |  [optional] |
|**capabilities** | [**EmailCapabilities**](EmailCapabilities.md) |  |  [optional] |
|**platformUserId** | **String** | The account&#39;s id on its platform, as the platform reports it to Zernio. Stable across reconnects, so use it to match an account against your own records.  - **Instagram Login accounts:** the app-scoped user id (the professional account id is in &#x60;metadata.instagramScopedId&#x60;). - **Instagram via Facebook Login:** the professional account id (&#x60;17841...&#x60;). - **TikTok:** the open_id of Zernio&#39;s TikTok app, which differs from the open_id any other app sees for the same user. - **Google Business Profile:** &#x60;&lt;googleUserId&gt;:location:&lt;locationId&gt;&#x60;, the Google user that connected it and the selected location. The location part is empty until a location is selected.  Either value can be passed back as &#x60;expectedPlatformUserId&#x60; on GET /v1/connect/{platform}.  |  [optional] |
|**scopeAreas** | **List&lt;String&gt;** | The permission areas the connect requested: the &#x60;scopes&#x60; of GET /v1/connect/{platform}, or your OAuth app&#39;s areas. Null when the connect requested every area. |  [optional] |
|**oauthAppId** | **String** | The id of your own OAuth app this account connected through (see /v1/connect/oauth-apps); null when it uses Zernio&#39;s app. |  [optional] |
|**tiktokAccountType** | [**TiktokAccountTypeEnum**](#TiktokAccountTypeEnum) | TikTok accounts only. The account type TikTok reported when the account was connected.  - &#x60;personal&#x60;: TikTok reported a personal account. Business Messaging needs Advanced Access (the account linked to TikTok for Business or a Business Center) or a Verified Business Account, so sends usually fail with 400 &#x60;PLATFORM_LIMITATION&#x60;. The send still goes to TikTok, which decides. - &#x60;business&#x60;: TikTok reported a Business Account. That alone does not open messaging: it also needs Advanced Access or a Verified Business Account, the messaging scopes granted and TikTok&#39;s regional availability. - &#x60;unknown&#x60;: accounts connected before this was captured, or whose grant left out the account-type scope.  |  [optional] |
|**profilePicture** | **String** | URL to the account&#39;s profile picture on the platform. May be null if the platform does not provide one. |  [optional] |
|**profileUrl** | **String** | Full profile URL for the connected account on its platform. |  [optional] |
|**isActive** | **Boolean** |  |  |
|**needsReconnection** | **Boolean** | The platform definitively reported the stored OAuth token as dead. While true, GET /v1/connect/{platform}/ads returns a fresh authUrl (implicit force&#x3D;true) instead of alreadyConnected, so re-running the connect flow recovers the account. Cleared automatically when the account is re-authorized.  |  [optional] |
|**followersCount** | **BigDecimal** | Follower count (only included if user has analytics access) |  [optional] |
|**followersLastUpdated** | **OffsetDateTime** | Last time follower count was updated (only included if user has analytics access) |  [optional] |
|**parentAccountId** | **String** | Reference to the parent posting SocialAccount. Set for ads accounts that share or derive from a posting account&#39;s OAuth token. null for standalone ads (Google Ads) and all posting accounts. Meta ads business-login accounts also have no parent.  |  [optional] |
|**enabled** | **Boolean** | Whether the user explicitly activated this account. false means the account was created as a side effect (e.g., a posting account auto-created when the user connected ads first).  - GET /v1/accounts still returns such accounts unless &#x60;excludeHidden&#x3D;true&#x60; is passed. - They cannot be posted to (&#x60;ACCOUNT_NOT_ENABLED_FOR_POSTING&#x60;) and are not billed as connected accounts. - On an ads account (&#x60;metaads&#x60;, &#x60;googleads&#x60;, ...) the value does not hide the connection: ads accounts are listed whatever their &#x60;enabled&#x60; value and keep working for ads.  |  [optional] |
|**metaAdsSyncEnabled** | **Boolean** | Facebook accounts only (absent on every other platform). Whether this Facebook account syncs the Meta ads of the ad accounts it reaches, the way a &#x60;metaads&#x60; connection does.  Off by default; set it with &#x60;PUT /v1/accounts/{accountId}&#x60;. Synced active ads count on the managed ads meter like ads from a Meta Ads connection.  |  [optional] |
|**managedByZernio** | **Boolean** | Present (always &#x60;true&#x60;) only on a &#x60;metaads&#x60; or &#x60;googleads&#x60; account opened with &#x60;POST /v1/connect/{platform}/zernio-managed&#x60;: an ad account by Zernio, paid from your Zernio balance. It works with every &#x60;/v1/ads&#x60; endpoint, cannot be reconnected, and is not counted as a connected account on your plan. Absent on every other account.  |  [optional] |
|**rateLimitedUntil** | **OffsetDateTime** | End of the account&#39;s publishing cooldown. Compare it with the current time: a value in the past means the cooldown has ended (the field is cleared on the next successful publish); null means no cooldown since the last successful publish.  **When it starts.** A post to the account fails with &#x60;errorCategory&#x60; &#x60;user_abuse&#x60; (spam, abuse or rate-limit errors), or 10 or more posts to it fail within an hour with &#x60;user_content&#x60;, &#x60;platform_error&#x60;, &#x60;platform_rate_limit&#x60; or &#x60;unknown&#x60;.  **How long.** It doubles with each start inside a 24-hour window that opens at the first one (10, 20, 40, 80 minutes and so on, capped at 24 hours).  On a YouTube account with a recorded successful upload, it instead runs until 24 hours after that upload, or 1 hour when that upload is older than 24 hours.  **Effect.** While it is in the future, POST /v1/posts (drafts excepted) and POST /v1/posts/{postId}/retry return 429 for this account. When it starts, this account&#39;s pending targets on posts scheduled before the cooldown ends are failed.  |  [optional] |
|**metadata** | **Object** | Platform-specific metadata. Fields vary by platform.  **WhatsApp accounts:**  - qualityRating: phone number quality rating from Meta (GREEN, YELLOW, RED, or UNKNOWN). - nameStatus: display name review status (APPROVED, PENDING_REVIEW, DECLINED, or NONE). A declined or pending name does not by itself block sending; sendability is reported separately via health_status (can_send_message). - messagingLimitTier: maximum unique business-initiated conversations per 24h rolling window (TIER_250, TIER_2K, TIER_10K, TIER_100K, TIER_UNLIMITED, UNTIERED, or the legacy TIER_1K). Leaving TIER_250 requires a Meta scaling path, such as business verification, and Meta&#39;s approval. From TIER_2K up, Meta may raise it automatically. - verifiedName: Meta-verified business display name. - displayPhoneNumber: formatted phone number (e.g., \&quot;+1 555-123-4567\&quot;). - wabaId: WhatsApp Business Account ID. - phoneNumberId: Meta phone number ID.  **Meta ads business-login accounts:**  - tokenType: system-user. - businessId: the owning Business Manager ID when there is one owner; null for multiple owners. - businessIds: owning Business Manager IDs discovered from granted ad accounts. - grantedAdAccountIds: ad-account IDs granted to the token. - adAccountBusinesses: map from ad-account ID to its owning business ID or null. - availablePages: granted Page IDs and names. No Page tokens are exposed. - selectedPageId: the Page selected for creatives and lead forms, or null. - scopedAdAccountIds: existing sync scope preserved on reconnect.  Non-expiring tokens have no tokenExpiresAt field. Parent posting reconnects do not replace this token.  **Facebook Page accounts:** userProfile names the Facebook user who last connected or reconnected the Page.  - userProfile.id: that user&#39;s Facebook ID. - userProfile.displayName: that user&#39;s Facebook name, as recorded at connect. Absent when none was recorded.  **LinkedIn accounts:** profileData carries profile details refreshed on each daily snapshot.  - profileData.bio: the member&#39;s headline (personal accounts) or the organization description (organization accounts). null when not set. - profileData.extraData.vanityName: the member&#39;s profile slug, the /in/{vanityName} segment of profileUrl. Personal accounts only; an organization&#39;s slug is in metadata.organizationInfo.vanityName.  **Instagram accounts:**  - loginMethod: \&quot;facebook_login\&quot; when connected through Facebook Login; absent for Instagram Login. On facebook_login accounts, comment reads leave hidden comments out entirely instead of returning them with isHidden true. - instagramScopedId: the Instagram professional account id (&#x60;17841...&#x60;). On Instagram Login accounts it is the same whichever app connected the account, while platformUserId is app-scoped. Facebook Login accounts hold this id as platformUserId.  **LINE accounts:** channelId, basicId (also in username) and webhookUrl.  **WeChat accounts:** appId (also in username and platformUserId).  **X (Twitter) accounts:**  - profileData.extraData.isPremium: whether X reports a paid subscription (Basic, Premium, Premium+, or a blue verified badge), which raises the post length limit from 280 to 25,000 characters. Read live at connect and reconnect, refreshed by the daily follower snapshot. - Because X intermittently reports no subscription for subscribed accounts, a cancellation is stored on the fourth consecutive daily snapshot reporting it (about four days). Accounts connected before the extraData layout carry the flag at profileData.isPremium.  |  [optional] |
|**currentFollowers** | **BigDecimal** | Current follower count |  [optional] |
|**lastUpdated** | **OffsetDateTime** |  |  [optional] |
|**growth** | **BigDecimal** | Follower change over period |  [optional] |
|**growthPercentage** | **BigDecimal** | Percentage growth |  [optional] |
|**dataPoints** | **BigDecimal** | Number of historical snapshots |  [optional] |
|**accountStats** | [**AccountWithFollowerStatsAllOfAccountStats**](AccountWithFollowerStatsAllOfAccountStats.md) |  |  [optional] |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| TIKTOK | &quot;tiktok&quot; |
| INSTAGRAM | &quot;instagram&quot; |
| FACEBOOK | &quot;facebook&quot; |
| YOUTUBE | &quot;youtube&quot; |
| LINKEDIN | &quot;linkedin&quot; |
| TWITTER | &quot;twitter&quot; |
| THREADS | &quot;threads&quot; |
| PINTEREST | &quot;pinterest&quot; |
| REDDIT | &quot;reddit&quot; |
| BLUESKY | &quot;bluesky&quot; |
| GOOGLEBUSINESS | &quot;googlebusiness&quot; |
| GOOGLECHAT | &quot;googlechat&quot; |
| TELEGRAM | &quot;telegram&quot; |
| SNAPCHAT | &quot;snapchat&quot; |
| DISCORD | &quot;discord&quot; |
| SLACK | &quot;slack&quot; |
| WHATSAPP | &quot;whatsapp&quot; |
| SHOPIFY | &quot;shopify&quot; |
| WORDPRESS | &quot;wordpress&quot; |
| WIX | &quot;wix&quot; |
| LINKEDINADS | &quot;linkedinads&quot; |
| METAADS | &quot;metaads&quot; |
| PINTERESTADS | &quot;pinterestads&quot; |
| TIKTOKADS | &quot;tiktokads&quot; |
| XADS | &quot;xads&quot; |
| GOOGLEADS | &quot;googleads&quot; |
| OPENAIADS | &quot;openaiads&quot; |
| REDDITADS | &quot;redditads&quot; |
| DV360ADS | &quot;dv360ads&quot; |
| SMS | &quot;sms&quot; |
| PHONE | &quot;phone&quot; |
| RCS | &quot;rcs&quot; |
| WHOPADS | &quot;whopads&quot; |
| APPLOVINADS | &quot;applovinads&quot; |
| SNAPCHATADS | &quot;snapchatads&quot; |
| TABOOLAADS | &quot;taboolaads&quot; |
| OUTBRAINADS | &quot;outbrainads&quot; |
| CRITEOADS | &quot;criteoads&quot; |
| SPOTIFYADS | &quot;spotifyads&quot; |
| QUORAADS | &quot;quoraads&quot; |
| NEXTDOORADS | &quot;nextdoorads&quot; |
| ADROLLADS | &quot;adrollads&quot; |
| KLAVIYO | &quot;klaviyo&quot; |
| ATTENTIVE | &quot;attentive&quot; |
| MAILCHIMP | &quot;mailchimp&quot; |
| KIT | &quot;kit&quot; |
| CUSTOMENDPOINT | &quot;customendpoint&quot; |
| IMPACT | &quot;impact&quot; |
| AWIN | &quot;awin&quot; |
| GOOGLE | &quot;google&quot; |
| MICROSOFT | &quot;microsoft&quot; |
| IMAP | &quot;imap&quot; |
| HUBSPOT | &quot;hubspot&quot; |
| SALESFORCE | &quot;salesforce&quot; |
| WEBFLOW | &quot;webflow&quot; |
| WEBHOOK | &quot;webhook&quot; |
| GOOGLEANALYTICS | &quot;googleanalytics&quot; |
| IMESSAGE | &quot;imessage&quot; |
| TIKTOKSHOP | &quot;tiktokshop&quot; |
| MICROSOFTADS | &quot;microsoftads&quot; |
| LINE | &quot;line&quot; |
| WECHAT | &quot;wechat&quot; |
| GOOGLETAGMANAGER | &quot;googletagmanager&quot; |
| STRIPE | &quot;stripe&quot; |
| PADDLE | &quot;paddle&quot; |
| CHARGEBEE | &quot;chargebee&quot; |
| REVENUECAT | &quot;revenuecat&quot; |
| GOOGLESEARCHCONSOLE | &quot;googlesearchconsole&quot; |
| CAMPAIGNMANAGER360 | &quot;campaignmanager360&quot; |
| TRADEDESKADS | &quot;tradedeskads&quot; |
| TRADEDESKDSP | &quot;tradedeskdsp&quot; |
| APPLEADS | &quot;appleads&quot; |
| AMAZONADS | &quot;amazonads&quot; |
| GOHIGHLEVEL | &quot;gohighlevel&quot; |



## Enum: TiktokAccountTypeEnum

| Name | Value |
|---- | -----|
| BUSINESS | &quot;business&quot; |
| PERSONAL | &quot;personal&quot; |
| UNKNOWN | &quot;unknown&quot; |



