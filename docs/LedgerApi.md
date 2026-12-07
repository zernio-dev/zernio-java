# LedgerApi

All URIs are relative to *https://zernio.com/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getLedgerBalances**](LedgerApi.md#getLedgerBalances) | **GET** /v1/ledger/balances | Get ledger balances |
| [**getLedgerBalancesWithHttpInfo**](LedgerApi.md#getLedgerBalancesWithHttpInfo) | **GET** /v1/ledger/balances | Get ledger balances |
| [**listLedgerEntries**](LedgerApi.md#listLedgerEntries) | **GET** /v1/ledger/entries | List ledger entries |
| [**listLedgerEntriesWithHttpInfo**](LedgerApi.md#listLedgerEntriesWithHttpInfo) | **GET** /v1/ledger/entries | List ledger entries |



## getLedgerBalances

> GetLedgerBalances200Response getLedgerBalances(scopeType, scopeId, currency)

Get ledger balances

Returns the balance of each bucket (for example accruing, owed, payable) for one ledger scope.  These return an empty balances object:  - A scope owned by another team. - For a profile-scoped key (or a member limited to some profiles), any scope other than &#x60;campaign&#x60; and &#x60;participant&#x60; scopes of campaigns under its profiles. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.LedgerApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        LedgerApi apiInstance = new LedgerApi(defaultClient);
        String scopeType = "scopeType_example"; // String | Scope type, for example participant or campaign.
        String scopeId = "scopeId_example"; // String | Scope identifier.
        String currency = "usd"; // String | Lowercase ISO 4217 currency code.
        try {
            GetLedgerBalances200Response result = apiInstance.getLedgerBalances(scopeType, scopeId, currency);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling LedgerApi#getLedgerBalances");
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
| **scopeType** | **String**| Scope type, for example participant or campaign. | |
| **scopeId** | **String**| Scope identifier. | |
| **currency** | **String**| Lowercase ISO 4217 currency code. | [optional] [default to usd] |

### Return type

[**GetLedgerBalances200Response**](GetLedgerBalances200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Balances per bucket in cents |  -  |
| **400** | Invalid request |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getLedgerBalancesWithHttpInfo

> ApiResponse<GetLedgerBalances200Response> getLedgerBalances getLedgerBalancesWithHttpInfo(scopeType, scopeId, currency)

Get ledger balances

Returns the balance of each bucket (for example accruing, owed, payable) for one ledger scope.  These return an empty balances object:  - A scope owned by another team. - For a profile-scoped key (or a member limited to some profiles), any scope other than &#x60;campaign&#x60; and &#x60;participant&#x60; scopes of campaigns under its profiles. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.LedgerApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        LedgerApi apiInstance = new LedgerApi(defaultClient);
        String scopeType = "scopeType_example"; // String | Scope type, for example participant or campaign.
        String scopeId = "scopeId_example"; // String | Scope identifier.
        String currency = "usd"; // String | Lowercase ISO 4217 currency code.
        try {
            ApiResponse<GetLedgerBalances200Response> response = apiInstance.getLedgerBalancesWithHttpInfo(scopeType, scopeId, currency);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling LedgerApi#getLedgerBalances");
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
| **scopeType** | **String**| Scope type, for example participant or campaign. | |
| **scopeId** | **String**| Scope identifier. | |
| **currency** | **String**| Lowercase ISO 4217 currency code. | [optional] [default to usd] |

### Return type

ApiResponse<[**GetLedgerBalances200Response**](GetLedgerBalances200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Balances per bucket in cents |  -  |
| **400** | Invalid request |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## listLedgerEntries

> ListLedgerEntries200Response listLedgerEntries(scopeType, scopeId, kind, referenceType, referenceId, limit, skip)

List ledger entries

Lists ledger entries for your team, newest first.  ### Filters  - scope (matches either side of the entry) - kind - the reference that caused the entry  ### Profile-scoped access  A profile-scoped key (or a member limited to some profiles) only sees entries of campaigns under its profiles and of their participants. Operator and platform scopes stay hidden from it. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.LedgerApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        LedgerApi apiInstance = new LedgerApi(defaultClient);
        String scopeType = "scopeType_example"; // String | 
        String scopeId = "scopeId_example"; // String | 
        String kind = "accrual"; // String | 
        String referenceType = "referenceType_example"; // String | 
        String referenceId = "referenceId_example"; // String | 
        Integer limit = 50; // Integer | 
        Integer skip = 0; // Integer | 
        try {
            ListLedgerEntries200Response result = apiInstance.listLedgerEntries(scopeType, scopeId, kind, referenceType, referenceId, limit, skip);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling LedgerApi#listLedgerEntries");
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
| **scopeType** | **String**|  | [optional] |
| **scopeId** | **String**|  | [optional] |
| **kind** | **String**|  | [optional] [enum: accrual, approval, hold_release, adjustment, settling, settlement, reversal, topup, transfer, fee, usage, grant] |
| **referenceType** | **String**|  | [optional] |
| **referenceId** | **String**|  | [optional] |
| **limit** | **Integer**|  | [optional] [default to 50] |
| **skip** | **Integer**|  | [optional] [default to 0] |

### Return type

[**ListLedgerEntries200Response**](ListLedgerEntries200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Ledger entries |  -  |
| **400** | Invalid request |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listLedgerEntriesWithHttpInfo

> ApiResponse<ListLedgerEntries200Response> listLedgerEntries listLedgerEntriesWithHttpInfo(scopeType, scopeId, kind, referenceType, referenceId, limit, skip)

List ledger entries

Lists ledger entries for your team, newest first.  ### Filters  - scope (matches either side of the entry) - kind - the reference that caused the entry  ### Profile-scoped access  A profile-scoped key (or a member limited to some profiles) only sees entries of campaigns under its profiles and of their participants. Operator and platform scopes stay hidden from it. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.LedgerApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        LedgerApi apiInstance = new LedgerApi(defaultClient);
        String scopeType = "scopeType_example"; // String | 
        String scopeId = "scopeId_example"; // String | 
        String kind = "accrual"; // String | 
        String referenceType = "referenceType_example"; // String | 
        String referenceId = "referenceId_example"; // String | 
        Integer limit = 50; // Integer | 
        Integer skip = 0; // Integer | 
        try {
            ApiResponse<ListLedgerEntries200Response> response = apiInstance.listLedgerEntriesWithHttpInfo(scopeType, scopeId, kind, referenceType, referenceId, limit, skip);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling LedgerApi#listLedgerEntries");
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
| **scopeType** | **String**|  | [optional] |
| **scopeId** | **String**|  | [optional] |
| **kind** | **String**|  | [optional] [enum: accrual, approval, hold_release, adjustment, settling, settlement, reversal, topup, transfer, fee, usage, grant] |
| **referenceType** | **String**|  | [optional] |
| **referenceId** | **String**|  | [optional] |
| **limit** | **Integer**|  | [optional] [default to 50] |
| **skip** | **Integer**|  | [optional] [default to 0] |

### Return type

ApiResponse<[**ListLedgerEntries200Response**](ListLedgerEntries200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Ledger entries |  -  |
| **400** | Invalid request |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

