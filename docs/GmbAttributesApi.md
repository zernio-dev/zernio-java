# GmbAttributesApi

All URIs are relative to *https://zernio.com/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getGmbAttributeMetadata**](GmbAttributesApi.md#getGmbAttributeMetadata) | **GET** /v1/accounts/{accountId}/gmb-attribute-metadata | Get attribute metadata |
| [**getGmbAttributeMetadataWithHttpInfo**](GmbAttributesApi.md#getGmbAttributeMetadataWithHttpInfo) | **GET** /v1/accounts/{accountId}/gmb-attribute-metadata | Get attribute metadata |
| [**getGoogleBusinessAttributes**](GmbAttributesApi.md#getGoogleBusinessAttributes) | **GET** /v1/accounts/{accountId}/gmb-attributes | Get attributes |
| [**getGoogleBusinessAttributesWithHttpInfo**](GmbAttributesApi.md#getGoogleBusinessAttributesWithHttpInfo) | **GET** /v1/accounts/{accountId}/gmb-attributes | Get attributes |
| [**updateGoogleBusinessAttributes**](GmbAttributesApi.md#updateGoogleBusinessAttributes) | **PUT** /v1/accounts/{accountId}/gmb-attributes | Update attributes |
| [**updateGoogleBusinessAttributesWithHttpInfo**](GmbAttributesApi.md#updateGoogleBusinessAttributesWithHttpInfo) | **PUT** /v1/accounts/{accountId}/gmb-attributes | Update attributes |



## getGmbAttributeMetadata

> GetGmbAttributeMetadata200Response getGmbAttributeMetadata(accountId, locationId, categoryName, regionCode, languageCode, pageSize, pageToken)

Get attribute metadata

Returns metadata about which Google Business Profile attributes are available for a location or business category. Use this endpoint to discover valid attribute names, value types, and allowed enum values before reading or writing via gmb-attributes.  Two mutually exclusive query modes:  **Location mode**: pass &#x60;locationId&#x60; (or rely on the account&#39;s stored &#x60;selectedLocationId&#x60;). Google returns attributes valid for that specific location.  **Category mode**: pass &#x60;categoryName&#x60; (must start with &#x60;categories/&#x60;) and &#x60;regionCode&#x60;. Google returns attributes valid for that category across the given region. &#x60;languageCode&#x60; is optional in category mode.  Both modes support &#x60;pageSize&#x60; and &#x60;pageToken&#x60; for pagination. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.GmbAttributesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        GmbAttributesApi apiInstance = new GmbAttributesApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String locationId = "locationId_example"; // String | Google Business Profile location ID (e.g. \"6257659026299438786\"). If omitted, uses the account's stored selectedLocationId. Mutually exclusive with categoryName. 
        String categoryName = "categoryName_example"; // String | Category resource name, must start with \"categories/\" (e.g. \"categories/gcid:plumber\"). Required together with regionCode. Mutually exclusive with locationId. 
        String regionCode = "regionCode_example"; // String | BCP-47 region code (e.g. \"US\", \"ES\"). Required when categoryName is provided. 
        String languageCode = "languageCode_example"; // String | BCP-47 language code for display names (e.g. \"en\", \"es\"). Optional when categoryName is provided. Omitted from the Google call when not supplied. 
        Integer pageSize = 56; // Integer | Maximum number of attribute metadata items to return. Google defaults to 200.
        String pageToken = "pageToken_example"; // String | Pagination token from a previous response's nextPageToken field.
        try {
            GetGmbAttributeMetadata200Response result = apiInstance.getGmbAttributeMetadata(accountId, locationId, categoryName, regionCode, languageCode, pageSize, pageToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling GmbAttributesApi#getGmbAttributeMetadata");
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
| **accountId** | **String**|  | |
| **locationId** | **String**| Google Business Profile location ID (e.g. \&quot;6257659026299438786\&quot;). If omitted, uses the account&#39;s stored selectedLocationId. Mutually exclusive with categoryName.  | [optional] |
| **categoryName** | **String**| Category resource name, must start with \&quot;categories/\&quot; (e.g. \&quot;categories/gcid:plumber\&quot;). Required together with regionCode. Mutually exclusive with locationId.  | [optional] |
| **regionCode** | **String**| BCP-47 region code (e.g. \&quot;US\&quot;, \&quot;ES\&quot;). Required when categoryName is provided.  | [optional] |
| **languageCode** | **String**| BCP-47 language code for display names (e.g. \&quot;en\&quot;, \&quot;es\&quot;). Optional when categoryName is provided. Omitted from the Google call when not supplied.  | [optional] |
| **pageSize** | **Integer**| Maximum number of attribute metadata items to return. Google defaults to 200. | [optional] |
| **pageToken** | **String**| Pagination token from a previous response&#39;s nextPageToken field. | [optional] |

### Return type

[**GetGmbAttributeMetadata200Response**](GetGmbAttributeMetadata200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Attribute metadata fetched successfully |  -  |
| **400** | Invalid request (mixed modes, missing required params, wrong platform, or Google returned 4xx) |  -  |
| **401** | Access token is invalid or revoked. Reconnect the Google Business Profile account. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **404** | Account not found.  Code &#x60;account_not_found&#x60;: the account does not exist or is not accessible. |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getGmbAttributeMetadataWithHttpInfo

> ApiResponse<GetGmbAttributeMetadata200Response> getGmbAttributeMetadata getGmbAttributeMetadataWithHttpInfo(accountId, locationId, categoryName, regionCode, languageCode, pageSize, pageToken)

Get attribute metadata

Returns metadata about which Google Business Profile attributes are available for a location or business category. Use this endpoint to discover valid attribute names, value types, and allowed enum values before reading or writing via gmb-attributes.  Two mutually exclusive query modes:  **Location mode**: pass &#x60;locationId&#x60; (or rely on the account&#39;s stored &#x60;selectedLocationId&#x60;). Google returns attributes valid for that specific location.  **Category mode**: pass &#x60;categoryName&#x60; (must start with &#x60;categories/&#x60;) and &#x60;regionCode&#x60;. Google returns attributes valid for that category across the given region. &#x60;languageCode&#x60; is optional in category mode.  Both modes support &#x60;pageSize&#x60; and &#x60;pageToken&#x60; for pagination. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.GmbAttributesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        GmbAttributesApi apiInstance = new GmbAttributesApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String locationId = "locationId_example"; // String | Google Business Profile location ID (e.g. \"6257659026299438786\"). If omitted, uses the account's stored selectedLocationId. Mutually exclusive with categoryName. 
        String categoryName = "categoryName_example"; // String | Category resource name, must start with \"categories/\" (e.g. \"categories/gcid:plumber\"). Required together with regionCode. Mutually exclusive with locationId. 
        String regionCode = "regionCode_example"; // String | BCP-47 region code (e.g. \"US\", \"ES\"). Required when categoryName is provided. 
        String languageCode = "languageCode_example"; // String | BCP-47 language code for display names (e.g. \"en\", \"es\"). Optional when categoryName is provided. Omitted from the Google call when not supplied. 
        Integer pageSize = 56; // Integer | Maximum number of attribute metadata items to return. Google defaults to 200.
        String pageToken = "pageToken_example"; // String | Pagination token from a previous response's nextPageToken field.
        try {
            ApiResponse<GetGmbAttributeMetadata200Response> response = apiInstance.getGmbAttributeMetadataWithHttpInfo(accountId, locationId, categoryName, regionCode, languageCode, pageSize, pageToken);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling GmbAttributesApi#getGmbAttributeMetadata");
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
| **accountId** | **String**|  | |
| **locationId** | **String**| Google Business Profile location ID (e.g. \&quot;6257659026299438786\&quot;). If omitted, uses the account&#39;s stored selectedLocationId. Mutually exclusive with categoryName.  | [optional] |
| **categoryName** | **String**| Category resource name, must start with \&quot;categories/\&quot; (e.g. \&quot;categories/gcid:plumber\&quot;). Required together with regionCode. Mutually exclusive with locationId.  | [optional] |
| **regionCode** | **String**| BCP-47 region code (e.g. \&quot;US\&quot;, \&quot;ES\&quot;). Required when categoryName is provided.  | [optional] |
| **languageCode** | **String**| BCP-47 language code for display names (e.g. \&quot;en\&quot;, \&quot;es\&quot;). Optional when categoryName is provided. Omitted from the Google call when not supplied.  | [optional] |
| **pageSize** | **Integer**| Maximum number of attribute metadata items to return. Google defaults to 200. | [optional] |
| **pageToken** | **String**| Pagination token from a previous response&#39;s nextPageToken field. | [optional] |

### Return type

ApiResponse<[**GetGmbAttributeMetadata200Response**](GetGmbAttributeMetadata200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Attribute metadata fetched successfully |  -  |
| **400** | Invalid request (mixed modes, missing required params, wrong platform, or Google returned 4xx) |  -  |
| **401** | Access token is invalid or revoked. Reconnect the Google Business Profile account. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **404** | Account not found.  Code &#x60;account_not_found&#x60;: the account does not exist or is not accessible. |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getGoogleBusinessAttributes

> GetGoogleBusinessAttributes200Response getGoogleBusinessAttributes(accountId, locationId)

Get attributes

Returns Google Business Profile location attributes (amenities, services, accessibility, payment types). Available attributes vary by business category.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.GmbAttributesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        GmbAttributesApi apiInstance = new GmbAttributesApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String locationId = "locationId_example"; // String | Override which location to query. If omitted, uses the account's selected location. Use GET /gmb-locations to list valid IDs.
        try {
            GetGoogleBusinessAttributes200Response result = apiInstance.getGoogleBusinessAttributes(accountId, locationId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling GmbAttributesApi#getGoogleBusinessAttributes");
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
| **accountId** | **String**|  | |
| **locationId** | **String**| Override which location to query. If omitted, uses the account&#39;s selected location. Use GET /gmb-locations to list valid IDs. | [optional] |

### Return type

[**GetGoogleBusinessAttributes200Response**](GetGoogleBusinessAttributes200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Attributes fetched successfully |  -  |
| **400** | Invalid request |  -  |
| **401** | Unauthorized |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getGoogleBusinessAttributesWithHttpInfo

> ApiResponse<GetGoogleBusinessAttributes200Response> getGoogleBusinessAttributes getGoogleBusinessAttributesWithHttpInfo(accountId, locationId)

Get attributes

Returns Google Business Profile location attributes (amenities, services, accessibility, payment types). Available attributes vary by business category.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.GmbAttributesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        GmbAttributesApi apiInstance = new GmbAttributesApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String locationId = "locationId_example"; // String | Override which location to query. If omitted, uses the account's selected location. Use GET /gmb-locations to list valid IDs.
        try {
            ApiResponse<GetGoogleBusinessAttributes200Response> response = apiInstance.getGoogleBusinessAttributesWithHttpInfo(accountId, locationId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling GmbAttributesApi#getGoogleBusinessAttributes");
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
| **accountId** | **String**|  | |
| **locationId** | **String**| Override which location to query. If omitted, uses the account&#39;s selected location. Use GET /gmb-locations to list valid IDs. | [optional] |

### Return type

ApiResponse<[**GetGoogleBusinessAttributes200Response**](GetGoogleBusinessAttributes200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Attributes fetched successfully |  -  |
| **400** | Invalid request |  -  |
| **401** | Unauthorized |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## updateGoogleBusinessAttributes

> UpdateGoogleBusinessAttributes200Response updateGoogleBusinessAttributes(accountId, updateGoogleBusinessAttributesRequest, locationId)

Update attributes

Updates location attributes (amenities, services, etc.).  The attributeMask specifies which attributes to update (comma-separated). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.GmbAttributesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        GmbAttributesApi apiInstance = new GmbAttributesApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        UpdateGoogleBusinessAttributesRequest updateGoogleBusinessAttributesRequest = new UpdateGoogleBusinessAttributesRequest(); // UpdateGoogleBusinessAttributesRequest | 
        String locationId = "locationId_example"; // String | Override which location to target. If omitted, uses the account's selected location. Use GET /gmb-locations to list valid IDs.
        try {
            UpdateGoogleBusinessAttributes200Response result = apiInstance.updateGoogleBusinessAttributes(accountId, updateGoogleBusinessAttributesRequest, locationId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling GmbAttributesApi#updateGoogleBusinessAttributes");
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
| **accountId** | **String**|  | |
| **updateGoogleBusinessAttributesRequest** | [**UpdateGoogleBusinessAttributesRequest**](UpdateGoogleBusinessAttributesRequest.md)|  | |
| **locationId** | **String**| Override which location to target. If omitted, uses the account&#39;s selected location. Use GET /gmb-locations to list valid IDs. | [optional] |

### Return type

[**UpdateGoogleBusinessAttributes200Response**](UpdateGoogleBusinessAttributes200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Attributes updated successfully |  -  |
| **400** | Invalid request |  -  |
| **401** | Unauthorized |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## updateGoogleBusinessAttributesWithHttpInfo

> ApiResponse<UpdateGoogleBusinessAttributes200Response> updateGoogleBusinessAttributes updateGoogleBusinessAttributesWithHttpInfo(accountId, updateGoogleBusinessAttributesRequest, locationId)

Update attributes

Updates location attributes (amenities, services, etc.).  The attributeMask specifies which attributes to update (comma-separated). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.GmbAttributesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        GmbAttributesApi apiInstance = new GmbAttributesApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        UpdateGoogleBusinessAttributesRequest updateGoogleBusinessAttributesRequest = new UpdateGoogleBusinessAttributesRequest(); // UpdateGoogleBusinessAttributesRequest | 
        String locationId = "locationId_example"; // String | Override which location to target. If omitted, uses the account's selected location. Use GET /gmb-locations to list valid IDs.
        try {
            ApiResponse<UpdateGoogleBusinessAttributes200Response> response = apiInstance.updateGoogleBusinessAttributesWithHttpInfo(accountId, updateGoogleBusinessAttributesRequest, locationId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling GmbAttributesApi#updateGoogleBusinessAttributes");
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
| **accountId** | **String**|  | |
| **updateGoogleBusinessAttributesRequest** | [**UpdateGoogleBusinessAttributesRequest**](UpdateGoogleBusinessAttributesRequest.md)|  | |
| **locationId** | **String**| Override which location to target. If omitted, uses the account&#39;s selected location. Use GET /gmb-locations to list valid IDs. | [optional] |

### Return type

ApiResponse<[**UpdateGoogleBusinessAttributes200Response**](UpdateGoogleBusinessAttributes200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Attributes updated successfully |  -  |
| **400** | Invalid request |  -  |
| **401** | Unauthorized |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

