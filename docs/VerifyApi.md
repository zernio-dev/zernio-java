# VerifyApi

All URIs are relative to *https://zernio.com/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**checkVerification**](VerifyApi.md#checkVerification) | **POST** /v1/verify/verifications/{verificationId}/check | Check a verification code |
| [**checkVerificationWithHttpInfo**](VerifyApi.md#checkVerificationWithHttpInfo) | **POST** /v1/verify/verifications/{verificationId}/check | Check a verification code |
| [**createVerification**](VerifyApi.md#createVerification) | **POST** /v1/verify/verifications | Send a verification code |
| [**createVerificationWithHttpInfo**](VerifyApi.md#createVerificationWithHttpInfo) | **POST** /v1/verify/verifications | Send a verification code |
| [**getVerification**](VerifyApi.md#getVerification) | **GET** /v1/verify/verifications/{verificationId} | Get a verification |
| [**getVerificationWithHttpInfo**](VerifyApi.md#getVerificationWithHttpInfo) | **GET** /v1/verify/verifications/{verificationId} | Get a verification |



## checkVerification

> CheckVerification200Response checkVerification(verificationId, checkVerificationRequest)

Check a verification code

Verify the code the user typed. Wrong, expired, and exhausted codes answer 200 with &#x60;valid: false&#x60; and the settled &#x60;status&#x60;. Only an unknown id is a 404. A correct code consumes the verification (single-use, &#x60;status: approved&#x60;) and fires the &#x60;verification.approved&#x60; webhook; the 5th wrong attempt settles it as &#x60;max_attempts_reached&#x60; and fires &#x60;verification.failed&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.VerifyApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerifyApi apiInstance = new VerifyApi(defaultClient);
        String verificationId = "verificationId_example"; // String | 
        CheckVerificationRequest checkVerificationRequest = new CheckVerificationRequest(); // CheckVerificationRequest | 
        try {
            CheckVerification200Response result = apiInstance.checkVerification(verificationId, checkVerificationRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VerifyApi#checkVerification");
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
| **verificationId** | **String**|  | |
| **checkVerificationRequest** | [**CheckVerificationRequest**](CheckVerificationRequest.md)|  | |

### Return type

[**CheckVerification200Response**](CheckVerification200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Check result: the verification plus &#x60;valid&#x60;. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | Verification not found (or already reaped). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## checkVerificationWithHttpInfo

> ApiResponse<CheckVerification200Response> checkVerification checkVerificationWithHttpInfo(verificationId, checkVerificationRequest)

Check a verification code

Verify the code the user typed. Wrong, expired, and exhausted codes answer 200 with &#x60;valid: false&#x60; and the settled &#x60;status&#x60;. Only an unknown id is a 404. A correct code consumes the verification (single-use, &#x60;status: approved&#x60;) and fires the &#x60;verification.approved&#x60; webhook; the 5th wrong attempt settles it as &#x60;max_attempts_reached&#x60; and fires &#x60;verification.failed&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.VerifyApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerifyApi apiInstance = new VerifyApi(defaultClient);
        String verificationId = "verificationId_example"; // String | 
        CheckVerificationRequest checkVerificationRequest = new CheckVerificationRequest(); // CheckVerificationRequest | 
        try {
            ApiResponse<CheckVerification200Response> response = apiInstance.checkVerificationWithHttpInfo(verificationId, checkVerificationRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling VerifyApi#checkVerification");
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
| **verificationId** | **String**|  | |
| **checkVerificationRequest** | [**CheckVerificationRequest**](CheckVerificationRequest.md)|  | |

### Return type

ApiResponse<[**CheckVerification200Response**](CheckVerification200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Check result: the verification plus &#x60;valid&#x60;. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | Verification not found (or already reaped). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## createVerification

> Verification createVerification(createVerificationRequest)

Send a verification code

Generate a one-time code, deliver it to the recipient, and store only its hash. Check the user-typed code with POST /v1/verify/verifications/{verificationId}/check.  ### Resends  Re-POSTing for the same (channel, to) while a verification is active RESENDS a fresh code on the existing verification (200 with &#x60;resend: true&#x60;) instead of creating a new one.  Resends are limited to one per 60 seconds (429 with &#x60;retryAfterSeconds&#x60; inside the cooldown). The stored brandName/codeLength/ttlMinutes win on a resend.  ### Channels  Codes deliver from a number on your account (&#x60;from&#x60; optional when you own exactly one number on the channel), always with a fixed template.  - &#x60;sms&#x60;: from an SMS-enabled number. Each accepted send bills one verification fee plus the standard message rate. - &#x60;whatsapp&#x60;: from a connected WhatsApp number, as a Meta AUTHENTICATION template with a copy-code button. Each accepted send bills one verification fee; Meta bills its authentication rate to your WhatsApp Business Account.  ### WhatsApp template  The first WhatsApp verification on a WhatsApp Business Account creates the &#x60;zernio_verify_code&#x60; template there. It answers 422 &#x60;template_pending&#x60; until Meta approves it (usually minutes; retry after &#x60;retryAfterSeconds&#x60;).  Meta fixes the message text, so &#x60;brandName&#x60; is not shown and the code&#39;s validity is not stated in the message (&#x60;ttlMinutes&#x60; is still enforced). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.VerifyApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerifyApi apiInstance = new VerifyApi(defaultClient);
        CreateVerificationRequest createVerificationRequest = new CreateVerificationRequest(); // CreateVerificationRequest | 
        try {
            Verification result = apiInstance.createVerification(createVerificationRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VerifyApi#createVerification");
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
| **createVerificationRequest** | [**CreateVerificationRequest**](CreateVerificationRequest.md)|  | |

### Return type

[**Verification**](Verification.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **402** | Balance billing only. The balance is at or below $0 and auto top-up could not lift it, so new pay-per-use is refused.  - &#x60;insufficient_balance&#x60;: the balance is empty, or it cannot hold an order&#39;s fees billed later plus those still owed by orders awaiting approval, while auto top-up cannot refill it (off, no card, or past its monthly limit). - The message says how much to add; &#x60;required_cents&#x60; is what the balance must hold. Later fees: a number&#39;s first month, an RCS agent&#39;s fees up to launch, an iMessage sender&#39;s or caller identity&#39;s first month, 10DLC fees. - &#x60;usage_limit_reached&#x60;: the monthly limit kept it there. - On a call start, &#x60;insufficient_balance&#x60; also means the balance, plus what auto top-up can still add this month, cannot fund one minute of the call; &#x60;required_cents&#x60; is what the balance must hold.  &#x60;funding_url&#x60; opens Billing with the Add funds drawer (the add-card drawer first when there is no card). Inbound traffic and connected calls are never refused.  |  -  |
| **201** | Verification created and the code sent. |  -  |
| **200** | Active verification found: a fresh code was resent (&#x60;resend: true&#x60;). |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Verifications require usage-based billing. |  -  |
| **404** | The &#39;from&#39; number is not an SMS-enabled (sms) or connected WhatsApp (whatsapp) number on this account. |  -  |
| **409** | The recipient has opted out of messages from your number. |  -  |
| **422** | No number on your account for the channel (code linked_account_required), or, on whatsapp, the verification template is still in Meta review (code template_pending, retry after &#x60;retryAfterSeconds&#x60;) or was rejected, paused or disabled by Meta (code template_rejected, &#x60;details.status&#x60; and &#x60;details.reason&#x60; say why), or the WhatsApp number needs reconnection (code invalid_resource_state). |  -  |
| **429** | Resend cooldown or a send cap was hit; &#x60;retryAfterSeconds&#x60; says when to retry.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## createVerificationWithHttpInfo

> ApiResponse<Verification> createVerification createVerificationWithHttpInfo(createVerificationRequest)

Send a verification code

Generate a one-time code, deliver it to the recipient, and store only its hash. Check the user-typed code with POST /v1/verify/verifications/{verificationId}/check.  ### Resends  Re-POSTing for the same (channel, to) while a verification is active RESENDS a fresh code on the existing verification (200 with &#x60;resend: true&#x60;) instead of creating a new one.  Resends are limited to one per 60 seconds (429 with &#x60;retryAfterSeconds&#x60; inside the cooldown). The stored brandName/codeLength/ttlMinutes win on a resend.  ### Channels  Codes deliver from a number on your account (&#x60;from&#x60; optional when you own exactly one number on the channel), always with a fixed template.  - &#x60;sms&#x60;: from an SMS-enabled number. Each accepted send bills one verification fee plus the standard message rate. - &#x60;whatsapp&#x60;: from a connected WhatsApp number, as a Meta AUTHENTICATION template with a copy-code button. Each accepted send bills one verification fee; Meta bills its authentication rate to your WhatsApp Business Account.  ### WhatsApp template  The first WhatsApp verification on a WhatsApp Business Account creates the &#x60;zernio_verify_code&#x60; template there. It answers 422 &#x60;template_pending&#x60; until Meta approves it (usually minutes; retry after &#x60;retryAfterSeconds&#x60;).  Meta fixes the message text, so &#x60;brandName&#x60; is not shown and the code&#39;s validity is not stated in the message (&#x60;ttlMinutes&#x60; is still enforced). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.VerifyApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerifyApi apiInstance = new VerifyApi(defaultClient);
        CreateVerificationRequest createVerificationRequest = new CreateVerificationRequest(); // CreateVerificationRequest | 
        try {
            ApiResponse<Verification> response = apiInstance.createVerificationWithHttpInfo(createVerificationRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling VerifyApi#createVerification");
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
| **createVerificationRequest** | [**CreateVerificationRequest**](CreateVerificationRequest.md)|  | |

### Return type

ApiResponse<[**Verification**](Verification.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **402** | Balance billing only. The balance is at or below $0 and auto top-up could not lift it, so new pay-per-use is refused.  - &#x60;insufficient_balance&#x60;: the balance is empty, or it cannot hold an order&#39;s fees billed later plus those still owed by orders awaiting approval, while auto top-up cannot refill it (off, no card, or past its monthly limit). - The message says how much to add; &#x60;required_cents&#x60; is what the balance must hold. Later fees: a number&#39;s first month, an RCS agent&#39;s fees up to launch, an iMessage sender&#39;s or caller identity&#39;s first month, 10DLC fees. - &#x60;usage_limit_reached&#x60;: the monthly limit kept it there. - On a call start, &#x60;insufficient_balance&#x60; also means the balance, plus what auto top-up can still add this month, cannot fund one minute of the call; &#x60;required_cents&#x60; is what the balance must hold.  &#x60;funding_url&#x60; opens Billing with the Add funds drawer (the add-card drawer first when there is no card). Inbound traffic and connected calls are never refused.  |  -  |
| **201** | Verification created and the code sent. |  -  |
| **200** | Active verification found: a fresh code was resent (&#x60;resend: true&#x60;). |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Verifications require usage-based billing. |  -  |
| **404** | The &#39;from&#39; number is not an SMS-enabled (sms) or connected WhatsApp (whatsapp) number on this account. |  -  |
| **409** | The recipient has opted out of messages from your number. |  -  |
| **422** | No number on your account for the channel (code linked_account_required), or, on whatsapp, the verification template is still in Meta review (code template_pending, retry after &#x60;retryAfterSeconds&#x60;) or was rejected, paused or disabled by Meta (code template_rejected, &#x60;details.status&#x60; and &#x60;details.reason&#x60; say why), or the WhatsApp number needs reconnection (code invalid_resource_state). |  -  |
| **429** | Resend cooldown or a send cap was hit; &#x60;retryAfterSeconds&#x60; says when to retry.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## getVerification

> Verification getVerification(verificationId)

Get a verification

Current state of a verification. &#x60;status&#x60; is effective (a pending code past its expiry reads as &#x60;expired&#x60;). Verification records are deleted 24 hours after creation, after which this returns 404. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.VerifyApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerifyApi apiInstance = new VerifyApi(defaultClient);
        String verificationId = "verificationId_example"; // String | 
        try {
            Verification result = apiInstance.getVerification(verificationId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VerifyApi#getVerification");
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
| **verificationId** | **String**|  | |

### Return type

[**Verification**](Verification.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The verification. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | Verification not found (or already reaped). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getVerificationWithHttpInfo

> ApiResponse<Verification> getVerification getVerificationWithHttpInfo(verificationId)

Get a verification

Current state of a verification. &#x60;status&#x60; is effective (a pending code past its expiry reads as &#x60;expired&#x60;). Verification records are deleted 24 hours after creation, after which this returns 404. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.VerifyApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerifyApi apiInstance = new VerifyApi(defaultClient);
        String verificationId = "verificationId_example"; // String | 
        try {
            ApiResponse<Verification> response = apiInstance.getVerificationWithHttpInfo(verificationId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling VerifyApi#getVerification");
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
| **verificationId** | **String**|  | |

### Return type

ApiResponse<[**Verification**](Verification.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The verification. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | Verification not found (or already reaped). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

