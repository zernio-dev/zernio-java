# LogsApi

All URIs are relative to *https://zernio.com/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**exportLogs**](LogsApi.md#exportLogs) | **GET** /v1/logs/export | Export activity logs |
| [**exportLogsWithHttpInfo**](LogsApi.md#exportLogsWithHttpInfo) | **GET** /v1/logs/export | Export activity logs |
| [**getLogFacets**](LogsApi.md#getLogFacets) | **GET** /v1/logs/facets | Count activity logs by field value |
| [**getLogFacetsWithHttpInfo**](LogsApi.md#getLogFacetsWithHttpInfo) | **GET** /v1/logs/facets | Count activity logs by field value |
| [**getLogHistogram**](LogsApi.md#getLogHistogram) | **GET** /v1/logs/histogram | Count activity logs over time |
| [**getLogHistogramWithHttpInfo**](LogsApi.md#getLogHistogramWithHttpInfo) | **GET** /v1/logs/histogram | Count activity logs over time |
| [**listLogs**](LogsApi.md#listLogs) | **GET** /v1/logs | List activity logs |
| [**listLogsWithHttpInfo**](LogsApi.md#listLogsWithHttpInfo) | **GET** /v1/logs | List activity logs |



## exportLogs

> String exportLogs(format, type, status, platform, search, days, from, to, route, error, accountId, statusCode, apiKeyId, includeReadReceipts)

Export activity logs

Downloads the logs matching the filters as one file, up to 5,000 rows, newest first. &#x60;format&#x60; picks NDJSON (one JSON log per line, the default), CSV or a JSON array. The response carries &#x60;Content-Disposition: attachment&#x60; with a &#x60;logs-&lt;timestamp&gt;.&lt;ext&gt;&#x60; filename.  Rows have the fields of &#x60;GET /v1/logs&#x60; items. CSV columns are the fields that hold a value in at least one row; object values are written as JSON.  Filters take the values of &#x60;GET /v1/logs&#x60;. &#x60;type&#x60;, &#x60;status&#x60; and &#x60;platform&#x60; also take a comma-separated list, and a value prefixed with &#x60;!&#x60; excludes it (&#x60;!messaging&#x60;). A restricted API key only exports the log types its resource groups allow.  Unknown query parameters are rejected with 400. Legacy aliases remain accepted: &#x60;account_id&#x60;, &#x60;status_code&#x60;, &#x60;api_key_id&#x60; and &#x60;include_read_receipts&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.LogsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        LogsApi apiInstance = new LogsApi(defaultClient);
        String format = "ndjson"; // String | File format
        String type = "all"; // String | Log category, as on `GET /v1/logs`. `all` exports every category.
        String status = "status_example"; // String | Filter by status
        String platform = "platform_example"; // String | Filter by platform
        String search = "search_example"; // String | Free-text search across log fields
        Integer days = 7; // Integer | Number of days to look back (max 90)
        OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Precise start instant (ISO 8601); narrows within the day range
        OffsetDateTime to = OffsetDateTime.now(); // OffsetDateTime | Precise end instant (ISO 8601)
        String route = "route_example"; // String | Filter API request logs by route pattern (e.g. /v1/posts/{postId})
        String error = "error_example"; // String | Filter failed logs by error message
        String accountId = "accountId_example"; // String | Filter by connected account ID
        String statusCode = "statusCode_example"; // String | Filter by exact HTTP status code (api_request logs)
        String apiKeyId = "apiKeyId_example"; // String | Filter by the API key that made the request (api_request logs)
        Boolean includeReadReceipts = false; // Boolean | Include message.read / message.delivered events (hidden by default for messaging logs)
        try {
            String result = apiInstance.exportLogs(format, type, status, platform, search, days, from, to, route, error, accountId, statusCode, apiKeyId, includeReadReceipts);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling LogsApi#exportLogs");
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
| **format** | **String**| File format | [optional] [default to ndjson] [enum: ndjson, csv, json] |
| **type** | **String**| Log category, as on &#x60;GET /v1/logs&#x60;. &#x60;all&#x60; exports every category. | [optional] [default to all] |
| **status** | **String**| Filter by status | [optional] |
| **platform** | **String**| Filter by platform | [optional] |
| **search** | **String**| Free-text search across log fields | [optional] |
| **days** | **Integer**| Number of days to look back (max 90) | [optional] [default to 7] |
| **from** | **OffsetDateTime**| Precise start instant (ISO 8601); narrows within the day range | [optional] |
| **to** | **OffsetDateTime**| Precise end instant (ISO 8601) | [optional] |
| **route** | **String**| Filter API request logs by route pattern (e.g. /v1/posts/{postId}) | [optional] |
| **error** | **String**| Filter failed logs by error message | [optional] |
| **accountId** | **String**| Filter by connected account ID | [optional] |
| **statusCode** | **String**| Filter by exact HTTP status code (api_request logs) | [optional] |
| **apiKeyId** | **String**| Filter by the API key that made the request (api_request logs) | [optional] |
| **includeReadReceipts** | **Boolean**| Include message.read / message.delivered events (hidden by default for messaging logs) | [optional] [default to false] |

### Return type

**String**


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/x-ndjson, text/csv, application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The log file, with &#x60;Content-Disposition&#x60; set to an attachment. |  * Content-Disposition - attachment; filename&#x3D;\&quot;logs-&lt;timestamp&gt;.&lt;ndjson|csv|json&gt;\&quot; <br>  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## exportLogsWithHttpInfo

> ApiResponse<String> exportLogs exportLogsWithHttpInfo(format, type, status, platform, search, days, from, to, route, error, accountId, statusCode, apiKeyId, includeReadReceipts)

Export activity logs

Downloads the logs matching the filters as one file, up to 5,000 rows, newest first. &#x60;format&#x60; picks NDJSON (one JSON log per line, the default), CSV or a JSON array. The response carries &#x60;Content-Disposition: attachment&#x60; with a &#x60;logs-&lt;timestamp&gt;.&lt;ext&gt;&#x60; filename.  Rows have the fields of &#x60;GET /v1/logs&#x60; items. CSV columns are the fields that hold a value in at least one row; object values are written as JSON.  Filters take the values of &#x60;GET /v1/logs&#x60;. &#x60;type&#x60;, &#x60;status&#x60; and &#x60;platform&#x60; also take a comma-separated list, and a value prefixed with &#x60;!&#x60; excludes it (&#x60;!messaging&#x60;). A restricted API key only exports the log types its resource groups allow.  Unknown query parameters are rejected with 400. Legacy aliases remain accepted: &#x60;account_id&#x60;, &#x60;status_code&#x60;, &#x60;api_key_id&#x60; and &#x60;include_read_receipts&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.LogsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        LogsApi apiInstance = new LogsApi(defaultClient);
        String format = "ndjson"; // String | File format
        String type = "all"; // String | Log category, as on `GET /v1/logs`. `all` exports every category.
        String status = "status_example"; // String | Filter by status
        String platform = "platform_example"; // String | Filter by platform
        String search = "search_example"; // String | Free-text search across log fields
        Integer days = 7; // Integer | Number of days to look back (max 90)
        OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Precise start instant (ISO 8601); narrows within the day range
        OffsetDateTime to = OffsetDateTime.now(); // OffsetDateTime | Precise end instant (ISO 8601)
        String route = "route_example"; // String | Filter API request logs by route pattern (e.g. /v1/posts/{postId})
        String error = "error_example"; // String | Filter failed logs by error message
        String accountId = "accountId_example"; // String | Filter by connected account ID
        String statusCode = "statusCode_example"; // String | Filter by exact HTTP status code (api_request logs)
        String apiKeyId = "apiKeyId_example"; // String | Filter by the API key that made the request (api_request logs)
        Boolean includeReadReceipts = false; // Boolean | Include message.read / message.delivered events (hidden by default for messaging logs)
        try {
            ApiResponse<String> response = apiInstance.exportLogsWithHttpInfo(format, type, status, platform, search, days, from, to, route, error, accountId, statusCode, apiKeyId, includeReadReceipts);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling LogsApi#exportLogs");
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
| **format** | **String**| File format | [optional] [default to ndjson] [enum: ndjson, csv, json] |
| **type** | **String**| Log category, as on &#x60;GET /v1/logs&#x60;. &#x60;all&#x60; exports every category. | [optional] [default to all] |
| **status** | **String**| Filter by status | [optional] |
| **platform** | **String**| Filter by platform | [optional] |
| **search** | **String**| Free-text search across log fields | [optional] |
| **days** | **Integer**| Number of days to look back (max 90) | [optional] [default to 7] |
| **from** | **OffsetDateTime**| Precise start instant (ISO 8601); narrows within the day range | [optional] |
| **to** | **OffsetDateTime**| Precise end instant (ISO 8601) | [optional] |
| **route** | **String**| Filter API request logs by route pattern (e.g. /v1/posts/{postId}) | [optional] |
| **error** | **String**| Filter failed logs by error message | [optional] |
| **accountId** | **String**| Filter by connected account ID | [optional] |
| **statusCode** | **String**| Filter by exact HTTP status code (api_request logs) | [optional] |
| **apiKeyId** | **String**| Filter by the API key that made the request (api_request logs) | [optional] |
| **includeReadReceipts** | **Boolean**| Include message.read / message.delivered events (hidden by default for messaging logs) | [optional] [default to false] |

### Return type

ApiResponse<**String**>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/x-ndjson, text/csv, application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The log file, with &#x60;Content-Disposition&#x60; set to an attachment. |  * Content-Disposition - attachment; filename&#x3D;\&quot;logs-&lt;timestamp&gt;.&lt;ndjson|csv|json&gt;\&quot; <br>  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getLogFacets

> GetLogFacets200Response getLogFacets(days, from, search, includeReadReceipts)

Count activity logs by field value

Counts the logs of the last &#x60;days&#x60; days per value of each filter of &#x60;GET /v1/logs&#x60; (status, type, platform, route, account, error, status code, API key), across every log type, with readable names for the accounts and API keys counted. Use the values to build &#x60;GET /v1/logs&#x60; filters.  Route, account, error and API key list the most frequent values only; their &#x60;*Total&#x60; field says how many distinct values the window holds. A restricted API key only counts the log types its resource groups allow.  Unknown query parameters are rejected with 400. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.LogsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        LogsApi apiInstance = new LogsApi(defaultClient);
        Integer days = 7; // Integer | Number of days to look back (max 90)
        OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Precise start instant (ISO 8601); narrows within the day range
        String search = "search_example"; // String | Free-text search across log fields
        Boolean includeReadReceipts = false; // Boolean | Include message.read / message.delivered events (hidden by default for messaging logs)
        try {
            GetLogFacets200Response result = apiInstance.getLogFacets(days, from, search, includeReadReceipts);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling LogsApi#getLogFacets");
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
| **days** | **Integer**| Number of days to look back (max 90) | [optional] [default to 7] |
| **from** | **OffsetDateTime**| Precise start instant (ISO 8601); narrows within the day range | [optional] |
| **search** | **String**| Free-text search across log fields | [optional] |
| **includeReadReceipts** | **Boolean**| Include message.read / message.delivered events (hidden by default for messaging logs) | [optional] [default to false] |

### Return type

[**GetLogFacets200Response**](GetLogFacets200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Log counts per field value |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getLogFacetsWithHttpInfo

> ApiResponse<GetLogFacets200Response> getLogFacets getLogFacetsWithHttpInfo(days, from, search, includeReadReceipts)

Count activity logs by field value

Counts the logs of the last &#x60;days&#x60; days per value of each filter of &#x60;GET /v1/logs&#x60; (status, type, platform, route, account, error, status code, API key), across every log type, with readable names for the accounts and API keys counted. Use the values to build &#x60;GET /v1/logs&#x60; filters.  Route, account, error and API key list the most frequent values only; their &#x60;*Total&#x60; field says how many distinct values the window holds. A restricted API key only counts the log types its resource groups allow.  Unknown query parameters are rejected with 400. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.LogsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        LogsApi apiInstance = new LogsApi(defaultClient);
        Integer days = 7; // Integer | Number of days to look back (max 90)
        OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Precise start instant (ISO 8601); narrows within the day range
        String search = "search_example"; // String | Free-text search across log fields
        Boolean includeReadReceipts = false; // Boolean | Include message.read / message.delivered events (hidden by default for messaging logs)
        try {
            ApiResponse<GetLogFacets200Response> response = apiInstance.getLogFacetsWithHttpInfo(days, from, search, includeReadReceipts);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling LogsApi#getLogFacets");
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
| **days** | **Integer**| Number of days to look back (max 90) | [optional] [default to 7] |
| **from** | **OffsetDateTime**| Precise start instant (ISO 8601); narrows within the day range | [optional] |
| **search** | **String**| Free-text search across log fields | [optional] |
| **includeReadReceipts** | **Boolean**| Include message.read / message.delivered events (hidden by default for messaging logs) | [optional] [default to false] |

### Return type

ApiResponse<[**GetLogFacets200Response**](GetLogFacets200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Log counts per field value |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getLogHistogram

> GetWebhookLogHistogram200Response getLogHistogram(type, status, platform, days, bucketSeconds, from, to, route, error, accountId, statusCode, apiKeyId, includeReadReceipts)

Count activity logs over time

The logs matching the filters in time buckets of &#x60;bucketSeconds&#x60;, oldest first, with how many failed.  Filters take the values of &#x60;GET /v1/logs&#x60;; &#x60;type&#x60;, &#x60;status&#x60; and &#x60;platform&#x60; also take a comma-separated list, and a value prefixed with &#x60;!&#x60; excludes it. A restricted API key only counts the log types its resource groups allow.  Unknown query parameters are rejected with 400. Legacy aliases remain accepted: &#x60;account_id&#x60;, &#x60;status_code&#x60;, &#x60;api_key_id&#x60;, &#x60;include_read_receipts&#x60; and &#x60;bucket_seconds&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.LogsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        LogsApi apiInstance = new LogsApi(defaultClient);
        String type = "all"; // String | Log category, as on `GET /v1/logs`. `all` counts every category.
        String status = "status_example"; // String | Filter by status
        String platform = "platform_example"; // String | Filter by platform
        Integer days = 7; // Integer | Number of days to look back (max 90)
        Integer bucketSeconds = 3600; // Integer | Bucket width in seconds (minimum 60; 3600 is hourly)
        OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Precise start instant (ISO 8601); narrows within the day range
        OffsetDateTime to = OffsetDateTime.now(); // OffsetDateTime | Precise end instant (ISO 8601)
        String route = "route_example"; // String | Filter API request logs by route pattern (e.g. /v1/posts/{postId})
        String error = "error_example"; // String | Filter failed logs by error message
        String accountId = "accountId_example"; // String | Filter by connected account ID
        String statusCode = "statusCode_example"; // String | Filter by exact HTTP status code (api_request logs)
        String apiKeyId = "apiKeyId_example"; // String | Filter by the API key that made the request (api_request logs)
        Boolean includeReadReceipts = false; // Boolean | Include message.read / message.delivered events (hidden by default for messaging logs)
        try {
            GetWebhookLogHistogram200Response result = apiInstance.getLogHistogram(type, status, platform, days, bucketSeconds, from, to, route, error, accountId, statusCode, apiKeyId, includeReadReceipts);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling LogsApi#getLogHistogram");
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
| **type** | **String**| Log category, as on &#x60;GET /v1/logs&#x60;. &#x60;all&#x60; counts every category. | [optional] [default to all] |
| **status** | **String**| Filter by status | [optional] |
| **platform** | **String**| Filter by platform | [optional] |
| **days** | **Integer**| Number of days to look back (max 90) | [optional] [default to 7] |
| **bucketSeconds** | **Integer**| Bucket width in seconds (minimum 60; 3600 is hourly) | [optional] [default to 3600] |
| **from** | **OffsetDateTime**| Precise start instant (ISO 8601); narrows within the day range | [optional] |
| **to** | **OffsetDateTime**| Precise end instant (ISO 8601) | [optional] |
| **route** | **String**| Filter API request logs by route pattern (e.g. /v1/posts/{postId}) | [optional] |
| **error** | **String**| Filter failed logs by error message | [optional] |
| **accountId** | **String**| Filter by connected account ID | [optional] |
| **statusCode** | **String**| Filter by exact HTTP status code (api_request logs) | [optional] |
| **apiKeyId** | **String**| Filter by the API key that made the request (api_request logs) | [optional] |
| **includeReadReceipts** | **Boolean**| Include message.read / message.delivered events (hidden by default for messaging logs) | [optional] [default to false] |

### Return type

[**GetWebhookLogHistogram200Response**](GetWebhookLogHistogram200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Log counts per bucket |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getLogHistogramWithHttpInfo

> ApiResponse<GetWebhookLogHistogram200Response> getLogHistogram getLogHistogramWithHttpInfo(type, status, platform, days, bucketSeconds, from, to, route, error, accountId, statusCode, apiKeyId, includeReadReceipts)

Count activity logs over time

The logs matching the filters in time buckets of &#x60;bucketSeconds&#x60;, oldest first, with how many failed.  Filters take the values of &#x60;GET /v1/logs&#x60;; &#x60;type&#x60;, &#x60;status&#x60; and &#x60;platform&#x60; also take a comma-separated list, and a value prefixed with &#x60;!&#x60; excludes it. A restricted API key only counts the log types its resource groups allow.  Unknown query parameters are rejected with 400. Legacy aliases remain accepted: &#x60;account_id&#x60;, &#x60;status_code&#x60;, &#x60;api_key_id&#x60;, &#x60;include_read_receipts&#x60; and &#x60;bucket_seconds&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.LogsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        LogsApi apiInstance = new LogsApi(defaultClient);
        String type = "all"; // String | Log category, as on `GET /v1/logs`. `all` counts every category.
        String status = "status_example"; // String | Filter by status
        String platform = "platform_example"; // String | Filter by platform
        Integer days = 7; // Integer | Number of days to look back (max 90)
        Integer bucketSeconds = 3600; // Integer | Bucket width in seconds (minimum 60; 3600 is hourly)
        OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Precise start instant (ISO 8601); narrows within the day range
        OffsetDateTime to = OffsetDateTime.now(); // OffsetDateTime | Precise end instant (ISO 8601)
        String route = "route_example"; // String | Filter API request logs by route pattern (e.g. /v1/posts/{postId})
        String error = "error_example"; // String | Filter failed logs by error message
        String accountId = "accountId_example"; // String | Filter by connected account ID
        String statusCode = "statusCode_example"; // String | Filter by exact HTTP status code (api_request logs)
        String apiKeyId = "apiKeyId_example"; // String | Filter by the API key that made the request (api_request logs)
        Boolean includeReadReceipts = false; // Boolean | Include message.read / message.delivered events (hidden by default for messaging logs)
        try {
            ApiResponse<GetWebhookLogHistogram200Response> response = apiInstance.getLogHistogramWithHttpInfo(type, status, platform, days, bucketSeconds, from, to, route, error, accountId, statusCode, apiKeyId, includeReadReceipts);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling LogsApi#getLogHistogram");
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
| **type** | **String**| Log category, as on &#x60;GET /v1/logs&#x60;. &#x60;all&#x60; counts every category. | [optional] [default to all] |
| **status** | **String**| Filter by status | [optional] |
| **platform** | **String**| Filter by platform | [optional] |
| **days** | **Integer**| Number of days to look back (max 90) | [optional] [default to 7] |
| **bucketSeconds** | **Integer**| Bucket width in seconds (minimum 60; 3600 is hourly) | [optional] [default to 3600] |
| **from** | **OffsetDateTime**| Precise start instant (ISO 8601); narrows within the day range | [optional] |
| **to** | **OffsetDateTime**| Precise end instant (ISO 8601) | [optional] |
| **route** | **String**| Filter API request logs by route pattern (e.g. /v1/posts/{postId}) | [optional] |
| **error** | **String**| Filter failed logs by error message | [optional] |
| **accountId** | **String**| Filter by connected account ID | [optional] |
| **statusCode** | **String**| Filter by exact HTTP status code (api_request logs) | [optional] |
| **apiKeyId** | **String**| Filter by the API key that made the request (api_request logs) | [optional] |
| **includeReadReceipts** | **Boolean**| Include message.read / message.delivered events (hidden by default for messaging logs) | [optional] [default to false] |

### Return type

ApiResponse<[**GetWebhookLogHistogram200Response**](GetWebhookLogHistogram200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Log counts per bucket |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## listLogs

> ListLogs200Response listLogs(type, status, platform, action, search, days, limit, skip, accountId, event, requestId, from, to, statusCode, apiKeyId, profileId, includeReadReceipts)

List activity logs

Unified logs endpoint. Returns logs for publishing, connections, webhooks, and messaging. Filter by type, platform, status, and time range. Logs are retained for 90 days. Legacy query aliases remain accepted: &#x60;account_id&#x60; for &#x60;accountId&#x60;, &#x60;request_id&#x60; for &#x60;requestId&#x60;, &#x60;status_code&#x60; for &#x60;statusCode&#x60;, &#x60;api_key_id&#x60; for &#x60;apiKeyId&#x60;, and &#x60;include_read_receipts&#x60; for &#x60;includeReadReceipts&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.LogsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        LogsApi apiInstance = new LogsApi(defaultClient);
        String type = "all"; // String | Log category to query. Use `all` for the unified view across every category, or `api_request` for your API request logs (method, path, status, latency). 
        String status = "success"; // String | Filter by status
        String platform = "tiktok"; // String | Filter by platform
        String action = "action_example"; // String | Filter by action (e.g., post.published, message.sent, message.media_download_failed, account.connected, webhook.delivered)
        String search = "search_example"; // String | Free-text search across log fields
        Integer days = 90; // Integer | Number of days to look back (max 90)
        Integer limit = 50; // Integer | Maximum number of logs to return (max 100)
        Integer skip = 0; // Integer | Number of logs to skip (for pagination)
        String accountId = "accountId_example"; // String | Filter by connected account ID
        String event = "event_example"; // String | Filter webhook logs by event (e.g. post.published, message.received)
        String requestId = "requestId_example"; // String | Correlation ID. Returns every log spawned by a single API request
        OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Precise start instant (ISO 8601); narrows within the day range
        OffsetDateTime to = OffsetDateTime.now(); // OffsetDateTime | Precise end instant (ISO 8601)
        Integer statusCode = 56; // Integer | Filter by exact HTTP status code (api_request logs)
        String apiKeyId = "apiKeyId_example"; // String | Filter by the API key that made the request (api_request logs)
        String profileId = "profileId_example"; // String | Filter by profile: every log type carries the profile it belongs to, and an API request log carries the profileId the call named
        Boolean includeReadReceipts = false; // Boolean | Include message.read / message.delivered events (hidden by default for messaging logs)
        try {
            ListLogs200Response result = apiInstance.listLogs(type, status, platform, action, search, days, limit, skip, accountId, event, requestId, from, to, statusCode, apiKeyId, profileId, includeReadReceipts);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling LogsApi#listLogs");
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
| **type** | **String**| Log category to query. Use &#x60;all&#x60; for the unified view across every category, or &#x60;api_request&#x60; for your API request logs (method, path, status, latency).  | [optional] [default to publishing] [enum: all, publishing, connections, webhooks, messaging, workflow_event, api_request] |
| **status** | **String**| Filter by status | [optional] [enum: success, failed, pending, skipped, all] |
| **platform** | **String**| Filter by platform | [optional] [enum: tiktok, instagram, whatsapp, facebook, youtube, linkedin, twitter, threads, pinterest, reddit, bluesky, googlebusiness, googlechat, telegram, snapchat, discord, slack, shopify, wordpress, wix, webflow, webhook, linkedinads, metaads, pinterestads, tiktokads, xads, googleads, openaiads, redditads, microsoftads, dv360ads, sms, phone, rcs, imessage, whopads, applovinads, snapchatads, taboolaads, outbrainads, criteoads, spotifyads, quoraads, nextdoorads, adrollads, klaviyo, attentive, mailchimp, kit, customendpoint, impact, awin, hubspot, salesforce, gohighlevel, googleanalytics, line, wechat, googletagmanager, googlesearchconsole, stripe, paddle, chargebee, revenuecat, campaignmanager360, tradedeskads, tradedeskdsp, appleads, amazonads, google, microsoft, imap, all] |
| **action** | **String**| Filter by action (e.g., post.published, message.sent, message.media_download_failed, account.connected, webhook.delivered) | [optional] |
| **search** | **String**| Free-text search across log fields | [optional] |
| **days** | **Integer**| Number of days to look back (max 90) | [optional] [default to 90] |
| **limit** | **Integer**| Maximum number of logs to return (max 100) | [optional] [default to 50] |
| **skip** | **Integer**| Number of logs to skip (for pagination) | [optional] [default to 0] |
| **accountId** | **String**| Filter by connected account ID | [optional] |
| **event** | **String**| Filter webhook logs by event (e.g. post.published, message.received) | [optional] |
| **requestId** | **String**| Correlation ID. Returns every log spawned by a single API request | [optional] |
| **from** | **OffsetDateTime**| Precise start instant (ISO 8601); narrows within the day range | [optional] |
| **to** | **OffsetDateTime**| Precise end instant (ISO 8601) | [optional] |
| **statusCode** | **Integer**| Filter by exact HTTP status code (api_request logs) | [optional] |
| **apiKeyId** | **String**| Filter by the API key that made the request (api_request logs) | [optional] |
| **profileId** | **String**| Filter by profile: every log type carries the profile it belongs to, and an API request log carries the profileId the call named | [optional] |
| **includeReadReceipts** | **Boolean**| Include message.read / message.delivered events (hidden by default for messaging logs) | [optional] [default to false] |

### Return type

[**ListLogs200Response**](ListLogs200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Logs retrieved successfully |  -  |
| **400** | Invalid filter value. Unknown parameters are ignored on this list; the histogram, facets and export routes reject them. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listLogsWithHttpInfo

> ApiResponse<ListLogs200Response> listLogs listLogsWithHttpInfo(type, status, platform, action, search, days, limit, skip, accountId, event, requestId, from, to, statusCode, apiKeyId, profileId, includeReadReceipts)

List activity logs

Unified logs endpoint. Returns logs for publishing, connections, webhooks, and messaging. Filter by type, platform, status, and time range. Logs are retained for 90 days. Legacy query aliases remain accepted: &#x60;account_id&#x60; for &#x60;accountId&#x60;, &#x60;request_id&#x60; for &#x60;requestId&#x60;, &#x60;status_code&#x60; for &#x60;statusCode&#x60;, &#x60;api_key_id&#x60; for &#x60;apiKeyId&#x60;, and &#x60;include_read_receipts&#x60; for &#x60;includeReadReceipts&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.LogsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        LogsApi apiInstance = new LogsApi(defaultClient);
        String type = "all"; // String | Log category to query. Use `all` for the unified view across every category, or `api_request` for your API request logs (method, path, status, latency). 
        String status = "success"; // String | Filter by status
        String platform = "tiktok"; // String | Filter by platform
        String action = "action_example"; // String | Filter by action (e.g., post.published, message.sent, message.media_download_failed, account.connected, webhook.delivered)
        String search = "search_example"; // String | Free-text search across log fields
        Integer days = 90; // Integer | Number of days to look back (max 90)
        Integer limit = 50; // Integer | Maximum number of logs to return (max 100)
        Integer skip = 0; // Integer | Number of logs to skip (for pagination)
        String accountId = "accountId_example"; // String | Filter by connected account ID
        String event = "event_example"; // String | Filter webhook logs by event (e.g. post.published, message.received)
        String requestId = "requestId_example"; // String | Correlation ID. Returns every log spawned by a single API request
        OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Precise start instant (ISO 8601); narrows within the day range
        OffsetDateTime to = OffsetDateTime.now(); // OffsetDateTime | Precise end instant (ISO 8601)
        Integer statusCode = 56; // Integer | Filter by exact HTTP status code (api_request logs)
        String apiKeyId = "apiKeyId_example"; // String | Filter by the API key that made the request (api_request logs)
        String profileId = "profileId_example"; // String | Filter by profile: every log type carries the profile it belongs to, and an API request log carries the profileId the call named
        Boolean includeReadReceipts = false; // Boolean | Include message.read / message.delivered events (hidden by default for messaging logs)
        try {
            ApiResponse<ListLogs200Response> response = apiInstance.listLogsWithHttpInfo(type, status, platform, action, search, days, limit, skip, accountId, event, requestId, from, to, statusCode, apiKeyId, profileId, includeReadReceipts);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling LogsApi#listLogs");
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
| **type** | **String**| Log category to query. Use &#x60;all&#x60; for the unified view across every category, or &#x60;api_request&#x60; for your API request logs (method, path, status, latency).  | [optional] [default to publishing] [enum: all, publishing, connections, webhooks, messaging, workflow_event, api_request] |
| **status** | **String**| Filter by status | [optional] [enum: success, failed, pending, skipped, all] |
| **platform** | **String**| Filter by platform | [optional] [enum: tiktok, instagram, whatsapp, facebook, youtube, linkedin, twitter, threads, pinterest, reddit, bluesky, googlebusiness, googlechat, telegram, snapchat, discord, slack, shopify, wordpress, wix, webflow, webhook, linkedinads, metaads, pinterestads, tiktokads, xads, googleads, openaiads, redditads, microsoftads, dv360ads, sms, phone, rcs, imessage, whopads, applovinads, snapchatads, taboolaads, outbrainads, criteoads, spotifyads, quoraads, nextdoorads, adrollads, klaviyo, attentive, mailchimp, kit, customendpoint, impact, awin, hubspot, salesforce, gohighlevel, googleanalytics, line, wechat, googletagmanager, googlesearchconsole, stripe, paddle, chargebee, revenuecat, campaignmanager360, tradedeskads, tradedeskdsp, appleads, amazonads, google, microsoft, imap, all] |
| **action** | **String**| Filter by action (e.g., post.published, message.sent, message.media_download_failed, account.connected, webhook.delivered) | [optional] |
| **search** | **String**| Free-text search across log fields | [optional] |
| **days** | **Integer**| Number of days to look back (max 90) | [optional] [default to 90] |
| **limit** | **Integer**| Maximum number of logs to return (max 100) | [optional] [default to 50] |
| **skip** | **Integer**| Number of logs to skip (for pagination) | [optional] [default to 0] |
| **accountId** | **String**| Filter by connected account ID | [optional] |
| **event** | **String**| Filter webhook logs by event (e.g. post.published, message.received) | [optional] |
| **requestId** | **String**| Correlation ID. Returns every log spawned by a single API request | [optional] |
| **from** | **OffsetDateTime**| Precise start instant (ISO 8601); narrows within the day range | [optional] |
| **to** | **OffsetDateTime**| Precise end instant (ISO 8601) | [optional] |
| **statusCode** | **Integer**| Filter by exact HTTP status code (api_request logs) | [optional] |
| **apiKeyId** | **String**| Filter by the API key that made the request (api_request logs) | [optional] |
| **profileId** | **String**| Filter by profile: every log type carries the profile it belongs to, and an API request log carries the profileId the call named | [optional] |
| **includeReadReceipts** | **Boolean**| Include message.read / message.delivered events (hidden by default for messaging logs) | [optional] [default to false] |

### Return type

ApiResponse<[**ListLogs200Response**](ListLogs200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Logs retrieved successfully |  -  |
| **400** | Invalid filter value. Unknown parameters are ignored on this list; the histogram, facets and export routes reject them. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

