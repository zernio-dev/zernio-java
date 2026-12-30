# AdTargetingApi

All URIs are relative to *https://zernio.com/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**browseAdTargeting**](AdTargetingApi.md#browseAdTargeting) | **GET** /v1/ads/targeting/browse | Browse targeting categories |
| [**browseAdTargetingWithHttpInfo**](AdTargetingApi.md#browseAdTargetingWithHttpInfo) | **GET** /v1/ads/targeting/browse | Browse targeting categories |
| [**estimateAdReach**](AdTargetingApi.md#estimateAdReach) | **POST** /v1/ads/targeting/reach-estimate | Estimate audience reach |
| [**estimateAdReachWithHttpInfo**](AdTargetingApi.md#estimateAdReachWithHttpInfo) | **POST** /v1/ads/targeting/reach-estimate | Estimate audience reach |
| [**getLinkedInBidPricing**](AdTargetingApi.md#getLinkedInBidPricing) | **POST** /v1/ads/targeting/bid-pricing | Suggested bid and budget bounds |
| [**getLinkedInBidPricingWithHttpInfo**](AdTargetingApi.md#getLinkedInBidPricingWithHttpInfo) | **POST** /v1/ads/targeting/bid-pricing | Suggested bid and budget bounds |
| [**getLinkedInSupplyForecast**](AdTargetingApi.md#getLinkedInSupplyForecast) | **POST** /v1/ads/targeting/supply-forecast | Forecast ad delivery |
| [**getLinkedInSupplyForecastWithHttpInfo**](AdTargetingApi.md#getLinkedInSupplyForecastWithHttpInfo) | **POST** /v1/ads/targeting/supply-forecast | Forecast ad delivery |
| [**searchAdInterests**](AdTargetingApi.md#searchAdInterests) | **GET** /v1/ads/interests | Search targeting interests |
| [**searchAdInterestsWithHttpInfo**](AdTargetingApi.md#searchAdInterestsWithHttpInfo) | **GET** /v1/ads/interests | Search targeting interests |
| [**searchAdTargeting**](AdTargetingApi.md#searchAdTargeting) | **GET** /v1/ads/targeting/search | Search targeting options |
| [**searchAdTargetingWithHttpInfo**](AdTargetingApi.md#searchAdTargetingWithHttpInfo) | **GET** /v1/ads/targeting/search | Search targeting options |



## browseAdTargeting

> BrowseAdTargeting200Response browseAdTargeting(accountId, adAccountId, type, parentNodeId, selectable)

Browse targeting categories

Shows Meta&#39;s full tree of detailed targeting categories for an ad account, so you can browse options without a keyword.  It returns the whole Meta detailed-targeting category tree of one ad account (Meta&#39;s &#x60;GET /act_{ad_account_id}/targetingbrowse&#x60;), as one flat list you can render as a tree. Use it to show what can be targeted without a keyword; use &#x60;GET /v1/ads/targeting/search&#x60; to find an entry by name.  ### Node kinds  Every node is one of two kinds.  **Selectable entity** (&#x60;selectable: true&#x60;): an interest, behavior or demographic Meta gives an id. &#x60;id&#x60; plus &#x60;type&#x60; is what a targeting spec takes.  - &#x60;interests&#x60;, &#x60;behaviors&#x60; and &#x60;industries&#x60; ids go in &#x60;TargetingSpec.interests&#x60;, &#x60;behaviors&#x60; and &#x60;workIndustries&#x60; on &#x60;POST /v1/ads/create&#x60;. - Every other type goes in &#x60;rawTargeting.flexible_spec&#x60; under its &#x60;type&#x60; as the key. - &#x60;life_events&#x60;, &#x60;family_statuses&#x60; and &#x60;income&#x60; take objects (&#x60;{ \&quot;flexible_spec\&quot;: [{ \&quot;life_events\&quot;: [{ \&quot;id\&quot;: \&quot;6017476616183\&quot; }] }] }&#x60;). - &#x60;education_statuses&#x60; and &#x60;relationship_statuses&#x60; take the bare number (&#x60;{ \&quot;flexible_spec\&quot;: [{ \&quot;education_statuses\&quot;: [3] }] }&#x60;): Meta answers an object there with a 500.  **Organizational node** (&#x60;selectable: false&#x60;, &#x60;id: null&#x60;): a category such as &#x60;Demographics &gt; Financial &gt; Income&#x60; that only groups other nodes and cannot be targeted.  A few organizational nodes carry a &#x60;type&#x60; and have no children (&#x60;Schools&#x60;, &#x60;Employers&#x60;, &#x60;Job titles&#x60;, &#x60;Fields of study&#x60;, &#x60;Undergrad years&#x60;). Those are open-ended categories Meta only exposes through search (&#x60;dimension&#x3D;workEmployer&#x60; / &#x60;workPosition&#x60; on the search endpoint).  ### Node ids  - &#x60;nodeId&#x60; identifies a node within this response. - &#x60;parentNodeId&#x60; points at its parent (&#x60;null&#x60; for the three roots &#x60;Demographics&#x60;, &#x60;Interests&#x60;, &#x60;Behaviors&#x60;). - A selectable node&#39;s &#x60;nodeId&#x60; is &#x60;{type}:{id}&#x60;, because Meta reuses small ids across types (education status 3 and relationship status 3 are different entities). - An organizational node&#39;s &#x60;nodeId&#x60; is its full path joined with &#x60; &gt; &#x60;.  Labels are kept exactly as Meta sends them, including stray leading or trailing spaces, because Meta has sibling nodes that differ only by whitespace.  The interests branch is Meta&#39;s curated browse list (a few hundred entries), not every interest Meta can target: search finds the long tail.  ### No pagination  Meta returns the whole catalog in one response (about 770 nodes) and ignores &#x60;limit&#x60;, so there is no cursor. Narrow it with &#x60;type&#x60;, &#x60;parentNodeId&#x60; and &#x60;selectable&#x60; instead; they are applied by Zernio.  The catalog is cached for an hour per ad account and connection. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdTargetingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdTargetingApi apiInstance = new AdTargetingApi(defaultClient);
        String accountId = "accountId_example"; // String | A connected Meta account (metaads, facebook or instagram). Any other ad platform returns 501 platform_not_supported.
        String adAccountId = "adAccountId_example"; // String | The Meta ad account to browse as, in the form \"act_<digits>\".
        String type = "type_example"; // String | Only the nodes of this Meta type (e.g. interests, behaviors, life_events, income), plus the organizational nodes leading to them. A type that is not in the catalog returns 400.
        String parentNodeId = "parentNodeId_example"; // String | Only the descendants (every depth) of this organizational node, e.g. `Demographics > Financial`. A nodeId that is not an organizational node of the catalog returns 400.
        Boolean selectable = true; // Boolean | `true` for selectable entities only, `false` for organizational nodes only.
        try {
            BrowseAdTargeting200Response result = apiInstance.browseAdTargeting(accountId, adAccountId, type, parentNodeId, selectable);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdTargetingApi#browseAdTargeting");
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
| **accountId** | **String**| A connected Meta account (metaads, facebook or instagram). Any other ad platform returns 501 platform_not_supported. | |
| **adAccountId** | **String**| The Meta ad account to browse as, in the form \&quot;act_&lt;digits&gt;\&quot;. | |
| **type** | **String**| Only the nodes of this Meta type (e.g. interests, behaviors, life_events, income), plus the organizational nodes leading to them. A type that is not in the catalog returns 400. | [optional] |
| **parentNodeId** | **String**| Only the descendants (every depth) of this organizational node, e.g. &#x60;Demographics &gt; Financial&#x60;. A nodeId that is not an organizational node of the catalog returns 400. | [optional] |
| **selectable** | **Boolean**| &#x60;true&#x60; for selectable entities only, &#x60;false&#x60; for organizational nodes only. | [optional] |

### Return type

[**BrowseAdTargeting200Response**](BrowseAdTargeting200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The category tree as a flat list, in Meta&#39;s order (parents before their children). |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | accountId is not a Meta connection (platform_not_supported). |  -  |

## browseAdTargetingWithHttpInfo

> ApiResponse<BrowseAdTargeting200Response> browseAdTargeting browseAdTargetingWithHttpInfo(accountId, adAccountId, type, parentNodeId, selectable)

Browse targeting categories

Shows Meta&#39;s full tree of detailed targeting categories for an ad account, so you can browse options without a keyword.  It returns the whole Meta detailed-targeting category tree of one ad account (Meta&#39;s &#x60;GET /act_{ad_account_id}/targetingbrowse&#x60;), as one flat list you can render as a tree. Use it to show what can be targeted without a keyword; use &#x60;GET /v1/ads/targeting/search&#x60; to find an entry by name.  ### Node kinds  Every node is one of two kinds.  **Selectable entity** (&#x60;selectable: true&#x60;): an interest, behavior or demographic Meta gives an id. &#x60;id&#x60; plus &#x60;type&#x60; is what a targeting spec takes.  - &#x60;interests&#x60;, &#x60;behaviors&#x60; and &#x60;industries&#x60; ids go in &#x60;TargetingSpec.interests&#x60;, &#x60;behaviors&#x60; and &#x60;workIndustries&#x60; on &#x60;POST /v1/ads/create&#x60;. - Every other type goes in &#x60;rawTargeting.flexible_spec&#x60; under its &#x60;type&#x60; as the key. - &#x60;life_events&#x60;, &#x60;family_statuses&#x60; and &#x60;income&#x60; take objects (&#x60;{ \&quot;flexible_spec\&quot;: [{ \&quot;life_events\&quot;: [{ \&quot;id\&quot;: \&quot;6017476616183\&quot; }] }] }&#x60;). - &#x60;education_statuses&#x60; and &#x60;relationship_statuses&#x60; take the bare number (&#x60;{ \&quot;flexible_spec\&quot;: [{ \&quot;education_statuses\&quot;: [3] }] }&#x60;): Meta answers an object there with a 500.  **Organizational node** (&#x60;selectable: false&#x60;, &#x60;id: null&#x60;): a category such as &#x60;Demographics &gt; Financial &gt; Income&#x60; that only groups other nodes and cannot be targeted.  A few organizational nodes carry a &#x60;type&#x60; and have no children (&#x60;Schools&#x60;, &#x60;Employers&#x60;, &#x60;Job titles&#x60;, &#x60;Fields of study&#x60;, &#x60;Undergrad years&#x60;). Those are open-ended categories Meta only exposes through search (&#x60;dimension&#x3D;workEmployer&#x60; / &#x60;workPosition&#x60; on the search endpoint).  ### Node ids  - &#x60;nodeId&#x60; identifies a node within this response. - &#x60;parentNodeId&#x60; points at its parent (&#x60;null&#x60; for the three roots &#x60;Demographics&#x60;, &#x60;Interests&#x60;, &#x60;Behaviors&#x60;). - A selectable node&#39;s &#x60;nodeId&#x60; is &#x60;{type}:{id}&#x60;, because Meta reuses small ids across types (education status 3 and relationship status 3 are different entities). - An organizational node&#39;s &#x60;nodeId&#x60; is its full path joined with &#x60; &gt; &#x60;.  Labels are kept exactly as Meta sends them, including stray leading or trailing spaces, because Meta has sibling nodes that differ only by whitespace.  The interests branch is Meta&#39;s curated browse list (a few hundred entries), not every interest Meta can target: search finds the long tail.  ### No pagination  Meta returns the whole catalog in one response (about 770 nodes) and ignores &#x60;limit&#x60;, so there is no cursor. Narrow it with &#x60;type&#x60;, &#x60;parentNodeId&#x60; and &#x60;selectable&#x60; instead; they are applied by Zernio.  The catalog is cached for an hour per ad account and connection. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdTargetingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdTargetingApi apiInstance = new AdTargetingApi(defaultClient);
        String accountId = "accountId_example"; // String | A connected Meta account (metaads, facebook or instagram). Any other ad platform returns 501 platform_not_supported.
        String adAccountId = "adAccountId_example"; // String | The Meta ad account to browse as, in the form \"act_<digits>\".
        String type = "type_example"; // String | Only the nodes of this Meta type (e.g. interests, behaviors, life_events, income), plus the organizational nodes leading to them. A type that is not in the catalog returns 400.
        String parentNodeId = "parentNodeId_example"; // String | Only the descendants (every depth) of this organizational node, e.g. `Demographics > Financial`. A nodeId that is not an organizational node of the catalog returns 400.
        Boolean selectable = true; // Boolean | `true` for selectable entities only, `false` for organizational nodes only.
        try {
            ApiResponse<BrowseAdTargeting200Response> response = apiInstance.browseAdTargetingWithHttpInfo(accountId, adAccountId, type, parentNodeId, selectable);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdTargetingApi#browseAdTargeting");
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
| **accountId** | **String**| A connected Meta account (metaads, facebook or instagram). Any other ad platform returns 501 platform_not_supported. | |
| **adAccountId** | **String**| The Meta ad account to browse as, in the form \&quot;act_&lt;digits&gt;\&quot;. | |
| **type** | **String**| Only the nodes of this Meta type (e.g. interests, behaviors, life_events, income), plus the organizational nodes leading to them. A type that is not in the catalog returns 400. | [optional] |
| **parentNodeId** | **String**| Only the descendants (every depth) of this organizational node, e.g. &#x60;Demographics &gt; Financial&#x60;. A nodeId that is not an organizational node of the catalog returns 400. | [optional] |
| **selectable** | **Boolean**| &#x60;true&#x60; for selectable entities only, &#x60;false&#x60; for organizational nodes only. | [optional] |

### Return type

ApiResponse<[**BrowseAdTargeting200Response**](BrowseAdTargeting200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The category tree as a flat list, in Meta&#39;s order (parents before their children). |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | accountId is not a Meta connection (platform_not_supported). |  -  |


## estimateAdReach

> EstimateAdReach200Response estimateAdReach(estimateAdReachRequest)

Estimate audience reach

Estimates how many people a targeting setup would reach before you create a campaign.  Returns a normalized pre-flight audience-size estimate for a targeting spec, before any campaign is created. Backed by each platform&#39;s native reach API (Meta &#x60;delivery_estimate&#x60;, LinkedIn &#x60;audienceCounts&#x60;, Pinterest &#x60;audience_sizing&#x60;).  Platforms without a usable pre-flight reach API (Google Search/Display, TikTok, X) return &#x60;available: false&#x60; with no bounds, so clients can hide or grey out the estimate rather than treat the absence as an error. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdTargetingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdTargetingApi apiInstance = new AdTargetingApi(defaultClient);
        EstimateAdReachRequest estimateAdReachRequest = new EstimateAdReachRequest(); // EstimateAdReachRequest | 
        try {
            EstimateAdReach200Response result = apiInstance.estimateAdReach(estimateAdReachRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdTargetingApi#estimateAdReach");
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
| **estimateAdReachRequest** | [**EstimateAdReachRequest**](EstimateAdReachRequest.md)|  | |

### Return type

[**EstimateAdReach200Response**](EstimateAdReach200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **422** | Code &#x60;ads_connection_required&#x60;: the ads connection cannot reach the ad network. For example a TikTok or X account has no Ads token, a Snapchat connection only sends conversions, or the Google user behind a Google Ads connection reaches no enabled customer account.  Reconnect it with GET /v1/connect/{platform}/ads, then retry.  |  -  |
| **200** | Normalized reach estimate |  -  |
| **400** | Missing required fields or a targeting field the platform cannot honour |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## estimateAdReachWithHttpInfo

> ApiResponse<EstimateAdReach200Response> estimateAdReach estimateAdReachWithHttpInfo(estimateAdReachRequest)

Estimate audience reach

Estimates how many people a targeting setup would reach before you create a campaign.  Returns a normalized pre-flight audience-size estimate for a targeting spec, before any campaign is created. Backed by each platform&#39;s native reach API (Meta &#x60;delivery_estimate&#x60;, LinkedIn &#x60;audienceCounts&#x60;, Pinterest &#x60;audience_sizing&#x60;).  Platforms without a usable pre-flight reach API (Google Search/Display, TikTok, X) return &#x60;available: false&#x60; with no bounds, so clients can hide or grey out the estimate rather than treat the absence as an error. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdTargetingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdTargetingApi apiInstance = new AdTargetingApi(defaultClient);
        EstimateAdReachRequest estimateAdReachRequest = new EstimateAdReachRequest(); // EstimateAdReachRequest | 
        try {
            ApiResponse<EstimateAdReach200Response> response = apiInstance.estimateAdReachWithHttpInfo(estimateAdReachRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdTargetingApi#estimateAdReach");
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
| **estimateAdReachRequest** | [**EstimateAdReachRequest**](EstimateAdReachRequest.md)|  | |

### Return type

ApiResponse<[**EstimateAdReach200Response**](EstimateAdReach200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **422** | Code &#x60;ads_connection_required&#x60;: the ads connection cannot reach the ad network. For example a TikTok or X account has no Ads token, a Snapchat connection only sends conversions, or the Google user behind a Google Ads connection reaches no enabled customer account.  Reconnect it with GET /v1/connect/{platform}/ads, then retry.  |  -  |
| **200** | Normalized reach estimate |  -  |
| **400** | Missing required fields or a targeting field the platform cannot honour |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getLinkedInBidPricing

> GetLinkedInBidPricing200Response getLinkedInBidPricing(getLinkedInBidPricingRequest)

Suggested bid and budget bounds

LinkedIn-only. Returns the suggested bid and bid limits for a targeting spec, plus the daily-budget bounds LinkedIn will accept. Use it before creating a campaign to pick a bid inside the allowed range and warn the user if their daily budget is below the minimum. Wraps LinkedIn&#39;s &#x60;adBudgetPricing&#x60; finder.  Non-LinkedIn accounts return &#x60;available: false&#x60; so clients can hide the pricing UI without treating it as a failure. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdTargetingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdTargetingApi apiInstance = new AdTargetingApi(defaultClient);
        GetLinkedInBidPricingRequest getLinkedInBidPricingRequest = new GetLinkedInBidPricingRequest(); // GetLinkedInBidPricingRequest | 
        try {
            GetLinkedInBidPricing200Response result = apiInstance.getLinkedInBidPricing(getLinkedInBidPricingRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdTargetingApi#getLinkedInBidPricing");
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
| **getLinkedInBidPricingRequest** | [**GetLinkedInBidPricingRequest**](GetLinkedInBidPricingRequest.md)|  | |

### Return type

[**GetLinkedInBidPricing200Response**](GetLinkedInBidPricing200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **200** | Pricing insights |  -  |
| **400** | Invalid targeting or unsupported objective/optimization/bid combination. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getLinkedInBidPricingWithHttpInfo

> ApiResponse<GetLinkedInBidPricing200Response> getLinkedInBidPricing getLinkedInBidPricingWithHttpInfo(getLinkedInBidPricingRequest)

Suggested bid and budget bounds

LinkedIn-only. Returns the suggested bid and bid limits for a targeting spec, plus the daily-budget bounds LinkedIn will accept. Use it before creating a campaign to pick a bid inside the allowed range and warn the user if their daily budget is below the minimum. Wraps LinkedIn&#39;s &#x60;adBudgetPricing&#x60; finder.  Non-LinkedIn accounts return &#x60;available: false&#x60; so clients can hide the pricing UI without treating it as a failure. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdTargetingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdTargetingApi apiInstance = new AdTargetingApi(defaultClient);
        GetLinkedInBidPricingRequest getLinkedInBidPricingRequest = new GetLinkedInBidPricingRequest(); // GetLinkedInBidPricingRequest | 
        try {
            ApiResponse<GetLinkedInBidPricing200Response> response = apiInstance.getLinkedInBidPricingWithHttpInfo(getLinkedInBidPricingRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdTargetingApi#getLinkedInBidPricing");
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
| **getLinkedInBidPricingRequest** | [**GetLinkedInBidPricingRequest**](GetLinkedInBidPricingRequest.md)|  | |

### Return type

ApiResponse<[**GetLinkedInBidPricing200Response**](GetLinkedInBidPricing200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **200** | Pricing insights |  -  |
| **400** | Invalid targeting or unsupported objective/optimization/bid combination. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getLinkedInSupplyForecast

> GetLinkedInSupplyForecast200Response getLinkedInSupplyForecast(getLinkedInSupplyForecastRequest)

Forecast ad delivery

LinkedIn-only. Forecasted impressions, clicks, spend and ~20 other metrics for a targeting spec over a time range. Wraps LinkedIn&#39;s &#x60;adSupplyForecasts&#x60; finder.  Each returned series carries a &#x60;metricType&#x60; (IMPRESSION, CLICK, SPENDING, MAX_POTENTIAL_BUDGET, COST_PER_MILLION_IMPRESSIONS, ...) and a &#x60;granularity&#x60; (DAILY, SEVEN_DAY, THIRTY_DAY, CUSTOM). LinkedIn caps the daily spending forecast at 1.2x the daily budget and returns 0 once the total budget is exhausted.  Non-LinkedIn accounts return &#x60;available: false&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdTargetingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdTargetingApi apiInstance = new AdTargetingApi(defaultClient);
        GetLinkedInSupplyForecastRequest getLinkedInSupplyForecastRequest = new GetLinkedInSupplyForecastRequest(); // GetLinkedInSupplyForecastRequest | 
        try {
            GetLinkedInSupplyForecast200Response result = apiInstance.getLinkedInSupplyForecast(getLinkedInSupplyForecastRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdTargetingApi#getLinkedInSupplyForecast");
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
| **getLinkedInSupplyForecastRequest** | [**GetLinkedInSupplyForecastRequest**](GetLinkedInSupplyForecastRequest.md)|  | |

### Return type

[**GetLinkedInSupplyForecast200Response**](GetLinkedInSupplyForecast200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **200** | Forecast series |  -  |
| **400** | Invalid targeting, missing budget, or LinkedIn forecast validation error (e.g. END_DATE_MAX_HORIZON_FOR_FORECAST). |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getLinkedInSupplyForecastWithHttpInfo

> ApiResponse<GetLinkedInSupplyForecast200Response> getLinkedInSupplyForecast getLinkedInSupplyForecastWithHttpInfo(getLinkedInSupplyForecastRequest)

Forecast ad delivery

LinkedIn-only. Forecasted impressions, clicks, spend and ~20 other metrics for a targeting spec over a time range. Wraps LinkedIn&#39;s &#x60;adSupplyForecasts&#x60; finder.  Each returned series carries a &#x60;metricType&#x60; (IMPRESSION, CLICK, SPENDING, MAX_POTENTIAL_BUDGET, COST_PER_MILLION_IMPRESSIONS, ...) and a &#x60;granularity&#x60; (DAILY, SEVEN_DAY, THIRTY_DAY, CUSTOM). LinkedIn caps the daily spending forecast at 1.2x the daily budget and returns 0 once the total budget is exhausted.  Non-LinkedIn accounts return &#x60;available: false&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdTargetingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdTargetingApi apiInstance = new AdTargetingApi(defaultClient);
        GetLinkedInSupplyForecastRequest getLinkedInSupplyForecastRequest = new GetLinkedInSupplyForecastRequest(); // GetLinkedInSupplyForecastRequest | 
        try {
            ApiResponse<GetLinkedInSupplyForecast200Response> response = apiInstance.getLinkedInSupplyForecastWithHttpInfo(getLinkedInSupplyForecastRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdTargetingApi#getLinkedInSupplyForecast");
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
| **getLinkedInSupplyForecastRequest** | [**GetLinkedInSupplyForecastRequest**](GetLinkedInSupplyForecastRequest.md)|  | |

### Return type

ApiResponse<[**GetLinkedInSupplyForecast200Response**](GetLinkedInSupplyForecast200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **200** | Forecast series |  -  |
| **400** | Invalid targeting, missing budget, or LinkedIn forecast validation error (e.g. END_DATE_MAX_HORIZON_FOR_FORECAST). |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## searchAdInterests

> SearchAdInterests200Response searchAdInterests(q, accountId)

Search targeting interests

Deprecated alias for &#x60;GET /v1/ads/targeting/search?dimension&#x3D;interest&#x60;. Kept for backward compatibility, it returns the legacy &#x60;{ interests: [...] }&#x60; shape rather than the normalized &#x60;{ results: [...] }&#x60;. New integrations should use &#x60;GET /v1/ads/targeting/search&#x60; with &#x60;dimension&#x3D;interest&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdTargetingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdTargetingApi apiInstance = new AdTargetingApi(defaultClient);
        String q = "q_example"; // String | Search query
        String accountId = "accountId_example"; // String | Account ID
        try {
            SearchAdInterests200Response result = apiInstance.searchAdInterests(q, accountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdTargetingApi#searchAdInterests");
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
| **q** | **String**| Search query | |
| **accountId** | **String**| Account ID | |

### Return type

[**SearchAdInterests200Response**](SearchAdInterests200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **422** | Code &#x60;ads_connection_required&#x60;: the ads connection cannot reach the ad network. For example a TikTok or X account has no Ads token, a Snapchat connection only sends conversions, or the Google user behind a Google Ads connection reaches no enabled customer account.  Reconnect it with GET /v1/connect/{platform}/ads, then retry.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **400** | Invalid request |  -  |
| **200** | Matching interests |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## searchAdInterestsWithHttpInfo

> ApiResponse<SearchAdInterests200Response> searchAdInterests searchAdInterestsWithHttpInfo(q, accountId)

Search targeting interests

Deprecated alias for &#x60;GET /v1/ads/targeting/search?dimension&#x3D;interest&#x60;. Kept for backward compatibility, it returns the legacy &#x60;{ interests: [...] }&#x60; shape rather than the normalized &#x60;{ results: [...] }&#x60;. New integrations should use &#x60;GET /v1/ads/targeting/search&#x60; with &#x60;dimension&#x3D;interest&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdTargetingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdTargetingApi apiInstance = new AdTargetingApi(defaultClient);
        String q = "q_example"; // String | Search query
        String accountId = "accountId_example"; // String | Account ID
        try {
            ApiResponse<SearchAdInterests200Response> response = apiInstance.searchAdInterestsWithHttpInfo(q, accountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdTargetingApi#searchAdInterests");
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
| **q** | **String**| Search query | |
| **accountId** | **String**| Account ID | |

### Return type

ApiResponse<[**SearchAdInterests200Response**](SearchAdInterests200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **422** | Code &#x60;ads_connection_required&#x60;: the ads connection cannot reach the ad network. For example a TikTok or X account has no Ads token, a Snapchat connection only sends conversions, or the Google user behind a Google Ads connection reaches no enabled customer account.  Reconnect it with GET /v1/connect/{platform}/ads, then retry.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **400** | Invalid request |  -  |
| **200** | Matching interests |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## searchAdTargeting

> SearchAdTargeting200Response searchAdTargeting(accountId, q, dimension, geoType, countryCode, adAccountId, locale, limit)

Search targeting options

Finds targeting options by name, such as locations, interests or behaviors, and returns the ids to use in ad targeting.  It resolves a human-readable query into the platform&#39;s opaque targeting ids used in the &#x60;TargetingSpec&#x60;: the &#x60;countries&#x60;/&#x60;regions&#x60;/&#x60;cities&#x60;/&#x60;zips&#x60;/&#x60;metros&#x60; geo keys and the &#x60;interests&#x60;/&#x60;behaviors&#x60; entity ids. Those ids are used on &#x60;POST /v1/ads/create&#x60;, &#x60;POST /v1/ads/targeting/reach-estimate&#x60;, and &#x60;saved_targeting&#x60; audiences.  ### Dimensions  The &#x60;dimension&#x60; param selects what is searched:  - &#x60;geo&#x60;: locations, further scoped by &#x60;geoType&#x60; - &#x60;interest&#x60; - &#x60;interestSuggestion&#x60;: Meta only. Interests related to the interest names in &#x60;q&#x60;, from Meta&#39;s interest suggestions (details below) - &#x60;behavior&#x60;: Meta, TikTok and LinkedIn, matched by name; ids feed &#x60;TargetingSpec.behaviors&#x60; (details below) - &#x60;interestKeyword&#x60;: TikTok only. The \&quot;Additional interests\&quot; of TikTok Ads Manager (e.g. &#x60;folk&#x60; returns &#x60;Folk Music&#x60;), from TikTok&#39;s keyword recommendations for the seed &#x60;q&#x60; (details below) - &#x60;hashtag&#x60;: TikTok only. Hashtags recommended for the seed &#x60;q&#x60;, to target people who viewed videos with them (details below) - &#x60;income&#x60;: the household-income tiers the platform can target (Meta, TikTok, Google) (details below) - &#x60;language&#x60;: Google-only - &#x60;workPosition&#x60;, &#x60;workEmployer&#x60;, &#x60;workIndustry&#x60;: the Meta-only work demographics, whose ids feed &#x60;TargetingSpec.workPositions&#x60;/&#x60;workEmployers&#x60;/&#x60;workIndustries&#x60; - &#x60;industry&#x60;, &#x60;jobFunction&#x60;, &#x60;jobTitle&#x60;, &#x60;seniority&#x60;, &#x60;companySize&#x60;, &#x60;skill&#x60;: the LinkedIn-only B2B facets, whose URNs feed &#x60;TargetingSpec.industries&#x60;/&#x60;jobFunctions&#x60;/&#x60;jobTitles&#x60;/&#x60;seniorities&#x60;/&#x60;companySizes&#x60;/&#x60;skills&#x60; - &#x60;community&#x60;: Reddit only. Subreddits matching &#x60;q&#x60;. The id is the subreddit name for &#x60;TargetingSpec.communities&#x60; / &#x60;excludedCommunities&#x60;, &#x60;platformId&#x60; is Reddit&#39;s own id, and &#x60;audienceSize&#x60; its subscriber count when Reddit reports it - &#x60;conversationKeyword&#x60;: Reddit only. Reddit&#39;s keyword suggestions for the seed &#x60;q&#x60;. The id is the keyword for &#x60;TargetingSpec.conversationKeywords&#x60; / &#x60;excludedConversationKeywords&#x60; - &#x60;adCategory&#x60;: Spotify only. Spotify&#39;s ad categories matching &#x60;q&#x60; (e.g. &#x60;apps&#x60; returns &#x60;Technology - Apps&#x60;, id &#x60;ADV_32_266&#x60;). The id goes in &#x60;platformSpecificData.category&#x60; of an ad that creates a Spotify ad set  Availability of each dimension varies by platform. A dimension a platform cannot search returns a 400 naming &#x60;dimension&#x60;. It never falls back to another dimension, and every result&#39;s &#x60;type&#x60; is the requested dimension (or the geo level for &#x60;geo&#x60;).  Results are normalized across platforms into a single shape, so the same client code consumes Meta, TikTok, LinkedIn, X, Pinterest, Google and Reddit results.  ### &#x60;interestSuggestion&#x60; (Meta)  &#x60;q&#x60; lists interest names, case sensitive, names and not ids, in one of two forms:  - Comma-separated: &#x60;NBA,Michael Jordan&#x60; - For names that contain a comma, a JSON array of strings (&#x60;[\&quot;Earth, Wind &amp; Fire\&quot;,\&quot;Yoga\&quot;]&#x60;, URL-encoded). A &#x60;q&#x60; starting with &#x60;[&#x60; is always read as JSON.  A &#x60;q&#x60; with no name or malformed JSON returns 400 naming &#x60;q&#x60;.  Meta also suggests behaviors and demographics. Zernio keeps only interests, so every id goes in &#x60;TargetingSpec.interests&#x60;, like &#x60;interest&#x60; results. Zernio classifies them with a Meta call pinned to &#x60;en_US&#x60; (ids whose &#x60;path&#x60; starts with &#x60;Interests&#x60;).  Without &#x60;locale&#x60; results are in English. With another &#x60;locale&#x60;, a second call in that locale returns the same interests with localized names and &#x60;path&#x60;.  Zernio asks Meta for three times &#x60;limit&#x60; (at most 100) before filtering, so fewer than &#x60;limit&#x60; results can come back. Meta weights the first name heavily: a multi-name &#x60;q&#x60; mostly returns suggestions for the first one.  ### &#x60;behavior&#x60;  - Meta: its fixed behaviors catalog (e.g. &#x60;Small business owners&#x60;, &#x60;Frequent Travelers&#x60;). - TikTok: video and creator interaction categories (e.g. &#x60;Software &amp; Apps&#x60;), with ids like &#x60;video:1913101&#x60; or &#x60;creator:24001&#x60; and &#x60;path&#x60; starting with &#x60;Video interactions&#x60; or &#x60;Creator interactions&#x60;. Hashtags are their own &#x60;hashtag&#x60; dimension. - LinkedIn: member behaviors (e.g. &#x60;Frequent Travelers&#x60;, &#x60;Job Seekers&#x60;, &#x60;Recently Promoted&#x60;), ids like &#x60;urn:li:memberBehavior:9&#x60;. - Google has no separate behavior catalog: its in-market and affinity segments come back from &#x60;interest&#x60;. - X removed behavior targeting from its Ads API.  ### &#x60;interestKeyword&#x60; and &#x60;hashtag&#x60; (TikTok)  - &#x60;interestKeyword&#x60; ids look like &#x60;keyword:123456&#x60; and go in &#x60;TargetingSpec.interests&#x60;, next to interest categories. Only keywords TikTok lets an ad group target come back (&#x60;status&#x60; &#x60;EFFECTIVE&#x60;). TikTok returns no audience size. - &#x60;hashtag&#x60; ids look like &#x60;hashtag:123456&#x60; and go in &#x60;TargetingSpec.behaviors&#x60;. Only hashtags TikTok reports &#x60;ONLINE&#x60; come back. - For &#x60;hashtag&#x60;, spaces in &#x60;q&#x60; are removed first, because TikTok recommends no hashtags for a multi-word seed (&#x60;acoustic guitar&#x60; searches &#x60;acousticguitar&#x60;).  For both, a &#x60;q&#x60; made only of prefixed ids (&#x60;keyword:101,keyword:102&#x60; or &#x60;hashtag:201&#x60;) looks those ids up instead of searching. Unavailable ones are included with their &#x60;status&#x60; (&#x60;INEFFECTIVE&#x60; or &#x60;OFFLINE&#x60;), so ids read back from an ad group (&#x60;interest_keyword_ids&#x60;, &#x60;actions&#x60; in &#x60;nativeSettings&#x60;) resolve to names.  An &#x60;interestKeyword&#x60; lookup takes at most 50 ids (more returns 400 naming &#x60;q&#x60;).  ### &#x60;income&#x60;  The id is the normalized tier (&#x60;top_5&#x60;, &#x60;top_10&#x60;, &#x60;top_10_25&#x60;, &#x60;top_25_50&#x60;) to pass as &#x60;TargetingSpec.incomeTier&#x60;, never a platform segment id.  - Meta: tiers are US-only ZIP-code percentiles (label and &#x60;audienceSize&#x60; come live from Meta). - TikTok: expresses all four. - Google: only &#x60;top_10&#x60;.  &#x60;q&#x60; is matched against the label, so &#x60;top&#x60; or &#x60;income&#x60; lists every tier.  ### TikTok &#x60;interest&#x60;  TikTok &#x60;interest&#x60; searches TikTok&#39;s interest category catalog (about 700 categories over four levels, &#x60;path&#x60; holds the parent categories), matched by name in Zernio. The ids are what &#x60;TargetingSpec.interests&#x60; sends to TikTok as &#x60;interest_category_ids&#x60;.  ### Meta &#x60;workIndustry&#x60; and Google &#x60;language&#x60;  Work industries are a fixed ~30-entry Meta catalog with no server-side query, so &#x60;workIndustry&#x60; matching, ranking and &#x60;limit&#x60; happen in Zernio.  &#x60;language&#x60; is likewise a fixed, checked-in table of Google&#39;s targetable &#x60;language_constant&#x60; rows (id, ISO code, name). It is matched by name or code, capped at 20, with no network call. Its ids feed &#x60;TargetingSpec.languages&#x60;.  ### Geo queries  For geo queries, &#x60;q&#x60; should contain only the locality name (e.g. &#x60;\&quot;Amsterdam\&quot;&#x60;, not &#x60;\&quot;Amsterdam, NL\&quot;&#x60;). Use &#x60;countryCode&#x60; to disambiguate.  ### TikTok geo  TikTok geo searches return every matching level in one list (&#x60;type&#x60; is &#x60;country&#x60;, &#x60;region&#x60;, &#x60;city&#x60;, &#x60;district&#x60;, or &#x60;metro&#x60; for DMA areas), and &#x60;geoType&#x60; is not applied.  &#x60;path&#x60; starts with the country code, then the parent regions from the top down, so same-name places can be told apart. In the US the regions are the state, then the county: Austin, Texas reads &#x60;[\&quot;US\&quot;, \&quot;Texas\&quot;, \&quot;Travis\&quot;]&#x60;.  Results are scoped to the advertiser&#39;s targetable markets (pass &#x60;adAccountId&#x60; when the connection holds several advertisers). A two-letter &#x60;q&#x60; also matches a country by ISO code (&#x60;q&#x3D;GB&#x60; returns the United Kingdom first).  A &#x60;country&#x60; result&#39;s id is its ISO 3166-1 alpha-2 code, for &#x60;targeting.countries&#x60;. Every other id is TikTok&#39;s numeric location id, usable in &#x60;regions&#x60;/&#x60;cities&#x60;/&#x60;metros&#x60; keys on &#x60;POST /v1/ads/create&#x60;, &#x60;POST /v1/ads/boost&#x60; and &#x60;PUT /v1/ads/{adId}&#x60;.  ### LinkedIn geo  LinkedIn geo searches also return every matching level in one list. Neither &#x60;geoType&#x60; nor &#x60;countryCode&#x60; is applied: LinkedIn&#39;s typeahead only returns a name and a URN per result, with no level or country field to filter on.  - A result whose URN is a country Zernio holds a code for has &#x60;type: country&#x60; and its ISO 3166-1 alpha-2 code as the id, for &#x60;targeting.countries&#x60;. - Every other result has &#x60;type: region&#x60; and keeps its &#x60;urn:li:geo:*&#x60; URN as the id, usable as a &#x60;regions[].key&#x60; on &#x60;POST /v1/ads/create&#x60;, &#x60;POST /v1/ads/boost&#x60; and &#x60;POST /v1/ads/targeting/reach-estimate&#x60;.  LinkedIn puts countries and regions in the same &#x60;locations&#x60; facet, so both target the same way.  ### LinkedIn B2B  LinkedIn B2B searches (&#x60;industry&#x60;, &#x60;jobFunction&#x60;, &#x60;jobTitle&#x60;, &#x60;seniority&#x60;, &#x60;companySize&#x60;, &#x60;skill&#x60;) return the full URN to pass straight back, so no URN id fragment has to be assembled by hand:  - &#x60;urn:li:industry:4&#x60; - &#x60;urn:li:function:8&#x60; - &#x60;urn:li:title:9&#x60; - &#x60;urn:li:seniority:6&#x60; - &#x60;urn:li:staffCountRange:(51,200)&#x60; - &#x60;urn:li:skill:1346&#x60;  Only &#x60;industry&#x60;, &#x60;jobTitle&#x60; and &#x60;skill&#x60; are server-side name searches (LinkedIn&#39;s typeahead finder).  LinkedIn exposes no typeahead for job functions, seniorities and company sizes. Zernio fetches each whole table (26, 10 and 9 entries), caches it, and does the matching, ranking and &#x60;limit&#x60; cutoff itself. Those three never carry &#x60;audienceSize&#x60;.  &#x60;countryCode&#x60; and &#x60;geoType&#x60; are not applied to any of the four.  ### Google geo  Google geo searches resolve against Google&#39;s geoTargetConstants and return every matching level in one list.  &#x60;geoType&#x60; is not applied (Google&#39;s &#x60;target_type&#x60; is an open taxonomy that does not map one-to-one onto the &#x60;geoType&#x60; enum). Filter client-side on the returned &#x60;type&#x60; (&#x60;country&#x60;, &#x60;region&#x60;, &#x60;city&#x60;, &#x60;zip&#x60;, &#x60;metro&#x60;, or the lowercased Google target type for rarer levels). &#x60;countryCode&#x60; scopes the search to one country.  A &#x60;country&#x60; result&#39;s id is its ISO 3166-1 alpha-2 code, for &#x60;targeting.countries&#x60;. Every other id is Google&#39;s numeric criterion id, usable as a &#x60;regions&#x60;/&#x60;cities&#x60;/&#x60;zips&#x60;/&#x60;metros&#x60; &#x60;key&#x60; on &#x60;POST /v1/ads/create&#x60;.  Google city radius is not supported (pass a &#x60;customLocations&#x60; lat/lng pin for a radius). Country targeting also accepts plain ISO codes via &#x60;countries&#x60; with no search call.  ### Pinterest  Pinterest resolves against three whole-catalog endpoints (interests, locations, regions) with no server-side query or pagination. Matching, ranking and the &#x60;limit&#x60; cutoff all happen in Zernio.  The catalog is independent of any ad account and results never carry &#x60;audienceSize&#x60;. Names come back localized to the connected Pinterest account&#39;s language (there is no way to force a locale), so match against whatever language that account returns.  &#x60;geoType&#x60; routes to a different Pinterest catalog:  - &#x60;country&#x60; and &#x60;metro_area&#x60; read the locations catalog (&#x60;type&#x60; is &#x60;country&#x60; or &#x60;metro&#x60;) - &#x60;region&#x60; reads the regions catalog (&#x60;type&#x60; is &#x60;region&#x60;, its id a &#x60;regions[].key&#x60; on &#x60;POST /v1/ads/create&#x60;) - &#x60;all&#x60; and the default &#x60;city&#x60; merge both catalogs with honest per-entry &#x60;type&#x60;s, since Pinterest has no city-level catalog and &#x60;city&#x60; is an alias for &#x60;all&#x60;, not a literal city search - &#x60;zip&#x60;, &#x60;subcity&#x60;, &#x60;neighborhood&#x60;, &#x60;place&#x60; and &#x60;geo_market&#x60; return a 400: Pinterest exposes no postal-code catalog, pass postal codes directly as &#x60;targeting.zips: [{ key }]&#x60; on &#x60;POST /v1/ads/create&#x60;  ### Reddit  Reddit (&#x60;redditads&#x60; connection) searches &#x60;geo&#x60;, &#x60;interest&#x60;, &#x60;community&#x60; and &#x60;conversationKeyword&#x60;. Any other dimension returns 400.  Its geo search honours these &#x60;geoType&#x60; values (other values return 400):  - &#x60;city&#x60;: the default, a server-side city search - &#x60;zip&#x60;: &#x60;q&#x60; is the postal code - &#x60;country&#x60;, &#x60;region&#x60; and &#x60;metro_area&#x60;: matched in Zernio against Reddit&#39;s geolocation catalog - &#x60;all&#x60;  &#x60;countryCode&#x60; scopes every geo search. Each result&#39;s id is Reddit&#39;s geolocation id, usable as a &#x60;regions&#x60;/&#x60;metros&#x60;/&#x60;cities&#x60;/&#x60;zips&#x60; &#x60;key&#x60; (country ids go in &#x60;countries&#x60;).  &#x60;interest&#x60; matches Reddit&#39;s interest catalog in Zernio, with the category as &#x60;path&#x60;.  ### Apple Ads  Apple Ads (&#x60;appleads&#x60; connection) searches &#x60;geo&#x60; only, for the states and cities an ad group narrows its campaign&#39;s countries to. &#x60;geoType&#x60; is &#x60;region&#x60; (states and provinces) or &#x60;city&#x60;; other values return 400.  &#x60;countryCode&#x60; scopes the search (the US when omitted) and &#x60;adAccountId&#x60; is required. A one-letter &#x60;q&#x60; returns no results. Each result&#39;s id is Apple&#39;s location id, usable as a &#x60;regions&#x60;/&#x60;cities&#x60; &#x60;key&#x60; on the ad group. Apple has no targetable cities in some countries, such as Brazil.  ### Meta language  Meta matches &#x60;q&#x60; against names in one language and returns names and &#x60;path&#x60; in that language. Pass &#x60;locale&#x60; (e.g. &#x60;pl_PL&#x60;) to choose it.  Without &#x60;locale&#x60;:  - The &#x60;behavior&#x60; and &#x60;workIndustry&#x60; catalogs and &#x60;interestSuggestion&#x60; are in &#x60;en_US&#x60;. - &#x60;interest&#x60;, &#x60;geo&#x60;, &#x60;workPosition&#x60; and &#x60;workEmployer&#x60; follow the language of the Facebook user who connected the account (so a Russian-language Facebook user gets Russian paths, and Polish names need &#x60;locale&#x3D;pl_PL&#x60;).  A non-English &#x60;behavior&#x60; or &#x60;workIndustry&#x60; query without &#x60;locale&#x60; never matches, so pass the locale of the names you search.  Meta&#39;s &#x60;interest&#x60; search matches its own interest names and has no fuzzy or synonym mode. A phrase Meta does not use as an interest name (e.g. &#x60;dental implants&#x60;) can return nothing while a shorter word (&#x60;dentistry&#x60;) does.  If Meta returns an empty &#x60;behavior&#x60;, &#x60;workIndustry&#x60; or &#x60;income&#x60; catalog, the request fails with a 502 &#x60;platform_api_error&#x60; instead of an empty &#x60;results&#x60; list. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdTargetingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdTargetingApi apiInstance = new AdTargetingApi(defaultClient);
        String accountId = "accountId_example"; // String | Account ID (a connected account on the target ad platform).
        String q = "q_example"; // String | Search query. For geo, the locality name only (no region/country suffix). For `interestSuggestion`, the interest names: comma-separated, or a JSON array of strings when a name contains a comma (a `q` starting with `[` is read as JSON).
        String dimension = "geo"; // String | What to search. Defaults to `interest` for backward compatibility with the deprecated /v1/ads/interests alias.  - `geo`: resolves locations (scope further with `geoType`). - `interest`/`behavior`: resolve audience entities (`behavior` on Meta, TikTok and LinkedIn). - `interestSuggestion`: suggests interests related to the names in `q` (Meta only). - `interestKeyword`/`hashtag`: resolve TikTok additional interests and hashtags (TikTok only). - `income`: resolves the normalized income tiers. - `language`: resolves Google's targetable language_constant table (Google only). - `workPosition`/`workEmployer`/`workIndustry`: resolve Meta work demographics. - `industry`/`jobFunction`/`jobTitle`/`seniority`/`companySize`/`skill`: resolve LinkedIn B2B facets (LinkedIn only). `jobTitle` returns `urn:li:title:*` URNs for `targeting.jobTitles`. - `adCategory`: resolves Spotify's ad categories for `platformSpecificData.category` (Spotify only).
        String geoType = "all"; // String | Only used when `dimension=geo`. The kind of location to resolve. `all` searches every type in one relevance-ranked call. Defaults to `city`.
        String countryCode = "countryCode_example"; // String | ISO 3166-1 alpha-2 country code (e.g. NL) to scope a geo search.
        String adAccountId = "adAccountId_example"; // String | TikTok: the advertiser to search as, when the connection holds several, each with its own regions and catalogs; defaults to the first, and one the connection does not hold returns 400. Apple Ads: required, the Apple ad account id as `platformAdAccountId` shows it.
        String locale = "locale_example"; // String | Meta only (ignored on other platforms). The language Meta matches `q` against and names results and `path` in, as language_TERRITORY (e.g. `pl_PL`, `en_US`).  Applies to `geo`, `interest`, `interestSuggestion`, `behavior`, `workPosition`, `workEmployer` and `workIndustry`.  **Without it:** `behavior`, `workIndustry` and `interestSuggestion` use `en_US`; other searches use the language of the Facebook user who connected the account. `income` always uses `en_US`.
        Integer limit = 25; // Integer | Maximum results to return.
        try {
            SearchAdTargeting200Response result = apiInstance.searchAdTargeting(accountId, q, dimension, geoType, countryCode, adAccountId, locale, limit);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdTargetingApi#searchAdTargeting");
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
| **accountId** | **String**| Account ID (a connected account on the target ad platform). | |
| **q** | **String**| Search query. For geo, the locality name only (no region/country suffix). For &#x60;interestSuggestion&#x60;, the interest names: comma-separated, or a JSON array of strings when a name contains a comma (a &#x60;q&#x60; starting with &#x60;[&#x60; is read as JSON). | |
| **dimension** | **String**| What to search. Defaults to &#x60;interest&#x60; for backward compatibility with the deprecated /v1/ads/interests alias.  - &#x60;geo&#x60;: resolves locations (scope further with &#x60;geoType&#x60;). - &#x60;interest&#x60;/&#x60;behavior&#x60;: resolve audience entities (&#x60;behavior&#x60; on Meta, TikTok and LinkedIn). - &#x60;interestSuggestion&#x60;: suggests interests related to the names in &#x60;q&#x60; (Meta only). - &#x60;interestKeyword&#x60;/&#x60;hashtag&#x60;: resolve TikTok additional interests and hashtags (TikTok only). - &#x60;income&#x60;: resolves the normalized income tiers. - &#x60;language&#x60;: resolves Google&#39;s targetable language_constant table (Google only). - &#x60;workPosition&#x60;/&#x60;workEmployer&#x60;/&#x60;workIndustry&#x60;: resolve Meta work demographics. - &#x60;industry&#x60;/&#x60;jobFunction&#x60;/&#x60;jobTitle&#x60;/&#x60;seniority&#x60;/&#x60;companySize&#x60;/&#x60;skill&#x60;: resolve LinkedIn B2B facets (LinkedIn only). &#x60;jobTitle&#x60; returns &#x60;urn:li:title:*&#x60; URNs for &#x60;targeting.jobTitles&#x60;. - &#x60;adCategory&#x60;: resolves Spotify&#39;s ad categories for &#x60;platformSpecificData.category&#x60; (Spotify only). | [optional] [default to interest] [enum: geo, interest, interestSuggestion, interestKeyword, behavior, hashtag, income, language, workPosition, workEmployer, workIndustry, industry, jobFunction, jobTitle, seniority, companySize, skill, community, conversationKeyword, adCategory] |
| **geoType** | **String**| Only used when &#x60;dimension&#x3D;geo&#x60;. The kind of location to resolve. &#x60;all&#x60; searches every type in one relevance-ranked call. Defaults to &#x60;city&#x60;. | [optional] [default to city] [enum: all, country, country_group, region, city, subcity, neighborhood, place, zip, metro_area, geo_market] |
| **countryCode** | **String**| ISO 3166-1 alpha-2 country code (e.g. NL) to scope a geo search. | [optional] |
| **adAccountId** | **String**| TikTok: the advertiser to search as, when the connection holds several, each with its own regions and catalogs; defaults to the first, and one the connection does not hold returns 400. Apple Ads: required, the Apple ad account id as &#x60;platformAdAccountId&#x60; shows it. | [optional] |
| **locale** | **String**| Meta only (ignored on other platforms). The language Meta matches &#x60;q&#x60; against and names results and &#x60;path&#x60; in, as language_TERRITORY (e.g. &#x60;pl_PL&#x60;, &#x60;en_US&#x60;).  Applies to &#x60;geo&#x60;, &#x60;interest&#x60;, &#x60;interestSuggestion&#x60;, &#x60;behavior&#x60;, &#x60;workPosition&#x60;, &#x60;workEmployer&#x60; and &#x60;workIndustry&#x60;.  **Without it:** &#x60;behavior&#x60;, &#x60;workIndustry&#x60; and &#x60;interestSuggestion&#x60; use &#x60;en_US&#x60;; other searches use the language of the Facebook user who connected the account. &#x60;income&#x60; always uses &#x60;en_US&#x60;. | [optional] |
| **limit** | **Integer**| Maximum results to return. | [optional] [default to 25] |

### Return type

[**SearchAdTargeting200Response**](SearchAdTargeting200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **422** | Code &#x60;ads_connection_required&#x60;: the ads connection cannot reach the ad network. For example a TikTok or X account has no Ads token, a Snapchat connection only sends conversions, or the Google user behind a Google Ads connection reaches no enabled customer account.  Reconnect it with GET /v1/connect/{platform}/ads, then retry.  |  -  |
| **200** | Matching targeting options (normalized) |  -  |
| **400** | Missing or invalid query parameters |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## searchAdTargetingWithHttpInfo

> ApiResponse<SearchAdTargeting200Response> searchAdTargeting searchAdTargetingWithHttpInfo(accountId, q, dimension, geoType, countryCode, adAccountId, locale, limit)

Search targeting options

Finds targeting options by name, such as locations, interests or behaviors, and returns the ids to use in ad targeting.  It resolves a human-readable query into the platform&#39;s opaque targeting ids used in the &#x60;TargetingSpec&#x60;: the &#x60;countries&#x60;/&#x60;regions&#x60;/&#x60;cities&#x60;/&#x60;zips&#x60;/&#x60;metros&#x60; geo keys and the &#x60;interests&#x60;/&#x60;behaviors&#x60; entity ids. Those ids are used on &#x60;POST /v1/ads/create&#x60;, &#x60;POST /v1/ads/targeting/reach-estimate&#x60;, and &#x60;saved_targeting&#x60; audiences.  ### Dimensions  The &#x60;dimension&#x60; param selects what is searched:  - &#x60;geo&#x60;: locations, further scoped by &#x60;geoType&#x60; - &#x60;interest&#x60; - &#x60;interestSuggestion&#x60;: Meta only. Interests related to the interest names in &#x60;q&#x60;, from Meta&#39;s interest suggestions (details below) - &#x60;behavior&#x60;: Meta, TikTok and LinkedIn, matched by name; ids feed &#x60;TargetingSpec.behaviors&#x60; (details below) - &#x60;interestKeyword&#x60;: TikTok only. The \&quot;Additional interests\&quot; of TikTok Ads Manager (e.g. &#x60;folk&#x60; returns &#x60;Folk Music&#x60;), from TikTok&#39;s keyword recommendations for the seed &#x60;q&#x60; (details below) - &#x60;hashtag&#x60;: TikTok only. Hashtags recommended for the seed &#x60;q&#x60;, to target people who viewed videos with them (details below) - &#x60;income&#x60;: the household-income tiers the platform can target (Meta, TikTok, Google) (details below) - &#x60;language&#x60;: Google-only - &#x60;workPosition&#x60;, &#x60;workEmployer&#x60;, &#x60;workIndustry&#x60;: the Meta-only work demographics, whose ids feed &#x60;TargetingSpec.workPositions&#x60;/&#x60;workEmployers&#x60;/&#x60;workIndustries&#x60; - &#x60;industry&#x60;, &#x60;jobFunction&#x60;, &#x60;jobTitle&#x60;, &#x60;seniority&#x60;, &#x60;companySize&#x60;, &#x60;skill&#x60;: the LinkedIn-only B2B facets, whose URNs feed &#x60;TargetingSpec.industries&#x60;/&#x60;jobFunctions&#x60;/&#x60;jobTitles&#x60;/&#x60;seniorities&#x60;/&#x60;companySizes&#x60;/&#x60;skills&#x60; - &#x60;community&#x60;: Reddit only. Subreddits matching &#x60;q&#x60;. The id is the subreddit name for &#x60;TargetingSpec.communities&#x60; / &#x60;excludedCommunities&#x60;, &#x60;platformId&#x60; is Reddit&#39;s own id, and &#x60;audienceSize&#x60; its subscriber count when Reddit reports it - &#x60;conversationKeyword&#x60;: Reddit only. Reddit&#39;s keyword suggestions for the seed &#x60;q&#x60;. The id is the keyword for &#x60;TargetingSpec.conversationKeywords&#x60; / &#x60;excludedConversationKeywords&#x60; - &#x60;adCategory&#x60;: Spotify only. Spotify&#39;s ad categories matching &#x60;q&#x60; (e.g. &#x60;apps&#x60; returns &#x60;Technology - Apps&#x60;, id &#x60;ADV_32_266&#x60;). The id goes in &#x60;platformSpecificData.category&#x60; of an ad that creates a Spotify ad set  Availability of each dimension varies by platform. A dimension a platform cannot search returns a 400 naming &#x60;dimension&#x60;. It never falls back to another dimension, and every result&#39;s &#x60;type&#x60; is the requested dimension (or the geo level for &#x60;geo&#x60;).  Results are normalized across platforms into a single shape, so the same client code consumes Meta, TikTok, LinkedIn, X, Pinterest, Google and Reddit results.  ### &#x60;interestSuggestion&#x60; (Meta)  &#x60;q&#x60; lists interest names, case sensitive, names and not ids, in one of two forms:  - Comma-separated: &#x60;NBA,Michael Jordan&#x60; - For names that contain a comma, a JSON array of strings (&#x60;[\&quot;Earth, Wind &amp; Fire\&quot;,\&quot;Yoga\&quot;]&#x60;, URL-encoded). A &#x60;q&#x60; starting with &#x60;[&#x60; is always read as JSON.  A &#x60;q&#x60; with no name or malformed JSON returns 400 naming &#x60;q&#x60;.  Meta also suggests behaviors and demographics. Zernio keeps only interests, so every id goes in &#x60;TargetingSpec.interests&#x60;, like &#x60;interest&#x60; results. Zernio classifies them with a Meta call pinned to &#x60;en_US&#x60; (ids whose &#x60;path&#x60; starts with &#x60;Interests&#x60;).  Without &#x60;locale&#x60; results are in English. With another &#x60;locale&#x60;, a second call in that locale returns the same interests with localized names and &#x60;path&#x60;.  Zernio asks Meta for three times &#x60;limit&#x60; (at most 100) before filtering, so fewer than &#x60;limit&#x60; results can come back. Meta weights the first name heavily: a multi-name &#x60;q&#x60; mostly returns suggestions for the first one.  ### &#x60;behavior&#x60;  - Meta: its fixed behaviors catalog (e.g. &#x60;Small business owners&#x60;, &#x60;Frequent Travelers&#x60;). - TikTok: video and creator interaction categories (e.g. &#x60;Software &amp; Apps&#x60;), with ids like &#x60;video:1913101&#x60; or &#x60;creator:24001&#x60; and &#x60;path&#x60; starting with &#x60;Video interactions&#x60; or &#x60;Creator interactions&#x60;. Hashtags are their own &#x60;hashtag&#x60; dimension. - LinkedIn: member behaviors (e.g. &#x60;Frequent Travelers&#x60;, &#x60;Job Seekers&#x60;, &#x60;Recently Promoted&#x60;), ids like &#x60;urn:li:memberBehavior:9&#x60;. - Google has no separate behavior catalog: its in-market and affinity segments come back from &#x60;interest&#x60;. - X removed behavior targeting from its Ads API.  ### &#x60;interestKeyword&#x60; and &#x60;hashtag&#x60; (TikTok)  - &#x60;interestKeyword&#x60; ids look like &#x60;keyword:123456&#x60; and go in &#x60;TargetingSpec.interests&#x60;, next to interest categories. Only keywords TikTok lets an ad group target come back (&#x60;status&#x60; &#x60;EFFECTIVE&#x60;). TikTok returns no audience size. - &#x60;hashtag&#x60; ids look like &#x60;hashtag:123456&#x60; and go in &#x60;TargetingSpec.behaviors&#x60;. Only hashtags TikTok reports &#x60;ONLINE&#x60; come back. - For &#x60;hashtag&#x60;, spaces in &#x60;q&#x60; are removed first, because TikTok recommends no hashtags for a multi-word seed (&#x60;acoustic guitar&#x60; searches &#x60;acousticguitar&#x60;).  For both, a &#x60;q&#x60; made only of prefixed ids (&#x60;keyword:101,keyword:102&#x60; or &#x60;hashtag:201&#x60;) looks those ids up instead of searching. Unavailable ones are included with their &#x60;status&#x60; (&#x60;INEFFECTIVE&#x60; or &#x60;OFFLINE&#x60;), so ids read back from an ad group (&#x60;interest_keyword_ids&#x60;, &#x60;actions&#x60; in &#x60;nativeSettings&#x60;) resolve to names.  An &#x60;interestKeyword&#x60; lookup takes at most 50 ids (more returns 400 naming &#x60;q&#x60;).  ### &#x60;income&#x60;  The id is the normalized tier (&#x60;top_5&#x60;, &#x60;top_10&#x60;, &#x60;top_10_25&#x60;, &#x60;top_25_50&#x60;) to pass as &#x60;TargetingSpec.incomeTier&#x60;, never a platform segment id.  - Meta: tiers are US-only ZIP-code percentiles (label and &#x60;audienceSize&#x60; come live from Meta). - TikTok: expresses all four. - Google: only &#x60;top_10&#x60;.  &#x60;q&#x60; is matched against the label, so &#x60;top&#x60; or &#x60;income&#x60; lists every tier.  ### TikTok &#x60;interest&#x60;  TikTok &#x60;interest&#x60; searches TikTok&#39;s interest category catalog (about 700 categories over four levels, &#x60;path&#x60; holds the parent categories), matched by name in Zernio. The ids are what &#x60;TargetingSpec.interests&#x60; sends to TikTok as &#x60;interest_category_ids&#x60;.  ### Meta &#x60;workIndustry&#x60; and Google &#x60;language&#x60;  Work industries are a fixed ~30-entry Meta catalog with no server-side query, so &#x60;workIndustry&#x60; matching, ranking and &#x60;limit&#x60; happen in Zernio.  &#x60;language&#x60; is likewise a fixed, checked-in table of Google&#39;s targetable &#x60;language_constant&#x60; rows (id, ISO code, name). It is matched by name or code, capped at 20, with no network call. Its ids feed &#x60;TargetingSpec.languages&#x60;.  ### Geo queries  For geo queries, &#x60;q&#x60; should contain only the locality name (e.g. &#x60;\&quot;Amsterdam\&quot;&#x60;, not &#x60;\&quot;Amsterdam, NL\&quot;&#x60;). Use &#x60;countryCode&#x60; to disambiguate.  ### TikTok geo  TikTok geo searches return every matching level in one list (&#x60;type&#x60; is &#x60;country&#x60;, &#x60;region&#x60;, &#x60;city&#x60;, &#x60;district&#x60;, or &#x60;metro&#x60; for DMA areas), and &#x60;geoType&#x60; is not applied.  &#x60;path&#x60; starts with the country code, then the parent regions from the top down, so same-name places can be told apart. In the US the regions are the state, then the county: Austin, Texas reads &#x60;[\&quot;US\&quot;, \&quot;Texas\&quot;, \&quot;Travis\&quot;]&#x60;.  Results are scoped to the advertiser&#39;s targetable markets (pass &#x60;adAccountId&#x60; when the connection holds several advertisers). A two-letter &#x60;q&#x60; also matches a country by ISO code (&#x60;q&#x3D;GB&#x60; returns the United Kingdom first).  A &#x60;country&#x60; result&#39;s id is its ISO 3166-1 alpha-2 code, for &#x60;targeting.countries&#x60;. Every other id is TikTok&#39;s numeric location id, usable in &#x60;regions&#x60;/&#x60;cities&#x60;/&#x60;metros&#x60; keys on &#x60;POST /v1/ads/create&#x60;, &#x60;POST /v1/ads/boost&#x60; and &#x60;PUT /v1/ads/{adId}&#x60;.  ### LinkedIn geo  LinkedIn geo searches also return every matching level in one list. Neither &#x60;geoType&#x60; nor &#x60;countryCode&#x60; is applied: LinkedIn&#39;s typeahead only returns a name and a URN per result, with no level or country field to filter on.  - A result whose URN is a country Zernio holds a code for has &#x60;type: country&#x60; and its ISO 3166-1 alpha-2 code as the id, for &#x60;targeting.countries&#x60;. - Every other result has &#x60;type: region&#x60; and keeps its &#x60;urn:li:geo:*&#x60; URN as the id, usable as a &#x60;regions[].key&#x60; on &#x60;POST /v1/ads/create&#x60;, &#x60;POST /v1/ads/boost&#x60; and &#x60;POST /v1/ads/targeting/reach-estimate&#x60;.  LinkedIn puts countries and regions in the same &#x60;locations&#x60; facet, so both target the same way.  ### LinkedIn B2B  LinkedIn B2B searches (&#x60;industry&#x60;, &#x60;jobFunction&#x60;, &#x60;jobTitle&#x60;, &#x60;seniority&#x60;, &#x60;companySize&#x60;, &#x60;skill&#x60;) return the full URN to pass straight back, so no URN id fragment has to be assembled by hand:  - &#x60;urn:li:industry:4&#x60; - &#x60;urn:li:function:8&#x60; - &#x60;urn:li:title:9&#x60; - &#x60;urn:li:seniority:6&#x60; - &#x60;urn:li:staffCountRange:(51,200)&#x60; - &#x60;urn:li:skill:1346&#x60;  Only &#x60;industry&#x60;, &#x60;jobTitle&#x60; and &#x60;skill&#x60; are server-side name searches (LinkedIn&#39;s typeahead finder).  LinkedIn exposes no typeahead for job functions, seniorities and company sizes. Zernio fetches each whole table (26, 10 and 9 entries), caches it, and does the matching, ranking and &#x60;limit&#x60; cutoff itself. Those three never carry &#x60;audienceSize&#x60;.  &#x60;countryCode&#x60; and &#x60;geoType&#x60; are not applied to any of the four.  ### Google geo  Google geo searches resolve against Google&#39;s geoTargetConstants and return every matching level in one list.  &#x60;geoType&#x60; is not applied (Google&#39;s &#x60;target_type&#x60; is an open taxonomy that does not map one-to-one onto the &#x60;geoType&#x60; enum). Filter client-side on the returned &#x60;type&#x60; (&#x60;country&#x60;, &#x60;region&#x60;, &#x60;city&#x60;, &#x60;zip&#x60;, &#x60;metro&#x60;, or the lowercased Google target type for rarer levels). &#x60;countryCode&#x60; scopes the search to one country.  A &#x60;country&#x60; result&#39;s id is its ISO 3166-1 alpha-2 code, for &#x60;targeting.countries&#x60;. Every other id is Google&#39;s numeric criterion id, usable as a &#x60;regions&#x60;/&#x60;cities&#x60;/&#x60;zips&#x60;/&#x60;metros&#x60; &#x60;key&#x60; on &#x60;POST /v1/ads/create&#x60;.  Google city radius is not supported (pass a &#x60;customLocations&#x60; lat/lng pin for a radius). Country targeting also accepts plain ISO codes via &#x60;countries&#x60; with no search call.  ### Pinterest  Pinterest resolves against three whole-catalog endpoints (interests, locations, regions) with no server-side query or pagination. Matching, ranking and the &#x60;limit&#x60; cutoff all happen in Zernio.  The catalog is independent of any ad account and results never carry &#x60;audienceSize&#x60;. Names come back localized to the connected Pinterest account&#39;s language (there is no way to force a locale), so match against whatever language that account returns.  &#x60;geoType&#x60; routes to a different Pinterest catalog:  - &#x60;country&#x60; and &#x60;metro_area&#x60; read the locations catalog (&#x60;type&#x60; is &#x60;country&#x60; or &#x60;metro&#x60;) - &#x60;region&#x60; reads the regions catalog (&#x60;type&#x60; is &#x60;region&#x60;, its id a &#x60;regions[].key&#x60; on &#x60;POST /v1/ads/create&#x60;) - &#x60;all&#x60; and the default &#x60;city&#x60; merge both catalogs with honest per-entry &#x60;type&#x60;s, since Pinterest has no city-level catalog and &#x60;city&#x60; is an alias for &#x60;all&#x60;, not a literal city search - &#x60;zip&#x60;, &#x60;subcity&#x60;, &#x60;neighborhood&#x60;, &#x60;place&#x60; and &#x60;geo_market&#x60; return a 400: Pinterest exposes no postal-code catalog, pass postal codes directly as &#x60;targeting.zips: [{ key }]&#x60; on &#x60;POST /v1/ads/create&#x60;  ### Reddit  Reddit (&#x60;redditads&#x60; connection) searches &#x60;geo&#x60;, &#x60;interest&#x60;, &#x60;community&#x60; and &#x60;conversationKeyword&#x60;. Any other dimension returns 400.  Its geo search honours these &#x60;geoType&#x60; values (other values return 400):  - &#x60;city&#x60;: the default, a server-side city search - &#x60;zip&#x60;: &#x60;q&#x60; is the postal code - &#x60;country&#x60;, &#x60;region&#x60; and &#x60;metro_area&#x60;: matched in Zernio against Reddit&#39;s geolocation catalog - &#x60;all&#x60;  &#x60;countryCode&#x60; scopes every geo search. Each result&#39;s id is Reddit&#39;s geolocation id, usable as a &#x60;regions&#x60;/&#x60;metros&#x60;/&#x60;cities&#x60;/&#x60;zips&#x60; &#x60;key&#x60; (country ids go in &#x60;countries&#x60;).  &#x60;interest&#x60; matches Reddit&#39;s interest catalog in Zernio, with the category as &#x60;path&#x60;.  ### Apple Ads  Apple Ads (&#x60;appleads&#x60; connection) searches &#x60;geo&#x60; only, for the states and cities an ad group narrows its campaign&#39;s countries to. &#x60;geoType&#x60; is &#x60;region&#x60; (states and provinces) or &#x60;city&#x60;; other values return 400.  &#x60;countryCode&#x60; scopes the search (the US when omitted) and &#x60;adAccountId&#x60; is required. A one-letter &#x60;q&#x60; returns no results. Each result&#39;s id is Apple&#39;s location id, usable as a &#x60;regions&#x60;/&#x60;cities&#x60; &#x60;key&#x60; on the ad group. Apple has no targetable cities in some countries, such as Brazil.  ### Meta language  Meta matches &#x60;q&#x60; against names in one language and returns names and &#x60;path&#x60; in that language. Pass &#x60;locale&#x60; (e.g. &#x60;pl_PL&#x60;) to choose it.  Without &#x60;locale&#x60;:  - The &#x60;behavior&#x60; and &#x60;workIndustry&#x60; catalogs and &#x60;interestSuggestion&#x60; are in &#x60;en_US&#x60;. - &#x60;interest&#x60;, &#x60;geo&#x60;, &#x60;workPosition&#x60; and &#x60;workEmployer&#x60; follow the language of the Facebook user who connected the account (so a Russian-language Facebook user gets Russian paths, and Polish names need &#x60;locale&#x3D;pl_PL&#x60;).  A non-English &#x60;behavior&#x60; or &#x60;workIndustry&#x60; query without &#x60;locale&#x60; never matches, so pass the locale of the names you search.  Meta&#39;s &#x60;interest&#x60; search matches its own interest names and has no fuzzy or synonym mode. A phrase Meta does not use as an interest name (e.g. &#x60;dental implants&#x60;) can return nothing while a shorter word (&#x60;dentistry&#x60;) does.  If Meta returns an empty &#x60;behavior&#x60;, &#x60;workIndustry&#x60; or &#x60;income&#x60; catalog, the request fails with a 502 &#x60;platform_api_error&#x60; instead of an empty &#x60;results&#x60; list. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdTargetingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdTargetingApi apiInstance = new AdTargetingApi(defaultClient);
        String accountId = "accountId_example"; // String | Account ID (a connected account on the target ad platform).
        String q = "q_example"; // String | Search query. For geo, the locality name only (no region/country suffix). For `interestSuggestion`, the interest names: comma-separated, or a JSON array of strings when a name contains a comma (a `q` starting with `[` is read as JSON).
        String dimension = "geo"; // String | What to search. Defaults to `interest` for backward compatibility with the deprecated /v1/ads/interests alias.  - `geo`: resolves locations (scope further with `geoType`). - `interest`/`behavior`: resolve audience entities (`behavior` on Meta, TikTok and LinkedIn). - `interestSuggestion`: suggests interests related to the names in `q` (Meta only). - `interestKeyword`/`hashtag`: resolve TikTok additional interests and hashtags (TikTok only). - `income`: resolves the normalized income tiers. - `language`: resolves Google's targetable language_constant table (Google only). - `workPosition`/`workEmployer`/`workIndustry`: resolve Meta work demographics. - `industry`/`jobFunction`/`jobTitle`/`seniority`/`companySize`/`skill`: resolve LinkedIn B2B facets (LinkedIn only). `jobTitle` returns `urn:li:title:*` URNs for `targeting.jobTitles`. - `adCategory`: resolves Spotify's ad categories for `platformSpecificData.category` (Spotify only).
        String geoType = "all"; // String | Only used when `dimension=geo`. The kind of location to resolve. `all` searches every type in one relevance-ranked call. Defaults to `city`.
        String countryCode = "countryCode_example"; // String | ISO 3166-1 alpha-2 country code (e.g. NL) to scope a geo search.
        String adAccountId = "adAccountId_example"; // String | TikTok: the advertiser to search as, when the connection holds several, each with its own regions and catalogs; defaults to the first, and one the connection does not hold returns 400. Apple Ads: required, the Apple ad account id as `platformAdAccountId` shows it.
        String locale = "locale_example"; // String | Meta only (ignored on other platforms). The language Meta matches `q` against and names results and `path` in, as language_TERRITORY (e.g. `pl_PL`, `en_US`).  Applies to `geo`, `interest`, `interestSuggestion`, `behavior`, `workPosition`, `workEmployer` and `workIndustry`.  **Without it:** `behavior`, `workIndustry` and `interestSuggestion` use `en_US`; other searches use the language of the Facebook user who connected the account. `income` always uses `en_US`.
        Integer limit = 25; // Integer | Maximum results to return.
        try {
            ApiResponse<SearchAdTargeting200Response> response = apiInstance.searchAdTargetingWithHttpInfo(accountId, q, dimension, geoType, countryCode, adAccountId, locale, limit);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdTargetingApi#searchAdTargeting");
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
| **accountId** | **String**| Account ID (a connected account on the target ad platform). | |
| **q** | **String**| Search query. For geo, the locality name only (no region/country suffix). For &#x60;interestSuggestion&#x60;, the interest names: comma-separated, or a JSON array of strings when a name contains a comma (a &#x60;q&#x60; starting with &#x60;[&#x60; is read as JSON). | |
| **dimension** | **String**| What to search. Defaults to &#x60;interest&#x60; for backward compatibility with the deprecated /v1/ads/interests alias.  - &#x60;geo&#x60;: resolves locations (scope further with &#x60;geoType&#x60;). - &#x60;interest&#x60;/&#x60;behavior&#x60;: resolve audience entities (&#x60;behavior&#x60; on Meta, TikTok and LinkedIn). - &#x60;interestSuggestion&#x60;: suggests interests related to the names in &#x60;q&#x60; (Meta only). - &#x60;interestKeyword&#x60;/&#x60;hashtag&#x60;: resolve TikTok additional interests and hashtags (TikTok only). - &#x60;income&#x60;: resolves the normalized income tiers. - &#x60;language&#x60;: resolves Google&#39;s targetable language_constant table (Google only). - &#x60;workPosition&#x60;/&#x60;workEmployer&#x60;/&#x60;workIndustry&#x60;: resolve Meta work demographics. - &#x60;industry&#x60;/&#x60;jobFunction&#x60;/&#x60;jobTitle&#x60;/&#x60;seniority&#x60;/&#x60;companySize&#x60;/&#x60;skill&#x60;: resolve LinkedIn B2B facets (LinkedIn only). &#x60;jobTitle&#x60; returns &#x60;urn:li:title:*&#x60; URNs for &#x60;targeting.jobTitles&#x60;. - &#x60;adCategory&#x60;: resolves Spotify&#39;s ad categories for &#x60;platformSpecificData.category&#x60; (Spotify only). | [optional] [default to interest] [enum: geo, interest, interestSuggestion, interestKeyword, behavior, hashtag, income, language, workPosition, workEmployer, workIndustry, industry, jobFunction, jobTitle, seniority, companySize, skill, community, conversationKeyword, adCategory] |
| **geoType** | **String**| Only used when &#x60;dimension&#x3D;geo&#x60;. The kind of location to resolve. &#x60;all&#x60; searches every type in one relevance-ranked call. Defaults to &#x60;city&#x60;. | [optional] [default to city] [enum: all, country, country_group, region, city, subcity, neighborhood, place, zip, metro_area, geo_market] |
| **countryCode** | **String**| ISO 3166-1 alpha-2 country code (e.g. NL) to scope a geo search. | [optional] |
| **adAccountId** | **String**| TikTok: the advertiser to search as, when the connection holds several, each with its own regions and catalogs; defaults to the first, and one the connection does not hold returns 400. Apple Ads: required, the Apple ad account id as &#x60;platformAdAccountId&#x60; shows it. | [optional] |
| **locale** | **String**| Meta only (ignored on other platforms). The language Meta matches &#x60;q&#x60; against and names results and &#x60;path&#x60; in, as language_TERRITORY (e.g. &#x60;pl_PL&#x60;, &#x60;en_US&#x60;).  Applies to &#x60;geo&#x60;, &#x60;interest&#x60;, &#x60;interestSuggestion&#x60;, &#x60;behavior&#x60;, &#x60;workPosition&#x60;, &#x60;workEmployer&#x60; and &#x60;workIndustry&#x60;.  **Without it:** &#x60;behavior&#x60;, &#x60;workIndustry&#x60; and &#x60;interestSuggestion&#x60; use &#x60;en_US&#x60;; other searches use the language of the Facebook user who connected the account. &#x60;income&#x60; always uses &#x60;en_US&#x60;. | [optional] |
| **limit** | **Integer**| Maximum results to return. | [optional] [default to 25] |

### Return type

ApiResponse<[**SearchAdTargeting200Response**](SearchAdTargeting200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **422** | Code &#x60;ads_connection_required&#x60;: the ads connection cannot reach the ad network. For example a TikTok or X account has no Ads token, a Snapchat connection only sends conversions, or the Google user behind a Google Ads connection reaches no enabled customer account.  Reconnect it with GET /v1/connect/{platform}/ads, then retry.  |  -  |
| **200** | Matching targeting options (normalized) |  -  |
| **400** | Missing or invalid query parameters |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

