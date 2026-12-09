# OAuthServerApi

All URIs are relative to *https://zernio.com/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteOAuthClient**](OAuthServerApi.md#deleteOAuthClient) | **DELETE** /oauth/register/{clientId} | Delete an OAuth client |
| [**deleteOAuthClientWithHttpInfo**](OAuthServerApi.md#deleteOAuthClientWithHttpInfo) | **DELETE** /oauth/register/{clientId} | Delete an OAuth client |
| [**exchangeOAuthToken**](OAuthServerApi.md#exchangeOAuthToken) | **POST** /oauth/token | Exchange a code or refresh token |
| [**exchangeOAuthTokenWithHttpInfo**](OAuthServerApi.md#exchangeOAuthTokenWithHttpInfo) | **POST** /oauth/token | Exchange a code or refresh token |
| [**getOAuthUserInfo**](OAuthServerApi.md#getOAuthUserInfo) | **GET** /oauth/userinfo | Get the signed-in user |
| [**getOAuthUserInfoWithHttpInfo**](OAuthServerApi.md#getOAuthUserInfoWithHttpInfo) | **GET** /oauth/userinfo | Get the signed-in user |
| [**registerOAuthClient**](OAuthServerApi.md#registerOAuthClient) | **POST** /oauth/register | Register an OAuth client |
| [**registerOAuthClientWithHttpInfo**](OAuthServerApi.md#registerOAuthClientWithHttpInfo) | **POST** /oauth/register | Register an OAuth client |
| [**revokeOAuthToken**](OAuthServerApi.md#revokeOAuthToken) | **POST** /oauth/revoke | Revoke a token |
| [**revokeOAuthTokenWithHttpInfo**](OAuthServerApi.md#revokeOAuthTokenWithHttpInfo) | **POST** /oauth/revoke | Revoke a token |



## deleteOAuthClient

> void deleteOAuthClient(clientId)

Delete an OAuth client

Client deletion (RFC 7592). Send the &#x60;registration_access_token&#x60; from the registration response as &#x60;Authorization: Bearer &lt;token&gt;&#x60; to the &#x60;registration_client_uri&#x60;.  Every grant of the client is revoked: its access and refresh tokens stop working at once, its unused codes too, and it leaves every user&#39;s Connected apps. The &#x60;client_id&#x60; stops working.  A client registered before registration access tokens existed has none and cannot be deleted here. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.models.*;
import dev.zernio.api.OAuthServerApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");

        OAuthServerApi apiInstance = new OAuthServerApi(defaultClient);
        String clientId = "clientId_example"; // String | The `client_id`, starting with late_cid_.
        try {
            apiInstance.deleteOAuthClient(clientId);
        } catch (ApiException e) {
            System.err.println("Exception when calling OAuthServerApi#deleteOAuthClient");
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
| **clientId** | **String**| The &#x60;client_id&#x60;, starting with late_cid_. | |

### Return type


null (empty response body)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Deleted. |  -  |
| **401** | &#x60;invalid_request&#x60; without a Bearer token; &#x60;invalid_token&#x60; for a wrong token, an unknown or already deleted client, or one without a registration access token. |  -  |

## deleteOAuthClientWithHttpInfo

> ApiResponse<Void> deleteOAuthClient deleteOAuthClientWithHttpInfo(clientId)

Delete an OAuth client

Client deletion (RFC 7592). Send the &#x60;registration_access_token&#x60; from the registration response as &#x60;Authorization: Bearer &lt;token&gt;&#x60; to the &#x60;registration_client_uri&#x60;.  Every grant of the client is revoked: its access and refresh tokens stop working at once, its unused codes too, and it leaves every user&#39;s Connected apps. The &#x60;client_id&#x60; stops working.  A client registered before registration access tokens existed has none and cannot be deleted here. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.models.*;
import dev.zernio.api.OAuthServerApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");

        OAuthServerApi apiInstance = new OAuthServerApi(defaultClient);
        String clientId = "clientId_example"; // String | The `client_id`, starting with late_cid_.
        try {
            ApiResponse<Void> response = apiInstance.deleteOAuthClientWithHttpInfo(clientId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
        } catch (ApiException e) {
            System.err.println("Exception when calling OAuthServerApi#deleteOAuthClient");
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
| **clientId** | **String**| The &#x60;client_id&#x60;, starting with late_cid_. | |

### Return type


ApiResponse<Void>

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Deleted. |  -  |
| **401** | &#x60;invalid_request&#x60; without a Bearer token; &#x60;invalid_token&#x60; for a wrong token, an unknown or already deleted client, or one without a registration access token. |  -  |


## exchangeOAuthToken

> OAuthTokenResponse exchangeOAuthToken(grantType, clientId, clientSecret, code, redirectUri, codeVerifier, refreshToken, scope, resource)

Exchange a code or refresh token

The token endpoint (RFC 6749). Send &#x60;application/x-www-form-urlencoded&#x60; (a JSON body is also read). Confidential clients authenticate with &#x60;client_secret&#x60; in the body (&#x60;client_secret_post&#x60;) or HTTP Basic (&#x60;client_secret_basic&#x60;); public clients send only &#x60;client_id&#x60;.  - &#x60;authorization_code&#x60;: send &#x60;code&#x60;, the same &#x60;redirect_uri&#x60; as the authorization request, and &#x60;code_verifier&#x60;. A code is single-use and expires after 10 minutes. - &#x60;refresh_token&#x60;: send &#x60;refresh_token&#x60;. Every refresh returns a new refresh token and retires the one you sent. Pass &#x60;scope&#x60; to narrow the new tokens to a subset of the grant. - A retired refresh token keeps working for 60 seconds. The same client sending it again in that time usually gets the same new tokens the first refresh returned (best effort), so concurrent refreshes usually end on one token. - After those 60 seconds it works until its replacement is used, so a lost response does not log the user out. - Refresh token reuse: a retired refresh token sent again after that, once its replacement has been used, answers &#x60;invalid_grant&#x60; with &#x60;Refresh token reused. Use your newest refresh token, or start a new authorization.&#x60; - Only that token is refused: the grant and the current access and refresh tokens keep working.  Responses are sent with &#x60;Cache-Control: no-store&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.models.*;
import dev.zernio.api.OAuthServerApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");

        OAuthServerApi apiInstance = new OAuthServerApi(defaultClient);
        String grantType = "authorization_code"; // String | 
        String clientId = "clientId_example"; // String | 
        String clientSecret = "clientSecret_example"; // String | Confidential clients using client_secret_post.
        String code = "code_example"; // String | authorization_code only.
        String redirectUri = "redirectUri_example"; // String | authorization_code only. Must equal the one sent to /oauth/authorize.
        String codeVerifier = "codeVerifier_example"; // String | authorization_code only. The PKCE verifier whose S256 hash was the code_challenge.
        String refreshToken = "refreshToken_example"; // String | refresh_token only.
        String scope = "scope_example"; // String | refresh_token only. A subset of the granted scope.
        String resource = "resource_example"; // String | Optional RFC 8707 resource indicator. Must match the one sent to /oauth/authorize, if any.
        try {
            OAuthTokenResponse result = apiInstance.exchangeOAuthToken(grantType, clientId, clientSecret, code, redirectUri, codeVerifier, refreshToken, scope, resource);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OAuthServerApi#exchangeOAuthToken");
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
| **grantType** | **String**|  | [enum: authorization_code, refresh_token] |
| **clientId** | **String**|  | |
| **clientSecret** | **String**| Confidential clients using client_secret_post. | [optional] |
| **code** | **String**| authorization_code only. | [optional] |
| **redirectUri** | **String**| authorization_code only. Must equal the one sent to /oauth/authorize. | [optional] |
| **codeVerifier** | **String**| authorization_code only. The PKCE verifier whose S256 hash was the code_challenge. | [optional] |
| **refreshToken** | **String**| refresh_token only. | [optional] |
| **scope** | **String**| refresh_token only. A subset of the granted scope. | [optional] |
| **resource** | **String**| Optional RFC 8707 resource indicator. Must match the one sent to /oauth/authorize, if any. | [optional] |

### Return type

[**OAuthTokenResponse**](OAuthTokenResponse.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: application/x-www-form-urlencoded
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Tokens. |  -  |
| **400** | &#x60;invalid_request&#x60;, &#x60;invalid_grant&#x60; (code used, expired or not this client; redirect_uri mismatch; PKCE verification failed; refresh token revoked, expired or reused), &#x60;invalid_scope&#x60;, &#x60;invalid_target&#x60; or &#x60;unsupported_grant_type&#x60;. |  -  |
| **401** | &#x60;invalid_client&#x60;: wrong or missing client_secret for a confidential client. With HTTP Basic the response carries &#x60;WWW-Authenticate: Basic&#x60;. |  -  |

## exchangeOAuthTokenWithHttpInfo

> ApiResponse<OAuthTokenResponse> exchangeOAuthToken exchangeOAuthTokenWithHttpInfo(grantType, clientId, clientSecret, code, redirectUri, codeVerifier, refreshToken, scope, resource)

Exchange a code or refresh token

The token endpoint (RFC 6749). Send &#x60;application/x-www-form-urlencoded&#x60; (a JSON body is also read). Confidential clients authenticate with &#x60;client_secret&#x60; in the body (&#x60;client_secret_post&#x60;) or HTTP Basic (&#x60;client_secret_basic&#x60;); public clients send only &#x60;client_id&#x60;.  - &#x60;authorization_code&#x60;: send &#x60;code&#x60;, the same &#x60;redirect_uri&#x60; as the authorization request, and &#x60;code_verifier&#x60;. A code is single-use and expires after 10 minutes. - &#x60;refresh_token&#x60;: send &#x60;refresh_token&#x60;. Every refresh returns a new refresh token and retires the one you sent. Pass &#x60;scope&#x60; to narrow the new tokens to a subset of the grant. - A retired refresh token keeps working for 60 seconds. The same client sending it again in that time usually gets the same new tokens the first refresh returned (best effort), so concurrent refreshes usually end on one token. - After those 60 seconds it works until its replacement is used, so a lost response does not log the user out. - Refresh token reuse: a retired refresh token sent again after that, once its replacement has been used, answers &#x60;invalid_grant&#x60; with &#x60;Refresh token reused. Use your newest refresh token, or start a new authorization.&#x60; - Only that token is refused: the grant and the current access and refresh tokens keep working.  Responses are sent with &#x60;Cache-Control: no-store&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.models.*;
import dev.zernio.api.OAuthServerApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");

        OAuthServerApi apiInstance = new OAuthServerApi(defaultClient);
        String grantType = "authorization_code"; // String | 
        String clientId = "clientId_example"; // String | 
        String clientSecret = "clientSecret_example"; // String | Confidential clients using client_secret_post.
        String code = "code_example"; // String | authorization_code only.
        String redirectUri = "redirectUri_example"; // String | authorization_code only. Must equal the one sent to /oauth/authorize.
        String codeVerifier = "codeVerifier_example"; // String | authorization_code only. The PKCE verifier whose S256 hash was the code_challenge.
        String refreshToken = "refreshToken_example"; // String | refresh_token only.
        String scope = "scope_example"; // String | refresh_token only. A subset of the granted scope.
        String resource = "resource_example"; // String | Optional RFC 8707 resource indicator. Must match the one sent to /oauth/authorize, if any.
        try {
            ApiResponse<OAuthTokenResponse> response = apiInstance.exchangeOAuthTokenWithHttpInfo(grantType, clientId, clientSecret, code, redirectUri, codeVerifier, refreshToken, scope, resource);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling OAuthServerApi#exchangeOAuthToken");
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
| **grantType** | **String**|  | [enum: authorization_code, refresh_token] |
| **clientId** | **String**|  | |
| **clientSecret** | **String**| Confidential clients using client_secret_post. | [optional] |
| **code** | **String**| authorization_code only. | [optional] |
| **redirectUri** | **String**| authorization_code only. Must equal the one sent to /oauth/authorize. | [optional] |
| **codeVerifier** | **String**| authorization_code only. The PKCE verifier whose S256 hash was the code_challenge. | [optional] |
| **refreshToken** | **String**| refresh_token only. | [optional] |
| **scope** | **String**| refresh_token only. A subset of the granted scope. | [optional] |
| **resource** | **String**| Optional RFC 8707 resource indicator. Must match the one sent to /oauth/authorize, if any. | [optional] |

### Return type

ApiResponse<[**OAuthTokenResponse**](OAuthTokenResponse.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: application/x-www-form-urlencoded
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Tokens. |  -  |
| **400** | &#x60;invalid_request&#x60;, &#x60;invalid_grant&#x60; (code used, expired or not this client; redirect_uri mismatch; PKCE verification failed; refresh token revoked, expired or reused), &#x60;invalid_scope&#x60;, &#x60;invalid_target&#x60; or &#x60;unsupported_grant_type&#x60;. |  -  |
| **401** | &#x60;invalid_client&#x60;: wrong or missing client_secret for a confidential client. With HTTP Basic the response carries &#x60;WWW-Authenticate: Basic&#x60;. |  -  |


## getOAuthUserInfo

> GetOAuthUserInfo200Response getOAuthUserInfo()

Get the signed-in user

Who authorized the access token (OpenID Connect userinfo claims). Only an OAuth access token is accepted: an API key answers 401. &#x60;email&#x60; and &#x60;email_verified&#x60; need the &#x60;email&#x60; scope; a claim with no value is left out. Also answers POST. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.OAuthServerApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure OAuth2 access token for authorization: oauth2
        OAuth oauth2 = (OAuth) defaultClient.getAuthentication("oauth2");
        oauth2.setAccessToken("YOUR ACCESS TOKEN");

        OAuthServerApi apiInstance = new OAuthServerApi(defaultClient);
        try {
            GetOAuthUserInfo200Response result = apiInstance.getOAuthUserInfo();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OAuthServerApi#getOAuthUserInfo");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**GetOAuthUserInfo200Response**](GetOAuthUserInfo200Response.md)


### Authorization

[oauth2](../README.md#oauth2)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The user. |  -  |
| **401** | &#x60;invalid_token&#x60;: missing, expired or revoked token, or not an OAuth access token. |  -  |

## getOAuthUserInfoWithHttpInfo

> ApiResponse<GetOAuthUserInfo200Response> getOAuthUserInfo getOAuthUserInfoWithHttpInfo()

Get the signed-in user

Who authorized the access token (OpenID Connect userinfo claims). Only an OAuth access token is accepted: an API key answers 401. &#x60;email&#x60; and &#x60;email_verified&#x60; need the &#x60;email&#x60; scope; a claim with no value is left out. Also answers POST. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.OAuthServerApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure OAuth2 access token for authorization: oauth2
        OAuth oauth2 = (OAuth) defaultClient.getAuthentication("oauth2");
        oauth2.setAccessToken("YOUR ACCESS TOKEN");

        OAuthServerApi apiInstance = new OAuthServerApi(defaultClient);
        try {
            ApiResponse<GetOAuthUserInfo200Response> response = apiInstance.getOAuthUserInfoWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling OAuthServerApi#getOAuthUserInfo");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

ApiResponse<[**GetOAuthUserInfo200Response**](GetOAuthUserInfo200Response.md)>


### Authorization

[oauth2](../README.md#oauth2)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The user. |  -  |
| **401** | &#x60;invalid_token&#x60;: missing, expired or revoked token, or not an OAuth access token. |  -  |


## registerOAuthClient

> OAuthClientRegistration registerOAuthClient(registerOAuthClientRequest)

Register an OAuth client

Open dynamic client registration (RFC 7591): no API key and no approval step. Register once per app (or per install for native and MCP clients) and keep the &#x60;client_id&#x60;.  - &#x60;redirect_uris&#x60;: 1 to 10. https URIs, http loopback (&#x60;http://127.0.0.1&#x60;, &#x60;http://[::1]&#x60;, &#x60;http://localhost&#x60;, any port) and private-use app schemes (&#x60;myapp://callback&#x60;) are accepted. No fragments or embedded credentials. At &#x60;/oauth/authorize&#x60; the &#x60;redirect_uri&#x60; must match one exactly, except the port of a loopback URI. - &#x60;token_endpoint_auth_method&#x60;: &#x60;none&#x60; (public client, the default), &#x60;client_secret_post&#x60; or &#x60;client_secret_basic&#x60; (confidential). PKCE is required for every client either way. - &#x60;scope&#x60;: what the client may request, from the scopes of the &#x60;oauth2&#x60; security scheme. Omit it to allow every resource scope (&#x60;email&#x60; must be named). - &#x60;logo_uri&#x60;: shown on the consent screen. Kept only when it is a public https URL on the same registrable domain as every non-loopback redirect URI; otherwise dropped without an error. - The response carries a &#x60;registration_access_token&#x60; and a &#x60;registration_client_uri&#x60;: send &#x60;DELETE&#x60; there with the token to delete the client (RFC 7592). There is no endpoint to update a client: register a new one. - Google Antigravity (public client, every redirect URI on &#x60;antigravity.google&#x60;) registering exactly the metadata of an earlier registration gets a shared client back, the same &#x60;client_id&#x60; every time, without &#x60;registration_access_token&#x60; or &#x60;registration_client_uri&#x60;: nobody can delete a shared client. - Limited to 60 requests a minute and 20 new clients a minute per IP address (an IPv6 address counts by its /64). A registration answered with a shared client creates no client. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.models.*;
import dev.zernio.api.OAuthServerApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");

        OAuthServerApi apiInstance = new OAuthServerApi(defaultClient);
        RegisterOAuthClientRequest registerOAuthClientRequest = new RegisterOAuthClientRequest(); // RegisterOAuthClientRequest | 
        try {
            OAuthClientRegistration result = apiInstance.registerOAuthClient(registerOAuthClientRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OAuthServerApi#registerOAuthClient");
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
| **registerOAuthClientRequest** | [**RegisterOAuthClientRequest**](RegisterOAuthClientRequest.md)|  | |

### Return type

[**OAuthClientRegistration**](OAuthClientRegistration.md)


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Registered. Store &#x60;client_secret&#x60; and &#x60;registration_access_token&#x60; (absent on a shared client) now; they are not shown again. |  -  |
| **400** | &#x60;invalid_client_metadata&#x60; (missing client_name, unknown scope or auth method, body not JSON) or &#x60;invalid_redirect_uri&#x60;. |  -  |
| **429** | More than 60 requests or 20 new clients a minute from this IP address. Wait for &#x60;Retry-After&#x60; seconds, or reuse the &#x60;client_id&#x60; you already have. |  -  |

## registerOAuthClientWithHttpInfo

> ApiResponse<OAuthClientRegistration> registerOAuthClient registerOAuthClientWithHttpInfo(registerOAuthClientRequest)

Register an OAuth client

Open dynamic client registration (RFC 7591): no API key and no approval step. Register once per app (or per install for native and MCP clients) and keep the &#x60;client_id&#x60;.  - &#x60;redirect_uris&#x60;: 1 to 10. https URIs, http loopback (&#x60;http://127.0.0.1&#x60;, &#x60;http://[::1]&#x60;, &#x60;http://localhost&#x60;, any port) and private-use app schemes (&#x60;myapp://callback&#x60;) are accepted. No fragments or embedded credentials. At &#x60;/oauth/authorize&#x60; the &#x60;redirect_uri&#x60; must match one exactly, except the port of a loopback URI. - &#x60;token_endpoint_auth_method&#x60;: &#x60;none&#x60; (public client, the default), &#x60;client_secret_post&#x60; or &#x60;client_secret_basic&#x60; (confidential). PKCE is required for every client either way. - &#x60;scope&#x60;: what the client may request, from the scopes of the &#x60;oauth2&#x60; security scheme. Omit it to allow every resource scope (&#x60;email&#x60; must be named). - &#x60;logo_uri&#x60;: shown on the consent screen. Kept only when it is a public https URL on the same registrable domain as every non-loopback redirect URI; otherwise dropped without an error. - The response carries a &#x60;registration_access_token&#x60; and a &#x60;registration_client_uri&#x60;: send &#x60;DELETE&#x60; there with the token to delete the client (RFC 7592). There is no endpoint to update a client: register a new one. - Google Antigravity (public client, every redirect URI on &#x60;antigravity.google&#x60;) registering exactly the metadata of an earlier registration gets a shared client back, the same &#x60;client_id&#x60; every time, without &#x60;registration_access_token&#x60; or &#x60;registration_client_uri&#x60;: nobody can delete a shared client. - Limited to 60 requests a minute and 20 new clients a minute per IP address (an IPv6 address counts by its /64). A registration answered with a shared client creates no client. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.models.*;
import dev.zernio.api.OAuthServerApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");

        OAuthServerApi apiInstance = new OAuthServerApi(defaultClient);
        RegisterOAuthClientRequest registerOAuthClientRequest = new RegisterOAuthClientRequest(); // RegisterOAuthClientRequest | 
        try {
            ApiResponse<OAuthClientRegistration> response = apiInstance.registerOAuthClientWithHttpInfo(registerOAuthClientRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling OAuthServerApi#registerOAuthClient");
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
| **registerOAuthClientRequest** | [**RegisterOAuthClientRequest**](RegisterOAuthClientRequest.md)|  | |

### Return type

ApiResponse<[**OAuthClientRegistration**](OAuthClientRegistration.md)>


### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Registered. Store &#x60;client_secret&#x60; and &#x60;registration_access_token&#x60; (absent on a shared client) now; they are not shown again. |  -  |
| **400** | &#x60;invalid_client_metadata&#x60; (missing client_name, unknown scope or auth method, body not JSON) or &#x60;invalid_redirect_uri&#x60;. |  -  |
| **429** | More than 60 requests or 20 new clients a minute from this IP address. Wait for &#x60;Retry-After&#x60; seconds, or reuse the &#x60;client_id&#x60; you already have. |  -  |


## revokeOAuthToken

> void revokeOAuthToken(token, clientId, tokenTypeHint, clientSecret)

Revoke a token

Token revocation (RFC 7009). Send a current access token or any refresh token of the authorization, one already retired by a refresh included, as &#x60;token&#x60;, with the same client authentication as the token endpoint.  Revoking either one ends the whole authorization: every access and refresh token of that grant stops working at once, and the app leaves the user&#39;s Connected apps.  Answers 200 with an empty body whether or not the token was live, so a revoked, expired or unknown token tells you nothing. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.models.*;
import dev.zernio.api.OAuthServerApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");

        OAuthServerApi apiInstance = new OAuthServerApi(defaultClient);
        String token = "token_example"; // String | 
        String clientId = "clientId_example"; // String | 
        String tokenTypeHint = "access_token"; // String | Accepted and ignored.
        String clientSecret = "clientSecret_example"; // String | Confidential clients using client_secret_post.
        try {
            apiInstance.revokeOAuthToken(token, clientId, tokenTypeHint, clientSecret);
        } catch (ApiException e) {
            System.err.println("Exception when calling OAuthServerApi#revokeOAuthToken");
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
| **token** | **String**|  | |
| **clientId** | **String**|  | |
| **tokenTypeHint** | **String**| Accepted and ignored. | [optional] [enum: access_token, refresh_token] |
| **clientSecret** | **String**| Confidential clients using client_secret_post. | [optional] |

### Return type


null (empty response body)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: application/x-www-form-urlencoded
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Revoked, or nothing to revoke. |  -  |
| **400** | &#x60;invalid_request&#x60;: &#x60;token&#x60; is missing. |  -  |
| **401** | &#x60;invalid_client&#x60;: unknown client_id or wrong client_secret. |  -  |

## revokeOAuthTokenWithHttpInfo

> ApiResponse<Void> revokeOAuthToken revokeOAuthTokenWithHttpInfo(token, clientId, tokenTypeHint, clientSecret)

Revoke a token

Token revocation (RFC 7009). Send a current access token or any refresh token of the authorization, one already retired by a refresh included, as &#x60;token&#x60;, with the same client authentication as the token endpoint.  Revoking either one ends the whole authorization: every access and refresh token of that grant stops working at once, and the app leaves the user&#39;s Connected apps.  Answers 200 with an empty body whether or not the token was live, so a revoked, expired or unknown token tells you nothing. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.models.*;
import dev.zernio.api.OAuthServerApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");

        OAuthServerApi apiInstance = new OAuthServerApi(defaultClient);
        String token = "token_example"; // String | 
        String clientId = "clientId_example"; // String | 
        String tokenTypeHint = "access_token"; // String | Accepted and ignored.
        String clientSecret = "clientSecret_example"; // String | Confidential clients using client_secret_post.
        try {
            ApiResponse<Void> response = apiInstance.revokeOAuthTokenWithHttpInfo(token, clientId, tokenTypeHint, clientSecret);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
        } catch (ApiException e) {
            System.err.println("Exception when calling OAuthServerApi#revokeOAuthToken");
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
| **token** | **String**|  | |
| **clientId** | **String**|  | |
| **tokenTypeHint** | **String**| Accepted and ignored. | [optional] [enum: access_token, refresh_token] |
| **clientSecret** | **String**| Confidential clients using client_secret_post. | [optional] |

### Return type


ApiResponse<Void>

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: application/x-www-form-urlencoded
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Revoked, or nothing to revoke. |  -  |
| **400** | &#x60;invalid_request&#x60;: &#x60;token&#x60; is missing. |  -  |
| **401** | &#x60;invalid_client&#x60;: unknown client_id or wrong client_secret. |  -  |

