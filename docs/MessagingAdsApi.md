# MessagingAdsApi

All URIs are relative to *https://zernio.com/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createCallAd**](MessagingAdsApi.md#createCallAd) | **POST** /v1/ads/call | Create Click-to-Call ad |
| [**createCallAdWithHttpInfo**](MessagingAdsApi.md#createCallAdWithHttpInfo) | **POST** /v1/ads/call | Create Click-to-Call ad |
| [**createCtwaAd**](MessagingAdsApi.md#createCtwaAd) | **POST** /v1/ads/ctwa | Create CTWA ad (deprecated) |
| [**createCtwaAdWithHttpInfo**](MessagingAdsApi.md#createCtwaAdWithHttpInfo) | **POST** /v1/ads/ctwa | Create CTWA ad (deprecated) |
| [**createMessagingAd**](MessagingAdsApi.md#createMessagingAd) | **POST** /v1/ads/messaging | Create messaging ad |
| [**createMessagingAdWithHttpInfo**](MessagingAdsApi.md#createMessagingAdWithHttpInfo) | **POST** /v1/ads/messaging | Create messaging ad |
| [**listAdPresets**](MessagingAdsApi.md#listAdPresets) | **GET** /v1/ads/presets | List ad presets |
| [**listAdPresetsWithHttpInfo**](MessagingAdsApi.md#listAdPresetsWithHttpInfo) | **GET** /v1/ads/presets | List ad presets |



## createCallAd

> AdValidationResult createCallAd(createCallAdRequest, idempotencyKey)

Create Click-to-Call ad

Creates a Meta ad with a Call Now button that dials your phone number, optimized for quality calls.  Same shape and flow as POST /v1/ads/ctwa, but the CTA is CALL_NOW dialing &#x60;phoneNumber&#x60; via a tel: link. Supports the same single-creative and multi-creative shapes as CTWA.  - The ad set is destination_type PHONE_CALL optimizing QUALITY_CALL. - The campaign objective defaults to OUTCOME_LEADS.  ### Idempotency  This endpoint is not idempotent at the platform level: a blind retry creates a second campaign/ad set/ad. Send an &#x60;Idempotency-Key&#x60; header to make retries safe.  The first request with a given key creates the ad and we store the response. A retry with the same key replays that exact response (with &#x60;Idempotent-Replayed: true&#x60;) instead of creating duplicates.  - Reusing a key with a different body returns 422. - A key whose first request is still in flight returns 409 (retry after a short backoff). - If the first request is cut off mid-create (for example by a function timeout), its key can stay in progress and keep returning 409 until it expires. Use a new key to retry sooner, after checking whether the ad was created.  Keys are scoped to your credential and expire after 24h. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.MessagingAdsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        MessagingAdsApi apiInstance = new MessagingAdsApi(defaultClient);
        CreateCallAdRequest createCallAdRequest = new CreateCallAdRequest(); // CreateCallAdRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            AdValidationResult result = apiInstance.createCallAd(createCallAdRequest, idempotencyKey);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessagingAdsApi#createCallAd");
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
| **createCallAdRequest** | [**CreateCallAdRequest**](CreateCallAdRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

[**AdValidationResult**](AdValidationResult.md)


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
| **200** | &#x60;validateOnly: true&#x60; only. Meta accepted every node; nothing was created. |  -  |
| **201** | Ad(s) created and submitted for review. The route shares its handler with &#x60;POST /v1/ads/ctwa&#x60;, so the body is the same tagged union discriminated by &#x60;adType&#x60;: &#x60;single&#x60; carries &#x60;{ adType, ad, message }&#x60;, and &#x60;multi&#x60; carries &#x60;{ adType, ads, platformCampaignId, platformAdSetId, message }&#x60;.  |  -  |
| **400** | Invalid input |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Meta only (code &#x60;rate_limited&#x60;). Meta puts a security hold lasting days (code 31, subcode 3858385, \&quot;Please authenticate your account\&quot;) on ad accounts that receive bursts of ad writes, and it counts &#x60;validateOnly&#x60; checks as writes.  Creates here are every request that creates ad objects on the ad account: &#x60;POST /v1/ads/create&#x60;, &#x60;/boost&#x60;, &#x60;/campaigns&#x60;, &#x60;/messaging&#x60;, &#x60;/ctwa&#x60; and &#x60;/call&#x60; (each including &#x60;validateOnly&#x60;), the three duplicate routes, and a creative rebuilt by &#x60;PUT /v1/ads/{adId}&#x60; or &#x60;PATCH /v1/ads/{adId}/tracking-tags&#x60;. One request counts as one create, however many objects it writes.  To keep integrations out of that hold, Zernio:  - runs creates for one Meta ad account one at a time (a parallel request waits up to 60 seconds for its turn); - allows at most 30 creates per ad account in any rolling 5 minutes, &#x60;validateOnly&#x60; included.  A 429 here means one of the two was hit. &#x60;details.adAccountId&#x60; names the ad account and &#x60;details.reason&#x60; says which:  - &#x60;ad_account_busy&#x60;: another create on the ad account was still running after the 60-second wait (&#x60;Retry-After: 15&#x60;); - &#x60;ad_account_write_cap&#x60;: the 30 creates in 5 minutes are used up (&#x60;Retry-After&#x60; counts down to the next free slot).  Wait &#x60;Retry-After&#x60; seconds and send creates for that ad account sequentially. Other ad accounts are not affected.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **403** | Returned with one of these codes:  - &#x60;ads_allowance_exceeded&#x60;: the team has no payment method on file and has reached the 500 free live ads. Add a card to resume. - &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;. - &#x60;ad_account_not_selected&#x60;, fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. - &#x60;insufficient_permissions&#x60;: the Facebook user behind the connection&#39;s token lacks the Advertise permission on the Meta ad account, or the token lacks &#x60;ads_management&#x60; (Meta subcode 2490585, 2490591 or 4841020; see &#x60;ErrorResponse.details&#x60;).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | No Facebook Page resolved for the account |  -  |
| **502** | Meta accepted the request then failed to produce the media (upload session, chunk transfer, processing timeout, or a response with no image hash). Inspect &#x60;platformError.reason&#x60;. |  -  |

## createCallAdWithHttpInfo

> ApiResponse<AdValidationResult> createCallAd createCallAdWithHttpInfo(createCallAdRequest, idempotencyKey)

Create Click-to-Call ad

Creates a Meta ad with a Call Now button that dials your phone number, optimized for quality calls.  Same shape and flow as POST /v1/ads/ctwa, but the CTA is CALL_NOW dialing &#x60;phoneNumber&#x60; via a tel: link. Supports the same single-creative and multi-creative shapes as CTWA.  - The ad set is destination_type PHONE_CALL optimizing QUALITY_CALL. - The campaign objective defaults to OUTCOME_LEADS.  ### Idempotency  This endpoint is not idempotent at the platform level: a blind retry creates a second campaign/ad set/ad. Send an &#x60;Idempotency-Key&#x60; header to make retries safe.  The first request with a given key creates the ad and we store the response. A retry with the same key replays that exact response (with &#x60;Idempotent-Replayed: true&#x60;) instead of creating duplicates.  - Reusing a key with a different body returns 422. - A key whose first request is still in flight returns 409 (retry after a short backoff). - If the first request is cut off mid-create (for example by a function timeout), its key can stay in progress and keep returning 409 until it expires. Use a new key to retry sooner, after checking whether the ad was created.  Keys are scoped to your credential and expire after 24h. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.MessagingAdsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        MessagingAdsApi apiInstance = new MessagingAdsApi(defaultClient);
        CreateCallAdRequest createCallAdRequest = new CreateCallAdRequest(); // CreateCallAdRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            ApiResponse<AdValidationResult> response = apiInstance.createCallAdWithHttpInfo(createCallAdRequest, idempotencyKey);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling MessagingAdsApi#createCallAd");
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
| **createCallAdRequest** | [**CreateCallAdRequest**](CreateCallAdRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

ApiResponse<[**AdValidationResult**](AdValidationResult.md)>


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
| **200** | &#x60;validateOnly: true&#x60; only. Meta accepted every node; nothing was created. |  -  |
| **201** | Ad(s) created and submitted for review. The route shares its handler with &#x60;POST /v1/ads/ctwa&#x60;, so the body is the same tagged union discriminated by &#x60;adType&#x60;: &#x60;single&#x60; carries &#x60;{ adType, ad, message }&#x60;, and &#x60;multi&#x60; carries &#x60;{ adType, ads, platformCampaignId, platformAdSetId, message }&#x60;.  |  -  |
| **400** | Invalid input |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Meta only (code &#x60;rate_limited&#x60;). Meta puts a security hold lasting days (code 31, subcode 3858385, \&quot;Please authenticate your account\&quot;) on ad accounts that receive bursts of ad writes, and it counts &#x60;validateOnly&#x60; checks as writes.  Creates here are every request that creates ad objects on the ad account: &#x60;POST /v1/ads/create&#x60;, &#x60;/boost&#x60;, &#x60;/campaigns&#x60;, &#x60;/messaging&#x60;, &#x60;/ctwa&#x60; and &#x60;/call&#x60; (each including &#x60;validateOnly&#x60;), the three duplicate routes, and a creative rebuilt by &#x60;PUT /v1/ads/{adId}&#x60; or &#x60;PATCH /v1/ads/{adId}/tracking-tags&#x60;. One request counts as one create, however many objects it writes.  To keep integrations out of that hold, Zernio:  - runs creates for one Meta ad account one at a time (a parallel request waits up to 60 seconds for its turn); - allows at most 30 creates per ad account in any rolling 5 minutes, &#x60;validateOnly&#x60; included.  A 429 here means one of the two was hit. &#x60;details.adAccountId&#x60; names the ad account and &#x60;details.reason&#x60; says which:  - &#x60;ad_account_busy&#x60;: another create on the ad account was still running after the 60-second wait (&#x60;Retry-After: 15&#x60;); - &#x60;ad_account_write_cap&#x60;: the 30 creates in 5 minutes are used up (&#x60;Retry-After&#x60; counts down to the next free slot).  Wait &#x60;Retry-After&#x60; seconds and send creates for that ad account sequentially. Other ad accounts are not affected.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **403** | Returned with one of these codes:  - &#x60;ads_allowance_exceeded&#x60;: the team has no payment method on file and has reached the 500 free live ads. Add a card to resume. - &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;. - &#x60;ad_account_not_selected&#x60;, fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. - &#x60;insufficient_permissions&#x60;: the Facebook user behind the connection&#39;s token lacks the Advertise permission on the Meta ad account, or the token lacks &#x60;ads_management&#x60; (Meta subcode 2490585, 2490591 or 4841020; see &#x60;ErrorResponse.details&#x60;).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | No Facebook Page resolved for the account |  -  |
| **502** | Meta accepted the request then failed to produce the media (upload session, chunk transfer, processing timeout, or a response with no image hash). Inspect &#x60;platformError.reason&#x60;. |  -  |


## createCtwaAd

> AdValidationResult createCtwaAd(ctwaAdRequestBody, idempotencyKey)

Create CTWA ad (deprecated)

Deprecated: use POST /v1/ads/messaging with &#x60;destination: whatsapp&#x60;. This endpoint stays available for back-compat; no removal planned.  Creates one or more Click-to-WhatsApp (CTWA) ads on Meta under a single campaign and ad set. When tapped, each ad opens a WhatsApp conversation with the business attached to the supplied Facebook Page.  The full hierarchy (campaign, ad set, creative(s), ad(s)) is created and activated in one call. The CTA is locked to WHATSAPP_MESSAGE and the destination is hard-coded to api.whatsapp.com/send. Meta resolves the actual WhatsApp number from the Page-to-WA pairing configured in Page settings or Business Manager.  ### Request shapes  Two mutually exclusive shapes:  - **Single-creative**: supply top-level &#x60;headline&#x60;, &#x60;body&#x60;, and one of &#x60;imageUrl&#x60; / &#x60;video&#x60;, or a &#x60;platformPostId&#x60; / &#x60;objectStoryId&#x60; reference. Creates 1 campaign + 1 ad set + 1 ad. - **Multi-creative**: supply a &#x60;creatives[]&#x60; array with N entries (each carrying fresh media and copy or an existing post reference). Creates 1 campaign + 1 ad set + N ads sharing budget and targeting.  Multi-creative lets Meta A/B the creatives inside a single auction instead of fragmenting budget across N parallel campaigns. It is recommended when launching multiple creative variants for the same campaign.  Existing posts and reels are supported through &#x60;platformPostId&#x60; (alias &#x60;existingPostId&#x60;) or &#x60;objectStoryId&#x60;, either per creative or at the top level. Omit fresh media and copy for that creative.  Optional &#x60;whatsappPhoneNumber&#x60; selects a number already paired with the Page (WhatsApp destination only).  ### Attach shape  Send &#x60;adSetId&#x60; (with either creative shape) to add the ads to an EXISTING messaging ad set instead of building a campaign. The ad set keeps its learning phase, which makes this the way to refresh a CTWA creative without resetting delivery.  The ad set then owns budget, targeting and schedule. So &#x60;budgetAmount&#x60;, &#x60;budgetType&#x60;, &#x60;endDate&#x60;, &#x60;objective&#x60;, &#x60;countries&#x60;, &#x60;interests&#x60; and &#x60;audienceId&#x60; are rejected with a 400 alongside it rather than silently dropped.  The target ad set&#39;s &#x60;destination_type&#x60; must match the ad&#39;s destination (a WhatsApp ad needs a &#x60;WHATSAPP&#x60; ad set). Otherwise Meta would accept an ad that never delivers.  ### Prerequisites  Enforced by Meta and surfaced as platform_error on failure:  - The Facebook Page must be paired with a verified WhatsApp Business number. - The WhatsApp Business Account must be business-verified. - The Meta access token must carry ads_management.  ### WhatsApp number prerequisite  Link the WhatsApp number to the Facebook Page used for the ad before creating it: Meta checks the pairing at creation. Link it from either:  - the WhatsApp Business app (Settings &gt; Business tools &gt; Facebook &amp; Instagram); - the Page settings (Linked accounts &gt; WhatsApp).  Linking does not affect the number&#39;s WhatsApp connection in Zernio (Cloud API or coexistence), so no reconnect or re-sync is needed.  If Meta creates a new ad set without the requested &#x60;whatsappPhoneNumber&#x60;, the 201 response carries a &#x60;warnings&#x60; entry. This can happen even when the number is linked (Meta can drop a Page&#39;s second linked number).  ### Idempotency  This endpoint is not idempotent at the platform level: a blind retry creates a second campaign/ad set/ad. Send an &#x60;Idempotency-Key&#x60; header to make retries safe.  - The first request with a given key creates the ad and we store the response. - A retry with the same key replays that exact response (with &#x60;Idempotent-Replayed: true&#x60;) instead of creating duplicates. - Reusing a key with a different body returns 422. - A key whose first request is still in flight returns 409 (retry after a short backoff). - If the first request is cut off mid-create (for example by a function timeout), its key can stay in progress and keep returning 409 until it expires. Use a new key to retry sooner, after checking whether the ad was created. - Keys are scoped to your credential and expire after 24h. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.MessagingAdsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        MessagingAdsApi apiInstance = new MessagingAdsApi(defaultClient);
        CtwaAdRequestBody ctwaAdRequestBody = new CtwaAdRequestBody(); // CtwaAdRequestBody | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            AdValidationResult result = apiInstance.createCtwaAd(ctwaAdRequestBody, idempotencyKey);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessagingAdsApi#createCtwaAd");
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
| **ctwaAdRequestBody** | [**CtwaAdRequestBody**](CtwaAdRequestBody.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

[**AdValidationResult**](AdValidationResult.md)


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
| **200** | &#x60;validateOnly: true&#x60; only. Meta accepted every node; nothing was created. |  -  |
| **201** | CTWA ad(s) created and submitted to Meta for review. Response is a tagged union discriminated by &#x60;adType&#x60;:  - &#x60;adType: \&quot;single\&quot;&#x60; → single-creative request: &#x60;{ adType, ad,   message }&#x60; where &#x60;ad&#x60; is the persisted Ad document. - &#x60;adType: \&quot;multi\&quot;&#x60; → multi-creative request: &#x60;{ adType, ads,   platformCampaignId, platformAdSetId, message }&#x60; where &#x60;ads&#x60; is   the array of N persisted Ad documents all sharing the returned   campaign and ad set IDs.  Generated SDK clients can narrow on &#x60;adType&#x60; instead of sniffing for field presence.  |  -  |
| **400** | Invalid body. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Meta only (code &#x60;rate_limited&#x60;). Meta puts a security hold lasting days (code 31, subcode 3858385, \&quot;Please authenticate your account\&quot;) on ad accounts that receive bursts of ad writes, and it counts &#x60;validateOnly&#x60; checks as writes.  Creates here are every request that creates ad objects on the ad account: &#x60;POST /v1/ads/create&#x60;, &#x60;/boost&#x60;, &#x60;/campaigns&#x60;, &#x60;/messaging&#x60;, &#x60;/ctwa&#x60; and &#x60;/call&#x60; (each including &#x60;validateOnly&#x60;), the three duplicate routes, and a creative rebuilt by &#x60;PUT /v1/ads/{adId}&#x60; or &#x60;PATCH /v1/ads/{adId}/tracking-tags&#x60;. One request counts as one create, however many objects it writes.  To keep integrations out of that hold, Zernio:  - runs creates for one Meta ad account one at a time (a parallel request waits up to 60 seconds for its turn); - allows at most 30 creates per ad account in any rolling 5 minutes, &#x60;validateOnly&#x60; included.  A 429 here means one of the two was hit. &#x60;details.adAccountId&#x60; names the ad account and &#x60;details.reason&#x60; says which:  - &#x60;ad_account_busy&#x60;: another create on the ad account was still running after the 60-second wait (&#x60;Retry-After: 15&#x60;); - &#x60;ad_account_write_cap&#x60;: the 30 creates in 5 minutes are used up (&#x60;Retry-After&#x60; counts down to the next free slot).  Wait &#x60;Retry-After&#x60; seconds and send creates for that ad account sequentially. Other ad accounts are not affected.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **403** | Forbidden. Also returned with these codes:  - &#x60;ads_allowance_exceeded&#x60;: the team has no payment method on file and has reached the 500 free live ads. Add a card to resume. - &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;. - &#x60;ad_account_not_selected&#x60; fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected. - &#x60;insufficient_permissions&#x60;: the Facebook user behind the token lacks the Advertise permission on the Meta ad account, or the token lacks &#x60;ads_management&#x60; (Meta subcode 2490585, 2490591 or 4841020; see &#x60;ErrorResponse.details&#x60;).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | Page is not connected to a verified WhatsApp number, or code &#x60;ad_account_unusable&#x60; when Meta refuses writes on the ad account (see &#x60;ErrorResponse.details&#x60;). |  -  |
| **502** | Meta rejected the request (e.g. WABA business verification missing). Inspect &#x60;platformError&#x60; for the upstream Meta payload.  |  -  |

## createCtwaAdWithHttpInfo

> ApiResponse<AdValidationResult> createCtwaAd createCtwaAdWithHttpInfo(ctwaAdRequestBody, idempotencyKey)

Create CTWA ad (deprecated)

Deprecated: use POST /v1/ads/messaging with &#x60;destination: whatsapp&#x60;. This endpoint stays available for back-compat; no removal planned.  Creates one or more Click-to-WhatsApp (CTWA) ads on Meta under a single campaign and ad set. When tapped, each ad opens a WhatsApp conversation with the business attached to the supplied Facebook Page.  The full hierarchy (campaign, ad set, creative(s), ad(s)) is created and activated in one call. The CTA is locked to WHATSAPP_MESSAGE and the destination is hard-coded to api.whatsapp.com/send. Meta resolves the actual WhatsApp number from the Page-to-WA pairing configured in Page settings or Business Manager.  ### Request shapes  Two mutually exclusive shapes:  - **Single-creative**: supply top-level &#x60;headline&#x60;, &#x60;body&#x60;, and one of &#x60;imageUrl&#x60; / &#x60;video&#x60;, or a &#x60;platformPostId&#x60; / &#x60;objectStoryId&#x60; reference. Creates 1 campaign + 1 ad set + 1 ad. - **Multi-creative**: supply a &#x60;creatives[]&#x60; array with N entries (each carrying fresh media and copy or an existing post reference). Creates 1 campaign + 1 ad set + N ads sharing budget and targeting.  Multi-creative lets Meta A/B the creatives inside a single auction instead of fragmenting budget across N parallel campaigns. It is recommended when launching multiple creative variants for the same campaign.  Existing posts and reels are supported through &#x60;platformPostId&#x60; (alias &#x60;existingPostId&#x60;) or &#x60;objectStoryId&#x60;, either per creative or at the top level. Omit fresh media and copy for that creative.  Optional &#x60;whatsappPhoneNumber&#x60; selects a number already paired with the Page (WhatsApp destination only).  ### Attach shape  Send &#x60;adSetId&#x60; (with either creative shape) to add the ads to an EXISTING messaging ad set instead of building a campaign. The ad set keeps its learning phase, which makes this the way to refresh a CTWA creative without resetting delivery.  The ad set then owns budget, targeting and schedule. So &#x60;budgetAmount&#x60;, &#x60;budgetType&#x60;, &#x60;endDate&#x60;, &#x60;objective&#x60;, &#x60;countries&#x60;, &#x60;interests&#x60; and &#x60;audienceId&#x60; are rejected with a 400 alongside it rather than silently dropped.  The target ad set&#39;s &#x60;destination_type&#x60; must match the ad&#39;s destination (a WhatsApp ad needs a &#x60;WHATSAPP&#x60; ad set). Otherwise Meta would accept an ad that never delivers.  ### Prerequisites  Enforced by Meta and surfaced as platform_error on failure:  - The Facebook Page must be paired with a verified WhatsApp Business number. - The WhatsApp Business Account must be business-verified. - The Meta access token must carry ads_management.  ### WhatsApp number prerequisite  Link the WhatsApp number to the Facebook Page used for the ad before creating it: Meta checks the pairing at creation. Link it from either:  - the WhatsApp Business app (Settings &gt; Business tools &gt; Facebook &amp; Instagram); - the Page settings (Linked accounts &gt; WhatsApp).  Linking does not affect the number&#39;s WhatsApp connection in Zernio (Cloud API or coexistence), so no reconnect or re-sync is needed.  If Meta creates a new ad set without the requested &#x60;whatsappPhoneNumber&#x60;, the 201 response carries a &#x60;warnings&#x60; entry. This can happen even when the number is linked (Meta can drop a Page&#39;s second linked number).  ### Idempotency  This endpoint is not idempotent at the platform level: a blind retry creates a second campaign/ad set/ad. Send an &#x60;Idempotency-Key&#x60; header to make retries safe.  - The first request with a given key creates the ad and we store the response. - A retry with the same key replays that exact response (with &#x60;Idempotent-Replayed: true&#x60;) instead of creating duplicates. - Reusing a key with a different body returns 422. - A key whose first request is still in flight returns 409 (retry after a short backoff). - If the first request is cut off mid-create (for example by a function timeout), its key can stay in progress and keep returning 409 until it expires. Use a new key to retry sooner, after checking whether the ad was created. - Keys are scoped to your credential and expire after 24h. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.MessagingAdsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        MessagingAdsApi apiInstance = new MessagingAdsApi(defaultClient);
        CtwaAdRequestBody ctwaAdRequestBody = new CtwaAdRequestBody(); // CtwaAdRequestBody | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            ApiResponse<AdValidationResult> response = apiInstance.createCtwaAdWithHttpInfo(ctwaAdRequestBody, idempotencyKey);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling MessagingAdsApi#createCtwaAd");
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
| **ctwaAdRequestBody** | [**CtwaAdRequestBody**](CtwaAdRequestBody.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

ApiResponse<[**AdValidationResult**](AdValidationResult.md)>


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
| **200** | &#x60;validateOnly: true&#x60; only. Meta accepted every node; nothing was created. |  -  |
| **201** | CTWA ad(s) created and submitted to Meta for review. Response is a tagged union discriminated by &#x60;adType&#x60;:  - &#x60;adType: \&quot;single\&quot;&#x60; → single-creative request: &#x60;{ adType, ad,   message }&#x60; where &#x60;ad&#x60; is the persisted Ad document. - &#x60;adType: \&quot;multi\&quot;&#x60; → multi-creative request: &#x60;{ adType, ads,   platformCampaignId, platformAdSetId, message }&#x60; where &#x60;ads&#x60; is   the array of N persisted Ad documents all sharing the returned   campaign and ad set IDs.  Generated SDK clients can narrow on &#x60;adType&#x60; instead of sniffing for field presence.  |  -  |
| **400** | Invalid body. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Meta only (code &#x60;rate_limited&#x60;). Meta puts a security hold lasting days (code 31, subcode 3858385, \&quot;Please authenticate your account\&quot;) on ad accounts that receive bursts of ad writes, and it counts &#x60;validateOnly&#x60; checks as writes.  Creates here are every request that creates ad objects on the ad account: &#x60;POST /v1/ads/create&#x60;, &#x60;/boost&#x60;, &#x60;/campaigns&#x60;, &#x60;/messaging&#x60;, &#x60;/ctwa&#x60; and &#x60;/call&#x60; (each including &#x60;validateOnly&#x60;), the three duplicate routes, and a creative rebuilt by &#x60;PUT /v1/ads/{adId}&#x60; or &#x60;PATCH /v1/ads/{adId}/tracking-tags&#x60;. One request counts as one create, however many objects it writes.  To keep integrations out of that hold, Zernio:  - runs creates for one Meta ad account one at a time (a parallel request waits up to 60 seconds for its turn); - allows at most 30 creates per ad account in any rolling 5 minutes, &#x60;validateOnly&#x60; included.  A 429 here means one of the two was hit. &#x60;details.adAccountId&#x60; names the ad account and &#x60;details.reason&#x60; says which:  - &#x60;ad_account_busy&#x60;: another create on the ad account was still running after the 60-second wait (&#x60;Retry-After: 15&#x60;); - &#x60;ad_account_write_cap&#x60;: the 30 creates in 5 minutes are used up (&#x60;Retry-After&#x60; counts down to the next free slot).  Wait &#x60;Retry-After&#x60; seconds and send creates for that ad account sequentially. Other ad accounts are not affected.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **403** | Forbidden. Also returned with these codes:  - &#x60;ads_allowance_exceeded&#x60;: the team has no payment method on file and has reached the 500 free live ads. Add a card to resume. - &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;. - &#x60;ad_account_not_selected&#x60; fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected. - &#x60;insufficient_permissions&#x60;: the Facebook user behind the token lacks the Advertise permission on the Meta ad account, or the token lacks &#x60;ads_management&#x60; (Meta subcode 2490585, 2490591 or 4841020; see &#x60;ErrorResponse.details&#x60;).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | Page is not connected to a verified WhatsApp number, or code &#x60;ad_account_unusable&#x60; when Meta refuses writes on the ad account (see &#x60;ErrorResponse.details&#x60;). |  -  |
| **502** | Meta rejected the request (e.g. WABA business verification missing). Inspect &#x60;platformError&#x60; for the upstream Meta payload.  |  -  |


## createMessagingAd

> InlineObject1 createMessagingAd(createMessagingAdRequest, idempotencyKey)

Create messaging ad

Creates a Meta ad that opens a chat with you on WhatsApp, Messenger or Instagram Direct when someone taps it: a Click-to-Message ad (Click-to-WhatsApp, Click-to-Messenger, Click-to-Instagram Direct).  ### Destinations  &#x60;destination&#x60; selects where the tapped ad opens a conversation:  - WhatsApp - the Page&#39;s Messenger inbox - the linked Instagram account&#39;s Direct inbox  &#x60;destinations&#x60; puts two or three of them on one ad set and lets Meta pick the app per viewer.  The ad set is created with the matching destination_type and CONVERSATIONS optimization by default (see &#x60;optimizationGoal&#x60; for LEAD_GENERATION). The campaign objective defaults to OUTCOME_ENGAGEMENT (OUTCOME_LEADS with LEAD_GENERATION).  This endpoint supersedes POST /v1/ads/ctwa (deprecated, equivalent to &#x60;destination: whatsapp&#x60;).  ### Click-to-WhatsApp preset  &#x60;preset: click_to_whatsapp&#x60; is the preset the dashboard offers first when GET /v1/ads/presets lists it for the ad account and Page:  - &#x60;destination&#x60; defaults to &#x60;whatsapp&#x60; and &#x60;optimizationGoal&#x60; to &#x60;CONVERSATIONS&#x60; (another destination, &#x60;destinations&#x60;, &#x60;LEAD_GENERATION&#x60; or &#x60;adSetId&#x60; is a 400). - &#x60;whatsappPhoneNumber&#x60; defaults to your connected WhatsApp number linked to the Page, else one in the same Business Manager. Without one, Meta uses the Page&#39;s own pairing. - &#x60;welcomeMessage&#x60; defaults to a greeting and a prefilled first message, on every creative that does not send its own.  ### Creatives and connections  Supports single-creative and multi-creative shapes.  - Existing posts and reels are supported through &#x60;platformPostId&#x60; (alias &#x60;existingPostId&#x60;) or &#x60;objectStoryId&#x60;, either per creative or at the top level. Omit fresh media and copy for that creative. - Optional &#x60;whatsappPhoneNumber&#x60; selects a number already paired with the Page (WhatsApp destination only). - &#x60;accountId&#x60; is a Facebook, Instagram or Meta ads (business login) connection. - &#x60;pageId&#x60; picks the Page when that connection was granted several.  ### Required fields per shape  A missing one is a 400 naming it in &#x60;param&#x60;.  - Always &#x60;accountId&#x60;, &#x60;adAccountId&#x60;, &#x60;name&#x60;, and exactly one of &#x60;destination&#x60; / &#x60;destinations&#x60; (or &#x60;preset&#x60;, which implies &#x60;destination: whatsapp&#x60;). - &#x60;budgetAmount&#x60; and &#x60;budgetType&#x60; unless &#x60;adSetId&#x60; or &#x60;existingCampaignId&#x60; is set, plus &#x60;endDate&#x60; for a lifetime budget. - Single image or video: &#x60;headline&#x60;, &#x60;body&#x60;, and exactly one of &#x60;imageUrl&#x60; / &#x60;video&#x60;. With &#x60;placementAssets&#x60;, &#x60;headline&#x60; and &#x60;body&#x60; only (the media comes from &#x60;placementAssets&#x60;). - &#x60;carouselCards&#x60;: &#x60;body&#x60; and the 2-10 cards; &#x60;headline&#x60; is optional, &#x60;imageUrl&#x60; / &#x60;video&#x60; / top-level &#x60;description&#x60; are a 400. - Existing post (&#x60;platformPostId&#x60; or &#x60;objectStoryId&#x60;): no copy or media fields. - &#x60;creatives[]&#x60;: the same rules per entry, with no top-level creative fields. - &#x60;welcomeMessage&#x60;, when sent: &#x60;text&#x60; plus exactly one of &#x60;prefillText&#x60; / &#x60;quickReplies&#x60;.  ### WhatsApp number prerequisite  For the WhatsApp destination, link the WhatsApp number to the Facebook Page used for the ad before creating it: Meta checks the pairing at creation. Link it from either:  - the WhatsApp Business app (Settings &gt; Business tools &gt; Facebook &amp; Instagram) - the Page settings (Linked accounts &gt; WhatsApp)  Linking does not affect the number&#39;s WhatsApp connection in Zernio (Cloud API or coexistence), so no reconnect or re-sync is needed.  If Meta creates a new ad set without the requested &#x60;whatsappPhoneNumber&#x60;, the 201 response carries a &#x60;warnings&#x60; entry. This can happen even when the number is linked (Meta can drop a Page&#39;s second linked number).  A field this endpoint does not accept (for example &#x60;bodies&#x60; or &#x60;headlines&#x60; arrays) does not fail the request: the response lists it in &#x60;ignoredFields&#x60;, with a &#x60;warnings&#x60; entry, and nothing is applied from it.  ### Idempotency  This endpoint is not idempotent at the platform level: a blind retry creates a second campaign/ad set/ad. Send an &#x60;Idempotency-Key&#x60; header to make retries safe.  The first request with a given key creates the ad and we store the response. A retry with the same key replays that exact response (with &#x60;Idempotent-Replayed: true&#x60;) instead of creating duplicates.  - Reusing a key with a different body returns 422. - A key whose first request is still in flight returns 409 (retry after a short backoff). - If the first request is cut off mid-create (for example by a function timeout), its key can stay in progress and keep returning 409 until it expires. Use a new key to retry sooner, after checking whether the ad was created.  Keys are scoped to your credential and expire after 24h. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.MessagingAdsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        MessagingAdsApi apiInstance = new MessagingAdsApi(defaultClient);
        CreateMessagingAdRequest createMessagingAdRequest = new CreateMessagingAdRequest(); // CreateMessagingAdRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            InlineObject1 result = apiInstance.createMessagingAd(createMessagingAdRequest, idempotencyKey);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessagingAdsApi#createMessagingAd");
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
| **createMessagingAdRequest** | [**CreateMessagingAdRequest**](CreateMessagingAdRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

[**InlineObject1**](InlineObject1.md)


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
| **200** | &#x60;validateOnly: true&#x60; only. Meta accepted every node; nothing was created. |  -  |
| **201** | Ad(s) created and submitted for review. The route shares its handler with &#x60;POST /v1/ads/ctwa&#x60;, so the body is the same tagged union discriminated by &#x60;adType&#x60;: &#x60;single&#x60; carries &#x60;{ adType, ad, message }&#x60;, and &#x60;multi&#x60; carries &#x60;{ adType, ads, platformCampaignId, platformAdSetId, message }&#x60;.  |  -  |
| **400** | Invalid input |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Meta only (code &#x60;rate_limited&#x60;). Meta puts a security hold lasting days (code 31, subcode 3858385, \&quot;Please authenticate your account\&quot;) on ad accounts that receive bursts of ad writes, and it counts &#x60;validateOnly&#x60; checks as writes.  Creates here are every request that creates ad objects on the ad account: &#x60;POST /v1/ads/create&#x60;, &#x60;/boost&#x60;, &#x60;/campaigns&#x60;, &#x60;/messaging&#x60;, &#x60;/ctwa&#x60; and &#x60;/call&#x60; (each including &#x60;validateOnly&#x60;), the three duplicate routes, and a creative rebuilt by &#x60;PUT /v1/ads/{adId}&#x60; or &#x60;PATCH /v1/ads/{adId}/tracking-tags&#x60;. One request counts as one create, however many objects it writes.  To keep integrations out of that hold, Zernio:  - runs creates for one Meta ad account one at a time (a parallel request waits up to 60 seconds for its turn); - allows at most 30 creates per ad account in any rolling 5 minutes, &#x60;validateOnly&#x60; included.  A 429 here means one of the two was hit. &#x60;details.adAccountId&#x60; names the ad account and &#x60;details.reason&#x60; says which:  - &#x60;ad_account_busy&#x60;: another create on the ad account was still running after the 60-second wait (&#x60;Retry-After: 15&#x60;); - &#x60;ad_account_write_cap&#x60;: the 30 creates in 5 minutes are used up (&#x60;Retry-After&#x60; counts down to the next free slot).  Wait &#x60;Retry-After&#x60; seconds and send creates for that ad account sequentially. Other ad accounts are not affected.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **403** | Returned with these codes:  - &#x60;ads_allowance_exceeded&#x60;: the team has no payment method on file and has reached the 500 free live ads. Add a card to resume. - &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;. - &#x60;ad_account_not_selected&#x60; fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | No Facebook Page resolved for the account |  -  |
| **502** | Meta accepted the request then failed to produce the media (upload session, chunk transfer, processing timeout, or a response with no image hash). Inspect &#x60;platformError.reason&#x60;. |  -  |

## createMessagingAdWithHttpInfo

> ApiResponse<InlineObject1> createMessagingAd createMessagingAdWithHttpInfo(createMessagingAdRequest, idempotencyKey)

Create messaging ad

Creates a Meta ad that opens a chat with you on WhatsApp, Messenger or Instagram Direct when someone taps it: a Click-to-Message ad (Click-to-WhatsApp, Click-to-Messenger, Click-to-Instagram Direct).  ### Destinations  &#x60;destination&#x60; selects where the tapped ad opens a conversation:  - WhatsApp - the Page&#39;s Messenger inbox - the linked Instagram account&#39;s Direct inbox  &#x60;destinations&#x60; puts two or three of them on one ad set and lets Meta pick the app per viewer.  The ad set is created with the matching destination_type and CONVERSATIONS optimization by default (see &#x60;optimizationGoal&#x60; for LEAD_GENERATION). The campaign objective defaults to OUTCOME_ENGAGEMENT (OUTCOME_LEADS with LEAD_GENERATION).  This endpoint supersedes POST /v1/ads/ctwa (deprecated, equivalent to &#x60;destination: whatsapp&#x60;).  ### Click-to-WhatsApp preset  &#x60;preset: click_to_whatsapp&#x60; is the preset the dashboard offers first when GET /v1/ads/presets lists it for the ad account and Page:  - &#x60;destination&#x60; defaults to &#x60;whatsapp&#x60; and &#x60;optimizationGoal&#x60; to &#x60;CONVERSATIONS&#x60; (another destination, &#x60;destinations&#x60;, &#x60;LEAD_GENERATION&#x60; or &#x60;adSetId&#x60; is a 400). - &#x60;whatsappPhoneNumber&#x60; defaults to your connected WhatsApp number linked to the Page, else one in the same Business Manager. Without one, Meta uses the Page&#39;s own pairing. - &#x60;welcomeMessage&#x60; defaults to a greeting and a prefilled first message, on every creative that does not send its own.  ### Creatives and connections  Supports single-creative and multi-creative shapes.  - Existing posts and reels are supported through &#x60;platformPostId&#x60; (alias &#x60;existingPostId&#x60;) or &#x60;objectStoryId&#x60;, either per creative or at the top level. Omit fresh media and copy for that creative. - Optional &#x60;whatsappPhoneNumber&#x60; selects a number already paired with the Page (WhatsApp destination only). - &#x60;accountId&#x60; is a Facebook, Instagram or Meta ads (business login) connection. - &#x60;pageId&#x60; picks the Page when that connection was granted several.  ### Required fields per shape  A missing one is a 400 naming it in &#x60;param&#x60;.  - Always &#x60;accountId&#x60;, &#x60;adAccountId&#x60;, &#x60;name&#x60;, and exactly one of &#x60;destination&#x60; / &#x60;destinations&#x60; (or &#x60;preset&#x60;, which implies &#x60;destination: whatsapp&#x60;). - &#x60;budgetAmount&#x60; and &#x60;budgetType&#x60; unless &#x60;adSetId&#x60; or &#x60;existingCampaignId&#x60; is set, plus &#x60;endDate&#x60; for a lifetime budget. - Single image or video: &#x60;headline&#x60;, &#x60;body&#x60;, and exactly one of &#x60;imageUrl&#x60; / &#x60;video&#x60;. With &#x60;placementAssets&#x60;, &#x60;headline&#x60; and &#x60;body&#x60; only (the media comes from &#x60;placementAssets&#x60;). - &#x60;carouselCards&#x60;: &#x60;body&#x60; and the 2-10 cards; &#x60;headline&#x60; is optional, &#x60;imageUrl&#x60; / &#x60;video&#x60; / top-level &#x60;description&#x60; are a 400. - Existing post (&#x60;platformPostId&#x60; or &#x60;objectStoryId&#x60;): no copy or media fields. - &#x60;creatives[]&#x60;: the same rules per entry, with no top-level creative fields. - &#x60;welcomeMessage&#x60;, when sent: &#x60;text&#x60; plus exactly one of &#x60;prefillText&#x60; / &#x60;quickReplies&#x60;.  ### WhatsApp number prerequisite  For the WhatsApp destination, link the WhatsApp number to the Facebook Page used for the ad before creating it: Meta checks the pairing at creation. Link it from either:  - the WhatsApp Business app (Settings &gt; Business tools &gt; Facebook &amp; Instagram) - the Page settings (Linked accounts &gt; WhatsApp)  Linking does not affect the number&#39;s WhatsApp connection in Zernio (Cloud API or coexistence), so no reconnect or re-sync is needed.  If Meta creates a new ad set without the requested &#x60;whatsappPhoneNumber&#x60;, the 201 response carries a &#x60;warnings&#x60; entry. This can happen even when the number is linked (Meta can drop a Page&#39;s second linked number).  A field this endpoint does not accept (for example &#x60;bodies&#x60; or &#x60;headlines&#x60; arrays) does not fail the request: the response lists it in &#x60;ignoredFields&#x60;, with a &#x60;warnings&#x60; entry, and nothing is applied from it.  ### Idempotency  This endpoint is not idempotent at the platform level: a blind retry creates a second campaign/ad set/ad. Send an &#x60;Idempotency-Key&#x60; header to make retries safe.  The first request with a given key creates the ad and we store the response. A retry with the same key replays that exact response (with &#x60;Idempotent-Replayed: true&#x60;) instead of creating duplicates.  - Reusing a key with a different body returns 422. - A key whose first request is still in flight returns 409 (retry after a short backoff). - If the first request is cut off mid-create (for example by a function timeout), its key can stay in progress and keep returning 409 until it expires. Use a new key to retry sooner, after checking whether the ad was created.  Keys are scoped to your credential and expire after 24h. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.MessagingAdsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        MessagingAdsApi apiInstance = new MessagingAdsApi(defaultClient);
        CreateMessagingAdRequest createMessagingAdRequest = new CreateMessagingAdRequest(); // CreateMessagingAdRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            ApiResponse<InlineObject1> response = apiInstance.createMessagingAdWithHttpInfo(createMessagingAdRequest, idempotencyKey);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling MessagingAdsApi#createMessagingAd");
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
| **createMessagingAdRequest** | [**CreateMessagingAdRequest**](CreateMessagingAdRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

ApiResponse<[**InlineObject1**](InlineObject1.md)>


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
| **200** | &#x60;validateOnly: true&#x60; only. Meta accepted every node; nothing was created. |  -  |
| **201** | Ad(s) created and submitted for review. The route shares its handler with &#x60;POST /v1/ads/ctwa&#x60;, so the body is the same tagged union discriminated by &#x60;adType&#x60;: &#x60;single&#x60; carries &#x60;{ adType, ad, message }&#x60;, and &#x60;multi&#x60; carries &#x60;{ adType, ads, platformCampaignId, platformAdSetId, message }&#x60;.  |  -  |
| **400** | Invalid input |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Meta only (code &#x60;rate_limited&#x60;). Meta puts a security hold lasting days (code 31, subcode 3858385, \&quot;Please authenticate your account\&quot;) on ad accounts that receive bursts of ad writes, and it counts &#x60;validateOnly&#x60; checks as writes.  Creates here are every request that creates ad objects on the ad account: &#x60;POST /v1/ads/create&#x60;, &#x60;/boost&#x60;, &#x60;/campaigns&#x60;, &#x60;/messaging&#x60;, &#x60;/ctwa&#x60; and &#x60;/call&#x60; (each including &#x60;validateOnly&#x60;), the three duplicate routes, and a creative rebuilt by &#x60;PUT /v1/ads/{adId}&#x60; or &#x60;PATCH /v1/ads/{adId}/tracking-tags&#x60;. One request counts as one create, however many objects it writes.  To keep integrations out of that hold, Zernio:  - runs creates for one Meta ad account one at a time (a parallel request waits up to 60 seconds for its turn); - allows at most 30 creates per ad account in any rolling 5 minutes, &#x60;validateOnly&#x60; included.  A 429 here means one of the two was hit. &#x60;details.adAccountId&#x60; names the ad account and &#x60;details.reason&#x60; says which:  - &#x60;ad_account_busy&#x60;: another create on the ad account was still running after the 60-second wait (&#x60;Retry-After: 15&#x60;); - &#x60;ad_account_write_cap&#x60;: the 30 creates in 5 minutes are used up (&#x60;Retry-After&#x60; counts down to the next free slot).  Wait &#x60;Retry-After&#x60; seconds and send creates for that ad account sequentially. Other ad accounts are not affected.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **403** | Returned with these codes:  - &#x60;ads_allowance_exceeded&#x60;: the team has no payment method on file and has reached the 500 free live ads. Add a card to resume. - &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;. - &#x60;ad_account_not_selected&#x60; fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | No Facebook Page resolved for the account |  -  |
| **502** | Meta accepted the request then failed to produce the media (upload session, chunk transfer, processing timeout, or a response with no image hash). Inspect &#x60;platformError.reason&#x60;. |  -  |


## listAdPresets

> ListAdPresets200Response listAdPresets(accountId, adAccountId, pageId)

List ad presets

Lists the presets a Meta ad account and Facebook Page can run, in the order the dashboard offers them. Empty when none applies.  Today the one preset is &#x60;click_to_whatsapp&#x60;. It is listed when the workspace has a connected WhatsApp number that is linked to the Page. &#x60;linkedBy&#x60; says which way it matched.  When Meta does not show the Page&#39;s number, a number whose WhatsApp Business Account belongs to the Business Manager of the ad account or the Page counts too.  Send the preset to POST /v1/ads/messaging as &#x60;preset: click_to_whatsapp&#x60;, with fresh media or a &#x60;platformPostId&#x60; to boost a post. The response carries the values the preset applies, so you can show or change them first.  A workspace without a connected WhatsApp number gets an empty list without any call to Meta. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.MessagingAdsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        MessagingAdsApi apiInstance = new MessagingAdsApi(defaultClient);
        String accountId = "accountId_example"; // String | A Facebook, Instagram or Meta ads (business login) connection.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id, with the act_ prefix.
        String pageId = "pageId_example"; // String | The Facebook Page when the connection was granted several. Defaults to the Page bound to the connection.
        try {
            ListAdPresets200Response result = apiInstance.listAdPresets(accountId, adAccountId, pageId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessagingAdsApi#listAdPresets");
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
| **accountId** | **String**| A Facebook, Instagram or Meta ads (business login) connection. | |
| **adAccountId** | **String**| Meta ad account id, with the act_ prefix. | |
| **pageId** | **String**| The Facebook Page when the connection was granted several. Defaults to the Page bound to the connection. | [optional] |

### Return type

[**ListAdPresets200Response**](ListAdPresets200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The presets, first one first. Empty when none applies. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and this one is not among them.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listAdPresetsWithHttpInfo

> ApiResponse<ListAdPresets200Response> listAdPresets listAdPresetsWithHttpInfo(accountId, adAccountId, pageId)

List ad presets

Lists the presets a Meta ad account and Facebook Page can run, in the order the dashboard offers them. Empty when none applies.  Today the one preset is &#x60;click_to_whatsapp&#x60;. It is listed when the workspace has a connected WhatsApp number that is linked to the Page. &#x60;linkedBy&#x60; says which way it matched.  When Meta does not show the Page&#39;s number, a number whose WhatsApp Business Account belongs to the Business Manager of the ad account or the Page counts too.  Send the preset to POST /v1/ads/messaging as &#x60;preset: click_to_whatsapp&#x60;, with fresh media or a &#x60;platformPostId&#x60; to boost a post. The response carries the values the preset applies, so you can show or change them first.  A workspace without a connected WhatsApp number gets an empty list without any call to Meta. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.MessagingAdsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        MessagingAdsApi apiInstance = new MessagingAdsApi(defaultClient);
        String accountId = "accountId_example"; // String | A Facebook, Instagram or Meta ads (business login) connection.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id, with the act_ prefix.
        String pageId = "pageId_example"; // String | The Facebook Page when the connection was granted several. Defaults to the Page bound to the connection.
        try {
            ApiResponse<ListAdPresets200Response> response = apiInstance.listAdPresetsWithHttpInfo(accountId, adAccountId, pageId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling MessagingAdsApi#listAdPresets");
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
| **accountId** | **String**| A Facebook, Instagram or Meta ads (business login) connection. | |
| **adAccountId** | **String**| Meta ad account id, with the act_ prefix. | |
| **pageId** | **String**| The Facebook Page when the connection was granted several. Defaults to the Page bound to the connection. | [optional] |

### Return type

ApiResponse<[**ListAdPresets200Response**](ListAdPresets200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The presets, first one first. Empty when none applies. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and this one is not among them.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

