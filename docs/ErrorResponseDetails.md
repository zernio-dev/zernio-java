

# ErrorResponseDetails

Additional structured context for the error (for example field-level validation errors). What it carries depends on the endpoint and platform.  **Meta ads refusals.** The ones customers hit most come back with their own `code` instead of `platform_api_error`, the field to fix in `param`, and an English `details.hint` saying how to fix it. `details.fix` ({ label, url }) links the Meta page that resolves it, when there is one.  The code is picked from Meta's numeric `code` and `error_subcode`, never from the message, so it is the same whatever language Meta wrote `error_user_msg` in. Branch on `code` and show `details.hint`.  - `ad_account_payment_required`: the ad account has no usable payment method (subcode 1815010, 1359188). - `ad_account_policy_not_accepted`: a business admin has to accept Meta's non-discrimination policy (subcode 2859002, 2859024). - `lead_ads_terms_not_accepted`: the Facebook Page has not accepted the Lead Ads terms (subcode 1815089). - `custom_audience_terms_not_accepted`: the ad account has not accepted Meta's Custom Audience terms, needed for customer list audiences; `details.fix` links its terms page (subcode 1870090). - `verified_advertiser_required`: the market requires a verified beneficiary and payer; send `regionalRegulationIdentities` (subcode 3858634, 3858636, 3858442, 3858548, 3858495). - `ad_account_unusable`: the ad account is not active, or the business is restricted from advertising (subcode 1885316, 2446325, and 2490592, 4841021 below). - `meta_security_check_required`: the login behind the connection is held at a security check (code 31). When the connection records that login, `details.heldLogin` names it (`{ kind: \"facebook_user\", facebookUserId }` or `{ kind: \"system_user\", businessId }`) and `details.hint` says who clears it. - `meta_action_blocked`: Meta temporarily blocked the Facebook user from this action (subcode 2859015). - `meta_ad_consent_required`: the Page or Instagram owner chose Meta without ads or less personalized ads (subcode 3858231, 3858412). - `instagram_account_restricted`: Meta restricted the Instagram account the ad runs as (subcode 2207070). - `insufficient_permissions`: the ad account cannot use the Instagram account, or the Facebook user has no advertiser permission on the Page (subcode 1815199, 1815202, 1885499, 1341012, and the Advertise permission case below). - `whatsapp_number_not_linked`: the WhatsApp number is no longer linked to the Page (subcode 2446880, 1487246), or the Page has no verified WhatsApp Business number (subcode 2446125, also returned when pausing an existing click-to-WhatsApp ad; pause its ad set instead). - `invalid_targeting`: Meta refused the audience or a placement (subcode 1487079, 1870247, 2909035, 1870189, 1870188, 1487756, 1487843, 2490562). - `post_not_boostable`: Meta does not allow the post to be promoted (subcode 2446187, 2875030, 1487472). - `budget_too_low`: the budget or the campaign spend cap is below Meta's minimum, which `platformError.error_user_msg` states (subcode 1885272, and 2446307 on `platformSpecificData.spendCap`). - `invalid_field_value` on `imageUrl`: Meta could not download an image of the ad, which `platformError.error_user_msg` names; send a public https URL that serves the image without a login or redirect (subcode 3858258). - `invalid_field_value` on `startDate`: an ad set that already started cannot change its start time (subcode 1487057). - `invalid_field_value` on `platformSpecificData`: a published ad set cannot change its pixel, conversion event or optimization; create a new ad set with `POST /v1/ads/ad-sets` (subcode 3260011). - `invalid_field_value` on `callToAction`: the button is not allowed for the objective in a dynamic creative ad set (subcode 1885396). - `meta_object_not_accessible`: Meta cannot load an object the request names (wrong ID, deleted, or no access); `platformError.message` names the ID (subcode 33, on ads routes only).  Meta's own error stays in the message and in `platformError`.  **Private replies.** The private-reply endpoint adds:  - `privateReplyConsumed` on a 400: the comment's single reply is already spent. - `privateReplyOutcome: \"unknown\"` on a 502: Meta answered a server error and the reply may have been delivered. - `privateReplyOutcome: \"not_sent\"` on a 429: Instagram's rate limit refused the reply, so retry later.  **Google quota 429.** On a Google Ads or YouTube Analytics 429, `quotaExhausted: true` marks the failure as Google's own quota, not a Zernio rate limit, so you can keep calling other platforms instead of backing off everywhere. When Google names the scope, `quotaScope` is also set:  - `DEVELOPER`: the shared budget (the developer token for Google Ads, the Google Cloud project for YouTube Analytics). Every account on Zernio is affected and there is nothing to change on your side. - `ACCOUNT`: your own ad account (Google Ads only).  A Meta 429 carries neither field.  **Zernio Google Ads burst-limit 429.** Carries `budgetScope` instead, never `quotaExhausted`. These are Zernio's own limits, applied before the call reaches Google, and both clear within a minute. They are separate axes from `quotaScope`, not the same pool named twice.  - `account`: the limit of 15 requests per minute per connected Google Ads account. - `user`: the ceiling of 120 requests per minute per Zernio user across all their Google Ads accounts.  **Failed Meta ad create** (`POST /v1/ads/create`, `POST /v1/ads/boost`, `POST /v1/ads/ctwa`). Carries `stage` (where it failed), `adAccountId` (on which ad account) and `createdObjects` (every object this request had already created, with what cleanup did to it).  - `left_behind` objects still exist on the ad account (Meta refused the delete, typically on a held account, or the delete hit a network error). Delete them yourself or reuse them. - `unconfirmedWrite` is set when Meta answered a create with a 5xx or a non-JSON body, or dropped the connection, and Zernio could not confirm whether the object exists. Check that parent before creating it again.  **Ineligible ad account: 422 `ad_account_unusable`.** When Meta refuses a write because the ad account's status is ineligible to manage ads (Meta subcode 2490592 or 4841021, on the write itself or on a cleanup delete), any Meta ads write answers it.  That covers create, boost, CTWA, campaign / ad set / ad updates and status changes.  The message names the ad account when known, links Meta's fix (https://www.facebook.com/business/help/422289316306981), lists the objects left behind and ends with Meta's original error, which also stays verbatim in `platformError`.  Meta often reports the first failure under an unrelated code (e.g. 1487194 on the creative), so branch on `code`, not on `platformError`.  **Missing Advertise permission: 403 `insufficient_permissions`.** When the Facebook user behind the connection's token lacks the Advertise permission on the ad account, any Meta ads write answers it.  Triggers: Meta subcode 2490585, 2490591 or 4841020 on the write, or a code 200 refusal such as 1487194 whose cleanup deletes Meta refused with 2490591 or 4841020.  Meta may still accept the campaign and ad set and refuse only the ad. The message names the ad account, asks for the Advertise or Manage permission on it (or a token granted `ads_management`, by reconnecting) and lists the objects left behind.  It ends with Meta's `error_user_title`, `error_user_msg` and subcode; the raw error stays in `platformError`. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**stage** | [**StageEnum**](#StageEnum) | Meta ad create failures only. The step that failed:  - &#x60;media&#x60;: image/video download or upload. - &#x60;campaign&#x60; - &#x60;adset&#x60; - &#x60;creative&#x60; - &#x60;ad&#x60;: the ad POST itself, where Meta&#39;s code 31 / 3858385 hold and 100 / 1359188 payment rejections land. - &#x60;activation&#x60;: switching the created objects on. No longer returned: a refused switch to ACTIVE now answers 201 with an &#x60;activation_failed:&#x60; warning and the objects kept PAUSED. - &#x60;other&#x60;: a read or check before any write.  |  [optional] |
|**adAccountId** | **String** | Meta ad create failures only. The ad account the request wrote to (&#x60;act_...&#x60;). |  [optional] |
|**createdObjects** | [**List&lt;ErrorResponseDetailsCreatedObjectsInner&gt;**](ErrorResponseDetailsCreatedObjectsInner.md) | Meta ad create failures only. Every object this request created before failing, in creation order. Objects you referenced (an existing campaign, ad set, creative or video) are never listed and never deleted. |  [optional] |
|**unconfirmedWrite** | [**ErrorResponseDetailsUnconfirmedWrite**](ErrorResponseDetailsUnconfirmedWrite.md) |  |  [optional] |
|**quotaExhausted** | **Boolean** | Google Ads and YouTube Analytics 429 only. True when the upstream Google quota is spent rather than a Zernio limit. |  [optional] |
|**quotaScope** | [**QuotaScopeEnum**](#QuotaScopeEnum) | Google Ads and YouTube Analytics 429 only, when the scope is known. DEVELOPER is the shared budget (the developer token for Google Ads, the Google Cloud project for YouTube Analytics); ACCOUNT is your ad account (Google Ads only). |  [optional] |
|**budgetScope** | [**BudgetScopeEnum**](#BudgetScopeEnum) | Zernio Google Ads burst-limit 429 only (never set alongside &#x60;quotaExhausted&#x60;). &#x60;account&#x60; is the limit of 15 requests per minute per connected Google Ads account; &#x60;user&#x60; is the ceiling of 120 requests per minute per Zernio user across all their Google Ads accounts. Both clear within a minute. |  [optional] |



## Enum: StageEnum

| Name | Value |
|---- | -----|
| MEDIA | &quot;media&quot; |
| CAMPAIGN | &quot;campaign&quot; |
| ADSET | &quot;adset&quot; |
| CREATIVE | &quot;creative&quot; |
| AD | &quot;ad&quot; |
| ACTIVATION | &quot;activation&quot; |
| OTHER | &quot;other&quot; |



## Enum: QuotaScopeEnum

| Name | Value |
|---- | -----|
| DEVELOPER | &quot;DEVELOPER&quot; |
| ACCOUNT | &quot;ACCOUNT&quot; |



## Enum: BudgetScopeEnum

| Name | Value |
|---- | -----|
| ACCOUNT | &quot;account&quot; |
| USER | &quot;user&quot; |



