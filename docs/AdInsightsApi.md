# AdInsightsApi

All URIs are relative to *https://zernio.com/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createAdInsightsReport**](AdInsightsApi.md#createAdInsightsReport) | **POST** /v1/ads/insights/reports | Submit async insights report |
| [**createAdInsightsReportWithHttpInfo**](AdInsightsApi.md#createAdInsightsReportWithHttpInfo) | **POST** /v1/ads/insights/reports | Submit async insights report |
| [**generateKeywordHistoricalMetrics**](AdInsightsApi.md#generateKeywordHistoricalMetrics) | **POST** /v1/ads/keywords/historical-metrics | Get historical keyword metrics |
| [**generateKeywordHistoricalMetricsWithHttpInfo**](AdInsightsApi.md#generateKeywordHistoricalMetricsWithHttpInfo) | **POST** /v1/ads/keywords/historical-metrics | Get historical keyword metrics |
| [**generateKeywordIdeas**](AdInsightsApi.md#generateKeywordIdeas) | **POST** /v1/ads/keywords/ideas | Generate keyword ideas |
| [**generateKeywordIdeasWithHttpInfo**](AdInsightsApi.md#generateKeywordIdeasWithHttpInfo) | **POST** /v1/ads/keywords/ideas | Generate keyword ideas |
| [**getAdAnalytics**](AdInsightsApi.md#getAdAnalytics) | **GET** /v1/ads/{adId}/analytics | Get ad analytics |
| [**getAdAnalyticsWithHttpInfo**](AdInsightsApi.md#getAdAnalyticsWithHttpInfo) | **GET** /v1/ads/{adId}/analytics | Get ad analytics |
| [**getAdInsightsReport**](AdInsightsApi.md#getAdInsightsReport) | **GET** /v1/ads/insights/reports/{reportRunId} | Poll an async insights report run |
| [**getAdInsightsReportWithHttpInfo**](AdInsightsApi.md#getAdInsightsReportWithHttpInfo) | **GET** /v1/ads/insights/reports/{reportRunId} | Poll an async insights report run |
| [**getAdsSearchTerms**](AdInsightsApi.md#getAdsSearchTerms) | **GET** /v1/ads/search-terms | Search terms report |
| [**getAdsSearchTermsWithHttpInfo**](AdInsightsApi.md#getAdsSearchTermsWithHttpInfo) | **GET** /v1/ads/search-terms | Search terms report |
| [**getCampaignAnalytics**](AdInsightsApi.md#getCampaignAnalytics) | **GET** /v1/ads/campaigns/{campaignId}/analytics | Get campaign analytics |
| [**getCampaignAnalyticsWithHttpInfo**](AdInsightsApi.md#getCampaignAnalyticsWithHttpInfo) | **GET** /v1/ads/campaigns/{campaignId}/analytics | Get campaign analytics |
| [**getTikTokSmartPlusMaterialReport**](AdInsightsApi.md#getTikTokSmartPlusMaterialReport) | **GET** /v1/ads/tiktok-smart-plus-materials | Per-creative performance inside TikTok Smart+ ads |
| [**getTikTokSmartPlusMaterialReportWithHttpInfo**](AdInsightsApi.md#getTikTokSmartPlusMaterialReportWithHttpInfo) | **GET** /v1/ads/tiktok-smart-plus-materials | Per-creative performance inside TikTok Smart+ ads |
| [**listLocalServicesLeadConversations**](AdInsightsApi.md#listLocalServicesLeadConversations) | **GET** /v1/ads/local-services/leads/{leadId}/conversations | List lead conversations |
| [**listLocalServicesLeadConversationsWithHttpInfo**](AdInsightsApi.md#listLocalServicesLeadConversationsWithHttpInfo) | **GET** /v1/ads/local-services/leads/{leadId}/conversations | List lead conversations |
| [**listLocalServicesLeads**](AdInsightsApi.md#listLocalServicesLeads) | **GET** /v1/ads/local-services/leads | Google Local Services Ads leads |
| [**listLocalServicesLeadsWithHttpInfo**](AdInsightsApi.md#listLocalServicesLeadsWithHttpInfo) | **GET** /v1/ads/local-services/leads | Google Local Services Ads leads |
| [**queryAdInsights**](AdInsightsApi.md#queryAdInsights) | **GET** /v1/ads/insights | Flexible live insights query |
| [**queryAdInsightsWithHttpInfo**](AdInsightsApi.md#queryAdInsightsWithHttpInfo) | **GET** /v1/ads/insights | Flexible live insights query |



## createAdInsightsReport

> CreateAdInsightsReport202Response createAdInsightsReport(createAdInsightsReportRequest)

Submit async insights report

Starts a background Meta insights report for long date ranges or large accounts where a live query would be too slow.  Same query surface as GET /v1/ads/insights, but in the JSON body; Meta processes the report server-side, which is the right choice for long ranges or large accounts where the sync query is slow or rate-limited. Returns a &#x60;reportRunId&#x60; to poll via GET /v1/ads/insights/reports/{reportRunId}. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        CreateAdInsightsReportRequest createAdInsightsReportRequest = new CreateAdInsightsReportRequest(); // CreateAdInsightsReportRequest | 
        try {
            CreateAdInsightsReport202Response result = apiInstance.createAdInsightsReport(createAdInsightsReportRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#createAdInsightsReport");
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
| **createAdInsightsReportRequest** | [**CreateAdInsightsReportRequest**](CreateAdInsightsReportRequest.md)|  | |

### Return type

[**CreateAdInsightsReport202Response**](CreateAdInsightsReport202Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **202** | Report run submitted |  -  |
| **400** | Invalid input, or Meta rejected the report parameters |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Meta throttled the request (code &#x60;rate_limited&#x60;, &#x60;platform: meta&#x60;). Every Meta throttle returns 429 here, even when Meta itself answers HTTP 400:  - 4, 17 and 32: app, user and page request limits - 613: per-object call limits - 80000-80014: business-use-case limits per ad account or business (e.g. 80000 ads insights, 80003 custom audiences, 80004 ads management, 80014 catalog batch)  Wait &#x60;Retry-After&#x60; seconds before retrying: Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, otherwise Meta&#39;s documented 60-second minimum. Business-use-case limits are scoped to one ad account, so other ad accounts are not affected.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |

## createAdInsightsReportWithHttpInfo

> ApiResponse<CreateAdInsightsReport202Response> createAdInsightsReport createAdInsightsReportWithHttpInfo(createAdInsightsReportRequest)

Submit async insights report

Starts a background Meta insights report for long date ranges or large accounts where a live query would be too slow.  Same query surface as GET /v1/ads/insights, but in the JSON body; Meta processes the report server-side, which is the right choice for long ranges or large accounts where the sync query is slow or rate-limited. Returns a &#x60;reportRunId&#x60; to poll via GET /v1/ads/insights/reports/{reportRunId}. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        CreateAdInsightsReportRequest createAdInsightsReportRequest = new CreateAdInsightsReportRequest(); // CreateAdInsightsReportRequest | 
        try {
            ApiResponse<CreateAdInsightsReport202Response> response = apiInstance.createAdInsightsReportWithHttpInfo(createAdInsightsReportRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#createAdInsightsReport");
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
| **createAdInsightsReportRequest** | [**CreateAdInsightsReportRequest**](CreateAdInsightsReportRequest.md)|  | |

### Return type

ApiResponse<[**CreateAdInsightsReport202Response**](CreateAdInsightsReport202Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **202** | Report run submitted |  -  |
| **400** | Invalid input, or Meta rejected the report parameters |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Meta throttled the request (code &#x60;rate_limited&#x60;, &#x60;platform: meta&#x60;). Every Meta throttle returns 429 here, even when Meta itself answers HTTP 400:  - 4, 17 and 32: app, user and page request limits - 613: per-object call limits - 80000-80014: business-use-case limits per ad account or business (e.g. 80000 ads insights, 80003 custom audiences, 80004 ads management, 80014 catalog batch)  Wait &#x60;Retry-After&#x60; seconds before retrying: Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, otherwise Meta&#39;s documented 60-second minimum. Business-use-case limits are scoped to one ad account, so other ad accounts are not affected.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |


## generateKeywordHistoricalMetrics

> GenerateKeywordHistoricalMetrics200Response generateKeywordHistoricalMetrics(generateKeywordHistoricalMetricsRequest)

Get historical keyword metrics

Gets historical search volume, competition and bid ranges for up to 1,000 keywords from Google Keyword Planner.  Google Ads only. Runs Keyword Planner&#39;s generateKeywordHistoricalMetrics for up to 1,000 exact keywords: historical search volume, competition and top-of-page bid ranges, plus averageCpcMicros when includeAverageCpc is set. Rows come back verbatim; counters are int64s encoded as strings, bid/CPC values are micros of the account currency. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        GenerateKeywordHistoricalMetricsRequest generateKeywordHistoricalMetricsRequest = new GenerateKeywordHistoricalMetricsRequest(); // GenerateKeywordHistoricalMetricsRequest | 
        try {
            GenerateKeywordHistoricalMetrics200Response result = apiInstance.generateKeywordHistoricalMetrics(generateKeywordHistoricalMetricsRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#generateKeywordHistoricalMetrics");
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
| **generateKeywordHistoricalMetricsRequest** | [**GenerateKeywordHistoricalMetricsRequest**](GenerateKeywordHistoricalMetricsRequest.md)|  | |

### Return type

[**GenerateKeywordHistoricalMetrics200Response**](GenerateKeywordHistoricalMetrics200Response.md)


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
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Historical metric rows (raw Keyword Planner shape) |  -  |
| **400** | Invalid input, or Google rejected the request; the message carries Google&#39;s error |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Zernio Google Ads burst limit (15 requests per minute per connected account, 120 per minute per user) or a Google rate limit reached; the message says which and when to retry.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |
| **501** | Only supported on Google Ads |  -  |

## generateKeywordHistoricalMetricsWithHttpInfo

> ApiResponse<GenerateKeywordHistoricalMetrics200Response> generateKeywordHistoricalMetrics generateKeywordHistoricalMetricsWithHttpInfo(generateKeywordHistoricalMetricsRequest)

Get historical keyword metrics

Gets historical search volume, competition and bid ranges for up to 1,000 keywords from Google Keyword Planner.  Google Ads only. Runs Keyword Planner&#39;s generateKeywordHistoricalMetrics for up to 1,000 exact keywords: historical search volume, competition and top-of-page bid ranges, plus averageCpcMicros when includeAverageCpc is set. Rows come back verbatim; counters are int64s encoded as strings, bid/CPC values are micros of the account currency. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        GenerateKeywordHistoricalMetricsRequest generateKeywordHistoricalMetricsRequest = new GenerateKeywordHistoricalMetricsRequest(); // GenerateKeywordHistoricalMetricsRequest | 
        try {
            ApiResponse<GenerateKeywordHistoricalMetrics200Response> response = apiInstance.generateKeywordHistoricalMetricsWithHttpInfo(generateKeywordHistoricalMetricsRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#generateKeywordHistoricalMetrics");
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
| **generateKeywordHistoricalMetricsRequest** | [**GenerateKeywordHistoricalMetricsRequest**](GenerateKeywordHistoricalMetricsRequest.md)|  | |

### Return type

ApiResponse<[**GenerateKeywordHistoricalMetrics200Response**](GenerateKeywordHistoricalMetrics200Response.md)>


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
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Historical metric rows (raw Keyword Planner shape) |  -  |
| **400** | Invalid input, or Google rejected the request; the message carries Google&#39;s error |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Zernio Google Ads burst limit (15 requests per minute per connected account, 120 per minute per user) or a Google rate limit reached; the message says which and when to retry.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |
| **501** | Only supported on Google Ads |  -  |


## generateKeywordIdeas

> GenerateKeywordIdeas200Response generateKeywordIdeas(generateKeywordIdeasRequest)

Generate keyword ideas

Suggests new keywords from seed keywords or a website using Google Keyword Planner, with search volume, competition and bid estimates.  Google Ads only. Runs Keyword Planner&#39;s generateKeywordIdeas from seed keywords, a seed URL, or both, returning idea rows verbatim (avgMonthlySearches, competition, competitionIndex, top-of-page bid micros, monthlySearchVolumes). Counters are int64s encoded as strings; bid values are micros of the account currency. Omitting &#x60;countries&#x60; targets worldwide. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        GenerateKeywordIdeasRequest generateKeywordIdeasRequest = new GenerateKeywordIdeasRequest(); // GenerateKeywordIdeasRequest | 
        try {
            GenerateKeywordIdeas200Response result = apiInstance.generateKeywordIdeas(generateKeywordIdeasRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#generateKeywordIdeas");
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
| **generateKeywordIdeasRequest** | [**GenerateKeywordIdeasRequest**](GenerateKeywordIdeasRequest.md)|  | |

### Return type

[**GenerateKeywordIdeas200Response**](GenerateKeywordIdeas200Response.md)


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
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Keyword idea rows (raw Keyword Planner shape) |  -  |
| **400** | Invalid input, or Google rejected the request; the message carries Google&#39;s error |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Zernio Google Ads burst limit (15 requests per minute per connected account, 120 per minute per user) or a Google rate limit reached; the message says which and when to retry.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |
| **501** | Only supported on Google Ads |  -  |

## generateKeywordIdeasWithHttpInfo

> ApiResponse<GenerateKeywordIdeas200Response> generateKeywordIdeas generateKeywordIdeasWithHttpInfo(generateKeywordIdeasRequest)

Generate keyword ideas

Suggests new keywords from seed keywords or a website using Google Keyword Planner, with search volume, competition and bid estimates.  Google Ads only. Runs Keyword Planner&#39;s generateKeywordIdeas from seed keywords, a seed URL, or both, returning idea rows verbatim (avgMonthlySearches, competition, competitionIndex, top-of-page bid micros, monthlySearchVolumes). Counters are int64s encoded as strings; bid values are micros of the account currency. Omitting &#x60;countries&#x60; targets worldwide. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        GenerateKeywordIdeasRequest generateKeywordIdeasRequest = new GenerateKeywordIdeasRequest(); // GenerateKeywordIdeasRequest | 
        try {
            ApiResponse<GenerateKeywordIdeas200Response> response = apiInstance.generateKeywordIdeasWithHttpInfo(generateKeywordIdeasRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#generateKeywordIdeas");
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
| **generateKeywordIdeasRequest** | [**GenerateKeywordIdeasRequest**](GenerateKeywordIdeasRequest.md)|  | |

### Return type

ApiResponse<[**GenerateKeywordIdeas200Response**](GenerateKeywordIdeas200Response.md)>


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
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Keyword idea rows (raw Keyword Planner shape) |  -  |
| **400** | Invalid input, or Google rejected the request; the message carries Google&#39;s error |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Zernio Google Ads burst limit (15 requests per minute per connected account, 120 per minute per user) or a Google rate limit reached; the message says which and when to retry.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |
| **501** | Only supported on Google Ads |  -  |


## getAdAnalytics

> AdAnalyticsResponse getAdAnalytics(adId, fromDate, toDate, breakdowns)

Get ad analytics

Returns one ad&#39;s performance summary and daily timeline, with optional audience breakdowns on Meta, TikTok and LinkedIn.  It includes summary metrics, a daily timeline over the requested date range, and optional demographic breakdowns (Meta, TikTok and LinkedIn only). If no date range is provided, defaults to the last 90 days. Date range is capped at 730 days max.  ### History  When an ad account connects, Zernio imports its last 90 days of metrics.  - &#x60;summary&#x60; and &#x60;daily&#x60; come from those synced metrics, so they hold no data for days before that. - Breakdowns are read live from the platform over the requested range, so they are not limited by the import.  When the ad belongs to an ad account on Meta, Google, Microsoft, Pinterest, LinkedIn, Snapchat, Reddit, X, TikTok or OpenAI, a range reaching further back answers &#x60;202&#x60; with &#x60;backfillPending: true&#x60; and the covered part, while the older days are imported in the background. Repeat the request until it returns 200.  How far back: 730 days on Meta, Google, Microsoft, Pinterest, LinkedIn and Snapchat, 400 on Reddit and X, 365 on TikTok and 360 on OpenAI. Other platforms never return &#x60;202&#x60;.  The newer way to read this is &#x60;GET /v1/metrics/ads&#x60;, which reads up to 100 ads in one request, or one ad day by day with &#x60;granularity&#x3D;day&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String adId = "adId_example"; // String | The Zernio ad id (`_id` in `GET /v1/ads`). A platform's own ad id is refused: `GET /v1/ads?platformAdId=...` returns the ad with its `_id`.
        LocalDate fromDate = LocalDate.now(); // LocalDate | Start of date range (YYYY-MM-DD). Defaults to 90 days ago.
        LocalDate toDate = LocalDate.now(); // LocalDate | End of date range (YYYY-MM-DD). Defaults to today. Max 730-day range.
        String breakdowns = "breakdowns_example"; // String | Comma-separated breakdown dimensions.  - **Meta**: age, gender, country, publisher_platform, device_platform, region, platform_position, impression_device, video_asset, image_asset, body_asset, title_asset. - **TikTok**: gender, age, country (or country_code), publisher_platform (or platform), ac, language, placement. TikTok serves at most 365 days per breakdown, so a longer range is read over its last 365 days and `analytics.breakdownsRange` says which window. - **LinkedIn** (firmographics): job_title, job_function, seniority, industry, company, company_size, country, region. Rows carry the raw pivot `value` plus a resolved `name`. Data is aggregated over the whole range, delayed 12-24h, and omits segments with fewer than 3 events.  **Errors:**  - A known dimension the platform cannot break down by is listed in `analytics.unsupportedBreakdowns` instead of being dropped (with guidance in `analytics.breakdownHints` where there is an alternative); the rest of the response is unchanged. - An unknown name returns 400. - A TikTok dimension that fails is listed in `analytics.breakdownErrors` and the response stays 200. - Metrics TikTok refuses for a dimension are listed in `analytics.breakdownDroppedMetrics`, and the row values derived from them are null. 
        try {
            AdAnalyticsResponse result = apiInstance.getAdAnalytics(adId, fromDate, toDate, breakdowns);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#getAdAnalytics");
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
| **adId** | **String**| The Zernio ad id (&#x60;_id&#x60; in &#x60;GET /v1/ads&#x60;). A platform&#39;s own ad id is refused: &#x60;GET /v1/ads?platformAdId&#x3D;...&#x60; returns the ad with its &#x60;_id&#x60;. | |
| **fromDate** | **LocalDate**| Start of date range (YYYY-MM-DD). Defaults to 90 days ago. | [optional] |
| **toDate** | **LocalDate**| End of date range (YYYY-MM-DD). Defaults to today. Max 730-day range. | [optional] |
| **breakdowns** | **String**| Comma-separated breakdown dimensions.  - **Meta**: age, gender, country, publisher_platform, device_platform, region, platform_position, impression_device, video_asset, image_asset, body_asset, title_asset. - **TikTok**: gender, age, country (or country_code), publisher_platform (or platform), ac, language, placement. TikTok serves at most 365 days per breakdown, so a longer range is read over its last 365 days and &#x60;analytics.breakdownsRange&#x60; says which window. - **LinkedIn** (firmographics): job_title, job_function, seniority, industry, company, company_size, country, region. Rows carry the raw pivot &#x60;value&#x60; plus a resolved &#x60;name&#x60;. Data is aggregated over the whole range, delayed 12-24h, and omits segments with fewer than 3 events.  **Errors:**  - A known dimension the platform cannot break down by is listed in &#x60;analytics.unsupportedBreakdowns&#x60; instead of being dropped (with guidance in &#x60;analytics.breakdownHints&#x60; where there is an alternative); the rest of the response is unchanged. - An unknown name returns 400. - A TikTok dimension that fails is listed in &#x60;analytics.breakdownErrors&#x60; and the response stays 200. - Metrics TikTok refuses for a dimension are listed in &#x60;analytics.breakdownDroppedMetrics&#x60;, and the row values derived from them are null.  | [optional] |

### Return type

[**AdAnalyticsResponse**](AdAnalyticsResponse.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | Several active connections on the API key&#39;s profiles reach the ad account of this ad (code &#x60;ambiguous_account&#x60;), so the connection to act with is ambiguous. Keep one of them connected or move the others to a profile this key cannot access. |  -  |
| **200** | Ad analytics |  -  |
| **202** | Meta only. Historical data is incomplete and backfill remains pending. |  * Retry-After -  <br>  |
| **400** | Invalid parameter (e.g. an unknown &#x60;breakdowns&#x60; dimension). The message lists the offending value(s) and the supported set. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **429** | A limit on your request rate was reached. &#x60;details.scope&#x60; says which one:  - absent: your plan&#39;s API limit. - &#x60;campaign-analytics&#x60;, &#x60;ad-analytics&#x60;, &#x60;ads-listings&#x60;, &#x60;post-analytics&#x60; or &#x60;account-insights&#x60;: the team&#39;s analytics read cap for that group, on a 30-second sliding window. - &#x60;account_route&#x60;: 120 reads per hour of one account on one analytics endpoint that calls the platform live.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getAdAnalyticsWithHttpInfo

> ApiResponse<AdAnalyticsResponse> getAdAnalytics getAdAnalyticsWithHttpInfo(adId, fromDate, toDate, breakdowns)

Get ad analytics

Returns one ad&#39;s performance summary and daily timeline, with optional audience breakdowns on Meta, TikTok and LinkedIn.  It includes summary metrics, a daily timeline over the requested date range, and optional demographic breakdowns (Meta, TikTok and LinkedIn only). If no date range is provided, defaults to the last 90 days. Date range is capped at 730 days max.  ### History  When an ad account connects, Zernio imports its last 90 days of metrics.  - &#x60;summary&#x60; and &#x60;daily&#x60; come from those synced metrics, so they hold no data for days before that. - Breakdowns are read live from the platform over the requested range, so they are not limited by the import.  When the ad belongs to an ad account on Meta, Google, Microsoft, Pinterest, LinkedIn, Snapchat, Reddit, X, TikTok or OpenAI, a range reaching further back answers &#x60;202&#x60; with &#x60;backfillPending: true&#x60; and the covered part, while the older days are imported in the background. Repeat the request until it returns 200.  How far back: 730 days on Meta, Google, Microsoft, Pinterest, LinkedIn and Snapchat, 400 on Reddit and X, 365 on TikTok and 360 on OpenAI. Other platforms never return &#x60;202&#x60;.  The newer way to read this is &#x60;GET /v1/metrics/ads&#x60;, which reads up to 100 ads in one request, or one ad day by day with &#x60;granularity&#x3D;day&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String adId = "adId_example"; // String | The Zernio ad id (`_id` in `GET /v1/ads`). A platform's own ad id is refused: `GET /v1/ads?platformAdId=...` returns the ad with its `_id`.
        LocalDate fromDate = LocalDate.now(); // LocalDate | Start of date range (YYYY-MM-DD). Defaults to 90 days ago.
        LocalDate toDate = LocalDate.now(); // LocalDate | End of date range (YYYY-MM-DD). Defaults to today. Max 730-day range.
        String breakdowns = "breakdowns_example"; // String | Comma-separated breakdown dimensions.  - **Meta**: age, gender, country, publisher_platform, device_platform, region, platform_position, impression_device, video_asset, image_asset, body_asset, title_asset. - **TikTok**: gender, age, country (or country_code), publisher_platform (or platform), ac, language, placement. TikTok serves at most 365 days per breakdown, so a longer range is read over its last 365 days and `analytics.breakdownsRange` says which window. - **LinkedIn** (firmographics): job_title, job_function, seniority, industry, company, company_size, country, region. Rows carry the raw pivot `value` plus a resolved `name`. Data is aggregated over the whole range, delayed 12-24h, and omits segments with fewer than 3 events.  **Errors:**  - A known dimension the platform cannot break down by is listed in `analytics.unsupportedBreakdowns` instead of being dropped (with guidance in `analytics.breakdownHints` where there is an alternative); the rest of the response is unchanged. - An unknown name returns 400. - A TikTok dimension that fails is listed in `analytics.breakdownErrors` and the response stays 200. - Metrics TikTok refuses for a dimension are listed in `analytics.breakdownDroppedMetrics`, and the row values derived from them are null. 
        try {
            ApiResponse<AdAnalyticsResponse> response = apiInstance.getAdAnalyticsWithHttpInfo(adId, fromDate, toDate, breakdowns);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#getAdAnalytics");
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
| **adId** | **String**| The Zernio ad id (&#x60;_id&#x60; in &#x60;GET /v1/ads&#x60;). A platform&#39;s own ad id is refused: &#x60;GET /v1/ads?platformAdId&#x3D;...&#x60; returns the ad with its &#x60;_id&#x60;. | |
| **fromDate** | **LocalDate**| Start of date range (YYYY-MM-DD). Defaults to 90 days ago. | [optional] |
| **toDate** | **LocalDate**| End of date range (YYYY-MM-DD). Defaults to today. Max 730-day range. | [optional] |
| **breakdowns** | **String**| Comma-separated breakdown dimensions.  - **Meta**: age, gender, country, publisher_platform, device_platform, region, platform_position, impression_device, video_asset, image_asset, body_asset, title_asset. - **TikTok**: gender, age, country (or country_code), publisher_platform (or platform), ac, language, placement. TikTok serves at most 365 days per breakdown, so a longer range is read over its last 365 days and &#x60;analytics.breakdownsRange&#x60; says which window. - **LinkedIn** (firmographics): job_title, job_function, seniority, industry, company, company_size, country, region. Rows carry the raw pivot &#x60;value&#x60; plus a resolved &#x60;name&#x60;. Data is aggregated over the whole range, delayed 12-24h, and omits segments with fewer than 3 events.  **Errors:**  - A known dimension the platform cannot break down by is listed in &#x60;analytics.unsupportedBreakdowns&#x60; instead of being dropped (with guidance in &#x60;analytics.breakdownHints&#x60; where there is an alternative); the rest of the response is unchanged. - An unknown name returns 400. - A TikTok dimension that fails is listed in &#x60;analytics.breakdownErrors&#x60; and the response stays 200. - Metrics TikTok refuses for a dimension are listed in &#x60;analytics.breakdownDroppedMetrics&#x60;, and the row values derived from them are null.  | [optional] |

### Return type

ApiResponse<[**AdAnalyticsResponse**](AdAnalyticsResponse.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | Several active connections on the API key&#39;s profiles reach the ad account of this ad (code &#x60;ambiguous_account&#x60;), so the connection to act with is ambiguous. Keep one of them connected or move the others to a profile this key cannot access. |  -  |
| **200** | Ad analytics |  -  |
| **202** | Meta only. Historical data is incomplete and backfill remains pending. |  * Retry-After -  <br>  |
| **400** | Invalid parameter (e.g. an unknown &#x60;breakdowns&#x60; dimension). The message lists the offending value(s) and the supported set. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **429** | A limit on your request rate was reached. &#x60;details.scope&#x60; says which one:  - absent: your plan&#39;s API limit. - &#x60;campaign-analytics&#x60;, &#x60;ad-analytics&#x60;, &#x60;ads-listings&#x60;, &#x60;post-analytics&#x60; or &#x60;account-insights&#x60;: the team&#39;s analytics read cap for that group, on a 30-second sliding window. - &#x60;account_route&#x60;: 120 reads per hour of one account on one analytics endpoint that calls the platform live.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getAdInsightsReport

> GetAdInsightsReport200Response getAdInsightsReport(reportRunId, accountId, limit, after)

Poll an async insights report run

Checks progress of a background Meta insights report and returns its results once it has finished.  Status and results for a report run created via POST /v1/ads/insights/reports. While the job runs, returns &#x60;status&#x60; and &#x60;percentCompletion&#x60;. Once &#x60;status&#x60; is \&quot;Job Completed\&quot; the response also carries a &#x60;data&#x60; page, cursor-paginated via &#x60;limit&#x60; / &#x60;after&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String reportRunId = "reportRunId_example"; // String | 
        String accountId = "accountId_example"; // String | Zernio SocialAccount id used to resolve the Meta token (must be the same connection that created the run).
        Integer limit = 25; // Integer | 
        String after = "after_example"; // String | 
        try {
            GetAdInsightsReport200Response result = apiInstance.getAdInsightsReport(reportRunId, accountId, limit, after);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#getAdInsightsReport");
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
| **reportRunId** | **String**|  | |
| **accountId** | **String**| Zernio SocialAccount id used to resolve the Meta token (must be the same connection that created the run). | |
| **limit** | **Integer**|  | [optional] [default to 25] |
| **after** | **String**|  | [optional] |

### Return type

[**GetAdInsightsReport200Response**](GetAdInsightsReport200Response.md)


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
| **200** | Report run status (plus results when completed) |  -  |
| **400** | Invalid input, or the report run is not readable with this account&#39;s token |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Meta throttled the request (code &#x60;rate_limited&#x60;, &#x60;platform: meta&#x60;). Every Meta throttle returns 429 here, even when Meta itself answers HTTP 400:  - 4, 17 and 32: app, user and page request limits - 613: per-object call limits - 80000-80014: business-use-case limits per ad account or business (e.g. 80000 ads insights, 80003 custom audiences, 80004 ads management, 80014 catalog batch)  Wait &#x60;Retry-After&#x60; seconds before retrying: Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, otherwise Meta&#39;s documented 60-second minimum. Business-use-case limits are scoped to one ad account, so other ad accounts are not affected.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |

## getAdInsightsReportWithHttpInfo

> ApiResponse<GetAdInsightsReport200Response> getAdInsightsReport getAdInsightsReportWithHttpInfo(reportRunId, accountId, limit, after)

Poll an async insights report run

Checks progress of a background Meta insights report and returns its results once it has finished.  Status and results for a report run created via POST /v1/ads/insights/reports. While the job runs, returns &#x60;status&#x60; and &#x60;percentCompletion&#x60;. Once &#x60;status&#x60; is \&quot;Job Completed\&quot; the response also carries a &#x60;data&#x60; page, cursor-paginated via &#x60;limit&#x60; / &#x60;after&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String reportRunId = "reportRunId_example"; // String | 
        String accountId = "accountId_example"; // String | Zernio SocialAccount id used to resolve the Meta token (must be the same connection that created the run).
        Integer limit = 25; // Integer | 
        String after = "after_example"; // String | 
        try {
            ApiResponse<GetAdInsightsReport200Response> response = apiInstance.getAdInsightsReportWithHttpInfo(reportRunId, accountId, limit, after);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#getAdInsightsReport");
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
| **reportRunId** | **String**|  | |
| **accountId** | **String**| Zernio SocialAccount id used to resolve the Meta token (must be the same connection that created the run). | |
| **limit** | **Integer**|  | [optional] [default to 25] |
| **after** | **String**|  | [optional] |

### Return type

ApiResponse<[**GetAdInsightsReport200Response**](GetAdInsightsReport200Response.md)>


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
| **200** | Report run status (plus results when completed) |  -  |
| **400** | Invalid input, or the report run is not readable with this account&#39;s token |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Meta throttled the request (code &#x60;rate_limited&#x60;, &#x60;platform: meta&#x60;). Every Meta throttle returns 429 here, even when Meta itself answers HTTP 400:  - 4, 17 and 32: app, user and page request limits - 613: per-object call limits - 80000-80014: business-use-case limits per ad account or business (e.g. 80000 ads insights, 80003 custom audiences, 80004 ads management, 80014 catalog batch)  Wait &#x60;Retry-After&#x60; seconds before retrying: Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, otherwise Meta&#39;s documented 60-second minimum. Business-use-case limits are scoped to one ad account, so other ad accounts are not affected.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Included on usage-based plans; on a legacy plan, switch to usage-based billing.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |


## getAdsSearchTerms

> GetAdsSearchTerms200Response getAdsSearchTerms(accountId, adAccountId, customerId, fromDate, toDate, campaignId, adSetId, adGroupId, pageToken)

Search terms report

Shows the actual searches that triggered your Google Ads or Apple Ads ads, with spend and results, so you can spot wasted spend and add negative keywords.  Each row is a search query with its matched-keyword status and spend metrics: the raw material for wasted-spend analysis and negative-keyword lists.  Both networks default to the last 30 days.  ### Google Ads  - Reads Google&#39;s &#x60;search_term_view&#x60;, cached for the quota window. - Rows are ordered by cost, descending. - Draws on the shared Google Ads operations budget.  The response carries &#x60;cachedAt&#x60; and &#x60;stale&#x60;, set when a quota-exhausted call falls back to the last-good copy instead of a live read.  ### Apple Ads  On an Apple Ads connection the rows are App Store searches from Apple&#39;s search term report, read live per campaign and returned in one page: &#x60;cachedAt&#x60; is null, &#x60;stale&#x60; false and &#x60;paging.nextPageToken&#x60; null. &#x60;adAccountId&#x60; is required.  - &#x60;status&#x60; is &#x60;ADDED&#x60; when the keyword that matched the search is the term itself, otherwise &#x60;NONE&#x60;. - &#x60;matchSource&#x60; is &#x60;TARGETED&#x60; (a keyword) or &#x60;AUTO&#x60; (Search Match). - &#x60;clicks&#x60; are taps and &#x60;conversions&#x60; installs. - Apple groups searches too rare to show into a row with no &#x60;searchTerm&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google Ads or Apple Ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID: the Google customer ID (digits only), which defaults to the account's connected customer, or the Apple Ads ad account ID, required on Apple Ads.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        LocalDate fromDate = LocalDate.now(); // LocalDate | Defaults to 30 days ago.
        LocalDate toDate = LocalDate.now(); // LocalDate | Defaults to today.
        String campaignId = "campaignId_example"; // String | Numeric campaign id filter.
        String adSetId = "adSetId_example"; // String | Platform ad set ID (the ad group). Same value as adSetId on listAdKeywords and /ad-sets/{adSetId}/assets.
        String adGroupId = "adGroupId_example"; // String | Alias of adSetId, kept for existing callers.
        String pageToken = "pageToken_example"; // String | Cursor from paging.nextPageToken of the previous page.
        try {
            GetAdsSearchTerms200Response result = apiInstance.getAdsSearchTerms(accountId, adAccountId, customerId, fromDate, toDate, campaignId, adSetId, adGroupId, pageToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#getAdsSearchTerms");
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
| **accountId** | **String**| Google Ads or Apple Ads SocialAccount id. | |
| **adAccountId** | **String**| Platform ad account ID: the Google customer ID (digits only), which defaults to the account&#39;s connected customer, or the Apple Ads ad account ID, required on Apple Ads. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |
| **fromDate** | **LocalDate**| Defaults to 30 days ago. | [optional] |
| **toDate** | **LocalDate**| Defaults to today. | [optional] |
| **campaignId** | **String**| Numeric campaign id filter. | [optional] |
| **adSetId** | **String**| Platform ad set ID (the ad group). Same value as adSetId on listAdKeywords and /ad-sets/{adSetId}/assets. | [optional] |
| **adGroupId** | **String**| Alias of adSetId, kept for existing callers. | [optional] |
| **pageToken** | **String**| Cursor from paging.nextPageToken of the previous page. | [optional] |

### Return type

[**GetAdsSearchTerms200Response**](GetAdsSearchTerms200Response.md)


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
| **200** | Search terms |  -  |
| **400** | Invalid request |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Google Ads operations budget exhausted; retry later.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## getAdsSearchTermsWithHttpInfo

> ApiResponse<GetAdsSearchTerms200Response> getAdsSearchTerms getAdsSearchTermsWithHttpInfo(accountId, adAccountId, customerId, fromDate, toDate, campaignId, adSetId, adGroupId, pageToken)

Search terms report

Shows the actual searches that triggered your Google Ads or Apple Ads ads, with spend and results, so you can spot wasted spend and add negative keywords.  Each row is a search query with its matched-keyword status and spend metrics: the raw material for wasted-spend analysis and negative-keyword lists.  Both networks default to the last 30 days.  ### Google Ads  - Reads Google&#39;s &#x60;search_term_view&#x60;, cached for the quota window. - Rows are ordered by cost, descending. - Draws on the shared Google Ads operations budget.  The response carries &#x60;cachedAt&#x60; and &#x60;stale&#x60;, set when a quota-exhausted call falls back to the last-good copy instead of a live read.  ### Apple Ads  On an Apple Ads connection the rows are App Store searches from Apple&#39;s search term report, read live per campaign and returned in one page: &#x60;cachedAt&#x60; is null, &#x60;stale&#x60; false and &#x60;paging.nextPageToken&#x60; null. &#x60;adAccountId&#x60; is required.  - &#x60;status&#x60; is &#x60;ADDED&#x60; when the keyword that matched the search is the term itself, otherwise &#x60;NONE&#x60;. - &#x60;matchSource&#x60; is &#x60;TARGETED&#x60; (a keyword) or &#x60;AUTO&#x60; (Search Match). - &#x60;clicks&#x60; are taps and &#x60;conversions&#x60; installs. - Apple groups searches too rare to show into a row with no &#x60;searchTerm&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google Ads or Apple Ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID: the Google customer ID (digits only), which defaults to the account's connected customer, or the Apple Ads ad account ID, required on Apple Ads.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        LocalDate fromDate = LocalDate.now(); // LocalDate | Defaults to 30 days ago.
        LocalDate toDate = LocalDate.now(); // LocalDate | Defaults to today.
        String campaignId = "campaignId_example"; // String | Numeric campaign id filter.
        String adSetId = "adSetId_example"; // String | Platform ad set ID (the ad group). Same value as adSetId on listAdKeywords and /ad-sets/{adSetId}/assets.
        String adGroupId = "adGroupId_example"; // String | Alias of adSetId, kept for existing callers.
        String pageToken = "pageToken_example"; // String | Cursor from paging.nextPageToken of the previous page.
        try {
            ApiResponse<GetAdsSearchTerms200Response> response = apiInstance.getAdsSearchTermsWithHttpInfo(accountId, adAccountId, customerId, fromDate, toDate, campaignId, adSetId, adGroupId, pageToken);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#getAdsSearchTerms");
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
| **accountId** | **String**| Google Ads or Apple Ads SocialAccount id. | |
| **adAccountId** | **String**| Platform ad account ID: the Google customer ID (digits only), which defaults to the account&#39;s connected customer, or the Apple Ads ad account ID, required on Apple Ads. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |
| **fromDate** | **LocalDate**| Defaults to 30 days ago. | [optional] |
| **toDate** | **LocalDate**| Defaults to today. | [optional] |
| **campaignId** | **String**| Numeric campaign id filter. | [optional] |
| **adSetId** | **String**| Platform ad set ID (the ad group). Same value as adSetId on listAdKeywords and /ad-sets/{adSetId}/assets. | [optional] |
| **adGroupId** | **String**| Alias of adSetId, kept for existing callers. | [optional] |
| **pageToken** | **String**| Cursor from paging.nextPageToken of the previous page. | [optional] |

### Return type

ApiResponse<[**GetAdsSearchTerms200Response**](GetAdsSearchTerms200Response.md)>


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
| **200** | Search terms |  -  |
| **400** | Invalid request |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Google Ads operations budget exhausted; retry later.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## getCampaignAnalytics

> CampaignAnalyticsResponse getCampaignAnalytics(campaignId, platform, fromDate, toDate, breakdowns)

Get campaign analytics

Returns a campaign&#39;s performance summary and daily timeline, with optional breakdowns by age, gender and other audience dimensions.  One call returns analytics for a whole campaign:  - summary metrics - a daily timeline over the requested date range (summed across the campaign&#39;s ads) - optional demographic breakdowns  Breakdowns are fetched live from Meta, TikTok or LinkedIn at the campaign level (one call per dimension, no per-ad fan-out). So an agency dashboard gets campaign-level age/gender/placement/etc. without summing thousands of per-ad reads.  &#x60;campaignId&#x60; is the platform campaign id; pass &#x60;platform&#x60; when a campaign id could be ambiguous across platforms.  If no date range is provided, it defaults to the last 90 days. The date range is capped at 730 days max.  ### History  When an ad account connects, Zernio imports its last 90 days of metrics. &#x60;summary&#x60; and &#x60;daily&#x60; come from those synced metrics, so they hold no data for days before that.  Breakdowns and Google&#39;s impression share are read live from the platform over the requested range, so they are not limited by the import.  When the campaign belongs to an ad account on Meta, Google, Microsoft, Pinterest, LinkedIn, Snapchat, Reddit, X, TikTok or OpenAI, a range reaching further back answers &#x60;202&#x60; with &#x60;backfillPending: true&#x60; and the covered part. The older days are imported in the background; repeat the request until it returns 200.  How far back: 730 days on Meta, Google, Microsoft, Pinterest, LinkedIn and Snapchat, 400 on Reddit and X, 365 on TikTok and 360 on OpenAI. Other platforms never return &#x60;202&#x60;.  ### Google impression share  Google adds these under analytics.summary for the requested inclusive range:  - searchImpressionShare - searchBudgetLostImpressionShare - searchRankLostImpressionShare - searchTopImpressionShare - searchAbsoluteTopImpressionShare  These ratios are queried together without daily segmentation and cached for 10 minutes. Unavailable values are null. analytics.impressionShareCache reports cachedAt and stale independently of synced metrics. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String campaignId = "campaignId_example"; // String | Platform campaign id (platformCampaignId).
        String platform = "platform_example"; // String | Disambiguate when the campaign id exists across platforms (e.g. facebook, instagram).
        LocalDate fromDate = LocalDate.now(); // LocalDate | Start of date range (YYYY-MM-DD). Defaults to 90 days ago.
        LocalDate toDate = LocalDate.now(); // LocalDate | End of date range (YYYY-MM-DD). Defaults to today. Max 730-day range.
        String breakdowns = "breakdowns_example"; // String | Comma-separated breakdown dimensions.  - **Meta**: age, gender, country, publisher_platform, device_platform, region, platform_position, impression_device, video_asset, image_asset, body_asset, title_asset. - **TikTok**: gender, age, country (or country_code), publisher_platform (or platform), ac, language, placement. TikTok serves at most 365 days per breakdown, so a longer range is read over its last 365 days and `analytics.breakdownsRange` says which window. - **LinkedIn** (firmographics): job_title, job_function, seniority, industry, company, company_size, country, region. Rows carry the raw pivot `value` plus a resolved `name`. Aggregated over the whole range, delayed 12-24h, omitting segments with fewer than 3 events.  **Errors and gaps:**  - A known dimension the platform cannot break down by is listed in `analytics.unsupportedBreakdowns` instead of dropped (with guidance in `analytics.breakdownHints` where an alternative exists); the rest of the response is unchanged. - An unknown name returns 400. - A TikTok dimension that fails is listed in `analytics.breakdownErrors` and the response stays 200. - Metrics TikTok refuses for a dimension are listed in `analytics.breakdownDroppedMetrics`, and row values derived from them are null. 
        try {
            CampaignAnalyticsResponse result = apiInstance.getCampaignAnalytics(campaignId, platform, fromDate, toDate, breakdowns);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#getCampaignAnalytics");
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
| **campaignId** | **String**| Platform campaign id (platformCampaignId). | |
| **platform** | **String**| Disambiguate when the campaign id exists across platforms (e.g. facebook, instagram). | [optional] |
| **fromDate** | **LocalDate**| Start of date range (YYYY-MM-DD). Defaults to 90 days ago. | [optional] |
| **toDate** | **LocalDate**| End of date range (YYYY-MM-DD). Defaults to today. Max 730-day range. | [optional] |
| **breakdowns** | **String**| Comma-separated breakdown dimensions.  - **Meta**: age, gender, country, publisher_platform, device_platform, region, platform_position, impression_device, video_asset, image_asset, body_asset, title_asset. - **TikTok**: gender, age, country (or country_code), publisher_platform (or platform), ac, language, placement. TikTok serves at most 365 days per breakdown, so a longer range is read over its last 365 days and &#x60;analytics.breakdownsRange&#x60; says which window. - **LinkedIn** (firmographics): job_title, job_function, seniority, industry, company, company_size, country, region. Rows carry the raw pivot &#x60;value&#x60; plus a resolved &#x60;name&#x60;. Aggregated over the whole range, delayed 12-24h, omitting segments with fewer than 3 events.  **Errors and gaps:**  - A known dimension the platform cannot break down by is listed in &#x60;analytics.unsupportedBreakdowns&#x60; instead of dropped (with guidance in &#x60;analytics.breakdownHints&#x60; where an alternative exists); the rest of the response is unchanged. - An unknown name returns 400. - A TikTok dimension that fails is listed in &#x60;analytics.breakdownErrors&#x60; and the response stays 200. - Metrics TikTok refuses for a dimension are listed in &#x60;analytics.breakdownDroppedMetrics&#x60;, and row values derived from them are null.  | [optional] |

### Return type

[**CampaignAnalyticsResponse**](CampaignAnalyticsResponse.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Campaign analytics |  -  |
| **202** | Meta only. Historical data is incomplete and backfill remains pending. |  * Retry-After -  <br>  |
| **400** | Invalid parameter (e.g. an unknown &#x60;breakdowns&#x60; dimension). The message lists the offending value(s) and the supported set. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden. One of:  - Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing. - Code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix &#x60;ad_account_not_selected&#x60;, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **429** | The team&#39;s analytics read cap was reached (&#x60;details.scope&#x60; is &#x60;campaign-analytics&#x60;), or the Google operations budget or quota is exhausted without a cached impression-share result.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## getCampaignAnalyticsWithHttpInfo

> ApiResponse<CampaignAnalyticsResponse> getCampaignAnalytics getCampaignAnalyticsWithHttpInfo(campaignId, platform, fromDate, toDate, breakdowns)

Get campaign analytics

Returns a campaign&#39;s performance summary and daily timeline, with optional breakdowns by age, gender and other audience dimensions.  One call returns analytics for a whole campaign:  - summary metrics - a daily timeline over the requested date range (summed across the campaign&#39;s ads) - optional demographic breakdowns  Breakdowns are fetched live from Meta, TikTok or LinkedIn at the campaign level (one call per dimension, no per-ad fan-out). So an agency dashboard gets campaign-level age/gender/placement/etc. without summing thousands of per-ad reads.  &#x60;campaignId&#x60; is the platform campaign id; pass &#x60;platform&#x60; when a campaign id could be ambiguous across platforms.  If no date range is provided, it defaults to the last 90 days. The date range is capped at 730 days max.  ### History  When an ad account connects, Zernio imports its last 90 days of metrics. &#x60;summary&#x60; and &#x60;daily&#x60; come from those synced metrics, so they hold no data for days before that.  Breakdowns and Google&#39;s impression share are read live from the platform over the requested range, so they are not limited by the import.  When the campaign belongs to an ad account on Meta, Google, Microsoft, Pinterest, LinkedIn, Snapchat, Reddit, X, TikTok or OpenAI, a range reaching further back answers &#x60;202&#x60; with &#x60;backfillPending: true&#x60; and the covered part. The older days are imported in the background; repeat the request until it returns 200.  How far back: 730 days on Meta, Google, Microsoft, Pinterest, LinkedIn and Snapchat, 400 on Reddit and X, 365 on TikTok and 360 on OpenAI. Other platforms never return &#x60;202&#x60;.  ### Google impression share  Google adds these under analytics.summary for the requested inclusive range:  - searchImpressionShare - searchBudgetLostImpressionShare - searchRankLostImpressionShare - searchTopImpressionShare - searchAbsoluteTopImpressionShare  These ratios are queried together without daily segmentation and cached for 10 minutes. Unavailable values are null. analytics.impressionShareCache reports cachedAt and stale independently of synced metrics. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String campaignId = "campaignId_example"; // String | Platform campaign id (platformCampaignId).
        String platform = "platform_example"; // String | Disambiguate when the campaign id exists across platforms (e.g. facebook, instagram).
        LocalDate fromDate = LocalDate.now(); // LocalDate | Start of date range (YYYY-MM-DD). Defaults to 90 days ago.
        LocalDate toDate = LocalDate.now(); // LocalDate | End of date range (YYYY-MM-DD). Defaults to today. Max 730-day range.
        String breakdowns = "breakdowns_example"; // String | Comma-separated breakdown dimensions.  - **Meta**: age, gender, country, publisher_platform, device_platform, region, platform_position, impression_device, video_asset, image_asset, body_asset, title_asset. - **TikTok**: gender, age, country (or country_code), publisher_platform (or platform), ac, language, placement. TikTok serves at most 365 days per breakdown, so a longer range is read over its last 365 days and `analytics.breakdownsRange` says which window. - **LinkedIn** (firmographics): job_title, job_function, seniority, industry, company, company_size, country, region. Rows carry the raw pivot `value` plus a resolved `name`. Aggregated over the whole range, delayed 12-24h, omitting segments with fewer than 3 events.  **Errors and gaps:**  - A known dimension the platform cannot break down by is listed in `analytics.unsupportedBreakdowns` instead of dropped (with guidance in `analytics.breakdownHints` where an alternative exists); the rest of the response is unchanged. - An unknown name returns 400. - A TikTok dimension that fails is listed in `analytics.breakdownErrors` and the response stays 200. - Metrics TikTok refuses for a dimension are listed in `analytics.breakdownDroppedMetrics`, and row values derived from them are null. 
        try {
            ApiResponse<CampaignAnalyticsResponse> response = apiInstance.getCampaignAnalyticsWithHttpInfo(campaignId, platform, fromDate, toDate, breakdowns);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#getCampaignAnalytics");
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
| **campaignId** | **String**| Platform campaign id (platformCampaignId). | |
| **platform** | **String**| Disambiguate when the campaign id exists across platforms (e.g. facebook, instagram). | [optional] |
| **fromDate** | **LocalDate**| Start of date range (YYYY-MM-DD). Defaults to 90 days ago. | [optional] |
| **toDate** | **LocalDate**| End of date range (YYYY-MM-DD). Defaults to today. Max 730-day range. | [optional] |
| **breakdowns** | **String**| Comma-separated breakdown dimensions.  - **Meta**: age, gender, country, publisher_platform, device_platform, region, platform_position, impression_device, video_asset, image_asset, body_asset, title_asset. - **TikTok**: gender, age, country (or country_code), publisher_platform (or platform), ac, language, placement. TikTok serves at most 365 days per breakdown, so a longer range is read over its last 365 days and &#x60;analytics.breakdownsRange&#x60; says which window. - **LinkedIn** (firmographics): job_title, job_function, seniority, industry, company, company_size, country, region. Rows carry the raw pivot &#x60;value&#x60; plus a resolved &#x60;name&#x60;. Aggregated over the whole range, delayed 12-24h, omitting segments with fewer than 3 events.  **Errors and gaps:**  - A known dimension the platform cannot break down by is listed in &#x60;analytics.unsupportedBreakdowns&#x60; instead of dropped (with guidance in &#x60;analytics.breakdownHints&#x60; where an alternative exists); the rest of the response is unchanged. - An unknown name returns 400. - A TikTok dimension that fails is listed in &#x60;analytics.breakdownErrors&#x60; and the response stays 200. - Metrics TikTok refuses for a dimension are listed in &#x60;analytics.breakdownDroppedMetrics&#x60;, and row values derived from them are null.  | [optional] |

### Return type

ApiResponse<[**CampaignAnalyticsResponse**](CampaignAnalyticsResponse.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Campaign analytics |  -  |
| **202** | Meta only. Historical data is incomplete and backfill remains pending. |  * Retry-After -  <br>  |
| **400** | Invalid parameter (e.g. an unknown &#x60;breakdowns&#x60; dimension). The message lists the offending value(s) and the supported set. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden. One of:  - Ads access required. Included on usage-based plans; on a legacy plan, switch to usage-based billing. - Code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix &#x60;ad_account_not_selected&#x60;, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **429** | The team&#39;s analytics read cap was reached (&#x60;details.scope&#x60; is &#x60;campaign-analytics&#x60;), or the Google operations budget or quota is exhausted without a cached impression-share result.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## getTikTokSmartPlusMaterialReport

> GetTikTokSmartPlusMaterialReport200Response getTikTokSmartPlusMaterialReport(accountId, adAccountId, startDate, endDate, level, smartPlusAdIds, adGroupIds, page, pageSize)

Per-creative performance inside TikTok Smart+ ads

Breaks a Smart+ ad (or ad group) down by creative material, one row per Spark post, video or image, from TikTok&#39;s Smart+ material report. For a Spark post &#x60;tiktokItemId&#x60; is the TikTok post id.  ### Metrics  Conversion metrics are TikTok web (pixel) events. &#x60;purchases&#x60;, &#x60;purchaseValue&#x60; and &#x60;roas&#x60; come from Complete Payment, or from Place an Order (legacy ON_WEB_ORDER pixels) when that reports more; the two are never summed.  Metrics TikTok returns empty come back as null.  ### Rows  TikTok allows two dimensions per report, so rows are keyed by the Smart+ ad (&#x60;level&#x3D;ad&#x60;) or by the ad group (&#x60;level&#x3D;adGroup&#x60;), not both.  - At &#x60;level&#x3D;ad&#x60; a row is identified by &#x60;smartPlusAdId&#x60; + &#x60;materialId&#x60;. - At &#x60;level&#x3D;adGroup&#x60; a row is identified by &#x60;adGroupId&#x60; + &#x60;materialId&#x60;.  Each row appears once across all pages.  ### Sorting and paging  Rows are sorted by &#x60;spend&#x60; descending, then the Smart+ ad or ad group id, then &#x60;materialId&#x60;.  The full result is cached for 10 minutes per account, advertiser and query. So pages read within that window are consistent and &#x60;totalRows&#x60; counts distinct rows.  ### How rows are read  - When the unfiltered report fits one page (100 rows or fewer), it is served as is. - When the result spans more than one TikTok page, it is read per Smart+ ad (or ad group) listed on the advertiser, every status included. Those reads can return more rows than TikTok&#39;s unfiltered report declares, so &#x60;totalRows&#x60; can be larger than that count.  ### Short reads  Each TikTok read is checked against the row count it declares itself, and a short read is retried once.  - A shortfall of at most 2 rows (or 1% of the rows, whichever is more) is served with &#x60;missingRows&#x60; set to that number. - A larger one answers 502 instead of a short result. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String accountId = "accountId_example"; // String | A tiktok or tiktokads account ID
        String adAccountId = "adAccountId_example"; // String | TikTok advertiser ID
        LocalDate startDate = LocalDate.now(); // LocalDate | YYYY-MM-DD, in the advertiser's time zone
        LocalDate endDate = LocalDate.now(); // LocalDate | YYYY-MM-DD, on or after startDate
        String level = "ad"; // String | Key each row by Smart+ ad or by ad group
        String smartPlusAdIds = "smartPlusAdIds_example"; // String | Comma-separated Smart+ ad ids to filter by (up to 100)
        String adGroupIds = "adGroupIds_example"; // String | Comma-separated ad group ids to filter by (up to 100)
        Integer page = 1; // Integer | 
        Integer pageSize = 100; // Integer | 
        try {
            GetTikTokSmartPlusMaterialReport200Response result = apiInstance.getTikTokSmartPlusMaterialReport(accountId, adAccountId, startDate, endDate, level, smartPlusAdIds, adGroupIds, page, pageSize);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#getTikTokSmartPlusMaterialReport");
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
| **accountId** | **String**| A tiktok or tiktokads account ID | |
| **adAccountId** | **String**| TikTok advertiser ID | |
| **startDate** | **LocalDate**| YYYY-MM-DD, in the advertiser&#39;s time zone | |
| **endDate** | **LocalDate**| YYYY-MM-DD, on or after startDate | |
| **level** | **String**| Key each row by Smart+ ad or by ad group | [optional] [default to ad] [enum: ad, adGroup] |
| **smartPlusAdIds** | **String**| Comma-separated Smart+ ad ids to filter by (up to 100) | [optional] |
| **adGroupIds** | **String**| Comma-separated ad group ids to filter by (up to 100) | [optional] |
| **page** | **Integer**|  | [optional] [default to 1] |
| **pageSize** | **Integer**|  | [optional] [default to 100] |

### Return type

[**GetTikTokSmartPlusMaterialReport200Response**](GetTikTokSmartPlusMaterialReport200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Material rows |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | accountId is not a TikTok or TikTok Ads connection (code feature_not_available).  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **422** | The TikTok connection has no TikTok Ads token: connect TikTok Ads first (code ads_connection_required). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **502** | Retry later. Returned when:  - more rows than the tolerance (2, or 1% of the rows) were missing from TikTok&#39;s material report after a retry (&#x60;details&#x60; carries &#x60;totalNumber&#x60;, &#x60;distinctRows&#x60; and &#x60;missingRows&#x60;); or - TikTok&#39;s Smart+ ad listing returned fewer ads than it declared (&#x60;details&#x60; carries &#x60;declaredAds&#x60;, &#x60;listedAds&#x60; and &#x60;listingTruncated&#x60;).  With &#x60;listingTruncated&#x60;, the advertiser has more than 2,000 Smart+ ads, so pass &#x60;smartPlusAdIds&#x60; or &#x60;adGroupIds&#x60;. |  -  |

## getTikTokSmartPlusMaterialReportWithHttpInfo

> ApiResponse<GetTikTokSmartPlusMaterialReport200Response> getTikTokSmartPlusMaterialReport getTikTokSmartPlusMaterialReportWithHttpInfo(accountId, adAccountId, startDate, endDate, level, smartPlusAdIds, adGroupIds, page, pageSize)

Per-creative performance inside TikTok Smart+ ads

Breaks a Smart+ ad (or ad group) down by creative material, one row per Spark post, video or image, from TikTok&#39;s Smart+ material report. For a Spark post &#x60;tiktokItemId&#x60; is the TikTok post id.  ### Metrics  Conversion metrics are TikTok web (pixel) events. &#x60;purchases&#x60;, &#x60;purchaseValue&#x60; and &#x60;roas&#x60; come from Complete Payment, or from Place an Order (legacy ON_WEB_ORDER pixels) when that reports more; the two are never summed.  Metrics TikTok returns empty come back as null.  ### Rows  TikTok allows two dimensions per report, so rows are keyed by the Smart+ ad (&#x60;level&#x3D;ad&#x60;) or by the ad group (&#x60;level&#x3D;adGroup&#x60;), not both.  - At &#x60;level&#x3D;ad&#x60; a row is identified by &#x60;smartPlusAdId&#x60; + &#x60;materialId&#x60;. - At &#x60;level&#x3D;adGroup&#x60; a row is identified by &#x60;adGroupId&#x60; + &#x60;materialId&#x60;.  Each row appears once across all pages.  ### Sorting and paging  Rows are sorted by &#x60;spend&#x60; descending, then the Smart+ ad or ad group id, then &#x60;materialId&#x60;.  The full result is cached for 10 minutes per account, advertiser and query. So pages read within that window are consistent and &#x60;totalRows&#x60; counts distinct rows.  ### How rows are read  - When the unfiltered report fits one page (100 rows or fewer), it is served as is. - When the result spans more than one TikTok page, it is read per Smart+ ad (or ad group) listed on the advertiser, every status included. Those reads can return more rows than TikTok&#39;s unfiltered report declares, so &#x60;totalRows&#x60; can be larger than that count.  ### Short reads  Each TikTok read is checked against the row count it declares itself, and a short read is retried once.  - A shortfall of at most 2 rows (or 1% of the rows, whichever is more) is served with &#x60;missingRows&#x60; set to that number. - A larger one answers 502 instead of a short result. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String accountId = "accountId_example"; // String | A tiktok or tiktokads account ID
        String adAccountId = "adAccountId_example"; // String | TikTok advertiser ID
        LocalDate startDate = LocalDate.now(); // LocalDate | YYYY-MM-DD, in the advertiser's time zone
        LocalDate endDate = LocalDate.now(); // LocalDate | YYYY-MM-DD, on or after startDate
        String level = "ad"; // String | Key each row by Smart+ ad or by ad group
        String smartPlusAdIds = "smartPlusAdIds_example"; // String | Comma-separated Smart+ ad ids to filter by (up to 100)
        String adGroupIds = "adGroupIds_example"; // String | Comma-separated ad group ids to filter by (up to 100)
        Integer page = 1; // Integer | 
        Integer pageSize = 100; // Integer | 
        try {
            ApiResponse<GetTikTokSmartPlusMaterialReport200Response> response = apiInstance.getTikTokSmartPlusMaterialReportWithHttpInfo(accountId, adAccountId, startDate, endDate, level, smartPlusAdIds, adGroupIds, page, pageSize);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#getTikTokSmartPlusMaterialReport");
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
| **accountId** | **String**| A tiktok or tiktokads account ID | |
| **adAccountId** | **String**| TikTok advertiser ID | |
| **startDate** | **LocalDate**| YYYY-MM-DD, in the advertiser&#39;s time zone | |
| **endDate** | **LocalDate**| YYYY-MM-DD, on or after startDate | |
| **level** | **String**| Key each row by Smart+ ad or by ad group | [optional] [default to ad] [enum: ad, adGroup] |
| **smartPlusAdIds** | **String**| Comma-separated Smart+ ad ids to filter by (up to 100) | [optional] |
| **adGroupIds** | **String**| Comma-separated ad group ids to filter by (up to 100) | [optional] |
| **page** | **Integer**|  | [optional] [default to 1] |
| **pageSize** | **Integer**|  | [optional] [default to 100] |

### Return type

ApiResponse<[**GetTikTokSmartPlusMaterialReport200Response**](GetTikTokSmartPlusMaterialReport200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Material rows |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | accountId is not a TikTok or TikTok Ads connection (code feature_not_available).  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **422** | The TikTok connection has no TikTok Ads token: connect TikTok Ads first (code ads_connection_required). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **502** | Retry later. Returned when:  - more rows than the tolerance (2, or 1% of the rows) were missing from TikTok&#39;s material report after a retry (&#x60;details&#x60; carries &#x60;totalNumber&#x60;, &#x60;distinctRows&#x60; and &#x60;missingRows&#x60;); or - TikTok&#39;s Smart+ ad listing returned fewer ads than it declared (&#x60;details&#x60; carries &#x60;declaredAds&#x60;, &#x60;listedAds&#x60; and &#x60;listingTruncated&#x60;).  With &#x60;listingTruncated&#x60;, the advertiser has more than 2,000 Smart+ ads, so pass &#x60;smartPlusAdIds&#x60; or &#x60;adGroupIds&#x60;. |  -  |


## listLocalServicesLeadConversations

> ListLocalServicesLeadConversations200Response listLocalServicesLeadConversations(leadId, accountId, adAccountId, customerId, pageToken)

List lead conversations

Shows the calls (with recordings) and messages exchanged with one Google Local Services lead, oldest first.  Conversation entries of one Local Services lead: phone calls (duration, recording URL) and messages (text, attachment URLs), oldest first. Read live from &#x60;local_services_lead_conversation&#x60;, always scoped to a single lead. Call-recording URLs require read access on the Google Ads account. Draws on the shared Google Ads operations budget.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String leadId = "leadId_example"; // String | Numeric lead id from /v1/ads/local-services/leads.
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Defaults to the account's connected customer.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        String pageToken = "pageToken_example"; // String | Cursor from paging.nextPageToken of the previous page.
        try {
            ListLocalServicesLeadConversations200Response result = apiInstance.listLocalServicesLeadConversations(leadId, accountId, adAccountId, customerId, pageToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#listLocalServicesLeadConversations");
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
| **leadId** | **String**| Numeric lead id from /v1/ads/local-services/leads. | |
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Defaults to the account&#39;s connected customer. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |
| **pageToken** | **String**| Cursor from paging.nextPageToken of the previous page. | [optional] |

### Return type

[**ListLocalServicesLeadConversations200Response**](ListLocalServicesLeadConversations200Response.md)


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
| **200** | Lead conversations |  -  |
| **400** | Invalid request |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Google Ads operations budget exhausted; retry later.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## listLocalServicesLeadConversationsWithHttpInfo

> ApiResponse<ListLocalServicesLeadConversations200Response> listLocalServicesLeadConversations listLocalServicesLeadConversationsWithHttpInfo(leadId, accountId, adAccountId, customerId, pageToken)

List lead conversations

Shows the calls (with recordings) and messages exchanged with one Google Local Services lead, oldest first.  Conversation entries of one Local Services lead: phone calls (duration, recording URL) and messages (text, attachment URLs), oldest first. Read live from &#x60;local_services_lead_conversation&#x60;, always scoped to a single lead. Call-recording URLs require read access on the Google Ads account. Draws on the shared Google Ads operations budget.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String leadId = "leadId_example"; // String | Numeric lead id from /v1/ads/local-services/leads.
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Defaults to the account's connected customer.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        String pageToken = "pageToken_example"; // String | Cursor from paging.nextPageToken of the previous page.
        try {
            ApiResponse<ListLocalServicesLeadConversations200Response> response = apiInstance.listLocalServicesLeadConversationsWithHttpInfo(leadId, accountId, adAccountId, customerId, pageToken);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#listLocalServicesLeadConversations");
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
| **leadId** | **String**| Numeric lead id from /v1/ads/local-services/leads. | |
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Defaults to the account&#39;s connected customer. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |
| **pageToken** | **String**| Cursor from paging.nextPageToken of the previous page. | [optional] |

### Return type

ApiResponse<[**ListLocalServicesLeadConversations200Response**](ListLocalServicesLeadConversations200Response.md)>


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
| **200** | Lead conversations |  -  |
| **400** | Invalid request |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Google Ads operations budget exhausted; retry later.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## listLocalServicesLeads

> ListLocalServicesLeads200Response listLocalServicesLeads(accountId, adAccountId, customerId, fromDate, toDate, leadType, leadStatus, chargedOnly, pageToken)

Google Local Services Ads leads

Lists the calls, messages and bookings your Google Local Services Ads generated, newest first.  Leads (phone calls, messages, bookings) are read live from Google&#39;s &#x60;local_services_lead&#x60; resource.  - No persistence: Google is the source of truth, and lead/credit statuses keep changing server-side. - Google never returns healthcare-category leads. - &#x60;WIPED_OUT&#x60; leads arrive with contact erased (&#x60;contact&#x60; is null). - Draws on the shared Google Ads operations budget. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Defaults to the account's connected customer.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        LocalDate fromDate = LocalDate.now(); // LocalDate | Leads created at/after this day.
        LocalDate toDate = LocalDate.now(); // LocalDate | Leads created at/before this day.
        String leadType = "PHONE_CALL"; // String | 
        String leadStatus = "leadStatus_example"; // String | Google LocalServicesLeadStatus enum value (e.g. NEW, BOOKED, WIPED_OUT).
        Boolean chargedOnly = true; // Boolean | true = only leads Google charged for.
        String pageToken = "pageToken_example"; // String | Cursor from paging.nextPageToken of the previous page.
        try {
            ListLocalServicesLeads200Response result = apiInstance.listLocalServicesLeads(accountId, adAccountId, customerId, fromDate, toDate, leadType, leadStatus, chargedOnly, pageToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#listLocalServicesLeads");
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
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Defaults to the account&#39;s connected customer. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |
| **fromDate** | **LocalDate**| Leads created at/after this day. | [optional] |
| **toDate** | **LocalDate**| Leads created at/before this day. | [optional] |
| **leadType** | **String**|  | [optional] [enum: PHONE_CALL, MESSAGE, BOOKING] |
| **leadStatus** | **String**| Google LocalServicesLeadStatus enum value (e.g. NEW, BOOKED, WIPED_OUT). | [optional] |
| **chargedOnly** | **Boolean**| true &#x3D; only leads Google charged for. | [optional] |
| **pageToken** | **String**| Cursor from paging.nextPageToken of the previous page. | [optional] |

### Return type

[**ListLocalServicesLeads200Response**](ListLocalServicesLeads200Response.md)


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
| **200** | Local Services leads |  -  |
| **400** | Invalid request |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Google Ads operations budget exhausted; retry later.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## listLocalServicesLeadsWithHttpInfo

> ApiResponse<ListLocalServicesLeads200Response> listLocalServicesLeads listLocalServicesLeadsWithHttpInfo(accountId, adAccountId, customerId, fromDate, toDate, leadType, leadStatus, chargedOnly, pageToken)

Google Local Services Ads leads

Lists the calls, messages and bookings your Google Local Services Ads generated, newest first.  Leads (phone calls, messages, bookings) are read live from Google&#39;s &#x60;local_services_lead&#x60; resource.  - No persistence: Google is the source of truth, and lead/credit statuses keep changing server-side. - Google never returns healthcare-category leads. - &#x60;WIPED_OUT&#x60; leads arrive with contact erased (&#x60;contact&#x60; is null). - Draws on the shared Google Ads operations budget. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Defaults to the account's connected customer.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        LocalDate fromDate = LocalDate.now(); // LocalDate | Leads created at/after this day.
        LocalDate toDate = LocalDate.now(); // LocalDate | Leads created at/before this day.
        String leadType = "PHONE_CALL"; // String | 
        String leadStatus = "leadStatus_example"; // String | Google LocalServicesLeadStatus enum value (e.g. NEW, BOOKED, WIPED_OUT).
        Boolean chargedOnly = true; // Boolean | true = only leads Google charged for.
        String pageToken = "pageToken_example"; // String | Cursor from paging.nextPageToken of the previous page.
        try {
            ApiResponse<ListLocalServicesLeads200Response> response = apiInstance.listLocalServicesLeadsWithHttpInfo(accountId, adAccountId, customerId, fromDate, toDate, leadType, leadStatus, chargedOnly, pageToken);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#listLocalServicesLeads");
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
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Defaults to the account&#39;s connected customer. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |
| **fromDate** | **LocalDate**| Leads created at/after this day. | [optional] |
| **toDate** | **LocalDate**| Leads created at/before this day. | [optional] |
| **leadType** | **String**|  | [optional] [enum: PHONE_CALL, MESSAGE, BOOKING] |
| **leadStatus** | **String**| Google LocalServicesLeadStatus enum value (e.g. NEW, BOOKED, WIPED_OUT). | [optional] |
| **chargedOnly** | **Boolean**| true &#x3D; only leads Google charged for. | [optional] |
| **pageToken** | **String**| Cursor from paging.nextPageToken of the previous page. | [optional] |

### Return type

ApiResponse<[**ListLocalServicesLeads200Response**](ListLocalServicesLeads200Response.md)>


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
| **200** | Local Services leads |  -  |
| **400** | Invalid request |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **429** | Google Ads operations budget exhausted; retry later.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## queryAdInsights

> QueryAdInsights200Response queryAdInsights(accountId, objectId, query, adAccountId, reportType, dataLevel, dimensions, metrics, page, pageSize, customerId, pageToken, level, fields, breakdowns, actionBreakdowns, actionAttributionWindows, actionReportTime, useUnifiedAttributionSetting, filtering, datePreset, fromDate, toDate, timeIncrement, limit, after)

Flexible live insights query

Runs a custom performance query against Meta, Google Ads or TikTok and returns the platform&#39;s rows as is, for reports the fixed endpoints don&#39;t cover. The account&#39;s platform picks the contract.  ### Meta (facebook/instagram)  Forwards caller-chosen &#x60;fields&#x60;, &#x60;breakdowns&#x60; and &#x60;filtering&#x60; to any Meta insights node and returns Meta&#39;s rows verbatim.  - &#x60;objectId&#x60; (required) selects the node. - &#x60;level&#x60; sets row granularity.  Semantic validation is Meta&#39;s: an unknown field or invalid breakdown combination returns a 400 carrying Meta&#39;s message. For long ranges or agency-scale accounts, prefer the async variant (POST /v1/ads/insights/reports).  ### Google Ads (googleads)  Raw GAQL passthrough. Send any read-only GAQL SELECT via &#x60;query&#x60; (campaign/keyword/search-term/geo/demographic/asset/shopping resources, &#x60;change_event&#x60;, any &#x60;segments.*&#x60;). Rows come back verbatim (camelCase, counters as strings).  - Results are paged at a fixed 10,000 rows; follow &#x60;paging.nextPageToken&#x60; with &#x60;pageToken&#x60;. - &#x60;adAccountId&#x60; (alias &#x60;customerId&#x60;) is only needed when the connection has several Google Ads accounts.  Semantic validation is Google&#39;s: an invalid query returns a 400 carrying Google&#39;s message (note: selecting &#x60;segments.date&#x60; requires a finite date filter).  #### GAQL version  Queries run against Google Ads API **v25**, so write GAQL against the v25 field reference. One exception is translated for backward compatibility:  - The legacy &#x60;campaign.start_date&#x60; / &#x60;campaign.end_date&#x60; (removed by Google in v23) are rewritten to &#x60;campaign.start_date_time&#x60; / &#x60;campaign.end_date_time&#x60;. - Rows still carry &#x60;campaign.startDate&#x60; / &#x60;campaign.endDate&#x60; as &#x60;YYYY-MM-DD&#x60;. - In WHERE, &#x60;&#x3D;&#x60;, &#x60;&lt;&#x60;, &#x60;&lt;&#x3D;&#x60;, &#x60;&gt;&#x60;, &#x60;&gt;&#x3D;&#x60;, &#x60;BETWEEN&#x60; and &#x60;IS [NOT] NULL&#x60; against a &#x60;&#39;YYYY-MM-DD&#39;&#x60; literal are translated; any other form returns Google&#39;s 400.  New code should select the &#x60;_date_time&#x60; fields directly.  ### TikTok (tiktok/tiktokads)  Passthrough of TikTok&#39;s synchronous report (&#x60;/report/integrated/get/&#x60;). Send:  - &#x60;adAccountId&#x60; - &#x60;dataLevel&#x60; - &#x60;dimensions&#x60; - &#x60;metrics&#x60; - &#x60;fromDate&#x60;/&#x60;toDate&#x60; (TikTok caps the span at 365 days) - optionally &#x60;filtering&#x60;, in the same &#x60;[{\&quot;field\&quot;, \&quot;operator\&quot;, \&quot;value\&quot;}]&#x60; shape as Meta (operator is TikTok&#39;s &#x60;filter_type&#x60;, e.g. &#x60;IN&#x60;; array values are JSON-encoded for TikTok)  Rows come back verbatim as &#x60;{ dimensions, metrics }&#x60; with page-number paging.  #### De-duplicated reach across a set of campaigns, ad groups or ads  Filter the set and group by &#x60;country_code&#x60; instead of the entity id. TikTok then counts each person once across the whole set and range, per country.  Example, two campaigns for a month:  &#x60;dataLevel&#x3D;AUCTION_CAMPAIGN&amp;dimensions&#x3D;country_code&amp;metrics&#x3D;reach,impressions,frequency&amp;fromDate&#x3D;2026-09-01&amp;toDate&#x3D;2026-09-30&amp;filtering&#x3D;[{\&quot;field\&quot;:\&quot;campaign_ids\&quot;,\&quot;operator\&quot;:\&quot;IN\&quot;,\&quot;value\&quot;:[\&quot;1876574798182050\&quot;,\&quot;1876575504573650\&quot;]}]&#x60;  - For a set of ads use &#x60;dataLevel&#x3D;AUCTION_AD&#x60; with &#x60;ad_ids&#x60;. - A filter on a finer entity than &#x60;dataLevel&#x60; (e.g. &#x60;ad_ids&#x60; at &#x60;AUCTION_CAMPAIGN&#x60;) returns 400: TikTok would otherwise widen it to every parent entity containing those ids. - &#x60;AUCTION_ADVERTISER&#x60; rejects entity filters.  When the set delivers in several countries, reach is per country: summing the rows counts a person reached in two countries twice. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant); its platform selects the Meta, Google or TikTok contract.
        String objectId = "objectId_example"; // String | Meta only (required there): insights node (act_<n>, campaign id, ad set id or ad id).
        String query = "query_example"; // String | Google only (required there): the GAQL SELECT statement to run.
        String adAccountId = "adAccountId_example"; // String | Google: platform ad account ID (Google customer ID, digits only) when the connection has several Google Ads accounts. TikTok (required there): the advertiser id.
        String reportType = "BASIC"; // String | TikTok only: report_type.
        String dataLevel = "AUCTION_ADVERTISER"; // String | TikTok only (required there): data_level.
        String dimensions = "dimensions_example"; // String | TikTok only (required there): 1-4 comma-separated TikTok dimensions (e.g. country_code, campaign_id, stat_time_day).
        String metrics = "metrics_example"; // String | TikTok only (required there): comma-separated TikTok metrics (e.g. reach,impressions,frequency,spend).
        Integer page = 1; // Integer | TikTok only: page number.
        Integer pageSize = 100; // Integer | TikTok only: rows per page.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        String pageToken = "pageToken_example"; // String | Google only: cursor from paging.nextPageToken of the previous page.
        String level = "ad"; // String | Row granularity
        String fields = "fields_example"; // String | Comma-separated Graph insights fields (e.g. spend,impressions,frequency,website_purchase_roas). Omitted = Meta's default set.
        String breakdowns = "breakdowns_example"; // String | Meta only: comma-separated Graph breakdowns (e.g. age,gender or publisher_platform). Returns 400 on TikTok (add the breakdown to dimensions with reportType=AUDIENCE, e.g. dimensions=campaign_id,placement) and on Google (select segments.* in the query).
        String actionBreakdowns = "actionBreakdowns_example"; // String | Comma-separated Graph action breakdowns; segments the actions[] arrays in each row. Pass `none` to clear Meta's default action_type breakdown, required to combine some non-action breakdowns such as instagram_ads_follow_type (otherwise Meta returns a (#100) invalid-combination error).
        String actionAttributionWindows = "actionAttributionWindows_example"; // String | Comma-separated Meta attribution windows. Action values are returned keyed per window.
        String actionReportTime = "actionReportTime_example"; // String | When actions are counted: impression, conversion or mixed.
        Boolean useUnifiedAttributionSetting = true; // Boolean | Use the ad sets' own attribution settings for action counting.
        String filtering = "filtering_example"; // String | JSON array of filter objects: [{\"field\", \"operator\", \"value\"}]. Applied server-side by Meta or TikTok (TikTok fields e.g. campaign_ids, adgroup_ids, ad_ids).
        String datePreset = "datePreset_example"; // String | Meta date_preset (e.g. last_7d, last_30d, this_month). Mutually exclusive with fromDate/toDate.
        LocalDate fromDate = LocalDate.now(); // LocalDate | Start of range (YYYY-MM-DD); requires toDate. Required on TikTok.
        LocalDate toDate = LocalDate.now(); // LocalDate | End of range (YYYY-MM-DD); requires fromDate.
        String timeIncrement = "timeIncrement_example"; // String | Days per row (1-90), monthly, or all_days.
        Integer limit = 25; // Integer | Rows per page
        String after = "after_example"; // String | Cursor from paging.after of the previous page.
        try {
            QueryAdInsights200Response result = apiInstance.queryAdInsights(accountId, objectId, query, adAccountId, reportType, dataLevel, dimensions, metrics, page, pageSize, customerId, pageToken, level, fields, breakdowns, actionBreakdowns, actionAttributionWindows, actionReportTime, useUnifiedAttributionSetting, filtering, datePreset, fromDate, toDate, timeIncrement, limit, after);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#queryAdInsights");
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
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant); its platform selects the Meta, Google or TikTok contract. | |
| **objectId** | **String**| Meta only (required there): insights node (act_&lt;n&gt;, campaign id, ad set id or ad id). | [optional] |
| **query** | **String**| Google only (required there): the GAQL SELECT statement to run. | [optional] |
| **adAccountId** | **String**| Google: platform ad account ID (Google customer ID, digits only) when the connection has several Google Ads accounts. TikTok (required there): the advertiser id. | [optional] |
| **reportType** | **String**| TikTok only: report_type. | [optional] [default to BASIC] [enum: BASIC, AUDIENCE] |
| **dataLevel** | **String**| TikTok only (required there): data_level. | [optional] [enum: AUCTION_ADVERTISER, AUCTION_CAMPAIGN, AUCTION_ADGROUP, AUCTION_AD] |
| **dimensions** | **String**| TikTok only (required there): 1-4 comma-separated TikTok dimensions (e.g. country_code, campaign_id, stat_time_day). | [optional] |
| **metrics** | **String**| TikTok only (required there): comma-separated TikTok metrics (e.g. reach,impressions,frequency,spend). | [optional] |
| **page** | **Integer**| TikTok only: page number. | [optional] [default to 1] |
| **pageSize** | **Integer**| TikTok only: rows per page. | [optional] [default to 100] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |
| **pageToken** | **String**| Google only: cursor from paging.nextPageToken of the previous page. | [optional] |
| **level** | **String**| Row granularity | [optional] [enum: ad, adset, campaign, account] |
| **fields** | **String**| Comma-separated Graph insights fields (e.g. spend,impressions,frequency,website_purchase_roas). Omitted &#x3D; Meta&#39;s default set. | [optional] |
| **breakdowns** | **String**| Meta only: comma-separated Graph breakdowns (e.g. age,gender or publisher_platform). Returns 400 on TikTok (add the breakdown to dimensions with reportType&#x3D;AUDIENCE, e.g. dimensions&#x3D;campaign_id,placement) and on Google (select segments.* in the query). | [optional] |
| **actionBreakdowns** | **String**| Comma-separated Graph action breakdowns; segments the actions[] arrays in each row. Pass &#x60;none&#x60; to clear Meta&#39;s default action_type breakdown, required to combine some non-action breakdowns such as instagram_ads_follow_type (otherwise Meta returns a (#100) invalid-combination error). | [optional] |
| **actionAttributionWindows** | **String**| Comma-separated Meta attribution windows. Action values are returned keyed per window. | [optional] |
| **actionReportTime** | **String**| When actions are counted: impression, conversion or mixed. | [optional] |
| **useUnifiedAttributionSetting** | **Boolean**| Use the ad sets&#39; own attribution settings for action counting. | [optional] |
| **filtering** | **String**| JSON array of filter objects: [{\&quot;field\&quot;, \&quot;operator\&quot;, \&quot;value\&quot;}]. Applied server-side by Meta or TikTok (TikTok fields e.g. campaign_ids, adgroup_ids, ad_ids). | [optional] |
| **datePreset** | **String**| Meta date_preset (e.g. last_7d, last_30d, this_month). Mutually exclusive with fromDate/toDate. | [optional] |
| **fromDate** | **LocalDate**| Start of range (YYYY-MM-DD); requires toDate. Required on TikTok. | [optional] |
| **toDate** | **LocalDate**| End of range (YYYY-MM-DD); requires fromDate. | [optional] |
| **timeIncrement** | **String**| Days per row (1-90), monthly, or all_days. | [optional] |
| **limit** | **Integer**| Rows per page | [optional] [default to 25] |
| **after** | **String**| Cursor from paging.after of the previous page. | [optional] |

### Return type

[**QueryAdInsights200Response**](QueryAdInsights200Response.md)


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
| **422** | Meta: &#x60;query_too_large&#x60; when Meta refuses the query as too much data (code 1). Narrow the date range, level, breakdowns or limit, or run it with POST /v1/ads/insights/reports.  Also 422 &#x60;ads_connection_required&#x60; when the ads connection cannot reach the ad network: reconnect it with GET /v1/connect/{platform}/ads, then retry. |  -  |
| **200** | Insight rows (raw platform shape) |  -  |
| **400** | Invalid input, or the platform rejected the query (unknown field, invalid breakdown combo, malformed GAQL); the message carries the platform&#39;s error |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | TikTok: the connection cannot read that advertiser.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  Meta: also 403 &#x60;insufficient_permissions&#x60; when the Facebook login behind the Meta Ads connection has not granted the ads_read permission on the ad account (Meta error code 200). Reconnect the Meta Ads account and grant ads_read, then retry. |  -  |
| **429** | Platform rate limit reached. For Google this is the per-user burst limit or a Google rate limit; the message says which and when to retry. For Meta every throttle (codes 4, 17, 32, 613, 80000-80014) returns 429 &#x60;rate_limited&#x60; with &#x60;Retry-After&#x60;, even when Meta answers HTTP 400.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **501** | Only supported on Meta (facebook/instagram), Google Ads and TikTok |  -  |
| **503** | The access check timed out, or Meta could not complete the query. Retry once after the delay in &#x60;Retry-After&#x60;. If the query fails again, shorten the date range, ask for fewer fields or breakdowns, or run it with POST /v1/ads/insights/reports. |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **504** | &#x60;temporarily_unavailable&#x60; when Google Ads or TikTok does not answer before the request deadline. Narrow the date range or breakdowns and retry. |  -  |

## queryAdInsightsWithHttpInfo

> ApiResponse<QueryAdInsights200Response> queryAdInsights queryAdInsightsWithHttpInfo(accountId, objectId, query, adAccountId, reportType, dataLevel, dimensions, metrics, page, pageSize, customerId, pageToken, level, fields, breakdowns, actionBreakdowns, actionAttributionWindows, actionReportTime, useUnifiedAttributionSetting, filtering, datePreset, fromDate, toDate, timeIncrement, limit, after)

Flexible live insights query

Runs a custom performance query against Meta, Google Ads or TikTok and returns the platform&#39;s rows as is, for reports the fixed endpoints don&#39;t cover. The account&#39;s platform picks the contract.  ### Meta (facebook/instagram)  Forwards caller-chosen &#x60;fields&#x60;, &#x60;breakdowns&#x60; and &#x60;filtering&#x60; to any Meta insights node and returns Meta&#39;s rows verbatim.  - &#x60;objectId&#x60; (required) selects the node. - &#x60;level&#x60; sets row granularity.  Semantic validation is Meta&#39;s: an unknown field or invalid breakdown combination returns a 400 carrying Meta&#39;s message. For long ranges or agency-scale accounts, prefer the async variant (POST /v1/ads/insights/reports).  ### Google Ads (googleads)  Raw GAQL passthrough. Send any read-only GAQL SELECT via &#x60;query&#x60; (campaign/keyword/search-term/geo/demographic/asset/shopping resources, &#x60;change_event&#x60;, any &#x60;segments.*&#x60;). Rows come back verbatim (camelCase, counters as strings).  - Results are paged at a fixed 10,000 rows; follow &#x60;paging.nextPageToken&#x60; with &#x60;pageToken&#x60;. - &#x60;adAccountId&#x60; (alias &#x60;customerId&#x60;) is only needed when the connection has several Google Ads accounts.  Semantic validation is Google&#39;s: an invalid query returns a 400 carrying Google&#39;s message (note: selecting &#x60;segments.date&#x60; requires a finite date filter).  #### GAQL version  Queries run against Google Ads API **v25**, so write GAQL against the v25 field reference. One exception is translated for backward compatibility:  - The legacy &#x60;campaign.start_date&#x60; / &#x60;campaign.end_date&#x60; (removed by Google in v23) are rewritten to &#x60;campaign.start_date_time&#x60; / &#x60;campaign.end_date_time&#x60;. - Rows still carry &#x60;campaign.startDate&#x60; / &#x60;campaign.endDate&#x60; as &#x60;YYYY-MM-DD&#x60;. - In WHERE, &#x60;&#x3D;&#x60;, &#x60;&lt;&#x60;, &#x60;&lt;&#x3D;&#x60;, &#x60;&gt;&#x60;, &#x60;&gt;&#x3D;&#x60;, &#x60;BETWEEN&#x60; and &#x60;IS [NOT] NULL&#x60; against a &#x60;&#39;YYYY-MM-DD&#39;&#x60; literal are translated; any other form returns Google&#39;s 400.  New code should select the &#x60;_date_time&#x60; fields directly.  ### TikTok (tiktok/tiktokads)  Passthrough of TikTok&#39;s synchronous report (&#x60;/report/integrated/get/&#x60;). Send:  - &#x60;adAccountId&#x60; - &#x60;dataLevel&#x60; - &#x60;dimensions&#x60; - &#x60;metrics&#x60; - &#x60;fromDate&#x60;/&#x60;toDate&#x60; (TikTok caps the span at 365 days) - optionally &#x60;filtering&#x60;, in the same &#x60;[{\&quot;field\&quot;, \&quot;operator\&quot;, \&quot;value\&quot;}]&#x60; shape as Meta (operator is TikTok&#39;s &#x60;filter_type&#x60;, e.g. &#x60;IN&#x60;; array values are JSON-encoded for TikTok)  Rows come back verbatim as &#x60;{ dimensions, metrics }&#x60; with page-number paging.  #### De-duplicated reach across a set of campaigns, ad groups or ads  Filter the set and group by &#x60;country_code&#x60; instead of the entity id. TikTok then counts each person once across the whole set and range, per country.  Example, two campaigns for a month:  &#x60;dataLevel&#x3D;AUCTION_CAMPAIGN&amp;dimensions&#x3D;country_code&amp;metrics&#x3D;reach,impressions,frequency&amp;fromDate&#x3D;2026-09-01&amp;toDate&#x3D;2026-09-30&amp;filtering&#x3D;[{\&quot;field\&quot;:\&quot;campaign_ids\&quot;,\&quot;operator\&quot;:\&quot;IN\&quot;,\&quot;value\&quot;:[\&quot;1876574798182050\&quot;,\&quot;1876575504573650\&quot;]}]&#x60;  - For a set of ads use &#x60;dataLevel&#x3D;AUCTION_AD&#x60; with &#x60;ad_ids&#x60;. - A filter on a finer entity than &#x60;dataLevel&#x60; (e.g. &#x60;ad_ids&#x60; at &#x60;AUCTION_CAMPAIGN&#x60;) returns 400: TikTok would otherwise widen it to every parent entity containing those ids. - &#x60;AUCTION_ADVERTISER&#x60; rejects entity filters.  When the set delivers in several countries, reach is per country: summing the rows counts a person reached in two countries twice. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdInsightsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdInsightsApi apiInstance = new AdInsightsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant); its platform selects the Meta, Google or TikTok contract.
        String objectId = "objectId_example"; // String | Meta only (required there): insights node (act_<n>, campaign id, ad set id or ad id).
        String query = "query_example"; // String | Google only (required there): the GAQL SELECT statement to run.
        String adAccountId = "adAccountId_example"; // String | Google: platform ad account ID (Google customer ID, digits only) when the connection has several Google Ads accounts. TikTok (required there): the advertiser id.
        String reportType = "BASIC"; // String | TikTok only: report_type.
        String dataLevel = "AUCTION_ADVERTISER"; // String | TikTok only (required there): data_level.
        String dimensions = "dimensions_example"; // String | TikTok only (required there): 1-4 comma-separated TikTok dimensions (e.g. country_code, campaign_id, stat_time_day).
        String metrics = "metrics_example"; // String | TikTok only (required there): comma-separated TikTok metrics (e.g. reach,impressions,frequency,spend).
        Integer page = 1; // Integer | TikTok only: page number.
        Integer pageSize = 100; // Integer | TikTok only: rows per page.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        String pageToken = "pageToken_example"; // String | Google only: cursor from paging.nextPageToken of the previous page.
        String level = "ad"; // String | Row granularity
        String fields = "fields_example"; // String | Comma-separated Graph insights fields (e.g. spend,impressions,frequency,website_purchase_roas). Omitted = Meta's default set.
        String breakdowns = "breakdowns_example"; // String | Meta only: comma-separated Graph breakdowns (e.g. age,gender or publisher_platform). Returns 400 on TikTok (add the breakdown to dimensions with reportType=AUDIENCE, e.g. dimensions=campaign_id,placement) and on Google (select segments.* in the query).
        String actionBreakdowns = "actionBreakdowns_example"; // String | Comma-separated Graph action breakdowns; segments the actions[] arrays in each row. Pass `none` to clear Meta's default action_type breakdown, required to combine some non-action breakdowns such as instagram_ads_follow_type (otherwise Meta returns a (#100) invalid-combination error).
        String actionAttributionWindows = "actionAttributionWindows_example"; // String | Comma-separated Meta attribution windows. Action values are returned keyed per window.
        String actionReportTime = "actionReportTime_example"; // String | When actions are counted: impression, conversion or mixed.
        Boolean useUnifiedAttributionSetting = true; // Boolean | Use the ad sets' own attribution settings for action counting.
        String filtering = "filtering_example"; // String | JSON array of filter objects: [{\"field\", \"operator\", \"value\"}]. Applied server-side by Meta or TikTok (TikTok fields e.g. campaign_ids, adgroup_ids, ad_ids).
        String datePreset = "datePreset_example"; // String | Meta date_preset (e.g. last_7d, last_30d, this_month). Mutually exclusive with fromDate/toDate.
        LocalDate fromDate = LocalDate.now(); // LocalDate | Start of range (YYYY-MM-DD); requires toDate. Required on TikTok.
        LocalDate toDate = LocalDate.now(); // LocalDate | End of range (YYYY-MM-DD); requires fromDate.
        String timeIncrement = "timeIncrement_example"; // String | Days per row (1-90), monthly, or all_days.
        Integer limit = 25; // Integer | Rows per page
        String after = "after_example"; // String | Cursor from paging.after of the previous page.
        try {
            ApiResponse<QueryAdInsights200Response> response = apiInstance.queryAdInsightsWithHttpInfo(accountId, objectId, query, adAccountId, reportType, dataLevel, dimensions, metrics, page, pageSize, customerId, pageToken, level, fields, breakdowns, actionBreakdowns, actionAttributionWindows, actionReportTime, useUnifiedAttributionSetting, filtering, datePreset, fromDate, toDate, timeIncrement, limit, after);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdInsightsApi#queryAdInsights");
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
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant); its platform selects the Meta, Google or TikTok contract. | |
| **objectId** | **String**| Meta only (required there): insights node (act_&lt;n&gt;, campaign id, ad set id or ad id). | [optional] |
| **query** | **String**| Google only (required there): the GAQL SELECT statement to run. | [optional] |
| **adAccountId** | **String**| Google: platform ad account ID (Google customer ID, digits only) when the connection has several Google Ads accounts. TikTok (required there): the advertiser id. | [optional] |
| **reportType** | **String**| TikTok only: report_type. | [optional] [default to BASIC] [enum: BASIC, AUDIENCE] |
| **dataLevel** | **String**| TikTok only (required there): data_level. | [optional] [enum: AUCTION_ADVERTISER, AUCTION_CAMPAIGN, AUCTION_ADGROUP, AUCTION_AD] |
| **dimensions** | **String**| TikTok only (required there): 1-4 comma-separated TikTok dimensions (e.g. country_code, campaign_id, stat_time_day). | [optional] |
| **metrics** | **String**| TikTok only (required there): comma-separated TikTok metrics (e.g. reach,impressions,frequency,spend). | [optional] |
| **page** | **Integer**| TikTok only: page number. | [optional] [default to 1] |
| **pageSize** | **Integer**| TikTok only: rows per page. | [optional] [default to 100] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |
| **pageToken** | **String**| Google only: cursor from paging.nextPageToken of the previous page. | [optional] |
| **level** | **String**| Row granularity | [optional] [enum: ad, adset, campaign, account] |
| **fields** | **String**| Comma-separated Graph insights fields (e.g. spend,impressions,frequency,website_purchase_roas). Omitted &#x3D; Meta&#39;s default set. | [optional] |
| **breakdowns** | **String**| Meta only: comma-separated Graph breakdowns (e.g. age,gender or publisher_platform). Returns 400 on TikTok (add the breakdown to dimensions with reportType&#x3D;AUDIENCE, e.g. dimensions&#x3D;campaign_id,placement) and on Google (select segments.* in the query). | [optional] |
| **actionBreakdowns** | **String**| Comma-separated Graph action breakdowns; segments the actions[] arrays in each row. Pass &#x60;none&#x60; to clear Meta&#39;s default action_type breakdown, required to combine some non-action breakdowns such as instagram_ads_follow_type (otherwise Meta returns a (#100) invalid-combination error). | [optional] |
| **actionAttributionWindows** | **String**| Comma-separated Meta attribution windows. Action values are returned keyed per window. | [optional] |
| **actionReportTime** | **String**| When actions are counted: impression, conversion or mixed. | [optional] |
| **useUnifiedAttributionSetting** | **Boolean**| Use the ad sets&#39; own attribution settings for action counting. | [optional] |
| **filtering** | **String**| JSON array of filter objects: [{\&quot;field\&quot;, \&quot;operator\&quot;, \&quot;value\&quot;}]. Applied server-side by Meta or TikTok (TikTok fields e.g. campaign_ids, adgroup_ids, ad_ids). | [optional] |
| **datePreset** | **String**| Meta date_preset (e.g. last_7d, last_30d, this_month). Mutually exclusive with fromDate/toDate. | [optional] |
| **fromDate** | **LocalDate**| Start of range (YYYY-MM-DD); requires toDate. Required on TikTok. | [optional] |
| **toDate** | **LocalDate**| End of range (YYYY-MM-DD); requires fromDate. | [optional] |
| **timeIncrement** | **String**| Days per row (1-90), monthly, or all_days. | [optional] |
| **limit** | **Integer**| Rows per page | [optional] [default to 25] |
| **after** | **String**| Cursor from paging.after of the previous page. | [optional] |

### Return type

ApiResponse<[**QueryAdInsights200Response**](QueryAdInsights200Response.md)>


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
| **422** | Meta: &#x60;query_too_large&#x60; when Meta refuses the query as too much data (code 1). Narrow the date range, level, breakdowns or limit, or run it with POST /v1/ads/insights/reports.  Also 422 &#x60;ads_connection_required&#x60; when the ads connection cannot reach the ad network: reconnect it with GET /v1/connect/{platform}/ads, then retry. |  -  |
| **200** | Insight rows (raw platform shape) |  -  |
| **400** | Invalid input, or the platform rejected the query (unknown field, invalid breakdown combo, malformed GAQL); the message carries the platform&#39;s error |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | TikTok: the connection cannot read that advertiser.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  Also 403 &#x60;ads_addon_required&#x60; when the account has no ads access (usage-based plans include it; on a legacy plan, switch to usage-based billing).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  Meta: also 403 &#x60;insufficient_permissions&#x60; when the Facebook login behind the Meta Ads connection has not granted the ads_read permission on the ad account (Meta error code 200). Reconnect the Meta Ads account and grant ads_read, then retry. |  -  |
| **429** | Platform rate limit reached. For Google this is the per-user burst limit or a Google rate limit; the message says which and when to retry. For Meta every throttle (codes 4, 17, 32, 613, 80000-80014) returns 429 &#x60;rate_limited&#x60; with &#x60;Retry-After&#x60;, even when Meta answers HTTP 400.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **501** | Only supported on Meta (facebook/instagram), Google Ads and TikTok |  -  |
| **503** | The access check timed out, or Meta could not complete the query. Retry once after the delay in &#x60;Retry-After&#x60;. If the query fails again, shorten the date range, ask for fewer fields or breakdowns, or run it with POST /v1/ads/insights/reports. |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **504** | &#x60;temporarily_unavailable&#x60; when Google Ads or TikTok does not answer before the request deadline. Narrow the date range or breakdowns and retry. |  -  |

