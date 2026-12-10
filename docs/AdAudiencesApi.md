# AdAudiencesApi

All URIs are relative to *https://zernio.com/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**addUsersToAdAudience**](AdAudiencesApi.md#addUsersToAdAudience) | **POST** /v1/ads/audiences/{audienceId}/users | Add users to audience |
| [**addUsersToAdAudienceWithHttpInfo**](AdAudiencesApi.md#addUsersToAdAudienceWithHttpInfo) | **POST** /v1/ads/audiences/{audienceId}/users | Add users to audience |
| [**createAdAudience**](AdAudiencesApi.md#createAdAudience) | **POST** /v1/ads/audiences | Create custom audience |
| [**createAdAudienceWithHttpInfo**](AdAudiencesApi.md#createAdAudienceWithHttpInfo) | **POST** /v1/ads/audiences | Create custom audience |
| [**deleteAdAudience**](AdAudiencesApi.md#deleteAdAudience) | **DELETE** /v1/ads/audiences/{audienceId} | Delete custom audience |
| [**deleteAdAudienceWithHttpInfo**](AdAudiencesApi.md#deleteAdAudienceWithHttpInfo) | **DELETE** /v1/ads/audiences/{audienceId} | Delete custom audience |
| [**getAdAudience**](AdAudiencesApi.md#getAdAudience) | **GET** /v1/ads/audiences/{audienceId} | Get audience details |
| [**getAdAudienceWithHttpInfo**](AdAudiencesApi.md#getAdAudienceWithHttpInfo) | **GET** /v1/ads/audiences/{audienceId} | Get audience details |
| [**getMetaSavedAudience**](AdAudiencesApi.md#getMetaSavedAudience) | **GET** /v1/ads/saved-audiences/{savedAudienceId} | Read a Meta saved audience |
| [**getMetaSavedAudienceWithHttpInfo**](AdAudiencesApi.md#getMetaSavedAudienceWithHttpInfo) | **GET** /v1/ads/saved-audiences/{savedAudienceId} | Read a Meta saved audience |
| [**listAdAudiences**](AdAudiencesApi.md#listAdAudiences) | **GET** /v1/ads/audiences | List custom audiences |
| [**listAdAudiencesWithHttpInfo**](AdAudiencesApi.md#listAdAudiencesWithHttpInfo) | **GET** /v1/ads/audiences | List custom audiences |
| [**listMetaSavedAudiences**](AdAudiencesApi.md#listMetaSavedAudiences) | **GET** /v1/ads/saved-audiences | List Meta saved audiences |
| [**listMetaSavedAudiencesWithHttpInfo**](AdAudiencesApi.md#listMetaSavedAudiencesWithHttpInfo) | **GET** /v1/ads/saved-audiences | List Meta saved audiences |
| [**removeUsersFromAdAudience**](AdAudiencesApi.md#removeUsersFromAdAudience) | **DELETE** /v1/ads/audiences/{audienceId}/users | Remove users from audience |
| [**removeUsersFromAdAudienceWithHttpInfo**](AdAudiencesApi.md#removeUsersFromAdAudienceWithHttpInfo) | **DELETE** /v1/ads/audiences/{audienceId}/users | Remove users from audience |
| [**replaceAdAudienceCompanies**](AdAudiencesApi.md#replaceAdAudienceCompanies) | **POST** /v1/ads/audiences/{audienceId}/companies | Replace audience companies |
| [**replaceAdAudienceCompaniesWithHttpInfo**](AdAudiencesApi.md#replaceAdAudienceCompaniesWithHttpInfo) | **POST** /v1/ads/audiences/{audienceId}/companies | Replace audience companies |
| [**updateAdAudience**](AdAudiencesApi.md#updateAdAudience) | **PUT** /v1/ads/audiences/{audienceId} | Update an audience |
| [**updateAdAudienceWithHttpInfo**](AdAudiencesApi.md#updateAdAudienceWithHttpInfo) | **PUT** /v1/ads/audiences/{audienceId} | Update an audience |



## addUsersToAdAudience

> AddUsersToAdAudience200Response addUsersToAdAudience(audienceId, addUsersToAdAudienceRequest)

Add users to audience

Uploads people to a customer list audience. Send each match key in plaintext or already SHA-256 hashed (64 hex characters): plaintext is normalized and hashed server-side, a hash is sent as is. Max 10,000 users per request.  ### Hashing it yourself  Hash the normalized value, or it will not match: email trimmed and lowercased; first and last name lowercased without punctuation; &#x60;birthYear&#x60; as &#x60;YYYY&#x60;, &#x60;birthMonth&#x60; and &#x60;birthDay&#x60; as two digits; &#x60;gender&#x60; as &#x60;m&#x60; or &#x60;f&#x60;; &#x60;country&#x60; as a lowercase ISO 3166-1 alpha-2 code; &#x60;xHandle&#x60; lowercased without the &#x60;@&#x60;.  Phone is the one key the platforms disagree on: Meta hashes the digits with the country code and no &#x60;+&#x60; (&#x60;14155551234&#x60;), Google wants E.164 with the &#x60;+&#x60; (&#x60;+14155551234&#x60;). Send phones in plaintext to match on both; a hashed phone is sent unchanged to each platform.  ### Which keys each platform uses  | Platform | Keys used | |---|---| | Meta | every key except &#x60;xHandle&#x60; | | Google | &#x60;email&#x60;, &#x60;phone&#x60;, and the address (&#x60;firstName&#x60;, &#x60;lastName&#x60;, &#x60;country&#x60;, &#x60;zip&#x60;) when all four are present with &#x60;country&#x60; and &#x60;zip&#x60; in plaintext | | X | &#x60;email&#x60;, &#x60;xHandle&#x60; | | TikTok, LinkedIn, Pinterest, Reddit, Microsoft Ads | &#x60;email&#x60; |  Keys a platform does not use are ignored. A row with none of the keys that platform uses counts in &#x60;numInvalid&#x60;.  Microsoft Ads only accepts uploads once the ad account has accepted Microsoft&#39;s Customer Match terms in Microsoft Advertising (Tools &gt; Audiences). Zernio never accepts them for you. Until then an upload answers 400 &#x60;custom_audience_terms_not_accepted&#x60; with a hint.  ### Large lists  Send lists over 10,000 people as several requests to the same audience: each one adds to it.  - **TikTok and Pinterest**: the first upload creates the audience on the platform, later uploads add to it. TikTok allows 24 updates per audience per day. - **LinkedIn**: a list created from 2026-11-24 receives the emails right away, 5,000 per LinkedIn call, and LinkedIn matches them within 48 hours. - **LinkedIn lists created before 2026-11-24**, or by a connection made before then that was not reconnected, take a list as one file: Zernio keeps the hashed emails and uploads the whole list about a minute after the requests stop (every 15 minutes while they keep coming). - **LinkedIn limits**: such a list holds at most 300,000 contacts (more returns 422 and changes nothing).  ### Reddit  - Duplicates are sent once, and the upload goes out in batches of 2,500. - A request where no row has an email is a 400. - Reddit audiences need the &#x60;redditads&#x60; connection, not the Reddit posting account (422).  ### Audience types  customer_list only. A LinkedIn &#x60;company_list&#x60; audience takes company rows, not people: send those to &#x60;POST /v1/ads/audiences/{audienceId}/companies&#x60;. This endpoint 422s for every other audience type. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String audienceId = "audienceId_example"; // String | The Zernio audience id (the id field of GET /v1/ads/audiences), not the platform segment id.
        AddUsersToAdAudienceRequest addUsersToAdAudienceRequest = new AddUsersToAdAudienceRequest(); // AddUsersToAdAudienceRequest | 
        try {
            AddUsersToAdAudience200Response result = apiInstance.addUsersToAdAudience(audienceId, addUsersToAdAudienceRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#addUsersToAdAudience");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **audienceId** | **String**| The Zernio audience id (the id field of GET /v1/ads/audiences), not the platform segment id. | |
| **addUsersToAdAudienceRequest** | [**AddUsersToAdAudienceRequest**](AddUsersToAdAudienceRequest.md)|  | |

### Return type

[**AddUsersToAdAudience200Response**](AddUsersToAdAudience200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Users added |  -  |
| **400** | Invalid input (malformed audienceId, empty users array, a user with no match key) |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **422** | Audience is not a customer_list type or has no platform ID yet |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## addUsersToAdAudienceWithHttpInfo

> ApiResponse<AddUsersToAdAudience200Response> addUsersToAdAudience addUsersToAdAudienceWithHttpInfo(audienceId, addUsersToAdAudienceRequest)

Add users to audience

Uploads people to a customer list audience. Send each match key in plaintext or already SHA-256 hashed (64 hex characters): plaintext is normalized and hashed server-side, a hash is sent as is. Max 10,000 users per request.  ### Hashing it yourself  Hash the normalized value, or it will not match: email trimmed and lowercased; first and last name lowercased without punctuation; &#x60;birthYear&#x60; as &#x60;YYYY&#x60;, &#x60;birthMonth&#x60; and &#x60;birthDay&#x60; as two digits; &#x60;gender&#x60; as &#x60;m&#x60; or &#x60;f&#x60;; &#x60;country&#x60; as a lowercase ISO 3166-1 alpha-2 code; &#x60;xHandle&#x60; lowercased without the &#x60;@&#x60;.  Phone is the one key the platforms disagree on: Meta hashes the digits with the country code and no &#x60;+&#x60; (&#x60;14155551234&#x60;), Google wants E.164 with the &#x60;+&#x60; (&#x60;+14155551234&#x60;). Send phones in plaintext to match on both; a hashed phone is sent unchanged to each platform.  ### Which keys each platform uses  | Platform | Keys used | |---|---| | Meta | every key except &#x60;xHandle&#x60; | | Google | &#x60;email&#x60;, &#x60;phone&#x60;, and the address (&#x60;firstName&#x60;, &#x60;lastName&#x60;, &#x60;country&#x60;, &#x60;zip&#x60;) when all four are present with &#x60;country&#x60; and &#x60;zip&#x60; in plaintext | | X | &#x60;email&#x60;, &#x60;xHandle&#x60; | | TikTok, LinkedIn, Pinterest, Reddit, Microsoft Ads | &#x60;email&#x60; |  Keys a platform does not use are ignored. A row with none of the keys that platform uses counts in &#x60;numInvalid&#x60;.  Microsoft Ads only accepts uploads once the ad account has accepted Microsoft&#39;s Customer Match terms in Microsoft Advertising (Tools &gt; Audiences). Zernio never accepts them for you. Until then an upload answers 400 &#x60;custom_audience_terms_not_accepted&#x60; with a hint.  ### Large lists  Send lists over 10,000 people as several requests to the same audience: each one adds to it.  - **TikTok and Pinterest**: the first upload creates the audience on the platform, later uploads add to it. TikTok allows 24 updates per audience per day. - **LinkedIn**: a list created from 2026-11-24 receives the emails right away, 5,000 per LinkedIn call, and LinkedIn matches them within 48 hours. - **LinkedIn lists created before 2026-11-24**, or by a connection made before then that was not reconnected, take a list as one file: Zernio keeps the hashed emails and uploads the whole list about a minute after the requests stop (every 15 minutes while they keep coming). - **LinkedIn limits**: such a list holds at most 300,000 contacts (more returns 422 and changes nothing).  ### Reddit  - Duplicates are sent once, and the upload goes out in batches of 2,500. - A request where no row has an email is a 400. - Reddit audiences need the &#x60;redditads&#x60; connection, not the Reddit posting account (422).  ### Audience types  customer_list only. A LinkedIn &#x60;company_list&#x60; audience takes company rows, not people: send those to &#x60;POST /v1/ads/audiences/{audienceId}/companies&#x60;. This endpoint 422s for every other audience type. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String audienceId = "audienceId_example"; // String | The Zernio audience id (the id field of GET /v1/ads/audiences), not the platform segment id.
        AddUsersToAdAudienceRequest addUsersToAdAudienceRequest = new AddUsersToAdAudienceRequest(); // AddUsersToAdAudienceRequest | 
        try {
            ApiResponse<AddUsersToAdAudience200Response> response = apiInstance.addUsersToAdAudienceWithHttpInfo(audienceId, addUsersToAdAudienceRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#addUsersToAdAudience");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **audienceId** | **String**| The Zernio audience id (the id field of GET /v1/ads/audiences), not the platform segment id. | |
| **addUsersToAdAudienceRequest** | [**AddUsersToAdAudienceRequest**](AddUsersToAdAudienceRequest.md)|  | |

### Return type

ApiResponse<[**AddUsersToAdAudience200Response**](AddUsersToAdAudience200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Users added |  -  |
| **400** | Invalid input (malformed audienceId, empty users array, a user with no match key) |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **422** | Audience is not a customer_list type or has no platform ID yet |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## createAdAudience

> CreateAdAudience201Response createAdAudience(createAdAudienceRequest)

Create custom audience

Creates a custom audience from a customer list, website visitors, a lookalike, or people who engaged with your content.  ### Audience types by platform  - &#x60;customer_list&#x60;: Meta, Google, X, LinkedIn, TikTok, Pinterest, Reddit, Snapchat and Microsoft Ads. - &#x60;website&#x60; (pixel/tag visitors): Meta, TikTok, Pinterest, Google, Reddit and Microsoft Ads. - &#x60;lookalike&#x60;: Meta, TikTok, Pinterest and Google (Reddit&#39;s API cannot create one). - &#x60;meta_engagement&#x60;: Meta-only. - &#x60;tiktok_engagement&#x60;: TikTok-only. - &#x60;pinterest_engagement&#x60;: Pinterest-only. - &#x60;company_list&#x60;, &#x60;engagement&#x60; and &#x60;website_retargeting&#x60;: LinkedIn-only.  A type sent to a platform that does not support it is a 422 &#x60;FEATURE_NOT_AVAILABLE&#x60;. Reddit audience names need at least 3 characters.  ### Per-platform rules for &#x60;website&#x60;  - Meta: &#x60;pixelId&#x60; required, &#x60;retentionDays&#x60; 1-180, optional &#x60;urlContains&#x60; or raw &#x60;rule&#x60;. &#x60;event&#x60; is not accepted. - TikTok: &#x60;pixelId&#x60; required, &#x60;retentionDays&#x60; one of 7, 14, 30, 60, 90, 180. &#x60;event&#x60; is a TikTok pixel event (see below), optional &#x60;urlContains&#x60;. - Pinterest: &#x60;pixelId&#x60; is the Pinterest tag id, &#x60;retentionDays&#x60; 1-540, optional &#x60;event&#x60; (e.g. &#x60;checkout&#x60;, &#x60;addtocart&#x60;). Pinterest matches URLs exactly, so &#x60;urlContains&#x60; is a 400 there. - Google: no &#x60;pixelId&#x60; (the account&#39;s Google tag is used), &#x60;retentionDays&#x60; 1-540, &#x60;urlContains&#x60; defaults to &#x60;/&#x60; (all visitors). Built as a rule-based user list with prepopulation requested. - Reddit: &#x60;pixelId&#x60; is the Reddit pixel id, &#x60;retentionDays&#x60; 1-90. &#x60;event&#x60; is a Reddit conversion event (see below); any other value is sent as a custom event name. &#x60;urlContains&#x60; and &#x60;rule&#x60; are a 400. - Microsoft Ads: &#x60;pixelId&#x60; is the numeric UET tag id, &#x60;retentionDays&#x60; 1-180, optional &#x60;urlContains&#x60; (default &#x60;/&#x60;, every page). Built as a remarketing list with a page-visitors rule. &#x60;event&#x60; and &#x60;rule&#x60; are a 400.  TikTok pixel events: &#x60;PAGE BROWSE&#x60; (default), &#x60;CLICK BUTTON&#x60;, &#x60;PIXEL SUBMIT FORM&#x60;, &#x60;CONTACT&#x60;, &#x60;DOWNLOAD&#x60;, &#x60;PIXEL ADD PAYMENT INFO&#x60;, &#x60;COMPLETE PAYMENT&#x60;, &#x60;INITIATE CHECKOUT&#x60;, &#x60;COMPLETE REGISTRATION&#x60;, &#x60;PRODUCT DETAIL PAGE BROWSE&#x60;, &#x60;PIXEL SEARCH&#x60;, &#x60;PIXEL ADD TO CART&#x60;, &#x60;PLACE AN ORDER&#x60;, &#x60;PIXEL ADD TO WISHLIST&#x60;, &#x60;PIXEL SUBSCRIBE&#x60;.  Reddit conversion events: &#x60;PAGE_VISIT&#x60; (default), &#x60;VIEW_CONTENT&#x60;, &#x60;SEARCH&#x60;, &#x60;ADD_TO_CART&#x60;, &#x60;ADD_TO_WISHLIST&#x60;, &#x60;PURCHASE&#x60;, &#x60;LEAD&#x60;, &#x60;SIGN_UP&#x60;.  ### Per-platform rules for &#x60;lookalike&#x60;  - Meta: &#x60;ratio&#x60; (0.01-0.20). - Pinterest: &#x60;ratio&#x60; in whole percents (0.01-0.10) and &#x60;country&#x60; US, CA or GB. - TikTok and Google: &#x60;size&#x60; (narrow, balanced, broad) instead of &#x60;ratio&#x60;. TikTok needs a seed with at least 1,000 matched people.  ### Saved targeting  &#x60;saved_targeting&#x60; stores a reusable TargetingSpec (no member upload, no adAccountId) that you reference later via &#x60;savedTargetingId&#x60; on &#x60;POST /v1/ads/create&#x60;.  ### How the audience gets filled  - &#x60;customer_list&#x60; is created empty. Add members with &#x60;POST /v1/ads/audiences/{audienceId}/users&#x60;. On TikTok and Pinterest the audience is provisioned lazily on that first upload (until then its status is &#x60;pending&#x60;). On Microsoft Ads members stay 30 days unless you set &#x60;retentionDays&#x60; (1-390, or -1 for no expiry). - &#x60;company_list&#x60; is filled AT CREATION from the &#x60;companies&#x60; array below, which is required. To change the list afterwards, send the new full list to &#x60;POST /v1/ads/audiences/{audienceId}/companies&#x60; (a replace, not a merge). The &#x60;/users&#x60; endpoint rejects these audiences with a 422. - &#x60;website&#x60;, &#x60;website_retargeting&#x60;, &#x60;engagement&#x60;, &#x60;meta_engagement&#x60;, &#x60;tiktok_engagement&#x60;, &#x60;pinterest_engagement&#x60; and &#x60;lookalike&#x60; fill themselves from the pixel, engagement source or seed audience you point them at. They take no member upload at all.  Create is not idempotent, never auto-retry. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        CreateAdAudienceRequest createAdAudienceRequest = new CreateAdAudienceRequest(); // CreateAdAudienceRequest | 
        try {
            CreateAdAudience201Response result = apiInstance.createAdAudience(createAdAudienceRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#createAdAudience");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createAdAudienceRequest** | [**CreateAdAudienceRequest**](CreateAdAudienceRequest.md)|  | |

### Return type

[**CreateAdAudience201Response**](CreateAdAudience201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **201** | Audience created |  -  |
| **400** | Missing required fields |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **422** | The platform or connection cannot create this audience type (code &#x60;feature_not_available&#x60;, &#x60;param&#x60; names the field), or the connection needs reconnection.  Also 422 &#x60;ads_connection_required&#x60; when the ads connection cannot reach the ad network: reconnect it with GET /v1/connect/{platform}/ads, then retry. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## createAdAudienceWithHttpInfo

> ApiResponse<CreateAdAudience201Response> createAdAudience createAdAudienceWithHttpInfo(createAdAudienceRequest)

Create custom audience

Creates a custom audience from a customer list, website visitors, a lookalike, or people who engaged with your content.  ### Audience types by platform  - &#x60;customer_list&#x60;: Meta, Google, X, LinkedIn, TikTok, Pinterest, Reddit, Snapchat and Microsoft Ads. - &#x60;website&#x60; (pixel/tag visitors): Meta, TikTok, Pinterest, Google, Reddit and Microsoft Ads. - &#x60;lookalike&#x60;: Meta, TikTok, Pinterest and Google (Reddit&#39;s API cannot create one). - &#x60;meta_engagement&#x60;: Meta-only. - &#x60;tiktok_engagement&#x60;: TikTok-only. - &#x60;pinterest_engagement&#x60;: Pinterest-only. - &#x60;company_list&#x60;, &#x60;engagement&#x60; and &#x60;website_retargeting&#x60;: LinkedIn-only.  A type sent to a platform that does not support it is a 422 &#x60;FEATURE_NOT_AVAILABLE&#x60;. Reddit audience names need at least 3 characters.  ### Per-platform rules for &#x60;website&#x60;  - Meta: &#x60;pixelId&#x60; required, &#x60;retentionDays&#x60; 1-180, optional &#x60;urlContains&#x60; or raw &#x60;rule&#x60;. &#x60;event&#x60; is not accepted. - TikTok: &#x60;pixelId&#x60; required, &#x60;retentionDays&#x60; one of 7, 14, 30, 60, 90, 180. &#x60;event&#x60; is a TikTok pixel event (see below), optional &#x60;urlContains&#x60;. - Pinterest: &#x60;pixelId&#x60; is the Pinterest tag id, &#x60;retentionDays&#x60; 1-540, optional &#x60;event&#x60; (e.g. &#x60;checkout&#x60;, &#x60;addtocart&#x60;). Pinterest matches URLs exactly, so &#x60;urlContains&#x60; is a 400 there. - Google: no &#x60;pixelId&#x60; (the account&#39;s Google tag is used), &#x60;retentionDays&#x60; 1-540, &#x60;urlContains&#x60; defaults to &#x60;/&#x60; (all visitors). Built as a rule-based user list with prepopulation requested. - Reddit: &#x60;pixelId&#x60; is the Reddit pixel id, &#x60;retentionDays&#x60; 1-90. &#x60;event&#x60; is a Reddit conversion event (see below); any other value is sent as a custom event name. &#x60;urlContains&#x60; and &#x60;rule&#x60; are a 400. - Microsoft Ads: &#x60;pixelId&#x60; is the numeric UET tag id, &#x60;retentionDays&#x60; 1-180, optional &#x60;urlContains&#x60; (default &#x60;/&#x60;, every page). Built as a remarketing list with a page-visitors rule. &#x60;event&#x60; and &#x60;rule&#x60; are a 400.  TikTok pixel events: &#x60;PAGE BROWSE&#x60; (default), &#x60;CLICK BUTTON&#x60;, &#x60;PIXEL SUBMIT FORM&#x60;, &#x60;CONTACT&#x60;, &#x60;DOWNLOAD&#x60;, &#x60;PIXEL ADD PAYMENT INFO&#x60;, &#x60;COMPLETE PAYMENT&#x60;, &#x60;INITIATE CHECKOUT&#x60;, &#x60;COMPLETE REGISTRATION&#x60;, &#x60;PRODUCT DETAIL PAGE BROWSE&#x60;, &#x60;PIXEL SEARCH&#x60;, &#x60;PIXEL ADD TO CART&#x60;, &#x60;PLACE AN ORDER&#x60;, &#x60;PIXEL ADD TO WISHLIST&#x60;, &#x60;PIXEL SUBSCRIBE&#x60;.  Reddit conversion events: &#x60;PAGE_VISIT&#x60; (default), &#x60;VIEW_CONTENT&#x60;, &#x60;SEARCH&#x60;, &#x60;ADD_TO_CART&#x60;, &#x60;ADD_TO_WISHLIST&#x60;, &#x60;PURCHASE&#x60;, &#x60;LEAD&#x60;, &#x60;SIGN_UP&#x60;.  ### Per-platform rules for &#x60;lookalike&#x60;  - Meta: &#x60;ratio&#x60; (0.01-0.20). - Pinterest: &#x60;ratio&#x60; in whole percents (0.01-0.10) and &#x60;country&#x60; US, CA or GB. - TikTok and Google: &#x60;size&#x60; (narrow, balanced, broad) instead of &#x60;ratio&#x60;. TikTok needs a seed with at least 1,000 matched people.  ### Saved targeting  &#x60;saved_targeting&#x60; stores a reusable TargetingSpec (no member upload, no adAccountId) that you reference later via &#x60;savedTargetingId&#x60; on &#x60;POST /v1/ads/create&#x60;.  ### How the audience gets filled  - &#x60;customer_list&#x60; is created empty. Add members with &#x60;POST /v1/ads/audiences/{audienceId}/users&#x60;. On TikTok and Pinterest the audience is provisioned lazily on that first upload (until then its status is &#x60;pending&#x60;). On Microsoft Ads members stay 30 days unless you set &#x60;retentionDays&#x60; (1-390, or -1 for no expiry). - &#x60;company_list&#x60; is filled AT CREATION from the &#x60;companies&#x60; array below, which is required. To change the list afterwards, send the new full list to &#x60;POST /v1/ads/audiences/{audienceId}/companies&#x60; (a replace, not a merge). The &#x60;/users&#x60; endpoint rejects these audiences with a 422. - &#x60;website&#x60;, &#x60;website_retargeting&#x60;, &#x60;engagement&#x60;, &#x60;meta_engagement&#x60;, &#x60;tiktok_engagement&#x60;, &#x60;pinterest_engagement&#x60; and &#x60;lookalike&#x60; fill themselves from the pixel, engagement source or seed audience you point them at. They take no member upload at all.  Create is not idempotent, never auto-retry. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        CreateAdAudienceRequest createAdAudienceRequest = new CreateAdAudienceRequest(); // CreateAdAudienceRequest | 
        try {
            ApiResponse<CreateAdAudience201Response> response = apiInstance.createAdAudienceWithHttpInfo(createAdAudienceRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#createAdAudience");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createAdAudienceRequest** | [**CreateAdAudienceRequest**](CreateAdAudienceRequest.md)|  | |

### Return type

ApiResponse<[**CreateAdAudience201Response**](CreateAdAudience201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **201** | Audience created |  -  |
| **400** | Missing required fields |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **422** | The platform or connection cannot create this audience type (code &#x60;feature_not_available&#x60;, &#x60;param&#x60; names the field), or the connection needs reconnection.  Also 422 &#x60;ads_connection_required&#x60; when the ads connection cannot reach the ad network: reconnect it with GET /v1/connect/{platform}/ads, then retry. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## deleteAdAudience

> DeleteAccountGroup200Response deleteAdAudience(audienceId, stage)

Delete custom audience

Removes a custom audience from its ad platform (archiving it where the platform does not delete).  Removes the audience on its ad platform, then deletes the Zernio record.  ### By platform  - Deleted: Meta, Google, TikTok, LinkedIn list and engagement segments, X, Reddit, Snapchat and Microsoft Ads. - Archived (how those platforms remove them): Pinterest audiences and LinkedIn &#x60;website_retargeting&#x60; segments. - Local only: &#x60;saved_targeting&#x60; audiences exist only on Zernio, so only the local record is removed.  Google Ads does not allow removing lookalike lists through its API, so those return 422 &#x60;FEATURE_NOT_AVAILABLE&#x60;. A list Google keeps read-only (a Google system list, or a list another account shares with this one) returns the same 422.  A Google list made in Google Ads is deleted the same way: list its ad account (GET /v1/ads/audiences) and send its &#x60;id&#x60; or its Google list id.  With &#x60;stage: true&#x60;, the staged change shows the audience&#39;s live name, so the person who confirms sees which list goes.  ### Google lists still in use  Google cannot bring a removed user list back through its API, so a Google list that is still used is not removed. A use is a campaign or ad group that includes or excludes the list, an Audience that includes or excludes it, or a combined list built from it.  - Such a list returns 409 &#x60;audience_in_use&#x60;, at staging and again when a staged delete is confirmed. - &#x60;details.uses&#x60; lists each use (at most 100): &#x60;kind&#x60; (&#x60;campaign&#x60;, &#x60;ad_group&#x60;, &#x60;audience&#x60; or &#x60;combined_list&#x60;), &#x60;id&#x60;, &#x60;name&#x60;, &#x60;mode&#x60; (&#x60;include&#x60; or &#x60;exclude&#x60;), and for an ad group its &#x60;campaign&#x60;. &#x60;details.useCount&#x60; counts them all. - Remove the list from those first, or close it instead (PUT /v1/ads/audiences/{audienceId} with &#x60;membershipStatus: closed&#x60;), which can be undone. - If the check fails, nothing is removed: 502 &#x60;platform_api_error&#x60; (or Google&#39;s 503) when Google does not answer, 429 on a Google rate limit, and Google&#39;s own refusal (for example a permission error) as Google gave it.  ### Failures and retries  If the platform refuses, the error is returned and the Zernio record is kept, so a retry is safe. An audience the platform no longer has counts as removed. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String audienceId = "audienceId_example"; // String | The Zernio audience id (the id field of GET /v1/ads/audiences). For a Google Ads user list, its Google list id (`platformAudienceId`, the id campaign targeting takes) works too, once GET /v1/ads/audiences has listed its ad account.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        try {
            DeleteAccountGroup200Response result = apiInstance.deleteAdAudience(audienceId, stage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#deleteAdAudience");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **audienceId** | **String**| The Zernio audience id (the id field of GET /v1/ads/audiences). For a Google Ads user list, its Google list id (&#x60;platformAudienceId&#x60;, the id campaign targeting takes) works too, once GET /v1/ads/audiences has listed its ad account. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |

### Return type

[**DeleteAccountGroup200Response**](DeleteAccountGroup200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **200** | Audience deleted |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The Google Ads user list is still used by a campaign, an ad group, an Audience or a combined list (code &#x60;audience_in_use&#x60;). &#x60;details.uses&#x60; lists the uses and &#x60;details.useCount&#x60; counts them.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **422** | The platform does not allow removing this audience through its API (Google lookalike lists), or refused the removal. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **502** | Google Ads did not answer the check for where the user list is used, so nothing was removed (code &#x60;platform_api_error&#x60;). Try again later. |  -  |

## deleteAdAudienceWithHttpInfo

> ApiResponse<DeleteAccountGroup200Response> deleteAdAudience deleteAdAudienceWithHttpInfo(audienceId, stage)

Delete custom audience

Removes a custom audience from its ad platform (archiving it where the platform does not delete).  Removes the audience on its ad platform, then deletes the Zernio record.  ### By platform  - Deleted: Meta, Google, TikTok, LinkedIn list and engagement segments, X, Reddit, Snapchat and Microsoft Ads. - Archived (how those platforms remove them): Pinterest audiences and LinkedIn &#x60;website_retargeting&#x60; segments. - Local only: &#x60;saved_targeting&#x60; audiences exist only on Zernio, so only the local record is removed.  Google Ads does not allow removing lookalike lists through its API, so those return 422 &#x60;FEATURE_NOT_AVAILABLE&#x60;. A list Google keeps read-only (a Google system list, or a list another account shares with this one) returns the same 422.  A Google list made in Google Ads is deleted the same way: list its ad account (GET /v1/ads/audiences) and send its &#x60;id&#x60; or its Google list id.  With &#x60;stage: true&#x60;, the staged change shows the audience&#39;s live name, so the person who confirms sees which list goes.  ### Google lists still in use  Google cannot bring a removed user list back through its API, so a Google list that is still used is not removed. A use is a campaign or ad group that includes or excludes the list, an Audience that includes or excludes it, or a combined list built from it.  - Such a list returns 409 &#x60;audience_in_use&#x60;, at staging and again when a staged delete is confirmed. - &#x60;details.uses&#x60; lists each use (at most 100): &#x60;kind&#x60; (&#x60;campaign&#x60;, &#x60;ad_group&#x60;, &#x60;audience&#x60; or &#x60;combined_list&#x60;), &#x60;id&#x60;, &#x60;name&#x60;, &#x60;mode&#x60; (&#x60;include&#x60; or &#x60;exclude&#x60;), and for an ad group its &#x60;campaign&#x60;. &#x60;details.useCount&#x60; counts them all. - Remove the list from those first, or close it instead (PUT /v1/ads/audiences/{audienceId} with &#x60;membershipStatus: closed&#x60;), which can be undone. - If the check fails, nothing is removed: 502 &#x60;platform_api_error&#x60; (or Google&#39;s 503) when Google does not answer, 429 on a Google rate limit, and Google&#39;s own refusal (for example a permission error) as Google gave it.  ### Failures and retries  If the platform refuses, the error is returned and the Zernio record is kept, so a retry is safe. An audience the platform no longer has counts as removed. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String audienceId = "audienceId_example"; // String | The Zernio audience id (the id field of GET /v1/ads/audiences). For a Google Ads user list, its Google list id (`platformAudienceId`, the id campaign targeting takes) works too, once GET /v1/ads/audiences has listed its ad account.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        try {
            ApiResponse<DeleteAccountGroup200Response> response = apiInstance.deleteAdAudienceWithHttpInfo(audienceId, stage);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#deleteAdAudience");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **audienceId** | **String**| The Zernio audience id (the id field of GET /v1/ads/audiences). For a Google Ads user list, its Google list id (&#x60;platformAudienceId&#x60;, the id campaign targeting takes) works too, once GET /v1/ads/audiences has listed its ad account. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |

### Return type

ApiResponse<[**DeleteAccountGroup200Response**](DeleteAccountGroup200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **200** | Audience deleted |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The Google Ads user list is still used by a campaign, an ad group, an Audience or a combined list (code &#x60;audience_in_use&#x60;). &#x60;details.uses&#x60; lists the uses and &#x60;details.useCount&#x60; counts them.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **422** | The platform does not allow removing this audience through its API (Google lookalike lists), or refused the removal. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **502** | Google Ads did not answer the check for where the user list is used, so nothing was removed (code &#x60;platform_api_error&#x60;). Try again later. |  -  |


## getAdAudience

> GetAdAudience200Response getAdAudience(audienceId)

Get audience details

Shows a custom audience&#39;s details, including its latest data from the ad platform when available.  Returns the Zernio audience record and fresh data from the ad platform where Zernio reads it (Meta, Google Ads, Microsoft Ads and Snapchat). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String audienceId = "audienceId_example"; // String | The Zernio audience id (the id field of GET /v1/ads/audiences). For a Google Ads user list, its Google list id (`platformAudienceId`, the id campaign targeting takes) works too, once GET /v1/ads/audiences has listed its ad account.
        try {
            GetAdAudience200Response result = apiInstance.getAdAudience(audienceId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#getAdAudience");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **audienceId** | **String**| The Zernio audience id (the id field of GET /v1/ads/audiences). For a Google Ads user list, its Google list id (&#x60;platformAudienceId&#x60;, the id campaign targeting takes) works too, once GET /v1/ads/audiences has listed its ad account. | |

### Return type

[**GetAdAudience200Response**](GetAdAudience200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Audience details |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden. One of:  - Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing. - Code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix &#x60;ad_account_not_selected&#x60;, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getAdAudienceWithHttpInfo

> ApiResponse<GetAdAudience200Response> getAdAudience getAdAudienceWithHttpInfo(audienceId)

Get audience details

Shows a custom audience&#39;s details, including its latest data from the ad platform when available.  Returns the Zernio audience record and fresh data from the ad platform where Zernio reads it (Meta, Google Ads, Microsoft Ads and Snapchat). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String audienceId = "audienceId_example"; // String | The Zernio audience id (the id field of GET /v1/ads/audiences). For a Google Ads user list, its Google list id (`platformAudienceId`, the id campaign targeting takes) works too, once GET /v1/ads/audiences has listed its ad account.
        try {
            ApiResponse<GetAdAudience200Response> response = apiInstance.getAdAudienceWithHttpInfo(audienceId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#getAdAudience");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **audienceId** | **String**| The Zernio audience id (the id field of GET /v1/ads/audiences). For a Google Ads user list, its Google list id (&#x60;platformAudienceId&#x60;, the id campaign targeting takes) works too, once GET /v1/ads/audiences has listed its ad account. | |

### Return type

ApiResponse<[**GetAdAudience200Response**](GetAdAudience200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Audience details |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden. One of:  - Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing. - Code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix &#x60;ad_account_not_selected&#x60;, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getMetaSavedAudience

> GetMetaSavedAudience200Response getMetaSavedAudience(savedAudienceId, accountId, adAccountId)

Read a Meta saved audience

Reads one saved audience of a Meta ad account, including the targeting spec it holds.  Meta&#39;s SavedAudience node does not say which ad account owns it, so the audience is looked up in the named ad account&#39;s &#x60;GET /act_X/saved_audiences&#x60; (up to 1,000 saved audiences). An id that is not on that ad account answers 404.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String savedAudienceId = "savedAudienceId_example"; // String | Meta saved audience id.
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>) that holds the saved audience.
        try {
            GetMetaSavedAudience200Response result = apiInstance.getMetaSavedAudience(savedAudienceId, accountId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#getMetaSavedAudience");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **savedAudienceId** | **String**| Meta saved audience id. | |
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;) that holds the saved audience. | |

### Return type

[**GetMetaSavedAudience200Response**](GetMetaSavedAudience200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Saved audience |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The connection is unavailable, or the saved audience is not on this ad account (&#x60;resource_not_found&#x60;). |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only supported on Meta ad accounts (facebook/instagram). |  -  |

## getMetaSavedAudienceWithHttpInfo

> ApiResponse<GetMetaSavedAudience200Response> getMetaSavedAudience getMetaSavedAudienceWithHttpInfo(savedAudienceId, accountId, adAccountId)

Read a Meta saved audience

Reads one saved audience of a Meta ad account, including the targeting spec it holds.  Meta&#39;s SavedAudience node does not say which ad account owns it, so the audience is looked up in the named ad account&#39;s &#x60;GET /act_X/saved_audiences&#x60; (up to 1,000 saved audiences). An id that is not on that ad account answers 404.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String savedAudienceId = "savedAudienceId_example"; // String | Meta saved audience id.
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>) that holds the saved audience.
        try {
            ApiResponse<GetMetaSavedAudience200Response> response = apiInstance.getMetaSavedAudienceWithHttpInfo(savedAudienceId, accountId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#getMetaSavedAudience");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **savedAudienceId** | **String**| Meta saved audience id. | |
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;) that holds the saved audience. | |

### Return type

ApiResponse<[**GetMetaSavedAudience200Response**](GetMetaSavedAudience200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Saved audience |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The connection is unavailable, or the saved audience is not on this ad account (&#x60;resource_not_found&#x60;). |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only supported on Meta ad accounts (facebook/instagram). |  -  |


## listAdAudiences

> ListAdAudiences200Response listAdAudiences(accountId, adAccountId, platform, type)

List custom audiences

Lists the custom audiences in an ad account so you can reuse them for targeting.  Supports Meta, Google, TikTok, Pinterest, LinkedIn, X, Reddit, Snapchat and Microsoft Ads.  On Reddit, &#x60;size&#x60; is the lower bound of Reddit&#39;s matched-users range, and &#x60;status&#x60; is &#x60;too_small&#x60; while the list has matched fewer than 1,000 people.  On Google Ads, every user list the account can change has an &#x60;id&#x60;, also a list made in Google Ads. The first listing stores it in Zernio, so GET, PUT and DELETE /v1/ads/audiences/{audienceId} take it.  &#x60;platformAudienceId&#x60; is the Google list id, the id campaign targeting takes (&#x60;audienceInclude&#x60;, &#x60;audienceExclude&#x60;), and those routes take it too.  A list Google keeps read-only (a Google system list, or a list another account shares with this one) has &#x60;id: null&#x60;.  The exception is a list Zernio stored under another ad account of the same connection (made under a manager and shared into this customer): it has that row&#39;s &#x60;id&#x60;, and a write through it changes the list in the ad account that owns it. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String accountId = "accountId_example"; // String | Account ID
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID
        String platform = "facebook"; // String | 
        String type = "customer_list"; // String | Filter to one audience type. `saved_targeting` returns stored TargetingSpec audiences and needs no adAccountId; the other types keep only the platform audiences of that type (an empty list when the platform has none). Meta ENGAGEMENT audiences are `meta_engagement`.
        try {
            ListAdAudiences200Response result = apiInstance.listAdAudiences(accountId, adAccountId, platform, type);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#listAdAudiences");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Account ID | |
| **adAccountId** | **String**| Platform ad account ID | |
| **platform** | **String**|  | [optional] [enum: facebook, instagram, googleads, tiktok, tiktokads, pinterest, linkedin, linkedinads, twitter, xads, redditads, snapchatads, microsoftads] |
| **type** | **String**| Filter to one audience type. &#x60;saved_targeting&#x60; returns stored TargetingSpec audiences and needs no adAccountId; the other types keep only the platform audiences of that type (an empty list when the platform has none). Meta ENGAGEMENT audiences are &#x60;meta_engagement&#x60;. | [optional] [enum: customer_list, company_list, engagement, meta_engagement, website, website_retargeting, lookalike, saved_targeting] |

### Return type

[**ListAdAudiences200Response**](ListAdAudiences200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **400** | Invalid request |  -  |
| **200** | Audiences |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **502** | The platform returned a server error. |  -  |
| **422** | The connection cannot list audiences, such as an inactive connection (code &#x60;ads_connection_required&#x60;) or a platform without audiences (code &#x60;feature_not_available&#x60;). |  -  |

## listAdAudiencesWithHttpInfo

> ApiResponse<ListAdAudiences200Response> listAdAudiences listAdAudiencesWithHttpInfo(accountId, adAccountId, platform, type)

List custom audiences

Lists the custom audiences in an ad account so you can reuse them for targeting.  Supports Meta, Google, TikTok, Pinterest, LinkedIn, X, Reddit, Snapchat and Microsoft Ads.  On Reddit, &#x60;size&#x60; is the lower bound of Reddit&#39;s matched-users range, and &#x60;status&#x60; is &#x60;too_small&#x60; while the list has matched fewer than 1,000 people.  On Google Ads, every user list the account can change has an &#x60;id&#x60;, also a list made in Google Ads. The first listing stores it in Zernio, so GET, PUT and DELETE /v1/ads/audiences/{audienceId} take it.  &#x60;platformAudienceId&#x60; is the Google list id, the id campaign targeting takes (&#x60;audienceInclude&#x60;, &#x60;audienceExclude&#x60;), and those routes take it too.  A list Google keeps read-only (a Google system list, or a list another account shares with this one) has &#x60;id: null&#x60;.  The exception is a list Zernio stored under another ad account of the same connection (made under a manager and shared into this customer): it has that row&#39;s &#x60;id&#x60;, and a write through it changes the list in the ad account that owns it. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String accountId = "accountId_example"; // String | Account ID
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID
        String platform = "facebook"; // String | 
        String type = "customer_list"; // String | Filter to one audience type. `saved_targeting` returns stored TargetingSpec audiences and needs no adAccountId; the other types keep only the platform audiences of that type (an empty list when the platform has none). Meta ENGAGEMENT audiences are `meta_engagement`.
        try {
            ApiResponse<ListAdAudiences200Response> response = apiInstance.listAdAudiencesWithHttpInfo(accountId, adAccountId, platform, type);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#listAdAudiences");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Account ID | |
| **adAccountId** | **String**| Platform ad account ID | |
| **platform** | **String**|  | [optional] [enum: facebook, instagram, googleads, tiktok, tiktokads, pinterest, linkedin, linkedinads, twitter, xads, redditads, snapchatads, microsoftads] |
| **type** | **String**| Filter to one audience type. &#x60;saved_targeting&#x60; returns stored TargetingSpec audiences and needs no adAccountId; the other types keep only the platform audiences of that type (an empty list when the platform has none). Meta ENGAGEMENT audiences are &#x60;meta_engagement&#x60;. | [optional] [enum: customer_list, company_list, engagement, meta_engagement, website, website_retargeting, lookalike, saved_targeting] |

### Return type

ApiResponse<[**ListAdAudiences200Response**](ListAdAudiences200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **400** | Invalid request |  -  |
| **200** | Audiences |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **502** | The platform returned a server error. |  -  |
| **422** | The connection cannot list audiences, such as an inactive connection (code &#x60;ads_connection_required&#x60;) or a platform without audiences (code &#x60;feature_not_available&#x60;). |  -  |


## listMetaSavedAudiences

> ListMetaSavedAudiences200Response listMetaSavedAudiences(accountId, adAccountId, limit, after)

List Meta saved audiences

Lists the saved audiences of a Meta ad account, read live from Meta (&#x60;GET /act_X/saved_audiences&#x60;).  These are Meta&#39;s own saved audiences, the ones made in Ads Manager, not the Zernio &#x60;saved_targeting&#x60; audiences of &#x60;/v1/ads/audiences&#x60;. Meta&#39;s Marketing API exposes saved audiences read-only: they are created, edited and deleted in Ads Manager.  To target an ad set at a saved audience, send its &#x60;targeting&#x60; as &#x60;rawTargeting&#x60; on &#x60;POST /v1/ads/create&#x60;.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        Integer limit = 25; // Integer | Rows per page
        String after = "after_example"; // String | Cursor from paging.after of the previous page.
        try {
            ListMetaSavedAudiences200Response result = apiInstance.listMetaSavedAudiences(accountId, adAccountId, limit, after);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#listMetaSavedAudiences");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |
| **limit** | **Integer**| Rows per page | [optional] [default to 25] |
| **after** | **String**| Cursor from paging.after of the previous page. | [optional] |

### Return type

[**ListMetaSavedAudiences200Response**](ListMetaSavedAudiences200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Saved audiences |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **501** | Only supported on Meta ad accounts (facebook/instagram). |  -  |
| **429** | Meta throttled the request (code &#x60;rate_limited&#x60;, &#x60;platform: meta&#x60;). Every Meta throttle returns 429 here, even when Meta itself answers HTTP 400:  - 4, 17 and 32: app, user and page request limits - 613: per-object call limits - 80000-80014: business-use-case limits per ad account or business (e.g. 80000 ads insights, 80003 custom audiences, 80004 ads management, 80014 catalog batch)  Wait &#x60;Retry-After&#x60; seconds before retrying: Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, otherwise Meta&#39;s documented 60-second minimum. Business-use-case limits are scoped to one ad account, so other ad accounts are not affected.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |

## listMetaSavedAudiencesWithHttpInfo

> ApiResponse<ListMetaSavedAudiences200Response> listMetaSavedAudiences listMetaSavedAudiencesWithHttpInfo(accountId, adAccountId, limit, after)

List Meta saved audiences

Lists the saved audiences of a Meta ad account, read live from Meta (&#x60;GET /act_X/saved_audiences&#x60;).  These are Meta&#39;s own saved audiences, the ones made in Ads Manager, not the Zernio &#x60;saved_targeting&#x60; audiences of &#x60;/v1/ads/audiences&#x60;. Meta&#39;s Marketing API exposes saved audiences read-only: they are created, edited and deleted in Ads Manager.  To target an ad set at a saved audience, send its &#x60;targeting&#x60; as &#x60;rawTargeting&#x60; on &#x60;POST /v1/ads/create&#x60;.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        Integer limit = 25; // Integer | Rows per page
        String after = "after_example"; // String | Cursor from paging.after of the previous page.
        try {
            ApiResponse<ListMetaSavedAudiences200Response> response = apiInstance.listMetaSavedAudiencesWithHttpInfo(accountId, adAccountId, limit, after);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#listMetaSavedAudiences");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |
| **limit** | **Integer**| Rows per page | [optional] [default to 25] |
| **after** | **String**| Cursor from paging.after of the previous page. | [optional] |

### Return type

ApiResponse<[**ListMetaSavedAudiences200Response**](ListMetaSavedAudiences200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Saved audiences |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **501** | Only supported on Meta ad accounts (facebook/instagram). |  -  |
| **429** | Meta throttled the request (code &#x60;rate_limited&#x60;, &#x60;platform: meta&#x60;). Every Meta throttle returns 429 here, even when Meta itself answers HTTP 400:  - 4, 17 and 32: app, user and page request limits - 613: per-object call limits - 80000-80014: business-use-case limits per ad account or business (e.g. 80000 ads insights, 80003 custom audiences, 80004 ads management, 80014 catalog batch)  Wait &#x60;Retry-After&#x60; seconds before retrying: Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, otherwise Meta&#39;s documented 60-second minimum. Business-use-case limits are scoped to one ad account, so other ad accounts are not affected.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |


## removeUsersFromAdAudience

> RemoveUsersFromAdAudience200Response removeUsersFromAdAudience(audienceId, addUsersToAdAudienceRequest)

Remove users from audience

Removes people from a customer list audience on Meta, Google Ads, TikTok, LinkedIn, Pinterest, X, Reddit, Snapchat or Microsoft Ads. Same body as &#x60;POST /v1/ads/audiences/{audienceId}/users&#x60;: plaintext keys are normalized and SHA-256 hashed exactly like an upload and hashed keys are sent as is, so a row removes the person it added.  - customer_list audiences only. Every other audience type returns 422, and a network without audiences returns 422 with code &#x60;feature_not_available&#x60;. - Max 10,000 users per request. The platform applies the removal asynchronously, so the audience size does not drop immediately. - TikTok, LinkedIn, Pinterest and Reddit match on email only: a row without an email counts in &#x60;invalid&#x60;, and a request with no email at all returns 400. X matches on email and &#x60;xHandle&#x60;, Google on email, phone and name with address, and Snapchat on email and phone, like the upload. - TikTok refuses a removal that would leave the audience under 1,000 people. - LinkedIn removes them right away. On a list created before 2026-11-24, Zernio removes them from the list it keeps and uploads what is left about a minute later. - &#x60;invalidEntrySamples&#x60; is filled on Meta only. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String audienceId = "audienceId_example"; // String | The Zernio audience id (the id field of GET /v1/ads/audiences), not the platform segment id.
        AddUsersToAdAudienceRequest addUsersToAdAudienceRequest = new AddUsersToAdAudienceRequest(); // AddUsersToAdAudienceRequest | 
        try {
            RemoveUsersFromAdAudience200Response result = apiInstance.removeUsersFromAdAudience(audienceId, addUsersToAdAudienceRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#removeUsersFromAdAudience");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **audienceId** | **String**| The Zernio audience id (the id field of GET /v1/ads/audiences), not the platform segment id. | |
| **addUsersToAdAudienceRequest** | [**AddUsersToAdAudienceRequest**](AddUsersToAdAudienceRequest.md)|  | |

### Return type

[**RemoveUsersFromAdAudience200Response**](RemoveUsersFromAdAudience200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Users removed |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **422** | The audience is not a customer_list, is on a network without member removal (code &#x60;feature_not_available&#x60;), or has no platform ID yet. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## removeUsersFromAdAudienceWithHttpInfo

> ApiResponse<RemoveUsersFromAdAudience200Response> removeUsersFromAdAudience removeUsersFromAdAudienceWithHttpInfo(audienceId, addUsersToAdAudienceRequest)

Remove users from audience

Removes people from a customer list audience on Meta, Google Ads, TikTok, LinkedIn, Pinterest, X, Reddit, Snapchat or Microsoft Ads. Same body as &#x60;POST /v1/ads/audiences/{audienceId}/users&#x60;: plaintext keys are normalized and SHA-256 hashed exactly like an upload and hashed keys are sent as is, so a row removes the person it added.  - customer_list audiences only. Every other audience type returns 422, and a network without audiences returns 422 with code &#x60;feature_not_available&#x60;. - Max 10,000 users per request. The platform applies the removal asynchronously, so the audience size does not drop immediately. - TikTok, LinkedIn, Pinterest and Reddit match on email only: a row without an email counts in &#x60;invalid&#x60;, and a request with no email at all returns 400. X matches on email and &#x60;xHandle&#x60;, Google on email, phone and name with address, and Snapchat on email and phone, like the upload. - TikTok refuses a removal that would leave the audience under 1,000 people. - LinkedIn removes them right away. On a list created before 2026-11-24, Zernio removes them from the list it keeps and uploads what is left about a minute later. - &#x60;invalidEntrySamples&#x60; is filled on Meta only. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String audienceId = "audienceId_example"; // String | The Zernio audience id (the id field of GET /v1/ads/audiences), not the platform segment id.
        AddUsersToAdAudienceRequest addUsersToAdAudienceRequest = new AddUsersToAdAudienceRequest(); // AddUsersToAdAudienceRequest | 
        try {
            ApiResponse<RemoveUsersFromAdAudience200Response> response = apiInstance.removeUsersFromAdAudienceWithHttpInfo(audienceId, addUsersToAdAudienceRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#removeUsersFromAdAudience");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **audienceId** | **String**| The Zernio audience id (the id field of GET /v1/ads/audiences), not the platform segment id. | |
| **addUsersToAdAudienceRequest** | [**AddUsersToAdAudienceRequest**](AddUsersToAdAudienceRequest.md)|  | |

### Return type

ApiResponse<[**RemoveUsersFromAdAudience200Response**](RemoveUsersFromAdAudience200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Users removed |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **422** | The audience is not a customer_list, is on a network without member removal (code &#x60;feature_not_available&#x60;), or has no platform ID yet. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## replaceAdAudienceCompanies

> ReplaceAdAudienceCompanies200Response replaceAdAudienceCompanies(audienceId, replaceAdAudienceCompaniesRequest)

Replace audience companies

Upload the company rows of a LinkedIn &#x60;company_list&#x60; audience (account-based marketing). LinkedIn-only, every other platform returns 422.  The initial list is sent with &#x60;companies&#x60; on &#x60;POST /v1/ads/audiences&#x60;; this endpoint is for every change after that.  ### Send the full list every time  A LinkedIn audience segment holds exactly one uploaded list, so the list you send here REPLACES the segment&#39;s list instead of being appended to it. Always send the full set of companies.  LinkedIn returns only the identifier of the uploaded file, never its rows, so the merge cannot be done for you. Keep the source list on your side.  ### How the matching behaves  - Rows are plain text (not hashed), matched against LinkedIn&#39;s own company graph. - Matching is asynchronous: LinkedIn takes up to 48h for a new audience and up to 24h for a later update, and the audience stays &#x60;processing&#x60; meanwhile. - LinkedIn does not document how quickly companies dropped from the list stop being targeted, so treat removals as eventual rather than immediate. - LinkedIn recommends at least 1,000 companies for a usable match rate, and caps a list at 300,000. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String audienceId = "audienceId_example"; // String | The Zernio audience id (the id field of GET /v1/ads/audiences), not the platform segment id.
        ReplaceAdAudienceCompaniesRequest replaceAdAudienceCompaniesRequest = new ReplaceAdAudienceCompaniesRequest(); // ReplaceAdAudienceCompaniesRequest | 
        try {
            ReplaceAdAudienceCompanies200Response result = apiInstance.replaceAdAudienceCompanies(audienceId, replaceAdAudienceCompaniesRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#replaceAdAudienceCompanies");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **audienceId** | **String**| The Zernio audience id (the id field of GET /v1/ads/audiences), not the platform segment id. | |
| **replaceAdAudienceCompaniesRequest** | [**ReplaceAdAudienceCompaniesRequest**](ReplaceAdAudienceCompaniesRequest.md)|  | |

### Return type

[**ReplaceAdAudienceCompanies200Response**](ReplaceAdAudienceCompanies200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **200** | Companies uploaded |  -  |
| **400** | Invalid input (malformed audienceId, empty companies array, a row with no identifier) |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **422** | Audience is not a company_list type, is not on LinkedIn, or has no platform ID yet |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **503** | An upstream service or database is temporarily unavailable. Retry after the indicated delay. A timed-out write may have completed upstream; check its outcome before resubmitting. |  * Retry-After - Minimum delay in seconds before retrying. <br>  |

## replaceAdAudienceCompaniesWithHttpInfo

> ApiResponse<ReplaceAdAudienceCompanies200Response> replaceAdAudienceCompanies replaceAdAudienceCompaniesWithHttpInfo(audienceId, replaceAdAudienceCompaniesRequest)

Replace audience companies

Upload the company rows of a LinkedIn &#x60;company_list&#x60; audience (account-based marketing). LinkedIn-only, every other platform returns 422.  The initial list is sent with &#x60;companies&#x60; on &#x60;POST /v1/ads/audiences&#x60;; this endpoint is for every change after that.  ### Send the full list every time  A LinkedIn audience segment holds exactly one uploaded list, so the list you send here REPLACES the segment&#39;s list instead of being appended to it. Always send the full set of companies.  LinkedIn returns only the identifier of the uploaded file, never its rows, so the merge cannot be done for you. Keep the source list on your side.  ### How the matching behaves  - Rows are plain text (not hashed), matched against LinkedIn&#39;s own company graph. - Matching is asynchronous: LinkedIn takes up to 48h for a new audience and up to 24h for a later update, and the audience stays &#x60;processing&#x60; meanwhile. - LinkedIn does not document how quickly companies dropped from the list stop being targeted, so treat removals as eventual rather than immediate. - LinkedIn recommends at least 1,000 companies for a usable match rate, and caps a list at 300,000. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String audienceId = "audienceId_example"; // String | The Zernio audience id (the id field of GET /v1/ads/audiences), not the platform segment id.
        ReplaceAdAudienceCompaniesRequest replaceAdAudienceCompaniesRequest = new ReplaceAdAudienceCompaniesRequest(); // ReplaceAdAudienceCompaniesRequest | 
        try {
            ApiResponse<ReplaceAdAudienceCompanies200Response> response = apiInstance.replaceAdAudienceCompaniesWithHttpInfo(audienceId, replaceAdAudienceCompaniesRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#replaceAdAudienceCompanies");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **audienceId** | **String**| The Zernio audience id (the id field of GET /v1/ads/audiences), not the platform segment id. | |
| **replaceAdAudienceCompaniesRequest** | [**ReplaceAdAudienceCompaniesRequest**](ReplaceAdAudienceCompaniesRequest.md)|  | |

### Return type

ApiResponse<[**ReplaceAdAudienceCompanies200Response**](ReplaceAdAudienceCompanies200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **200** | Companies uploaded |  -  |
| **400** | Invalid input (malformed audienceId, empty companies array, a row with no identifier) |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **422** | Audience is not a company_list type, is not on LinkedIn, or has no platform ID yet |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **503** | An upstream service or database is temporarily unavailable. Retry after the indicated delay. A timed-out write may have completed upstream; check its outcome before resubmitting. |  * Retry-After - Minimum delay in seconds before retrying. <br>  |


## updateAdAudience

> CreateAdAudience201Response updateAdAudience(audienceId, updateAdAudienceRequest)

Update an audience

Renames or redescribes an audience, replaces a saved targeting audience&#39;s rules, or changes the rules of a Google Ads website or combined list.  ### &#x60;saved_targeting&#x60; audiences  They accept &#x60;name&#x60;, &#x60;description&#x60;, and &#x60;spec&#x60;. &#x60;spec&#x60; is a full replacement (no merge), Zernio-only, with no platform call.  Ads already created from a saved_targeting audience are unaffected: they snapshot the targeting at creation.  ### Platform audiences (uploaded/website/lookalike)  - They accept &#x60;name&#x60; and &#x60;description&#x60; (and &#x60;membershipStatus&#x60; on Google Ads user lists, below), updated on the platform first and then mirrored locally. - &#x60;spec&#x60; returns 400 for them. Google Ads website and combined lists take their own rule fields (below). - Meta and Google Ads update them; other platforms return 501.  ### Google Ads user lists  - A list made in Google Ads is updated the same way: list its ad account (GET /v1/ads/audiences) and send its &#x60;id&#x60; or its Google list id. - A name another list of the account already uses returns 400 on &#x60;name&#x60;. - A list Google keeps read-only (a Google system list, a list another account shares with this one, a lookalike list) returns 422 &#x60;feature_not_available&#x60;. - &#x60;membershipStatus&#x60; closes (&#x60;closed&#x60;) or reopens (&#x60;open&#x60;) the list. A closed list gains no new members and cannot be used for targeting, and it can be reopened, unlike a delete. - Google says campaigns and ad groups that target a closed list may stop serving. - Other platforms return 422 &#x60;feature_not_available&#x60; on &#x60;membershipStatus&#x60;, and a &#x60;saved_targeting&#x60; audience 400.  ### Google Ads list rules  GET /v1/ads/audiences/{audienceId} shows the current rules in &#x60;platformData.websiteRule&#x60; and &#x60;platformData.combinedListRules&#x60;. Each field below is the full new value: the list gets exactly what you send.  - **Website (rule-based) list:** &#x60;urlContains&#x60; is the set of URL rules. A visitor of a page whose URL contains any one of them joins. &#x60;[]&#x60; or &#x60;null&#x60; makes it all visitors. - &#x60;retentionDays&#x60; (1-540) is how long a visitor stays. If you send only one of &#x60;urlContains&#x60; and &#x60;retentionDays&#x60;, the other stays as it is. - Example: &#x60;{ \&quot;urlContains\&quot;: [\&quot;pricing\&quot;, \&quot;signup\&quot;], \&quot;retentionDays\&quot;: 90 }&#x60;. - A rule with conditions &#x60;urlContains&#x60; cannot express (custom events, several conditions in one rule, rules that must all match, exclusions) returns 422 on &#x60;urlContains&#x60;, so nothing is dropped. &#x60;retentionDays&#x60; alone still works: it keeps every condition and changes only the windows. - If the rules keep visitors for different numbers of days, send &#x60;retentionDays&#x60; with &#x60;urlContains&#x60;. - **Combined (logical) list:** &#x60;combinedListRules&#x60; is the set of rules. Each rule has an &#x60;operator&#x60; (&#x60;any&#x60;, &#x60;all&#x60; or &#x60;none&#x60;) and the Google list ids it applies to. A person must match every rule to be a member. - To take a list out of a combined list (for example, before you delete it), send the rules without it. - Lists Google does not have, or the list itself, return 400 on &#x60;combinedListRules&#x60;, with one entry per list in &#x60;details.errors&#x60;. - A rule field on Meta returns 422. A website field on a combined list, or &#x60;combinedListRules&#x60; on a website list, returns 400. - A field Google refuses returns 400 &#x60;invalid_field_value&#x60; on that field, with Google&#39;s reason. - Google does not document whether a list keeps its members after a rule change. It may count them again from the new rule.  With &#x60;stage: true&#x60;, the staged change shows the audience&#39;s live name and description as the values the update replaces. For a Google list, it also shows the live &#x60;membershipStatus&#x60; and the live &#x60;urlContains&#x60;, &#x60;retentionDays&#x60; or &#x60;combinedListRules&#x60;, and keeps Google&#39;s full rule in &#x60;googleRule&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String audienceId = "audienceId_example"; // String | The Zernio audience id (the id field of GET /v1/ads/audiences). For a Google Ads user list, its Google list id (`platformAudienceId`, the id campaign targeting takes) works too, once GET /v1/ads/audiences has listed its ad account.
        UpdateAdAudienceRequest updateAdAudienceRequest = new UpdateAdAudienceRequest(); // UpdateAdAudienceRequest | 
        try {
            CreateAdAudience201Response result = apiInstance.updateAdAudience(audienceId, updateAdAudienceRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#updateAdAudience");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **audienceId** | **String**| The Zernio audience id (the id field of GET /v1/ads/audiences). For a Google Ads user list, its Google list id (&#x60;platformAudienceId&#x60;, the id campaign targeting takes) works too, once GET /v1/ads/audiences has listed its ad account. | |
| **updateAdAudienceRequest** | [**UpdateAdAudienceRequest**](UpdateAdAudienceRequest.md)|  | |

### Return type

[**CreateAdAudience201Response**](CreateAdAudience201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Audience updated |  -  |
| **400** | Invalid body (no fields provided, malformed spec, spec on a platform audience), a Google list rule field on the wrong list type, member lists Google does not have (&#x60;details.errors&#x60;), or a rule Google refuses |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **422** | The audience has no platform counterpart to update, Google Ads keeps the user list read-only, a list rule field or &#x60;membershipStatus&#x60; was sent for a network other than Google Ads, or &#x60;urlContains&#x60; would drop conditions it cannot express (code &#x60;feature_not_available&#x60;) |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Platform audience updates are only supported on Meta and Google Ads |  -  |
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |

## updateAdAudienceWithHttpInfo

> ApiResponse<CreateAdAudience201Response> updateAdAudience updateAdAudienceWithHttpInfo(audienceId, updateAdAudienceRequest)

Update an audience

Renames or redescribes an audience, replaces a saved targeting audience&#39;s rules, or changes the rules of a Google Ads website or combined list.  ### &#x60;saved_targeting&#x60; audiences  They accept &#x60;name&#x60;, &#x60;description&#x60;, and &#x60;spec&#x60;. &#x60;spec&#x60; is a full replacement (no merge), Zernio-only, with no platform call.  Ads already created from a saved_targeting audience are unaffected: they snapshot the targeting at creation.  ### Platform audiences (uploaded/website/lookalike)  - They accept &#x60;name&#x60; and &#x60;description&#x60; (and &#x60;membershipStatus&#x60; on Google Ads user lists, below), updated on the platform first and then mirrored locally. - &#x60;spec&#x60; returns 400 for them. Google Ads website and combined lists take their own rule fields (below). - Meta and Google Ads update them; other platforms return 501.  ### Google Ads user lists  - A list made in Google Ads is updated the same way: list its ad account (GET /v1/ads/audiences) and send its &#x60;id&#x60; or its Google list id. - A name another list of the account already uses returns 400 on &#x60;name&#x60;. - A list Google keeps read-only (a Google system list, a list another account shares with this one, a lookalike list) returns 422 &#x60;feature_not_available&#x60;. - &#x60;membershipStatus&#x60; closes (&#x60;closed&#x60;) or reopens (&#x60;open&#x60;) the list. A closed list gains no new members and cannot be used for targeting, and it can be reopened, unlike a delete. - Google says campaigns and ad groups that target a closed list may stop serving. - Other platforms return 422 &#x60;feature_not_available&#x60; on &#x60;membershipStatus&#x60;, and a &#x60;saved_targeting&#x60; audience 400.  ### Google Ads list rules  GET /v1/ads/audiences/{audienceId} shows the current rules in &#x60;platformData.websiteRule&#x60; and &#x60;platformData.combinedListRules&#x60;. Each field below is the full new value: the list gets exactly what you send.  - **Website (rule-based) list:** &#x60;urlContains&#x60; is the set of URL rules. A visitor of a page whose URL contains any one of them joins. &#x60;[]&#x60; or &#x60;null&#x60; makes it all visitors. - &#x60;retentionDays&#x60; (1-540) is how long a visitor stays. If you send only one of &#x60;urlContains&#x60; and &#x60;retentionDays&#x60;, the other stays as it is. - Example: &#x60;{ \&quot;urlContains\&quot;: [\&quot;pricing\&quot;, \&quot;signup\&quot;], \&quot;retentionDays\&quot;: 90 }&#x60;. - A rule with conditions &#x60;urlContains&#x60; cannot express (custom events, several conditions in one rule, rules that must all match, exclusions) returns 422 on &#x60;urlContains&#x60;, so nothing is dropped. &#x60;retentionDays&#x60; alone still works: it keeps every condition and changes only the windows. - If the rules keep visitors for different numbers of days, send &#x60;retentionDays&#x60; with &#x60;urlContains&#x60;. - **Combined (logical) list:** &#x60;combinedListRules&#x60; is the set of rules. Each rule has an &#x60;operator&#x60; (&#x60;any&#x60;, &#x60;all&#x60; or &#x60;none&#x60;) and the Google list ids it applies to. A person must match every rule to be a member. - To take a list out of a combined list (for example, before you delete it), send the rules without it. - Lists Google does not have, or the list itself, return 400 on &#x60;combinedListRules&#x60;, with one entry per list in &#x60;details.errors&#x60;. - A rule field on Meta returns 422. A website field on a combined list, or &#x60;combinedListRules&#x60; on a website list, returns 400. - A field Google refuses returns 400 &#x60;invalid_field_value&#x60; on that field, with Google&#39;s reason. - Google does not document whether a list keeps its members after a rule change. It may count them again from the new rule.  With &#x60;stage: true&#x60;, the staged change shows the audience&#39;s live name and description as the values the update replaces. For a Google list, it also shows the live &#x60;membershipStatus&#x60; and the live &#x60;urlContains&#x60;, &#x60;retentionDays&#x60; or &#x60;combinedListRules&#x60;, and keeps Google&#39;s full rule in &#x60;googleRule&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAudiencesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAudiencesApi apiInstance = new AdAudiencesApi(defaultClient);
        String audienceId = "audienceId_example"; // String | The Zernio audience id (the id field of GET /v1/ads/audiences). For a Google Ads user list, its Google list id (`platformAudienceId`, the id campaign targeting takes) works too, once GET /v1/ads/audiences has listed its ad account.
        UpdateAdAudienceRequest updateAdAudienceRequest = new UpdateAdAudienceRequest(); // UpdateAdAudienceRequest | 
        try {
            ApiResponse<CreateAdAudience201Response> response = apiInstance.updateAdAudienceWithHttpInfo(audienceId, updateAdAudienceRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAudiencesApi#updateAdAudience");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **audienceId** | **String**| The Zernio audience id (the id field of GET /v1/ads/audiences). For a Google Ads user list, its Google list id (&#x60;platformAudienceId&#x60;, the id campaign targeting takes) works too, once GET /v1/ads/audiences has listed its ad account. | |
| **updateAdAudienceRequest** | [**UpdateAdAudienceRequest**](UpdateAdAudienceRequest.md)|  | |

### Return type

ApiResponse<[**CreateAdAudience201Response**](CreateAdAudience201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Audience updated |  -  |
| **400** | Invalid body (no fields provided, malformed spec, spec on a platform audience), a Google list rule field on the wrong list type, member lists Google does not have (&#x60;details.errors&#x60;), or a rule Google refuses |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **422** | The audience has no platform counterpart to update, Google Ads keeps the user list read-only, a list rule field or &#x60;membershipStatus&#x60; was sent for a network other than Google Ads, or &#x60;urlContains&#x60; would drop conditions it cannot express (code &#x60;feature_not_available&#x60;) |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Platform audience updates are only supported on Meta and Google Ads |  -  |
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |

