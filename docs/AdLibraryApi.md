# AdLibraryApi

All URIs are relative to *https://zernio.com/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**searchAdLibrary**](AdLibraryApi.md#searchAdLibrary) | **GET** /v1/ads/library | Search the public Ad Library |
| [**searchAdLibraryWithHttpInfo**](AdLibraryApi.md#searchAdLibraryWithHttpInfo) | **GET** /v1/ads/library | Search the public Ad Library |



## searchAdLibrary

> SearchAdLibrary200Response searchAdLibrary(platform, accountId, q, pageIds, advertiser, countries, adType, status, platforms, mediaType, languages, since, until, searchType, fields, includeMedia, limit, after)

Search the public Ad Library

Searches Meta&#39;s or LinkedIn&#39;s public Ad Library to see what ads other advertisers run, for competitor and market research.  ### Which library is searched  - Meta&#39;s Ad Library (&#x60;GET /ads_archive&#x60;) is searched with Zernio&#39;s own developer access, so &#x60;platform&#x3D;meta&#x60; needs no connected account at all. - LinkedIn&#39;s Ad Library (&#x60;GET /rest/adLibrary&#x60;) runs on a connected &#x60;linkedin&#x60; / &#x60;linkedinads&#x60; account, passed as &#x60;accountId&#x60;. - Passing a Meta account as &#x60;accountId&#x60; also selects Meta.  Rows are returned in the platform&#39;s raw shape under &#x60;data&#x60;. &#x60;paging.after&#x60; is an opaque cursor on both (&#x60;null&#x60; when exhausted).  **Meta coverage.** Political and social-issue ads are searchable worldwide. Every other ad is in the archive only if it was delivered to the EU or UK within the last year, so a US-only commercial advertiser is invisible.  Spend, impressions and demographics are political-only fields and are left out of the default projection; request them via &#x60;fields&#x60;.  **Meta rate limit.** Meta searches are capped at 40 requests per hour per team, because all customers share Zernio&#39;s Meta quota. Meta can also throttle that shared quota. Either way you get a &#x60;429&#x60; with &#x60;Retry-After&#x60;: wait that long before retrying.  **LinkedIn coverage.** Ads served after June 1 2023, worldwide, kept for a year after their last impression. EU-delivered ads carry impression ranges and the disclosed targeting facets.  LinkedIn pages are capped at 25 ads (&#x60;limit&#x60; &gt; 25 is a 400), and &#x60;after&#x60; is the next offset. Meta takes up to 100, or 25 with &#x60;includeMedia&#x60;.  ### Which params apply  - Both: &#x60;q&#x60;, &#x60;countries&#x60;, &#x60;limit&#x60;, &#x60;after&#x60; - Meta-only: &#x60;pageIds&#x60;, &#x60;adType&#x60;, &#x60;status&#x60;, &#x60;platforms&#x60;, &#x60;mediaType&#x60;, &#x60;languages&#x60;, &#x60;searchType&#x60;, &#x60;fields&#x60;, &#x60;includeMedia&#x60;, &#x60;since&#x60;, &#x60;until&#x60; - LinkedIn-only: &#x60;advertiser&#x60;  Passing a param the account&#39;s platform does not support is a 400 naming the param. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdLibraryApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdLibraryApi apiInstance = new AdLibraryApi(defaultClient);
        String platform = "meta"; // String | Which archive to search. `meta` needs no accountId. Required unless accountId is given.
        String accountId = "accountId_example"; // String | Zernio SocialAccount id. Required for LinkedIn (linkedin / linkedinads: its token searches). Optional for Meta, where any facebook / instagram / metaads account only selects the platform.
        String q = "q_example"; // String | Keyword search. Meta does not translate it, so write it in the ads' language. Required unless pageIds (Meta) or advertiser (LinkedIn) is given.
        String pageIds = "pageIds_example"; // String | Meta only. Comma-separated Facebook Page ids (max 10) whose ads to list.
        String advertiser = "advertiser_example"; // String | LinkedIn only. Advertiser (Page) name to search.
        String countries = "countries_example"; // String | Comma-separated ISO 3166-1 alpha-2 codes the ads reached. Meta defaults to ALL (an explicit ALL is Meta-only); LinkedIn searches every market when omitted.
        String adType = "ALL"; // String | Meta only.
        String status = "ACTIVE"; // String | Meta only. ACTIVE = eligible for delivery right now.
        String platforms = "platforms_example"; // String | Meta only. Comma-separated publisher platforms: FACEBOOK, INSTAGRAM, AUDIENCE_NETWORK, MESSENGER, WHATSAPP, OCULUS, THREADS, STREAMING_SERVICES.
        String mediaType = "ALL"; // String | Meta only.
        String languages = "languages_example"; // String | Meta only. Comma-separated ISO 639-1 codes of the ad text.
        LocalDate since = LocalDate.now(); // LocalDate | Meta only. Earliest delivery date (YYYY-MM-DD). LinkedIn's archive does not filter by date, so it is a 400 there: filter on details.adStatistics.firstImpressionAt / latestImpressionAt instead (EU-delivered ads only).
        LocalDate until = LocalDate.now(); // LocalDate | Meta only. Latest delivery date (YYYY-MM-DD); a 400 on LinkedIn, see since.
        String searchType = "KEYWORD_UNORDERED"; // String | Meta only. Whether q matches words in any order or as an exact phrase (comma-separate phrases to match all of them). It applies only with q: a search by pageIds alone ignores it.
        String fields = "id,page_name,ad_delivery_start_time,ad_creative_bodies"; // String | Meta only. Comma-separated Graph field override. Supports nested {} projections and Graph field modifiers, so a nested edge can be paged explicitly: without a .limit() modifier the expansion runs at the Meta default page size and the tail is dropped silently.
        Boolean includeMedia = false; // Boolean | Meta only. When `true`, each row also carries `media`: the ad's rendered creative (images, videos, carousel cards) as direct file URLs, so you don't have to open `ad_snapshot_url` yourself.  It also carries `destination_urls`: where the ad sends people (landing page, WhatsApp, app store), unwrapped from Facebook's redirect, in the order the ad shows them. Meta's archive does not return these itself.  - Meta CDN links are signed and expire: download what you need before each item's `expires_at`. - `media` and `destination_urls` are `null` when Meta would not render the snapshot for that ad. `media` is `[]` for a text-only ad, `destination_urls` is `[]` for an ad with no outbound link (lead forms, messages). - Every ad is rendered in a browser, so responses take several seconds longer, and `limit` is capped at 25 (`limit` > 25 is a 400). - With a `fields` override that leaves out `ad_snapshot_url`, rows carry it anyway: the media is rendered from it. 
        Integer limit = 25; // Integer | Rows per page, up to 100 on Meta. LinkedIn and `includeMedia=true` accept at most 25 (400 above that).
        String after = "after_example"; // String | paging.after of the previous page.
        try {
            SearchAdLibrary200Response result = apiInstance.searchAdLibrary(platform, accountId, q, pageIds, advertiser, countries, adType, status, platforms, mediaType, languages, since, until, searchType, fields, includeMedia, limit, after);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdLibraryApi#searchAdLibrary");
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
| **platform** | **String**| Which archive to search. &#x60;meta&#x60; needs no accountId. Required unless accountId is given. | [optional] [enum: meta, linkedin] |
| **accountId** | **String**| Zernio SocialAccount id. Required for LinkedIn (linkedin / linkedinads: its token searches). Optional for Meta, where any facebook / instagram / metaads account only selects the platform. | [optional] |
| **q** | **String**| Keyword search. Meta does not translate it, so write it in the ads&#39; language. Required unless pageIds (Meta) or advertiser (LinkedIn) is given. | [optional] |
| **pageIds** | **String**| Meta only. Comma-separated Facebook Page ids (max 10) whose ads to list. | [optional] |
| **advertiser** | **String**| LinkedIn only. Advertiser (Page) name to search. | [optional] |
| **countries** | **String**| Comma-separated ISO 3166-1 alpha-2 codes the ads reached. Meta defaults to ALL (an explicit ALL is Meta-only); LinkedIn searches every market when omitted. | [optional] |
| **adType** | **String**| Meta only. | [optional] [default to ALL] [enum: ALL, POLITICAL_AND_ISSUE_ADS, HOUSING_ADS, EMPLOYMENT_ADS, FINANCIAL_PRODUCTS_AND_SERVICES_ADS] |
| **status** | **String**| Meta only. ACTIVE &#x3D; eligible for delivery right now. | [optional] [default to ACTIVE] [enum: ACTIVE, INACTIVE, ALL] |
| **platforms** | **String**| Meta only. Comma-separated publisher platforms: FACEBOOK, INSTAGRAM, AUDIENCE_NETWORK, MESSENGER, WHATSAPP, OCULUS, THREADS, STREAMING_SERVICES. | [optional] |
| **mediaType** | **String**| Meta only. | [optional] [enum: ALL, IMAGE, MEME, VIDEO, NONE] |
| **languages** | **String**| Meta only. Comma-separated ISO 639-1 codes of the ad text. | [optional] |
| **since** | **LocalDate**| Meta only. Earliest delivery date (YYYY-MM-DD). LinkedIn&#39;s archive does not filter by date, so it is a 400 there: filter on details.adStatistics.firstImpressionAt / latestImpressionAt instead (EU-delivered ads only). | [optional] |
| **until** | **LocalDate**| Meta only. Latest delivery date (YYYY-MM-DD); a 400 on LinkedIn, see since. | [optional] |
| **searchType** | **String**| Meta only. Whether q matches words in any order or as an exact phrase (comma-separate phrases to match all of them). It applies only with q: a search by pageIds alone ignores it. | [optional] [default to KEYWORD_UNORDERED] [enum: KEYWORD_UNORDERED, KEYWORD_EXACT_PHRASE] |
| **fields** | **String**| Meta only. Comma-separated Graph field override. Supports nested {} projections and Graph field modifiers, so a nested edge can be paged explicitly: without a .limit() modifier the expansion runs at the Meta default page size and the tail is dropped silently. | [optional] |
| **includeMedia** | **Boolean**| Meta only. When &#x60;true&#x60;, each row also carries &#x60;media&#x60;: the ad&#39;s rendered creative (images, videos, carousel cards) as direct file URLs, so you don&#39;t have to open &#x60;ad_snapshot_url&#x60; yourself.  It also carries &#x60;destination_urls&#x60;: where the ad sends people (landing page, WhatsApp, app store), unwrapped from Facebook&#39;s redirect, in the order the ad shows them. Meta&#39;s archive does not return these itself.  - Meta CDN links are signed and expire: download what you need before each item&#39;s &#x60;expires_at&#x60;. - &#x60;media&#x60; and &#x60;destination_urls&#x60; are &#x60;null&#x60; when Meta would not render the snapshot for that ad. &#x60;media&#x60; is &#x60;[]&#x60; for a text-only ad, &#x60;destination_urls&#x60; is &#x60;[]&#x60; for an ad with no outbound link (lead forms, messages). - Every ad is rendered in a browser, so responses take several seconds longer, and &#x60;limit&#x60; is capped at 25 (&#x60;limit&#x60; &gt; 25 is a 400). - With a &#x60;fields&#x60; override that leaves out &#x60;ad_snapshot_url&#x60;, rows carry it anyway: the media is rendered from it.  | [optional] [default to false] |
| **limit** | **Integer**| Rows per page, up to 100 on Meta. LinkedIn and &#x60;includeMedia&#x3D;true&#x60; accept at most 25 (400 above that). | [optional] [default to 25] |
| **after** | **String**| paging.after of the previous page. | [optional] |

### Return type

[**SearchAdLibrary200Response**](SearchAdLibrary200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Archived ads (raw platform shape) |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required (included on usage-based plans; on a legacy plan, switch to usage-based billing), or &#x60;payment_required&#x60;: the billing owner has no payment method on file and no legacy paid plan. Searches are free; the card keeps the shared archive quota for real accounts.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention, metrics/insights) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers. Resets at midnight Pacific Time. - **YouTube Analytics answers:** no 429 for that quota. With a saved copy of the report you get 200 with that copy; without one, 503 below. - **YouTube Analytics envelope:** &#x60;503&#x60; with &#x60;code: temporarily_unavailable&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to midnight Pacific (60 seconds for Google&#39;s per-minute throttle). Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once. - **Inbox comment writes:** a platform &#x60;429&#x60; on a reply, edit, hide, unhide, pin, unpin, like, unlike or YouTube moderation (such as TikTok&#39;s on pins) returns 429 &#x60;rate_limited&#x60; with &#x60;Retry-After&#x60; (the platform&#39;s value when sent, else the platform default). - **Meta and Threads comment writes:** Meta&#39;s rate-limit codes (4, 17, 32, 613, 80000-80014 and Threads 80016) return the same 429, even when Meta answers HTTP 400 or 403. - **YouTube comments and likes:** YouTube refuses a spent daily quota with a 403. Reading one post&#39;s comments, replies, deletes, moderation and video likes return it as 429 &#x60;rate_limited&#x60; with &#x60;platform: youtube&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to midnight Pacific.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **501** | Only supported on Meta and LinkedIn accounts |  -  |
| **503** | Meta&#39;s Ad Library is unavailable on Zernio&#39;s side (&#x60;PLATFORM_DISABLED&#x60;); LinkedIn searches are unaffected. |  -  |

## searchAdLibraryWithHttpInfo

> ApiResponse<SearchAdLibrary200Response> searchAdLibrary searchAdLibraryWithHttpInfo(platform, accountId, q, pageIds, advertiser, countries, adType, status, platforms, mediaType, languages, since, until, searchType, fields, includeMedia, limit, after)

Search the public Ad Library

Searches Meta&#39;s or LinkedIn&#39;s public Ad Library to see what ads other advertisers run, for competitor and market research.  ### Which library is searched  - Meta&#39;s Ad Library (&#x60;GET /ads_archive&#x60;) is searched with Zernio&#39;s own developer access, so &#x60;platform&#x3D;meta&#x60; needs no connected account at all. - LinkedIn&#39;s Ad Library (&#x60;GET /rest/adLibrary&#x60;) runs on a connected &#x60;linkedin&#x60; / &#x60;linkedinads&#x60; account, passed as &#x60;accountId&#x60;. - Passing a Meta account as &#x60;accountId&#x60; also selects Meta.  Rows are returned in the platform&#39;s raw shape under &#x60;data&#x60;. &#x60;paging.after&#x60; is an opaque cursor on both (&#x60;null&#x60; when exhausted).  **Meta coverage.** Political and social-issue ads are searchable worldwide. Every other ad is in the archive only if it was delivered to the EU or UK within the last year, so a US-only commercial advertiser is invisible.  Spend, impressions and demographics are political-only fields and are left out of the default projection; request them via &#x60;fields&#x60;.  **Meta rate limit.** Meta searches are capped at 40 requests per hour per team, because all customers share Zernio&#39;s Meta quota. Meta can also throttle that shared quota. Either way you get a &#x60;429&#x60; with &#x60;Retry-After&#x60;: wait that long before retrying.  **LinkedIn coverage.** Ads served after June 1 2023, worldwide, kept for a year after their last impression. EU-delivered ads carry impression ranges and the disclosed targeting facets.  LinkedIn pages are capped at 25 ads (&#x60;limit&#x60; &gt; 25 is a 400), and &#x60;after&#x60; is the next offset. Meta takes up to 100, or 25 with &#x60;includeMedia&#x60;.  ### Which params apply  - Both: &#x60;q&#x60;, &#x60;countries&#x60;, &#x60;limit&#x60;, &#x60;after&#x60; - Meta-only: &#x60;pageIds&#x60;, &#x60;adType&#x60;, &#x60;status&#x60;, &#x60;platforms&#x60;, &#x60;mediaType&#x60;, &#x60;languages&#x60;, &#x60;searchType&#x60;, &#x60;fields&#x60;, &#x60;includeMedia&#x60;, &#x60;since&#x60;, &#x60;until&#x60; - LinkedIn-only: &#x60;advertiser&#x60;  Passing a param the account&#39;s platform does not support is a 400 naming the param. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdLibraryApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdLibraryApi apiInstance = new AdLibraryApi(defaultClient);
        String platform = "meta"; // String | Which archive to search. `meta` needs no accountId. Required unless accountId is given.
        String accountId = "accountId_example"; // String | Zernio SocialAccount id. Required for LinkedIn (linkedin / linkedinads: its token searches). Optional for Meta, where any facebook / instagram / metaads account only selects the platform.
        String q = "q_example"; // String | Keyword search. Meta does not translate it, so write it in the ads' language. Required unless pageIds (Meta) or advertiser (LinkedIn) is given.
        String pageIds = "pageIds_example"; // String | Meta only. Comma-separated Facebook Page ids (max 10) whose ads to list.
        String advertiser = "advertiser_example"; // String | LinkedIn only. Advertiser (Page) name to search.
        String countries = "countries_example"; // String | Comma-separated ISO 3166-1 alpha-2 codes the ads reached. Meta defaults to ALL (an explicit ALL is Meta-only); LinkedIn searches every market when omitted.
        String adType = "ALL"; // String | Meta only.
        String status = "ACTIVE"; // String | Meta only. ACTIVE = eligible for delivery right now.
        String platforms = "platforms_example"; // String | Meta only. Comma-separated publisher platforms: FACEBOOK, INSTAGRAM, AUDIENCE_NETWORK, MESSENGER, WHATSAPP, OCULUS, THREADS, STREAMING_SERVICES.
        String mediaType = "ALL"; // String | Meta only.
        String languages = "languages_example"; // String | Meta only. Comma-separated ISO 639-1 codes of the ad text.
        LocalDate since = LocalDate.now(); // LocalDate | Meta only. Earliest delivery date (YYYY-MM-DD). LinkedIn's archive does not filter by date, so it is a 400 there: filter on details.adStatistics.firstImpressionAt / latestImpressionAt instead (EU-delivered ads only).
        LocalDate until = LocalDate.now(); // LocalDate | Meta only. Latest delivery date (YYYY-MM-DD); a 400 on LinkedIn, see since.
        String searchType = "KEYWORD_UNORDERED"; // String | Meta only. Whether q matches words in any order or as an exact phrase (comma-separate phrases to match all of them). It applies only with q: a search by pageIds alone ignores it.
        String fields = "id,page_name,ad_delivery_start_time,ad_creative_bodies"; // String | Meta only. Comma-separated Graph field override. Supports nested {} projections and Graph field modifiers, so a nested edge can be paged explicitly: without a .limit() modifier the expansion runs at the Meta default page size and the tail is dropped silently.
        Boolean includeMedia = false; // Boolean | Meta only. When `true`, each row also carries `media`: the ad's rendered creative (images, videos, carousel cards) as direct file URLs, so you don't have to open `ad_snapshot_url` yourself.  It also carries `destination_urls`: where the ad sends people (landing page, WhatsApp, app store), unwrapped from Facebook's redirect, in the order the ad shows them. Meta's archive does not return these itself.  - Meta CDN links are signed and expire: download what you need before each item's `expires_at`. - `media` and `destination_urls` are `null` when Meta would not render the snapshot for that ad. `media` is `[]` for a text-only ad, `destination_urls` is `[]` for an ad with no outbound link (lead forms, messages). - Every ad is rendered in a browser, so responses take several seconds longer, and `limit` is capped at 25 (`limit` > 25 is a 400). - With a `fields` override that leaves out `ad_snapshot_url`, rows carry it anyway: the media is rendered from it. 
        Integer limit = 25; // Integer | Rows per page, up to 100 on Meta. LinkedIn and `includeMedia=true` accept at most 25 (400 above that).
        String after = "after_example"; // String | paging.after of the previous page.
        try {
            ApiResponse<SearchAdLibrary200Response> response = apiInstance.searchAdLibraryWithHttpInfo(platform, accountId, q, pageIds, advertiser, countries, adType, status, platforms, mediaType, languages, since, until, searchType, fields, includeMedia, limit, after);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdLibraryApi#searchAdLibrary");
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
| **platform** | **String**| Which archive to search. &#x60;meta&#x60; needs no accountId. Required unless accountId is given. | [optional] [enum: meta, linkedin] |
| **accountId** | **String**| Zernio SocialAccount id. Required for LinkedIn (linkedin / linkedinads: its token searches). Optional for Meta, where any facebook / instagram / metaads account only selects the platform. | [optional] |
| **q** | **String**| Keyword search. Meta does not translate it, so write it in the ads&#39; language. Required unless pageIds (Meta) or advertiser (LinkedIn) is given. | [optional] |
| **pageIds** | **String**| Meta only. Comma-separated Facebook Page ids (max 10) whose ads to list. | [optional] |
| **advertiser** | **String**| LinkedIn only. Advertiser (Page) name to search. | [optional] |
| **countries** | **String**| Comma-separated ISO 3166-1 alpha-2 codes the ads reached. Meta defaults to ALL (an explicit ALL is Meta-only); LinkedIn searches every market when omitted. | [optional] |
| **adType** | **String**| Meta only. | [optional] [default to ALL] [enum: ALL, POLITICAL_AND_ISSUE_ADS, HOUSING_ADS, EMPLOYMENT_ADS, FINANCIAL_PRODUCTS_AND_SERVICES_ADS] |
| **status** | **String**| Meta only. ACTIVE &#x3D; eligible for delivery right now. | [optional] [default to ACTIVE] [enum: ACTIVE, INACTIVE, ALL] |
| **platforms** | **String**| Meta only. Comma-separated publisher platforms: FACEBOOK, INSTAGRAM, AUDIENCE_NETWORK, MESSENGER, WHATSAPP, OCULUS, THREADS, STREAMING_SERVICES. | [optional] |
| **mediaType** | **String**| Meta only. | [optional] [enum: ALL, IMAGE, MEME, VIDEO, NONE] |
| **languages** | **String**| Meta only. Comma-separated ISO 639-1 codes of the ad text. | [optional] |
| **since** | **LocalDate**| Meta only. Earliest delivery date (YYYY-MM-DD). LinkedIn&#39;s archive does not filter by date, so it is a 400 there: filter on details.adStatistics.firstImpressionAt / latestImpressionAt instead (EU-delivered ads only). | [optional] |
| **until** | **LocalDate**| Meta only. Latest delivery date (YYYY-MM-DD); a 400 on LinkedIn, see since. | [optional] |
| **searchType** | **String**| Meta only. Whether q matches words in any order or as an exact phrase (comma-separate phrases to match all of them). It applies only with q: a search by pageIds alone ignores it. | [optional] [default to KEYWORD_UNORDERED] [enum: KEYWORD_UNORDERED, KEYWORD_EXACT_PHRASE] |
| **fields** | **String**| Meta only. Comma-separated Graph field override. Supports nested {} projections and Graph field modifiers, so a nested edge can be paged explicitly: without a .limit() modifier the expansion runs at the Meta default page size and the tail is dropped silently. | [optional] |
| **includeMedia** | **Boolean**| Meta only. When &#x60;true&#x60;, each row also carries &#x60;media&#x60;: the ad&#39;s rendered creative (images, videos, carousel cards) as direct file URLs, so you don&#39;t have to open &#x60;ad_snapshot_url&#x60; yourself.  It also carries &#x60;destination_urls&#x60;: where the ad sends people (landing page, WhatsApp, app store), unwrapped from Facebook&#39;s redirect, in the order the ad shows them. Meta&#39;s archive does not return these itself.  - Meta CDN links are signed and expire: download what you need before each item&#39;s &#x60;expires_at&#x60;. - &#x60;media&#x60; and &#x60;destination_urls&#x60; are &#x60;null&#x60; when Meta would not render the snapshot for that ad. &#x60;media&#x60; is &#x60;[]&#x60; for a text-only ad, &#x60;destination_urls&#x60; is &#x60;[]&#x60; for an ad with no outbound link (lead forms, messages). - Every ad is rendered in a browser, so responses take several seconds longer, and &#x60;limit&#x60; is capped at 25 (&#x60;limit&#x60; &gt; 25 is a 400). - With a &#x60;fields&#x60; override that leaves out &#x60;ad_snapshot_url&#x60;, rows carry it anyway: the media is rendered from it.  | [optional] [default to false] |
| **limit** | **Integer**| Rows per page, up to 100 on Meta. LinkedIn and &#x60;includeMedia&#x3D;true&#x60; accept at most 25 (400 above that). | [optional] [default to 25] |
| **after** | **String**| paging.after of the previous page. | [optional] |

### Return type

ApiResponse<[**SearchAdLibrary200Response**](SearchAdLibrary200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Archived ads (raw platform shape) |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required (included on usage-based plans; on a legacy plan, switch to usage-based billing), or &#x60;payment_required&#x60;: the billing owner has no payment method on file and no legacy paid plan. Searches are free; the card keeps the shared archive quota for real accounts.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention, metrics/insights) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers. Resets at midnight Pacific Time. - **YouTube Analytics answers:** no 429 for that quota. With a saved copy of the report you get 200 with that copy; without one, 503 below. - **YouTube Analytics envelope:** &#x60;503&#x60; with &#x60;code: temporarily_unavailable&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to midnight Pacific (60 seconds for Google&#39;s per-minute throttle). Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once. - **Inbox comment writes:** a platform &#x60;429&#x60; on a reply, edit, hide, unhide, pin, unpin, like, unlike or YouTube moderation (such as TikTok&#39;s on pins) returns 429 &#x60;rate_limited&#x60; with &#x60;Retry-After&#x60; (the platform&#39;s value when sent, else the platform default). - **Meta and Threads comment writes:** Meta&#39;s rate-limit codes (4, 17, 32, 613, 80000-80014 and Threads 80016) return the same 429, even when Meta answers HTTP 400 or 403. - **YouTube comments and likes:** YouTube refuses a spent daily quota with a 403. Reading one post&#39;s comments, replies, deletes, moderation and video likes return it as 429 &#x60;rate_limited&#x60; with &#x60;platform: youtube&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to midnight Pacific.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **501** | Only supported on Meta and LinkedIn accounts |  -  |
| **503** | Meta&#39;s Ad Library is unavailable on Zernio&#39;s side (&#x60;PLATFORM_DISABLED&#x60;); LinkedIn searches are unaffected. |  -  |

