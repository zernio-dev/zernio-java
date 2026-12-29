# PostsApi

All URIs are relative to *https://zernio.com/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**bulkDeletePosts**](PostsApi.md#bulkDeletePosts) | **DELETE** /v1/posts/bulk-delete | Delete posts in bulk |
| [**bulkDeletePostsWithHttpInfo**](PostsApi.md#bulkDeletePostsWithHttpInfo) | **DELETE** /v1/posts/bulk-delete | Delete posts in bulk |
| [**bulkUploadPosts**](PostsApi.md#bulkUploadPosts) | **POST** /v1/posts/bulk-upload | Bulk upload from CSV |
| [**bulkUploadPostsWithHttpInfo**](PostsApi.md#bulkUploadPostsWithHttpInfo) | **POST** /v1/posts/bulk-upload | Bulk upload from CSV |
| [**createPost**](PostsApi.md#createPost) | **POST** /v1/posts | Create post |
| [**createPostWithHttpInfo**](PostsApi.md#createPostWithHttpInfo) | **POST** /v1/posts | Create post |
| [**deletePost**](PostsApi.md#deletePost) | **DELETE** /v1/posts/{postId} | Delete post |
| [**deletePostWithHttpInfo**](PostsApi.md#deletePostWithHttpInfo) | **DELETE** /v1/posts/{postId} | Delete post |
| [**editPost**](PostsApi.md#editPost) | **POST** /v1/posts/{postId}/edit | Edit published post |
| [**editPostWithHttpInfo**](PostsApi.md#editPostWithHttpInfo) | **POST** /v1/posts/{postId}/edit | Edit published post |
| [**getPost**](PostsApi.md#getPost) | **GET** /v1/posts/{postId} | Get post |
| [**getPostWithHttpInfo**](PostsApi.md#getPostWithHttpInfo) | **GET** /v1/posts/{postId} | Get post |
| [**hidePost**](PostsApi.md#hidePost) | **POST** /v1/posts/{postId}/hide | Hide post |
| [**hidePostWithHttpInfo**](PostsApi.md#hidePostWithHttpInfo) | **POST** /v1/posts/{postId}/hide | Hide post |
| [**listPosts**](PostsApi.md#listPosts) | **GET** /v1/posts | List posts |
| [**listPostsWithHttpInfo**](PostsApi.md#listPostsWithHttpInfo) | **GET** /v1/posts | List posts |
| [**pinPost**](PostsApi.md#pinPost) | **POST** /v1/posts/{postId}/pin | Pin post |
| [**pinPostWithHttpInfo**](PostsApi.md#pinPostWithHttpInfo) | **POST** /v1/posts/{postId}/pin | Pin post |
| [**retryPost**](PostsApi.md#retryPost) | **POST** /v1/posts/{postId}/retry | Retry failed post |
| [**retryPostWithHttpInfo**](PostsApi.md#retryPostWithHttpInfo) | **POST** /v1/posts/{postId}/retry | Retry failed post |
| [**reviewPost**](PostsApi.md#reviewPost) | **POST** /v1/posts/{postId}/review | Approve or reject a post |
| [**reviewPostWithHttpInfo**](PostsApi.md#reviewPostWithHttpInfo) | **POST** /v1/posts/{postId}/review | Approve or reject a post |
| [**setPostCommentsEnabled**](PostsApi.md#setPostCommentsEnabled) | **POST** /v1/posts/{postId}/comments-enabled | Turn comments on or off |
| [**setPostCommentsEnabledWithHttpInfo**](PostsApi.md#setPostCommentsEnabledWithHttpInfo) | **POST** /v1/posts/{postId}/comments-enabled | Turn comments on or off |
| [**unpinPost**](PostsApi.md#unpinPost) | **POST** /v1/posts/{postId}/unpin | Unpin post |
| [**unpinPostWithHttpInfo**](PostsApi.md#unpinPostWithHttpInfo) | **POST** /v1/posts/{postId}/unpin | Unpin post |
| [**unpublishPost**](PostsApi.md#unpublishPost) | **POST** /v1/posts/{postId}/unpublish | Unpublish post |
| [**unpublishPostWithHttpInfo**](PostsApi.md#unpublishPostWithHttpInfo) | **POST** /v1/posts/{postId}/unpublish | Unpublish post |
| [**updatePost**](PostsApi.md#updatePost) | **PUT** /v1/posts/{postId} | Update post |
| [**updatePostWithHttpInfo**](PostsApi.md#updatePostWithHttpInfo) | **PUT** /v1/posts/{postId} | Update post |
| [**updatePostMetadata**](PostsApi.md#updatePostMetadata) | **POST** /v1/posts/{postId}/update-metadata | Update post metadata |
| [**updatePostMetadataWithHttpInfo**](PostsApi.md#updatePostMetadataWithHttpInfo) | **POST** /v1/posts/{postId}/update-metadata | Update post metadata |



## bulkDeletePosts

> BulkDeletePosts200Response bulkDeletePosts(bulkDeletePostsRequest)

Delete posts in bulk

Deletes several posts in one call, chosen by ID or by filter.  - &#x60;postIds&#x60;: up to 100 post IDs. - &#x60;filters&#x60;: the same filters as &#x60;GET /v1/posts&#x60; (&#x60;status&#x60;, &#x60;platform&#x60;, &#x60;profileId&#x60;, &#x60;createdBy&#x60;, &#x60;dateFrom&#x60;, &#x60;dateTo&#x60;, &#x60;timezone&#x60;). Up to 500 matching posts are deleted per call; call again until the answer&#39;s counts are 0. Hidden posts are not matched.  When both are sent, &#x60;filters&#x60; wins.  Posts in any status other than &#x60;published&#x60; are deleted, with the same refunds and side effects as &#x60;DELETE /v1/posts/{postId}&#x60;. Published posts are not deleted: they are hidden from your post list (as &#x60;POST /v1/posts/{postId}/hide&#x60; does) and stay live on the platforms. Use &#x60;POST /v1/posts/{postId}/unpublish&#x60; to remove them from a platform.  The call is all or nothing on access: when any matched post is outside what the caller may delete, nothing is deleted and the answer is 400 with the IDs sorted into &#x60;unauthorizedPosts&#x60;, &#x60;publishedPosts&#x60; and &#x60;validPosts&#x60;. A profile-scoped API key must reach every account of every matched post. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        BulkDeletePostsRequest bulkDeletePostsRequest = new BulkDeletePostsRequest(); // BulkDeletePostsRequest | 
        try {
            BulkDeletePosts200Response result = apiInstance.bulkDeletePosts(bulkDeletePostsRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#bulkDeletePosts");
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
| **bulkDeletePostsRequest** | [**BulkDeletePostsRequest**](BulkDeletePostsRequest.md)|  | |

### Return type

[**BulkDeletePosts200Response**](BulkDeletePosts200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The posts were deleted or hidden. |  -  |
| **400** | Neither &#x60;postIds&#x60; nor &#x60;filters&#x60; was sent, more than 100 &#x60;postIds&#x60;, an invalid ID or date, or (with &#x60;unauthorizedPosts&#x60;) at least one matched post the caller may not delete, in which case nothing was deleted.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | A profile-scoped API key does not reach every account of the matched posts.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | No post matched (&#x60;post_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## bulkDeletePostsWithHttpInfo

> ApiResponse<BulkDeletePosts200Response> bulkDeletePosts bulkDeletePostsWithHttpInfo(bulkDeletePostsRequest)

Delete posts in bulk

Deletes several posts in one call, chosen by ID or by filter.  - &#x60;postIds&#x60;: up to 100 post IDs. - &#x60;filters&#x60;: the same filters as &#x60;GET /v1/posts&#x60; (&#x60;status&#x60;, &#x60;platform&#x60;, &#x60;profileId&#x60;, &#x60;createdBy&#x60;, &#x60;dateFrom&#x60;, &#x60;dateTo&#x60;, &#x60;timezone&#x60;). Up to 500 matching posts are deleted per call; call again until the answer&#39;s counts are 0. Hidden posts are not matched.  When both are sent, &#x60;filters&#x60; wins.  Posts in any status other than &#x60;published&#x60; are deleted, with the same refunds and side effects as &#x60;DELETE /v1/posts/{postId}&#x60;. Published posts are not deleted: they are hidden from your post list (as &#x60;POST /v1/posts/{postId}/hide&#x60; does) and stay live on the platforms. Use &#x60;POST /v1/posts/{postId}/unpublish&#x60; to remove them from a platform.  The call is all or nothing on access: when any matched post is outside what the caller may delete, nothing is deleted and the answer is 400 with the IDs sorted into &#x60;unauthorizedPosts&#x60;, &#x60;publishedPosts&#x60; and &#x60;validPosts&#x60;. A profile-scoped API key must reach every account of every matched post. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        BulkDeletePostsRequest bulkDeletePostsRequest = new BulkDeletePostsRequest(); // BulkDeletePostsRequest | 
        try {
            ApiResponse<BulkDeletePosts200Response> response = apiInstance.bulkDeletePostsWithHttpInfo(bulkDeletePostsRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#bulkDeletePosts");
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
| **bulkDeletePostsRequest** | [**BulkDeletePostsRequest**](BulkDeletePostsRequest.md)|  | |

### Return type

ApiResponse<[**BulkDeletePosts200Response**](BulkDeletePosts200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The posts were deleted or hidden. |  -  |
| **400** | Neither &#x60;postIds&#x60; nor &#x60;filters&#x60; was sent, more than 100 &#x60;postIds&#x60;, an invalid ID or date, or (with &#x60;unauthorizedPosts&#x60;) at least one matched post the caller may not delete, in which case nothing was deleted.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | A profile-scoped API key does not reach every account of the matched posts.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | No post matched (&#x60;post_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## bulkUploadPosts

> BulkUploadResult bulkUploadPosts(dryRun, _file)

Bulk upload from CSV

Create multiple posts by uploading a CSV file. Use dryRun&#x3D;true to validate without creating posts.  ### Required columns  - &#x60;platforms&#x60;, &#x60;profiles&#x60;, and a schedule: one of &#x60;schedule_time&#x60;, a &#x60;schedule_time_&lt;platform&gt;&#x60; override, &#x60;publish_now&#x3D;true&#x60;, &#x60;use_queue&#x3D;true&#x60;, or &#x60;is_draft&#x3D;true&#x60;. - Content: at least one of &#x60;post_content&#x60;, &#x60;title&#x60;, or &#x60;media_urls&#x60;.  ### Aliases  A handful of columns accept the JSON field name from POST /v1/posts, since integrators infer the CSV shape from that endpoint&#39;s body. When both are present the real CSV column wins, unless it is blank for that row, in which case the alias value is used.  - &#x60;content&#x60; aliases &#x60;post_content&#x60; - &#x60;timezone&#x60; aliases &#x60;tz&#x60; - &#x60;scheduledFor&#x60; aliases &#x60;schedule_time&#x60; - &#x60;mediaUrls&#x60; aliases &#x60;media_urls&#x60;  ### Per-platform overrides  Three dynamic column prefixes, one column per platform (e.g. &#x60;schedule_time_instagram&#x60;, &#x60;custom_content_tiktok&#x60;, &#x60;custom_media_youtube&#x60;):  - &#x60;schedule_time_&lt;platform&gt;&#x60; - &#x60;custom_content_&lt;platform&gt;&#x60; - &#x60;custom_media_&lt;platform&gt;&#x60;  ### Other columns and warnings  - Any other column is not read. It does not error, but it is reported in the response&#39;s &#x60;warnings&#x60; array as &#x60;unknown_columns:&lt;a,b,c&gt;&#x60; (see BulkUploadResult), so a misnamed or unsupported column is never silently dropped. - The &#x60;hashtags&#x60; and &#x60;mentions&#x60; columns are stored on the post but not added to the caption. Put them in &#x60;post_content&#x60; (or a &#x60;custom_content_&lt;platform&gt;&#x60; column). A filled column adds &#x60;not_added_to_caption:&lt;columns&gt;&#x60; to &#x60;warnings&#x60;. - Facebook takes one video per post. Rows whose Facebook post has several videos publish the first one, and are listed in &#x60;warnings&#x60; as &#x60;facebook_first_video_only:&lt;rows&gt;&#x60;. A Facebook Story takes one photo or video: rows with more are listed as &#x60;facebook_story_first_item_only:&lt;rows&gt;&#x60;.  ### Timezone  &#x60;tz&#x60; sets the zone &#x60;schedule_time&#x60; is read in. A row without &#x60;tz&#x60; uses its profile&#39;s &#x60;timezone&#x60; (when all its target profiles share one), else UTC.  ### Row limits  - 5000 rows is a hard cap that returns 400 above it. - 500 rows is only an advisory threshold: it adds &#x60;rows_exceed_advisory_limit:500&#x60; to &#x60;warnings&#x60; and the request still processes.  ### Example  Header + one data row:  &#x60;&#x60;&#x60; post_content,platforms,profiles,schedule_time,tz \&quot;Hello world\&quot;,instagram,MyProfile,2026-09-01 10:00,America/New_York &#x60;&#x60;&#x60; 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        Boolean dryRun = false; // Boolean | 
        File _file = new File("/path/to/file"); // File | 
        try {
            BulkUploadResult result = apiInstance.bulkUploadPosts(dryRun, _file);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#bulkUploadPosts");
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
| **dryRun** | **Boolean**|  | [optional] [default to false] |
| **_file** | **File**|  | [optional] |

### Return type

[**BulkUploadResult**](BulkUploadResult.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: multipart/form-data
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Bulk upload results. Returned when every row succeeded (or every row failed). A mix of successes and failures returns &#x60;207&#x60; instead, with the same body shape.  |  -  |
| **207** | Partial success: some rows were created and some failed. Body is identical in shape to the &#x60;200&#x60; response. Inspect each entry in &#x60;results&#x60; (&#x60;ok&#x60; plus &#x60;errors&#x60;) to see which rows failed and why.  |  -  |
| **400** | Invalid CSV or validation errors |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | Payment required: the account owner has a failed payment. Not returned on dry-run.  Also 402 &#x60;PAYMENT_REQUIRED&#x60; (with &#x60;billingUrl&#x60;) while the account is paused, and 402 &#x60;workspace_billing_required&#x60; on a write by an API key or OAuth token while its workspace has no billing set up. |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **404** | Authenticated user not found |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **429** | Rate limit exceeded. Possible causes: API rate limit (requests per minute) or account cooldown (one or more accounts for platforms specified in the CSV are temporarily rate-limited).  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## bulkUploadPostsWithHttpInfo

> ApiResponse<BulkUploadResult> bulkUploadPosts bulkUploadPostsWithHttpInfo(dryRun, _file)

Bulk upload from CSV

Create multiple posts by uploading a CSV file. Use dryRun&#x3D;true to validate without creating posts.  ### Required columns  - &#x60;platforms&#x60;, &#x60;profiles&#x60;, and a schedule: one of &#x60;schedule_time&#x60;, a &#x60;schedule_time_&lt;platform&gt;&#x60; override, &#x60;publish_now&#x3D;true&#x60;, &#x60;use_queue&#x3D;true&#x60;, or &#x60;is_draft&#x3D;true&#x60;. - Content: at least one of &#x60;post_content&#x60;, &#x60;title&#x60;, or &#x60;media_urls&#x60;.  ### Aliases  A handful of columns accept the JSON field name from POST /v1/posts, since integrators infer the CSV shape from that endpoint&#39;s body. When both are present the real CSV column wins, unless it is blank for that row, in which case the alias value is used.  - &#x60;content&#x60; aliases &#x60;post_content&#x60; - &#x60;timezone&#x60; aliases &#x60;tz&#x60; - &#x60;scheduledFor&#x60; aliases &#x60;schedule_time&#x60; - &#x60;mediaUrls&#x60; aliases &#x60;media_urls&#x60;  ### Per-platform overrides  Three dynamic column prefixes, one column per platform (e.g. &#x60;schedule_time_instagram&#x60;, &#x60;custom_content_tiktok&#x60;, &#x60;custom_media_youtube&#x60;):  - &#x60;schedule_time_&lt;platform&gt;&#x60; - &#x60;custom_content_&lt;platform&gt;&#x60; - &#x60;custom_media_&lt;platform&gt;&#x60;  ### Other columns and warnings  - Any other column is not read. It does not error, but it is reported in the response&#39;s &#x60;warnings&#x60; array as &#x60;unknown_columns:&lt;a,b,c&gt;&#x60; (see BulkUploadResult), so a misnamed or unsupported column is never silently dropped. - The &#x60;hashtags&#x60; and &#x60;mentions&#x60; columns are stored on the post but not added to the caption. Put them in &#x60;post_content&#x60; (or a &#x60;custom_content_&lt;platform&gt;&#x60; column). A filled column adds &#x60;not_added_to_caption:&lt;columns&gt;&#x60; to &#x60;warnings&#x60;. - Facebook takes one video per post. Rows whose Facebook post has several videos publish the first one, and are listed in &#x60;warnings&#x60; as &#x60;facebook_first_video_only:&lt;rows&gt;&#x60;. A Facebook Story takes one photo or video: rows with more are listed as &#x60;facebook_story_first_item_only:&lt;rows&gt;&#x60;.  ### Timezone  &#x60;tz&#x60; sets the zone &#x60;schedule_time&#x60; is read in. A row without &#x60;tz&#x60; uses its profile&#39;s &#x60;timezone&#x60; (when all its target profiles share one), else UTC.  ### Row limits  - 5000 rows is a hard cap that returns 400 above it. - 500 rows is only an advisory threshold: it adds &#x60;rows_exceed_advisory_limit:500&#x60; to &#x60;warnings&#x60; and the request still processes.  ### Example  Header + one data row:  &#x60;&#x60;&#x60; post_content,platforms,profiles,schedule_time,tz \&quot;Hello world\&quot;,instagram,MyProfile,2026-09-01 10:00,America/New_York &#x60;&#x60;&#x60; 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        Boolean dryRun = false; // Boolean | 
        File _file = new File("/path/to/file"); // File | 
        try {
            ApiResponse<BulkUploadResult> response = apiInstance.bulkUploadPostsWithHttpInfo(dryRun, _file);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#bulkUploadPosts");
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
| **dryRun** | **Boolean**|  | [optional] [default to false] |
| **_file** | **File**|  | [optional] |

### Return type

ApiResponse<[**BulkUploadResult**](BulkUploadResult.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: multipart/form-data
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Bulk upload results. Returned when every row succeeded (or every row failed). A mix of successes and failures returns &#x60;207&#x60; instead, with the same body shape.  |  -  |
| **207** | Partial success: some rows were created and some failed. Body is identical in shape to the &#x60;200&#x60; response. Inspect each entry in &#x60;results&#x60; (&#x60;ok&#x60; plus &#x60;errors&#x60;) to see which rows failed and why.  |  -  |
| **400** | Invalid CSV or validation errors |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | Payment required: the account owner has a failed payment. Not returned on dry-run.  Also 402 &#x60;PAYMENT_REQUIRED&#x60; (with &#x60;billingUrl&#x60;) while the account is paused, and 402 &#x60;workspace_billing_required&#x60; on a write by an API key or OAuth token while its workspace has no billing set up. |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **404** | Authenticated user not found |  -  |
| **409** | The account is parked (code &#x60;account_parked&#x60;, &#x60;details.accountId&#x60; names it). A parked account stays connected and its history stays readable, but Zernio makes no platform calls for it except refreshing its login token, so a call that needs the platform is refused.  Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry. See https://docs.zernio.com/guides/connecting-accounts#parking. |  -  |
| **429** | Rate limit exceeded. Possible causes: API rate limit (requests per minute) or account cooldown (one or more accounts for platforms specified in the CSV are temporarily rate-limited).  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## createPost

> CreatePost200Response createPost(createPostRequest, idempotencyKey, xRequestId)

Create post

Create a post, and optionally publish it in the same request. A post published immediately (&#x60;publishNow: true&#x60;) comes back with &#x60;platformPostUrl&#x60; in the response, empty for a Facebook draft (&#x60;facebookSettings.draft&#x60;).  On prepaid-balance billing, X posts are paid from the balance ($0.015 per post, $0.20 with a link). At a $0 balance, publishing to X now returns 402 &#x60;insufficient_balance&#x60; with &#x60;funding_url&#x60;, and a post saved for later waits for funds (202).  ## Optional content  &#x60;content&#x60; is optional in four cases:  - media is attached - all platforms have &#x60;customContent&#x60; - every platform entry is an X Article (&#x60;platformSpecificData.article&#x60;) - every platform entry is a LinkedIn text-free reshare (&#x60;platformSpecificData.reshareUrl&#x60; with no text)  See each platform&#39;s schema for media constraints.  ## Scheduling  Pick one of:  - &#x60;scheduledFor&#x60;: publish at the scheduled time - &#x60;publishNow: true&#x60;: publish synchronously, inside this request - &#x60;queuedFromProfile&#x60;: publish in the profile&#39;s next queue slot  With none of them and &#x60;isDraft&#x60; unset, the post is saved as a draft. &#x60;platforms&#x60; is required unless the post is a draft.  Precedence:  - &#x60;isDraft: true&#x60; wins over &#x60;publishNow&#x60; and &#x60;scheduledFor&#x60; (the post is saved, never published). - &#x60;publishNow: true&#x60; wins over &#x60;scheduledFor&#x60;. - A &#x60;scheduledFor&#x60; already in the past is not rejected: the post is published synchronously in the same request, exactly like &#x60;publishNow&#x60;.  ## Idempotency  Three layers of duplicate-protection apply, so safe-to-retry callers (network blips, n8n / Zapier retries, etc.) don&#39;t accidentally double-post. They are checked in this order:  1. An &#x60;Idempotency-Key&#x60; match (200) 2. Same-&#x60;x-request-id&#x60; retries (200) 3. The content-hash dedup (409)  ### 1. &#x60;Idempotency-Key&#x60; (recommended for retries, 24-hour window)  Send an &#x60;Idempotency-Key&#x60; header (a UUID per logical post, up to 255 characters). Reuse it when you retry after a 5xx, a timeout or a dropped connection.  A retry with the same key within 24 hours returns **HTTP 200** with the original post in the &#x60;post&#x60; field, and no new post is created.  The match is on the key alone, not on the body: a retry returns the original post even if its body differs (for example a re-uploaded media URL).  It covers drafts, and a post that was saved even though the original response was a 5xx or timed out.  - If the first request is still being processed, the retry gets **HTTP 409** with &#x60;code: idempotency_conflict&#x60; and a &#x60;Retry-After&#x60; header; retry after that delay. - If the first request failed without creating a post, the retry is processed as a new request.  Keys are scoped to your user. Never reuse a key for a different post: that post would not be created, and the earlier one would be returned instead.  ### 2. &#x60;x-request-id&#x60; retry detection (24-hour window)  A request may carry the same &#x60;x-request-id&#x60; as an earlier one AND collide with it on the content fingerprint below (same account, content and media URLs).  Then we return **HTTP 200** with the original post in the &#x60;post&#x60; field (or **HTTP 202** with &#x60;postId&#x60; if the original is still being saved) instead of a 409.  A request with the same &#x60;x-request-id&#x60; but different content is a new post. When both headers are sent, &#x60;Idempotency-Key&#x60; wins and &#x60;x-request-id&#x60; is ignored for matching.  The official Zernio SDKs auto-generate a unique &#x60;x-request-id&#x60; per call. On a generic HTTP client (curl, n8n&#39;s HTTP node, Zapier, custom code), either:  - Set a unique &#x60;x-request-id&#x60; per logical call (UUIDv4 is fine) - Or omit the header, and we&#39;ll treat each request as new  ### 3. Content-hash dedup (24-hour window)  Independently, we hash &#x60;(platform, accountId, content + media URLs)&#x60; and reject duplicates within 24 hours with **HTTP 409**. This catches genuine \&quot;same content posted twice to the same account\&quot; cases regardless of &#x60;x-request-id&#x60;.  The response carries &#x60;error&#x60;, &#x60;accountId&#x60;, &#x60;platform&#x60;, and &#x60;existingPostId&#x60; so you can find the original.  To intentionally re-post identical content within 24h, change something (the caption, the media, the account), because the dedup is keyed on the full content fingerprint. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        CreatePostRequest createPostRequest = new CreatePostRequest(); // CreatePostRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated key (a UUID per logical post) that makes retries safe. Reuse it on every retry of the same post, especially after a 5xx or a timeout.  - A retry with the same key within 24 hours returns the original post (HTTP 200), whatever its body. - While the original is still processing, it returns 409 `idempotency_conflict` with `Retry-After`. - Longer than 255 characters returns 400.  Takes precedence over `x-request-id`. See the operation description for the full contract. 
        UUID xRequestId = UUID.randomUUID(); // UUID | Optional client-generated request identifier. SDKs set it automatically.  A request with the same value as an earlier one within 24 hours that also matches its content fingerprint (same account, content and media URLs) returns the original post (HTTP 200) instead of a duplicate-content 409.  It does not protect a retry whose body differs; use `Idempotency-Key` for that. See the operation description for the full idempotency contract. 
        try {
            CreatePost200Response result = apiInstance.createPost(createPostRequest, idempotencyKey, xRequestId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#createPost");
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
| **createPostRequest** | [**CreatePostRequest**](CreatePostRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated key (a UUID per logical post) that makes retries safe. Reuse it on every retry of the same post, especially after a 5xx or a timeout.  - A retry with the same key within 24 hours returns the original post (HTTP 200), whatever its body. - While the original is still processing, it returns 409 &#x60;idempotency_conflict&#x60; with &#x60;Retry-After&#x60;. - Longer than 255 characters returns 400.  Takes precedence over &#x60;x-request-id&#x60;. See the operation description for the full contract.  | [optional] |
| **xRequestId** | **UUID**| Optional client-generated request identifier. SDKs set it automatically.  A request with the same value as an earlier one within 24 hours that also matches its content fingerprint (same account, content and media URLs) returns the original post (HTTP 200) instead of a duplicate-content 409.  It does not protect a retry whose body differs; use &#x60;Idempotency-Key&#x60; for that. See the operation description for the full idempotency contract.  | [optional] |

### Return type

[**CreatePost200Response**](CreatePost200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Nothing was created. Either a dryRun preview (TikTok only), which deliberately carries no numeric cap detail, only a per-account go/no-go and a reason; or a retry matched by &#x60;Idempotency-Key&#x60; or &#x60;x-request-id&#x60;, which returns the original post (&#x60;PostCreateResponse&#x60;, with &#x60;message: \&quot;Post already exists (idempotent retry)\&quot;&#x60;).  A newly created post is always a 201.  |  -  |
| **201** | Post created |  -  |
| **207** | The post was created, but the inline publish (&#x60;publishNow: true&#x60;, or a &#x60;scheduledFor&#x60; that is already due) did not fully succeed.  **207 is a 2xx status.** &#x60;fetch(...).ok&#x60; is &#x60;true&#x60; and axios&#39; default &#x60;validateStatus&#x60; resolves, so a client that only checks for success reads this as a published post. Branch on the status code explicitly.  Tell the outcomes apart with &#x60;post.status&#x60;:  - &#x60;partial&#x60;: at least one platform published and at least one failed. Per-platform detail is in &#x60;platformResults&#x60; and &#x60;post.platforms[]&#x60;. - &#x60;failed&#x60;: no platform published. Terminal; nothing will be retried. Read &#x60;platforms[].errorMessage&#x60;, &#x60;platforms[].errorCategory&#x60; and &#x60;platforms[].errorSource&#x60; to decide whether the caller, the platform or Zernio must act. - &#x60;scheduled&#x60;: every platform hit a transient error and was reset to &#x60;pending&#x60;. Zernio retries automatically. This is **not** a failure; do not surface it to an end user as one.  A publish attempt that aborted before it started (for example the post was already being processed) reports none of the three: &#x60;post.status&#x60; is unchanged and &#x60;platformResults&#x60; is absent. Read &#x60;error&#x60; and &#x60;post.platforms[]&#x60;, which is always present.  |  -  |
| **202** | Balance billing only. The post was saved, but its X platform found the balance at $0 even after auto top-up.  - The X platform is waiting (&#x60;post.platforms[].status: pending&#x60;, &#x60;errorMessage&#x60; says why) instead of publishing. - It publishes within minutes of the balance being funded. - It fails with \&quot;Your balance was $0\&quot; if the balance is still $0 after 24 hours. - Other platforms in &#x60;platformResults&#x60; published or failed as usual.  This is not \&quot;publishing in progress\&quot;: send the user to Billing to add funds. Usually the request is refused with 402 &#x60;insufficient_balance&#x60; before anything is saved; 202 covers a balance that reached $0 during the publish.  |  -  |
| **402** | Balance billing only: X calls are paid from the balance ($0.015 per post, $0.20 with a link). The post publishes to X now and the balance is at $0 after auto top-up tried the saved card (&#x60;insufficient_balance&#x60; or &#x60;usage_limit_reached&#x60;). Nothing was created. Add funds at &#x60;funding_url&#x60;, then retry.  Also 402 &#x60;PAYMENT_REQUIRED&#x60; (with &#x60;billingUrl&#x60;) while the account is paused, and 402 &#x60;workspace_billing_required&#x60; on a write by an API key or OAuth token while its workspace has no billing set up. |  -  |
| **400** | Validation error.  &#x60;code: ACCOUNT_NOTIFICATION_ONLY&#x60; means a target account is connected for notifications only (&#x60;purpose&#x3D;notifications&#x60;) and cannot publish; reconnect it without the purpose to publish with it.  &#x60;code: media_empty_or_corrupt&#x60; means a media file is empty or corrupt: 0 bytes, a video under 10 KB, an MP4/MOV cut short or without a video track, or an image whose bytes are no image. Upload the file again, then retry.  &#x60;details.files&#x60; lists each &#x60;url&#x60; and its &#x60;reason&#x60;.  Files on media.zernio.com are checked fully. Files on other hosts are refused only when they are clearly broken, and a host that does not answer in time is not refused. Drafts are checked when they are scheduled. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. Distinguish by the &#x60;code&#x60; field:  - &#x60;ACCOUNT_DISCONNECTED&#x60;: a target account&#39;s platform connection is no longer active (token expired or revoked, or disconnected). Reconnect it, then refresh account IDs from &#x60;GET /v1/accounts&#x60; (connection state is in &#x60;isActive&#x60;). The disconnect is also emitted as the &#x60;account.disconnected&#x60; webhook event. - &#x60;ACCOUNT_NOT_ENABLED_FOR_POSTING&#x60;: a target account was connected for ads only (&#x60;enabled: false&#x60;). Connect it as a posting account (it then counts as a connected account), then refresh account IDs from &#x60;GET /v1/accounts&#x60;. - &#x60;PROFILE_OVER_LIMIT&#x60;: a target account belongs to a profile beyond the plan&#39;s profile limit. - &#x60;account_read_only&#x60;: a target account was connected read-only (&#x60;scopes&#x3D;read&#x60; on &#x60;GET /v1/connect/{platform}&#x60;). &#x60;details.requiredScope&#x60; is &#x60;posting&#x60;. Reconnect it without &#x60;scopes&#x60;, or with &#x60;posting&#x60;, to publish. - No &#x60;code&#x60;: a target &#x60;accountId&#x60; exists but does not belong to the authenticated user (or is outside the API key&#39;s profile scope). A nonexistent &#x60;accountId&#x60; returns 404 instead.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | &#x60;code: account_not_found&#x60;. A target &#x60;accountId&#x60; does not exist, usually because the account was deleted or reconnected under a new ID. Retrying with the same ID never succeeds: refresh account IDs from &#x60;GET /v1/accounts&#x60; and drop the stale one.  |  -  |
| **409** | Duplicate content detected (&#x60;code: duplicate_content&#x60;). Returned when the requested post matches an existing one on &#x60;(platform, accountId, content-hash)&#x60; within the last 24 hours, AND the request was NOT an &#x60;x-request-id&#x60; retry. Distinct from same-&#x60;x-request-id&#x60; retries (which return HTTP 200 with the original post; see operation description for the idempotency contract).  Also returned with &#x60;code: idempotency_conflict&#x60; and a &#x60;Retry-After&#x60; header when a request with the same &#x60;Idempotency-Key&#x60; is still being processed. Retry after the delay to get the original post.  Body fields: - &#x60;error&#x60;: human-readable message - &#x60;code&#x60;: &#x60;duplicate_content&#x60;, or &#x60;idempotency_conflict&#x60; for the &#x60;Idempotency-Key&#x60; case above - &#x60;details.accountId&#x60;: the account that already has this content - &#x60;details.platform&#x60;: the platform that already has this content - &#x60;details.existingPostId&#x60;: Zernio &#x60;_id&#x60; of the original post. Missing while an identical request is still being saved  To intentionally re-post identical content within 24h, vary the content fingerprint (change the caption, swap a media item, or use a different account). To avoid 409s caused by retry loops, set a unique &#x60;x-request-id&#x60; per logical request. See &#x60;parameters.x-request-id&#x60; above.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **503** | An upstream service or database is temporarily unavailable. Retry after the indicated delay. A timed-out write may have completed upstream; check its outcome before resubmitting. |  * Retry-After - Minimum delay in seconds before retrying. <br>  |
| **422** | &#x60;code: account_restricted&#x60;: a target account failed its last three publishes with the same account-level error (suspended, restricted, an identity or security check, or an expired login), and this post publishes now. Nothing was created. &#x60;details&#x60; names the account, &#x60;reason&#x60; and last failure; &#x60;account.restricted&#x60; reported it.  Scheduled posts to the account are still accepted. Reconnecting the account, or the next successful publish, lifts the check; 24 hours after the last failure one publish-now is let through again.  |  -  |
| **429** | Rate limit exceeded. Possible causes: API rate limit, account cooldown, or daily platform limits. During an account cooldown (for example an Instagram or TikTok 24-hour publishing limit) &#x60;error&#x60; says when posting resumes and &#x60;details.rateLimitedUntil&#x60; carries the time; a post scheduled after it is accepted.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## createPostWithHttpInfo

> ApiResponse<CreatePost200Response> createPost createPostWithHttpInfo(createPostRequest, idempotencyKey, xRequestId)

Create post

Create a post, and optionally publish it in the same request. A post published immediately (&#x60;publishNow: true&#x60;) comes back with &#x60;platformPostUrl&#x60; in the response, empty for a Facebook draft (&#x60;facebookSettings.draft&#x60;).  On prepaid-balance billing, X posts are paid from the balance ($0.015 per post, $0.20 with a link). At a $0 balance, publishing to X now returns 402 &#x60;insufficient_balance&#x60; with &#x60;funding_url&#x60;, and a post saved for later waits for funds (202).  ## Optional content  &#x60;content&#x60; is optional in four cases:  - media is attached - all platforms have &#x60;customContent&#x60; - every platform entry is an X Article (&#x60;platformSpecificData.article&#x60;) - every platform entry is a LinkedIn text-free reshare (&#x60;platformSpecificData.reshareUrl&#x60; with no text)  See each platform&#39;s schema for media constraints.  ## Scheduling  Pick one of:  - &#x60;scheduledFor&#x60;: publish at the scheduled time - &#x60;publishNow: true&#x60;: publish synchronously, inside this request - &#x60;queuedFromProfile&#x60;: publish in the profile&#39;s next queue slot  With none of them and &#x60;isDraft&#x60; unset, the post is saved as a draft. &#x60;platforms&#x60; is required unless the post is a draft.  Precedence:  - &#x60;isDraft: true&#x60; wins over &#x60;publishNow&#x60; and &#x60;scheduledFor&#x60; (the post is saved, never published). - &#x60;publishNow: true&#x60; wins over &#x60;scheduledFor&#x60;. - A &#x60;scheduledFor&#x60; already in the past is not rejected: the post is published synchronously in the same request, exactly like &#x60;publishNow&#x60;.  ## Idempotency  Three layers of duplicate-protection apply, so safe-to-retry callers (network blips, n8n / Zapier retries, etc.) don&#39;t accidentally double-post. They are checked in this order:  1. An &#x60;Idempotency-Key&#x60; match (200) 2. Same-&#x60;x-request-id&#x60; retries (200) 3. The content-hash dedup (409)  ### 1. &#x60;Idempotency-Key&#x60; (recommended for retries, 24-hour window)  Send an &#x60;Idempotency-Key&#x60; header (a UUID per logical post, up to 255 characters). Reuse it when you retry after a 5xx, a timeout or a dropped connection.  A retry with the same key within 24 hours returns **HTTP 200** with the original post in the &#x60;post&#x60; field, and no new post is created.  The match is on the key alone, not on the body: a retry returns the original post even if its body differs (for example a re-uploaded media URL).  It covers drafts, and a post that was saved even though the original response was a 5xx or timed out.  - If the first request is still being processed, the retry gets **HTTP 409** with &#x60;code: idempotency_conflict&#x60; and a &#x60;Retry-After&#x60; header; retry after that delay. - If the first request failed without creating a post, the retry is processed as a new request.  Keys are scoped to your user. Never reuse a key for a different post: that post would not be created, and the earlier one would be returned instead.  ### 2. &#x60;x-request-id&#x60; retry detection (24-hour window)  A request may carry the same &#x60;x-request-id&#x60; as an earlier one AND collide with it on the content fingerprint below (same account, content and media URLs).  Then we return **HTTP 200** with the original post in the &#x60;post&#x60; field (or **HTTP 202** with &#x60;postId&#x60; if the original is still being saved) instead of a 409.  A request with the same &#x60;x-request-id&#x60; but different content is a new post. When both headers are sent, &#x60;Idempotency-Key&#x60; wins and &#x60;x-request-id&#x60; is ignored for matching.  The official Zernio SDKs auto-generate a unique &#x60;x-request-id&#x60; per call. On a generic HTTP client (curl, n8n&#39;s HTTP node, Zapier, custom code), either:  - Set a unique &#x60;x-request-id&#x60; per logical call (UUIDv4 is fine) - Or omit the header, and we&#39;ll treat each request as new  ### 3. Content-hash dedup (24-hour window)  Independently, we hash &#x60;(platform, accountId, content + media URLs)&#x60; and reject duplicates within 24 hours with **HTTP 409**. This catches genuine \&quot;same content posted twice to the same account\&quot; cases regardless of &#x60;x-request-id&#x60;.  The response carries &#x60;error&#x60;, &#x60;accountId&#x60;, &#x60;platform&#x60;, and &#x60;existingPostId&#x60; so you can find the original.  To intentionally re-post identical content within 24h, change something (the caption, the media, the account), because the dedup is keyed on the full content fingerprint. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        CreatePostRequest createPostRequest = new CreatePostRequest(); // CreatePostRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated key (a UUID per logical post) that makes retries safe. Reuse it on every retry of the same post, especially after a 5xx or a timeout.  - A retry with the same key within 24 hours returns the original post (HTTP 200), whatever its body. - While the original is still processing, it returns 409 `idempotency_conflict` with `Retry-After`. - Longer than 255 characters returns 400.  Takes precedence over `x-request-id`. See the operation description for the full contract. 
        UUID xRequestId = UUID.randomUUID(); // UUID | Optional client-generated request identifier. SDKs set it automatically.  A request with the same value as an earlier one within 24 hours that also matches its content fingerprint (same account, content and media URLs) returns the original post (HTTP 200) instead of a duplicate-content 409.  It does not protect a retry whose body differs; use `Idempotency-Key` for that. See the operation description for the full idempotency contract. 
        try {
            ApiResponse<CreatePost200Response> response = apiInstance.createPostWithHttpInfo(createPostRequest, idempotencyKey, xRequestId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#createPost");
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
| **createPostRequest** | [**CreatePostRequest**](CreatePostRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated key (a UUID per logical post) that makes retries safe. Reuse it on every retry of the same post, especially after a 5xx or a timeout.  - A retry with the same key within 24 hours returns the original post (HTTP 200), whatever its body. - While the original is still processing, it returns 409 &#x60;idempotency_conflict&#x60; with &#x60;Retry-After&#x60;. - Longer than 255 characters returns 400.  Takes precedence over &#x60;x-request-id&#x60;. See the operation description for the full contract.  | [optional] |
| **xRequestId** | **UUID**| Optional client-generated request identifier. SDKs set it automatically.  A request with the same value as an earlier one within 24 hours that also matches its content fingerprint (same account, content and media URLs) returns the original post (HTTP 200) instead of a duplicate-content 409.  It does not protect a retry whose body differs; use &#x60;Idempotency-Key&#x60; for that. See the operation description for the full idempotency contract.  | [optional] |

### Return type

ApiResponse<[**CreatePost200Response**](CreatePost200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Nothing was created. Either a dryRun preview (TikTok only), which deliberately carries no numeric cap detail, only a per-account go/no-go and a reason; or a retry matched by &#x60;Idempotency-Key&#x60; or &#x60;x-request-id&#x60;, which returns the original post (&#x60;PostCreateResponse&#x60;, with &#x60;message: \&quot;Post already exists (idempotent retry)\&quot;&#x60;).  A newly created post is always a 201.  |  -  |
| **201** | Post created |  -  |
| **207** | The post was created, but the inline publish (&#x60;publishNow: true&#x60;, or a &#x60;scheduledFor&#x60; that is already due) did not fully succeed.  **207 is a 2xx status.** &#x60;fetch(...).ok&#x60; is &#x60;true&#x60; and axios&#39; default &#x60;validateStatus&#x60; resolves, so a client that only checks for success reads this as a published post. Branch on the status code explicitly.  Tell the outcomes apart with &#x60;post.status&#x60;:  - &#x60;partial&#x60;: at least one platform published and at least one failed. Per-platform detail is in &#x60;platformResults&#x60; and &#x60;post.platforms[]&#x60;. - &#x60;failed&#x60;: no platform published. Terminal; nothing will be retried. Read &#x60;platforms[].errorMessage&#x60;, &#x60;platforms[].errorCategory&#x60; and &#x60;platforms[].errorSource&#x60; to decide whether the caller, the platform or Zernio must act. - &#x60;scheduled&#x60;: every platform hit a transient error and was reset to &#x60;pending&#x60;. Zernio retries automatically. This is **not** a failure; do not surface it to an end user as one.  A publish attempt that aborted before it started (for example the post was already being processed) reports none of the three: &#x60;post.status&#x60; is unchanged and &#x60;platformResults&#x60; is absent. Read &#x60;error&#x60; and &#x60;post.platforms[]&#x60;, which is always present.  |  -  |
| **202** | Balance billing only. The post was saved, but its X platform found the balance at $0 even after auto top-up.  - The X platform is waiting (&#x60;post.platforms[].status: pending&#x60;, &#x60;errorMessage&#x60; says why) instead of publishing. - It publishes within minutes of the balance being funded. - It fails with \&quot;Your balance was $0\&quot; if the balance is still $0 after 24 hours. - Other platforms in &#x60;platformResults&#x60; published or failed as usual.  This is not \&quot;publishing in progress\&quot;: send the user to Billing to add funds. Usually the request is refused with 402 &#x60;insufficient_balance&#x60; before anything is saved; 202 covers a balance that reached $0 during the publish.  |  -  |
| **402** | Balance billing only: X calls are paid from the balance ($0.015 per post, $0.20 with a link). The post publishes to X now and the balance is at $0 after auto top-up tried the saved card (&#x60;insufficient_balance&#x60; or &#x60;usage_limit_reached&#x60;). Nothing was created. Add funds at &#x60;funding_url&#x60;, then retry.  Also 402 &#x60;PAYMENT_REQUIRED&#x60; (with &#x60;billingUrl&#x60;) while the account is paused, and 402 &#x60;workspace_billing_required&#x60; on a write by an API key or OAuth token while its workspace has no billing set up. |  -  |
| **400** | Validation error.  &#x60;code: ACCOUNT_NOTIFICATION_ONLY&#x60; means a target account is connected for notifications only (&#x60;purpose&#x3D;notifications&#x60;) and cannot publish; reconnect it without the purpose to publish with it.  &#x60;code: media_empty_or_corrupt&#x60; means a media file is empty or corrupt: 0 bytes, a video under 10 KB, an MP4/MOV cut short or without a video track, or an image whose bytes are no image. Upload the file again, then retry.  &#x60;details.files&#x60; lists each &#x60;url&#x60; and its &#x60;reason&#x60;.  Files on media.zernio.com are checked fully. Files on other hosts are refused only when they are clearly broken, and a host that does not answer in time is not refused. Drafts are checked when they are scheduled. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. Distinguish by the &#x60;code&#x60; field:  - &#x60;ACCOUNT_DISCONNECTED&#x60;: a target account&#39;s platform connection is no longer active (token expired or revoked, or disconnected). Reconnect it, then refresh account IDs from &#x60;GET /v1/accounts&#x60; (connection state is in &#x60;isActive&#x60;). The disconnect is also emitted as the &#x60;account.disconnected&#x60; webhook event. - &#x60;ACCOUNT_NOT_ENABLED_FOR_POSTING&#x60;: a target account was connected for ads only (&#x60;enabled: false&#x60;). Connect it as a posting account (it then counts as a connected account), then refresh account IDs from &#x60;GET /v1/accounts&#x60;. - &#x60;PROFILE_OVER_LIMIT&#x60;: a target account belongs to a profile beyond the plan&#39;s profile limit. - &#x60;account_read_only&#x60;: a target account was connected read-only (&#x60;scopes&#x3D;read&#x60; on &#x60;GET /v1/connect/{platform}&#x60;). &#x60;details.requiredScope&#x60; is &#x60;posting&#x60;. Reconnect it without &#x60;scopes&#x60;, or with &#x60;posting&#x60;, to publish. - No &#x60;code&#x60;: a target &#x60;accountId&#x60; exists but does not belong to the authenticated user (or is outside the API key&#39;s profile scope). A nonexistent &#x60;accountId&#x60; returns 404 instead.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access.  |  -  |
| **404** | &#x60;code: account_not_found&#x60;. A target &#x60;accountId&#x60; does not exist, usually because the account was deleted or reconnected under a new ID. Retrying with the same ID never succeeds: refresh account IDs from &#x60;GET /v1/accounts&#x60; and drop the stale one.  |  -  |
| **409** | Duplicate content detected (&#x60;code: duplicate_content&#x60;). Returned when the requested post matches an existing one on &#x60;(platform, accountId, content-hash)&#x60; within the last 24 hours, AND the request was NOT an &#x60;x-request-id&#x60; retry. Distinct from same-&#x60;x-request-id&#x60; retries (which return HTTP 200 with the original post; see operation description for the idempotency contract).  Also returned with &#x60;code: idempotency_conflict&#x60; and a &#x60;Retry-After&#x60; header when a request with the same &#x60;Idempotency-Key&#x60; is still being processed. Retry after the delay to get the original post.  Body fields: - &#x60;error&#x60;: human-readable message - &#x60;code&#x60;: &#x60;duplicate_content&#x60;, or &#x60;idempotency_conflict&#x60; for the &#x60;Idempotency-Key&#x60; case above - &#x60;details.accountId&#x60;: the account that already has this content - &#x60;details.platform&#x60;: the platform that already has this content - &#x60;details.existingPostId&#x60;: Zernio &#x60;_id&#x60; of the original post. Missing while an identical request is still being saved  To intentionally re-post identical content within 24h, vary the content fingerprint (change the caption, swap a media item, or use a different account). To avoid 409s caused by retry loops, set a unique &#x60;x-request-id&#x60; per logical request. See &#x60;parameters.x-request-id&#x60; above.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **503** | An upstream service or database is temporarily unavailable. Retry after the indicated delay. A timed-out write may have completed upstream; check its outcome before resubmitting. |  * Retry-After - Minimum delay in seconds before retrying. <br>  |
| **422** | &#x60;code: account_restricted&#x60;: a target account failed its last three publishes with the same account-level error (suspended, restricted, an identity or security check, or an expired login), and this post publishes now. Nothing was created. &#x60;details&#x60; names the account, &#x60;reason&#x60; and last failure; &#x60;account.restricted&#x60; reported it.  Scheduled posts to the account are still accepted. Reconnecting the account, or the next successful publish, lifts the check; 24 hours after the last failure one publish-now is let through again.  |  -  |
| **429** | Rate limit exceeded. Possible causes: API rate limit, account cooldown, or daily platform limits. During an account cooldown (for example an Instagram or TikTok 24-hour publishing limit) &#x60;error&#x60; says when posting resumes and &#x60;details.rateLimitedUntil&#x60; carries the time; a post scheduled after it is accepted.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## deletePost

> PostDeleteResponse deletePost(postId)

Delete post

Delete a post from Zernio. Upload quota is automatically refunded for draft and scheduled posts.  Any status except &#x60;published&#x60; can be deleted:  - &#x60;draft&#x60; - &#x60;scheduled&#x60; - &#x60;publishing&#x60; - &#x60;failed&#x60; - &#x60;partial&#x60; - &#x60;cancelled&#x60;  Published posts cannot be deleted; use the Unpublish endpoint instead.  ### Stopping pending entries  Deleting a &#x60;publishing&#x60; or &#x60;partial&#x60; post is how you stop entries that are still pending, for example entries held on a disconnected account.  It removes the whole post record from Zernio, including the entries that were already published. It does not remove anything already live on a platform (use Unpublish for that first if needed).  An entry that a worker has already started sending when you delete may still go out. It may also fail, because media uploaded to Zernio and not used by another post is deleted with the post.  Zernio checks for due scheduled posts every minute, so deleting a post at least a minute before its &#x60;scheduledFor&#x60; cancels it everywhere except YouTube.  A YouTube entry uploads up to 15 minutes early (a public video stays private until YouTube releases it at &#x60;scheduledFor&#x60;). Deleting the post after that upload leaves the video on YouTube.  A post whose only entry is YouTube reads &#x60;published&#x60; once that upload finishes, so it can no longer be deleted.  ### Side effects  - Analytics for entries already published are removed too. - Deleting frees the content for re-creation, so the same caption and media are no longer reported as a duplicate. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        try {
            PostDeleteResponse result = apiInstance.deletePost(postId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#deletePost");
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
| **postId** | **String**|  | |

### Return type

[**PostDeleteResponse**](PostDeleteResponse.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Deleted |  -  |
| **400** | Cannot delete published posts (&#x60;code: invalid_resource_state&#x60;). Use &#x60;POST /v1/posts/{postId}/unpublish&#x60; to delete it from the platforms. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## deletePostWithHttpInfo

> ApiResponse<PostDeleteResponse> deletePost deletePostWithHttpInfo(postId)

Delete post

Delete a post from Zernio. Upload quota is automatically refunded for draft and scheduled posts.  Any status except &#x60;published&#x60; can be deleted:  - &#x60;draft&#x60; - &#x60;scheduled&#x60; - &#x60;publishing&#x60; - &#x60;failed&#x60; - &#x60;partial&#x60; - &#x60;cancelled&#x60;  Published posts cannot be deleted; use the Unpublish endpoint instead.  ### Stopping pending entries  Deleting a &#x60;publishing&#x60; or &#x60;partial&#x60; post is how you stop entries that are still pending, for example entries held on a disconnected account.  It removes the whole post record from Zernio, including the entries that were already published. It does not remove anything already live on a platform (use Unpublish for that first if needed).  An entry that a worker has already started sending when you delete may still go out. It may also fail, because media uploaded to Zernio and not used by another post is deleted with the post.  Zernio checks for due scheduled posts every minute, so deleting a post at least a minute before its &#x60;scheduledFor&#x60; cancels it everywhere except YouTube.  A YouTube entry uploads up to 15 minutes early (a public video stays private until YouTube releases it at &#x60;scheduledFor&#x60;). Deleting the post after that upload leaves the video on YouTube.  A post whose only entry is YouTube reads &#x60;published&#x60; once that upload finishes, so it can no longer be deleted.  ### Side effects  - Analytics for entries already published are removed too. - Deleting frees the content for re-creation, so the same caption and media are no longer reported as a duplicate. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        try {
            ApiResponse<PostDeleteResponse> response = apiInstance.deletePostWithHttpInfo(postId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#deletePost");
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
| **postId** | **String**|  | |

### Return type

ApiResponse<[**PostDeleteResponse**](PostDeleteResponse.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Deleted |  -  |
| **400** | Cannot delete published posts (&#x60;code: invalid_resource_state&#x60;). Use &#x60;POST /v1/posts/{postId}/unpublish&#x60; to delete it from the platforms. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## editPost

> EditPost200Response editPost(postId, editPostRequest)

Edit published post

Edit the text of an already-published post. Supported on X, Discord, Facebook, Reddit, LinkedIn, Telegram, Pinterest, Google Business Profile, YouTube, and Slack.  When a post was published to several accounts on the same platform, pass &#x60;accountId&#x60; to pick which account&#39;s copy to edit (without it the request returns 409). Each platform enforces its own rules.  **X**  - Connected X account must have an active X Premium subscription - Must be within 1 hour of original publish time - Maximum 5 edits per tweet (enforced by X) - Threads cannot be edited, only single tweets - X assigns a NEW post ID on edit, returned as &#x60;id&#x60;  **Discord**  - No time limit and no premium requirement - The message ID is unchanged after the edit  **Facebook**  - Graph only permits editing a post that the same app created. This works on posts published through Zernio and is rejected for posts created in Meta Business Suite / Composer or by another tool - Media cannot be swapped, only the message text - Reactions, comments, and shares are preserved. The post ID is unchanged  **Reddit**  - Self-posts only. A link post has no editable body and is rejected before the write - Body only. Reddit exposes no API to edit a post title, ever - The post ID is unchanged  **LinkedIn**  - Text only, no time limit. Media, polls, articles, and reshare targets cannot be changed - Works for member and organization posts published through this API. The post keeps its ID and LinkedIn shows an \&quot;edited\&quot; marker - Text is limited to 3,000 characters; mentions and hashtags are preserved  **Telegram**  - No time limit; messages published through Zernio are editable indefinitely - Text posts: edits the message text (up to 4096 characters) - Media posts: edits the caption only (up to 1024 characters). The media itself cannot be swapped - For albums, the caption shown on the album (its first message) is edited - The message ID is unchanged  **Pinterest**  - Description only, maximum 800 characters. Media, link, and board cannot be changed, and a pin title derived from the old content&#39;s first line at publish stays as-is - Pinterest&#39;s pin-update endpoint is currently in closed beta. Until the app is allowlisted by Pinterest, edits are rejected with a \&quot;beta feature not yet enabled\&quot; error - The pin ID is unchanged  **Google Business Profile**  - Post body (summary) text only. Call-to-action, event/offer fields, and media are untouched - No time limit and no edit limit. The post ID is unchanged - The post must still exist on Google: a post deleted from the Business Profile dashboard, or an event/offer post past its end date, returns a 404  **YouTube**  - &#x60;content&#x60; replaces the video description only. The title is unchanged, even if it was originally derived from the content&#39;s first line at publish time - Title, tags, thumbnail, and privacy edits belong to &#x60;POST /v1/posts/{postId}/update-metadata&#x60; - No time window and no edit cap. The video ID is unchanged  **Slack**  - Text only, up to 4,000 characters. Media cannot be swapped, and media posts whose share message reference never resolved cannot be edited - No time limit unless workspace admins restrict message editing - The message ID is unchanged  Media edits are not supported on any platform. The post record in Zernio is updated with the new content and an edit-history entry. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        EditPostRequest editPostRequest = new EditPostRequest(); // EditPostRequest | 
        try {
            EditPost200Response result = apiInstance.editPost(postId, editPostRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#editPost");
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
| **postId** | **String**|  | |
| **editPostRequest** | [**EditPostRequest**](EditPostRequest.md)|  | |

### Return type

[**EditPost200Response**](EditPost200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Post edited successfully |  -  |
| **400** | Invalid request: platform not supported, post not published, edit window expired, not X Premium, or missing content.  Also returned when the platform rejects the edit with a 4xx, including:  - A Reddit link post (no editable body). - A Facebook post not created by this app. - Content over a platform&#39;s length limit (LinkedIn 3,000; Telegram 4096 text / 1024 caption; Pinterest 800; Slack 4,000). - A Telegram edit with unchanged content. - A Pinterest app not yet allowlisted for the pin-update beta.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post was published to several accounts on this platform and no accountId was sent (ambiguous_account).  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **500** | Platform API edit failed for a reason the platform did not classify. |  -  |

## editPostWithHttpInfo

> ApiResponse<EditPost200Response> editPost editPostWithHttpInfo(postId, editPostRequest)

Edit published post

Edit the text of an already-published post. Supported on X, Discord, Facebook, Reddit, LinkedIn, Telegram, Pinterest, Google Business Profile, YouTube, and Slack.  When a post was published to several accounts on the same platform, pass &#x60;accountId&#x60; to pick which account&#39;s copy to edit (without it the request returns 409). Each platform enforces its own rules.  **X**  - Connected X account must have an active X Premium subscription - Must be within 1 hour of original publish time - Maximum 5 edits per tweet (enforced by X) - Threads cannot be edited, only single tweets - X assigns a NEW post ID on edit, returned as &#x60;id&#x60;  **Discord**  - No time limit and no premium requirement - The message ID is unchanged after the edit  **Facebook**  - Graph only permits editing a post that the same app created. This works on posts published through Zernio and is rejected for posts created in Meta Business Suite / Composer or by another tool - Media cannot be swapped, only the message text - Reactions, comments, and shares are preserved. The post ID is unchanged  **Reddit**  - Self-posts only. A link post has no editable body and is rejected before the write - Body only. Reddit exposes no API to edit a post title, ever - The post ID is unchanged  **LinkedIn**  - Text only, no time limit. Media, polls, articles, and reshare targets cannot be changed - Works for member and organization posts published through this API. The post keeps its ID and LinkedIn shows an \&quot;edited\&quot; marker - Text is limited to 3,000 characters; mentions and hashtags are preserved  **Telegram**  - No time limit; messages published through Zernio are editable indefinitely - Text posts: edits the message text (up to 4096 characters) - Media posts: edits the caption only (up to 1024 characters). The media itself cannot be swapped - For albums, the caption shown on the album (its first message) is edited - The message ID is unchanged  **Pinterest**  - Description only, maximum 800 characters. Media, link, and board cannot be changed, and a pin title derived from the old content&#39;s first line at publish stays as-is - Pinterest&#39;s pin-update endpoint is currently in closed beta. Until the app is allowlisted by Pinterest, edits are rejected with a \&quot;beta feature not yet enabled\&quot; error - The pin ID is unchanged  **Google Business Profile**  - Post body (summary) text only. Call-to-action, event/offer fields, and media are untouched - No time limit and no edit limit. The post ID is unchanged - The post must still exist on Google: a post deleted from the Business Profile dashboard, or an event/offer post past its end date, returns a 404  **YouTube**  - &#x60;content&#x60; replaces the video description only. The title is unchanged, even if it was originally derived from the content&#39;s first line at publish time - Title, tags, thumbnail, and privacy edits belong to &#x60;POST /v1/posts/{postId}/update-metadata&#x60; - No time window and no edit cap. The video ID is unchanged  **Slack**  - Text only, up to 4,000 characters. Media cannot be swapped, and media posts whose share message reference never resolved cannot be edited - No time limit unless workspace admins restrict message editing - The message ID is unchanged  Media edits are not supported on any platform. The post record in Zernio is updated with the new content and an edit-history entry. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        EditPostRequest editPostRequest = new EditPostRequest(); // EditPostRequest | 
        try {
            ApiResponse<EditPost200Response> response = apiInstance.editPostWithHttpInfo(postId, editPostRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#editPost");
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
| **postId** | **String**|  | |
| **editPostRequest** | [**EditPostRequest**](EditPostRequest.md)|  | |

### Return type

ApiResponse<[**EditPost200Response**](EditPost200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Post edited successfully |  -  |
| **400** | Invalid request: platform not supported, post not published, edit window expired, not X Premium, or missing content.  Also returned when the platform rejects the edit with a 4xx, including:  - A Reddit link post (no editable body). - A Facebook post not created by this app. - Content over a platform&#39;s length limit (LinkedIn 3,000; Telegram 4096 text / 1024 caption; Pinterest 800; Slack 4,000). - A Telegram edit with unchanged content. - A Pinterest app not yet allowlisted for the pin-update beta.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post was published to several accounts on this platform and no accountId was sent (ambiguous_account).  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **500** | Platform API edit failed for a reason the platform did not classify. |  -  |


## getPost

> PostGetResponse getPost(postId)

Get post

Fetch a single post created through Zernio by ID. For published posts, this returns platformPostUrl for each platform. A platform draft (such as Facebook or TikTok) reads &#x60;published&#x60; with an empty or missing URL.  Passing a synced external post &#x60;_id&#x60; (from &#x60;GET /v1/external-posts&#x60; or &#x60;GET /v1/posts?source&#x3D;external&#x60;) returns &#x60;404&#x60; &#x60;post_not_found&#x60;. To look up or import a single external post, call &#x60;POST /v1/posts/sync-external&#x60; with &#x60;accountId&#x60; and the platform &#x60;postId&#x60; or post &#x60;url&#x60; (requires &#x60;posts:write&#x60;). To read metrics for a stored external post ID, call &#x60;GET /v1/analytics?postId&#x3D;&#x60;.  To wait for a post to publish, subscribe to the &#x60;post.published&#x60;, &#x60;post.failed&#x60; and &#x60;post.partial&#x60; webhooks instead of polling this endpoint. Each event carries the post, so no follow-up read is needed. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        try {
            PostGetResponse result = apiInstance.getPost(postId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#getPost");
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
| **postId** | **String**|  | |

### Return type

[**PostGetResponse**](PostGetResponse.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Post |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getPostWithHttpInfo

> ApiResponse<PostGetResponse> getPost getPostWithHttpInfo(postId)

Get post

Fetch a single post created through Zernio by ID. For published posts, this returns platformPostUrl for each platform. A platform draft (such as Facebook or TikTok) reads &#x60;published&#x60; with an empty or missing URL.  Passing a synced external post &#x60;_id&#x60; (from &#x60;GET /v1/external-posts&#x60; or &#x60;GET /v1/posts?source&#x3D;external&#x60;) returns &#x60;404&#x60; &#x60;post_not_found&#x60;. To look up or import a single external post, call &#x60;POST /v1/posts/sync-external&#x60; with &#x60;accountId&#x60; and the platform &#x60;postId&#x60; or post &#x60;url&#x60; (requires &#x60;posts:write&#x60;). To read metrics for a stored external post ID, call &#x60;GET /v1/analytics?postId&#x3D;&#x60;.  To wait for a post to publish, subscribe to the &#x60;post.published&#x60;, &#x60;post.failed&#x60; and &#x60;post.partial&#x60; webhooks instead of polling this endpoint. Each event carries the post, so no follow-up read is needed. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        try {
            ApiResponse<PostGetResponse> response = apiInstance.getPostWithHttpInfo(postId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#getPost");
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
| **postId** | **String**|  | |

### Return type

ApiResponse<[**PostGetResponse**](PostGetResponse.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Post |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## hidePost

> HidePost200Response hidePost(postId)

Hide post

Hides a post from your Zernio post list and calendar. Works in any status, published included. Nothing changes on the platforms: a published post stays live. To remove it from a platform, use &#x60;POST /v1/posts/{postId}/unpublish&#x60;; to remove a post that is not published, use &#x60;DELETE /v1/posts/{postId}&#x60;.  &#x60;GET /v1/posts&#x60; leaves hidden posts out unless &#x60;includeHidden&#x3D;true&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        try {
            HidePost200Response result = apiInstance.hidePost(postId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#hidePost");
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
| **postId** | **String**|  | |

### Return type

[**HidePost200Response**](HidePost200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The post, now hidden. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The caller may not change this post, or a profile-scoped API key does not reach its accounts.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## hidePostWithHttpInfo

> ApiResponse<HidePost200Response> hidePost hidePostWithHttpInfo(postId)

Hide post

Hides a post from your Zernio post list and calendar. Works in any status, published included. Nothing changes on the platforms: a published post stays live. To remove it from a platform, use &#x60;POST /v1/posts/{postId}/unpublish&#x60;; to remove a post that is not published, use &#x60;DELETE /v1/posts/{postId}&#x60;.  &#x60;GET /v1/posts&#x60; leaves hidden posts out unless &#x60;includeHidden&#x3D;true&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        try {
            ApiResponse<HidePost200Response> response = apiInstance.hidePostWithHttpInfo(postId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#hidePost");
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
| **postId** | **String**|  | |

### Return type

ApiResponse<[**HidePost200Response**](HidePost200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The post, now hidden. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The caller may not change this post, or a profile-scoped API key does not reach its accounts.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## listPosts

> PostsListResponse listPosts(page, limit, offset, cursor, fields, view, updatedSince, externalId, source, status, platform, profileId, createdBy, fromDate, toDate, dateFrom, dateTo, includeHidden, search, tags, sortBy, accountId)

List posts

Returns a paginated list of posts. Published posts include platformPostUrl with the public URL on each platform. A platform draft (such as Facebook or TikTok) reads &#x60;published&#x60; with an empty or missing URL.  A query parameter that is not listed here returns 400 naming it and the accepted parameters, so a misspelled filter never silently returns the unfiltered list.  To learn when posts publish or fail, subscribe to the &#x60;post.published&#x60;, &#x60;post.failed&#x60; and &#x60;post.partial&#x60; webhooks instead of re-reading this list. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        Integer page = 1; // Integer | Page number (1-based)
        Integer limit = 10; // Integer | Page size. Values above the maximum return 400 rather than being clamped.
        Integer offset = 56; // Integer | Row offset. Takes precedence over page when both are sent; the response pagination.page is derived from it.
        String cursor = "cursor_example"; // String | Opaque cursor from a previous response's `pagination.nextCursor`. Returns the next page in the same `sortBy` order and takes precedence over `page` and `offset`.  Each cursor page costs the same however deep it is, unlike `page`/`offset`, which get slower the further you go. Prefer it to walk a long history.  - Send the same filters and `sortBy` as the request that issued it. A cursor from another `sortBy` returns 400. - Not available with `sortBy=status` or `sortBy=platform`, or with `source=external`. 
        String fields = "status,scheduledFor,platforms"; // String | Comma-separated list of post fields to return. Each post then carries `_id` plus only these fields, which makes large pages much cheaper: leave out `platforms`, `content`, `mediaItems` or `metadata` when you do not need them.  Accepted: `userId`, `title`, `content`, `mediaItems`, `platforms`, `scheduledFor`, `timezone`, `status`, `tags`, `hashtags`, `mentions`, `visibility`, `metadata`, `externalId`, `recycling`, `recycledFromPostId`, `queuedFromProfile`, `queueId`, `createdAt`, `updatedAt`.  An unknown field returns 400 naming it. `fields=_id` returns ids only. Omit it (or send it empty) for the full post. Not available with `source=external`. 
        String view = "full"; // String | `full` returns the whole post. `summary` returns only what an agent needs to read a page of posts:  - Post: `_id`, `title`, `content`, `externalId`, `status`, `scheduledFor`, `timezone`, `tags`, `createdAt`, `updatedAt`, and `contentNotRetained` when set. - Each platform: `platform`, `status`, `accountId` (the id), `username`, `scheduledFor`, `publishedAt`, `platformPostId`, `platformPostUrl`, `errorMessage`, `errorCategory`. - Left out: the author (`userId`), `mediaItems`, `metadata`, `recycling`, and each platform's custom content, custom media and `platformSpecificData`. Null values are left out too.  Works with both sources. Send either `fields` or `view=summary`: both together return 400. 
        OffsetDateTime updatedSince = OffsetDateTime.parse("2026-10-27T18:00:00Z"); // OffsetDateTime | Only posts whose `updatedAt` is at or after this ISO 8601 timestamp (an offset or `Z` required).  `updatedAt` moves when the post or any of its platforms changes (an edit, a status change, a platform publishing or failing). To keep a copy in sync, send the time your previous sync started instead of reading every page again.  For a stable walk, pair it with `sortBy=created-asc` and follow `pagination.nextCursor` until it is null: the cursor is keyed on (`createdAt`, `_id`), which never change, so a post edited during the walk is neither skipped nor repeated, and it comes back on the next sync.  Combines with the other filters and with `cursor`. Deleted posts are not returned. Not available with `source=external`. 
        String externalId = "cms-article-8812"; // String | Only posts whose `externalId` equals this value exactly (case-sensitive). Returns every matching post, since `externalId` is not unique.  Combines with the other filters. Not available with `source=external`.  Values stored in `metadata` cannot be filtered: set `externalId` on create or update to look a post up by your own id. 
        String source = "zernio"; // String | Which collection to read. `zernio` (default) returns posts authored through Zernio. `external` returns posts synced from the platform (existing/historical posts that were published outside Zernio). Combine with `accountId` and paginate via `page`/`limit` to walk the full synced history (we keep up to the last ~12 months per account).
        String status = "scheduled,failed"; // String | Filter posts to those in one of these statuses. Send one status or a comma-separated list of `draft`, `pending_approval`, `scheduled`, `publishing`, `published`, `partial`, `failed` and `cancelled`.
        String platform = "instagram,twitter,linkedin"; // String | Filter posts to those with at least one destination on one of these platforms. Send one platform or a comma-separated list. Unknown platform names are ignored; when none is known the list is empty.
        String profileId = "profileId_example"; // String | Filter posts to these profiles, drafts filed under them included. Send one profile id (24-char hex ObjectId) or up to 100 comma-separated. A profile you cannot access returns 403. Omit it, or send `all` or an empty value, for every profile.
        String createdBy = "createdBy_example"; // String | Filter posts to those created by a specific team user (24-char hex ObjectId).
        LocalDate fromDate = LocalDate.now(); // LocalDate | Zero-padded YYYY-MM-DD, or a full ISO 8601 datetime. An empty value means no date filter; any other malformed value returns 400. The same name the other date-window filters use (ads, analytics).
        LocalDate toDate = LocalDate.now(); // LocalDate | Zero-padded YYYY-MM-DD, or a full ISO 8601 datetime. An empty value means no date filter; any other malformed value returns 400. The same name the other date-window filters use (ads, analytics).
        LocalDate dateFrom = LocalDate.now(); // LocalDate | Alias of fromDate, kept for existing callers
        LocalDate dateTo = LocalDate.now(); // LocalDate | Alias of toDate, kept for existing callers
        Boolean includeHidden = false; // Boolean | 
        String search = "search_example"; // String | Search posts by text content. Not available with `source=external` (400).
        String tags = "job,engineering"; // String | Comma-separated tags (at most 20). Returns only posts carrying every listed tag, matched exactly and case-sensitively against the tags set when the post was created. An empty value means no tag filter. `tag` is accepted as an alias.
        String sortBy = "scheduled-desc"; // String | Sort order for results.
        String accountId = "accountId_example"; // String | Filter posts to those published via a specific account (24-char hex ObjectId).
        try {
            PostsListResponse result = apiInstance.listPosts(page, limit, offset, cursor, fields, view, updatedSince, externalId, source, status, platform, profileId, createdBy, fromDate, toDate, dateFrom, dateTo, includeHidden, search, tags, sortBy, accountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#listPosts");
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
| **page** | **Integer**| Page number (1-based) | [optional] [default to 1] |
| **limit** | **Integer**| Page size. Values above the maximum return 400 rather than being clamped. | [optional] [default to 10] |
| **offset** | **Integer**| Row offset. Takes precedence over page when both are sent; the response pagination.page is derived from it. | [optional] |
| **cursor** | **String**| Opaque cursor from a previous response&#39;s &#x60;pagination.nextCursor&#x60;. Returns the next page in the same &#x60;sortBy&#x60; order and takes precedence over &#x60;page&#x60; and &#x60;offset&#x60;.  Each cursor page costs the same however deep it is, unlike &#x60;page&#x60;/&#x60;offset&#x60;, which get slower the further you go. Prefer it to walk a long history.  - Send the same filters and &#x60;sortBy&#x60; as the request that issued it. A cursor from another &#x60;sortBy&#x60; returns 400. - Not available with &#x60;sortBy&#x3D;status&#x60; or &#x60;sortBy&#x3D;platform&#x60;, or with &#x60;source&#x3D;external&#x60;.  | [optional] |
| **fields** | **String**| Comma-separated list of post fields to return. Each post then carries &#x60;_id&#x60; plus only these fields, which makes large pages much cheaper: leave out &#x60;platforms&#x60;, &#x60;content&#x60;, &#x60;mediaItems&#x60; or &#x60;metadata&#x60; when you do not need them.  Accepted: &#x60;userId&#x60;, &#x60;title&#x60;, &#x60;content&#x60;, &#x60;mediaItems&#x60;, &#x60;platforms&#x60;, &#x60;scheduledFor&#x60;, &#x60;timezone&#x60;, &#x60;status&#x60;, &#x60;tags&#x60;, &#x60;hashtags&#x60;, &#x60;mentions&#x60;, &#x60;visibility&#x60;, &#x60;metadata&#x60;, &#x60;externalId&#x60;, &#x60;recycling&#x60;, &#x60;recycledFromPostId&#x60;, &#x60;queuedFromProfile&#x60;, &#x60;queueId&#x60;, &#x60;createdAt&#x60;, &#x60;updatedAt&#x60;.  An unknown field returns 400 naming it. &#x60;fields&#x3D;_id&#x60; returns ids only. Omit it (or send it empty) for the full post. Not available with &#x60;source&#x3D;external&#x60;.  | [optional] |
| **view** | **String**| &#x60;full&#x60; returns the whole post. &#x60;summary&#x60; returns only what an agent needs to read a page of posts:  - Post: &#x60;_id&#x60;, &#x60;title&#x60;, &#x60;content&#x60;, &#x60;externalId&#x60;, &#x60;status&#x60;, &#x60;scheduledFor&#x60;, &#x60;timezone&#x60;, &#x60;tags&#x60;, &#x60;createdAt&#x60;, &#x60;updatedAt&#x60;, and &#x60;contentNotRetained&#x60; when set. - Each platform: &#x60;platform&#x60;, &#x60;status&#x60;, &#x60;accountId&#x60; (the id), &#x60;username&#x60;, &#x60;scheduledFor&#x60;, &#x60;publishedAt&#x60;, &#x60;platformPostId&#x60;, &#x60;platformPostUrl&#x60;, &#x60;errorMessage&#x60;, &#x60;errorCategory&#x60;. - Left out: the author (&#x60;userId&#x60;), &#x60;mediaItems&#x60;, &#x60;metadata&#x60;, &#x60;recycling&#x60;, and each platform&#39;s custom content, custom media and &#x60;platformSpecificData&#x60;. Null values are left out too.  Works with both sources. Send either &#x60;fields&#x60; or &#x60;view&#x3D;summary&#x60;: both together return 400.  | [optional] [default to full] [enum: full, summary] |
| **updatedSince** | **OffsetDateTime**| Only posts whose &#x60;updatedAt&#x60; is at or after this ISO 8601 timestamp (an offset or &#x60;Z&#x60; required).  &#x60;updatedAt&#x60; moves when the post or any of its platforms changes (an edit, a status change, a platform publishing or failing). To keep a copy in sync, send the time your previous sync started instead of reading every page again.  For a stable walk, pair it with &#x60;sortBy&#x3D;created-asc&#x60; and follow &#x60;pagination.nextCursor&#x60; until it is null: the cursor is keyed on (&#x60;createdAt&#x60;, &#x60;_id&#x60;), which never change, so a post edited during the walk is neither skipped nor repeated, and it comes back on the next sync.  Combines with the other filters and with &#x60;cursor&#x60;. Deleted posts are not returned. Not available with &#x60;source&#x3D;external&#x60;.  | [optional] |
| **externalId** | **String**| Only posts whose &#x60;externalId&#x60; equals this value exactly (case-sensitive). Returns every matching post, since &#x60;externalId&#x60; is not unique.  Combines with the other filters. Not available with &#x60;source&#x3D;external&#x60;.  Values stored in &#x60;metadata&#x60; cannot be filtered: set &#x60;externalId&#x60; on create or update to look a post up by your own id.  | [optional] |
| **source** | **String**| Which collection to read. &#x60;zernio&#x60; (default) returns posts authored through Zernio. &#x60;external&#x60; returns posts synced from the platform (existing/historical posts that were published outside Zernio). Combine with &#x60;accountId&#x60; and paginate via &#x60;page&#x60;/&#x60;limit&#x60; to walk the full synced history (we keep up to the last ~12 months per account). | [optional] [default to zernio] [enum: zernio, external] |
| **status** | **String**| Filter posts to those in one of these statuses. Send one status or a comma-separated list of &#x60;draft&#x60;, &#x60;pending_approval&#x60;, &#x60;scheduled&#x60;, &#x60;publishing&#x60;, &#x60;published&#x60;, &#x60;partial&#x60;, &#x60;failed&#x60; and &#x60;cancelled&#x60;. | [optional] |
| **platform** | **String**| Filter posts to those with at least one destination on one of these platforms. Send one platform or a comma-separated list. Unknown platform names are ignored; when none is known the list is empty. | [optional] |
| **profileId** | **String**| Filter posts to these profiles, drafts filed under them included. Send one profile id (24-char hex ObjectId) or up to 100 comma-separated. A profile you cannot access returns 403. Omit it, or send &#x60;all&#x60; or an empty value, for every profile. | [optional] |
| **createdBy** | **String**| Filter posts to those created by a specific team user (24-char hex ObjectId). | [optional] |
| **fromDate** | **LocalDate**| Zero-padded YYYY-MM-DD, or a full ISO 8601 datetime. An empty value means no date filter; any other malformed value returns 400. The same name the other date-window filters use (ads, analytics). | [optional] |
| **toDate** | **LocalDate**| Zero-padded YYYY-MM-DD, or a full ISO 8601 datetime. An empty value means no date filter; any other malformed value returns 400. The same name the other date-window filters use (ads, analytics). | [optional] |
| **dateFrom** | **LocalDate**| Alias of fromDate, kept for existing callers | [optional] |
| **dateTo** | **LocalDate**| Alias of toDate, kept for existing callers | [optional] |
| **includeHidden** | **Boolean**|  | [optional] [default to false] |
| **search** | **String**| Search posts by text content. Not available with &#x60;source&#x3D;external&#x60; (400). | [optional] |
| **tags** | **String**| Comma-separated tags (at most 20). Returns only posts carrying every listed tag, matched exactly and case-sensitively against the tags set when the post was created. An empty value means no tag filter. &#x60;tag&#x60; is accepted as an alias. | [optional] |
| **sortBy** | **String**| Sort order for results. | [optional] [default to scheduled-desc] [enum: scheduled-desc, scheduled-asc, created-desc, created-asc, status, platform] |
| **accountId** | **String**| Filter posts to those published via a specific account (24-char hex ObjectId). | [optional] |

### Return type

[**PostsListResponse**](PostsListResponse.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Paginated posts |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listPostsWithHttpInfo

> ApiResponse<PostsListResponse> listPosts listPostsWithHttpInfo(page, limit, offset, cursor, fields, view, updatedSince, externalId, source, status, platform, profileId, createdBy, fromDate, toDate, dateFrom, dateTo, includeHidden, search, tags, sortBy, accountId)

List posts

Returns a paginated list of posts. Published posts include platformPostUrl with the public URL on each platform. A platform draft (such as Facebook or TikTok) reads &#x60;published&#x60; with an empty or missing URL.  A query parameter that is not listed here returns 400 naming it and the accepted parameters, so a misspelled filter never silently returns the unfiltered list.  To learn when posts publish or fail, subscribe to the &#x60;post.published&#x60;, &#x60;post.failed&#x60; and &#x60;post.partial&#x60; webhooks instead of re-reading this list. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        Integer page = 1; // Integer | Page number (1-based)
        Integer limit = 10; // Integer | Page size. Values above the maximum return 400 rather than being clamped.
        Integer offset = 56; // Integer | Row offset. Takes precedence over page when both are sent; the response pagination.page is derived from it.
        String cursor = "cursor_example"; // String | Opaque cursor from a previous response's `pagination.nextCursor`. Returns the next page in the same `sortBy` order and takes precedence over `page` and `offset`.  Each cursor page costs the same however deep it is, unlike `page`/`offset`, which get slower the further you go. Prefer it to walk a long history.  - Send the same filters and `sortBy` as the request that issued it. A cursor from another `sortBy` returns 400. - Not available with `sortBy=status` or `sortBy=platform`, or with `source=external`. 
        String fields = "status,scheduledFor,platforms"; // String | Comma-separated list of post fields to return. Each post then carries `_id` plus only these fields, which makes large pages much cheaper: leave out `platforms`, `content`, `mediaItems` or `metadata` when you do not need them.  Accepted: `userId`, `title`, `content`, `mediaItems`, `platforms`, `scheduledFor`, `timezone`, `status`, `tags`, `hashtags`, `mentions`, `visibility`, `metadata`, `externalId`, `recycling`, `recycledFromPostId`, `queuedFromProfile`, `queueId`, `createdAt`, `updatedAt`.  An unknown field returns 400 naming it. `fields=_id` returns ids only. Omit it (or send it empty) for the full post. Not available with `source=external`. 
        String view = "full"; // String | `full` returns the whole post. `summary` returns only what an agent needs to read a page of posts:  - Post: `_id`, `title`, `content`, `externalId`, `status`, `scheduledFor`, `timezone`, `tags`, `createdAt`, `updatedAt`, and `contentNotRetained` when set. - Each platform: `platform`, `status`, `accountId` (the id), `username`, `scheduledFor`, `publishedAt`, `platformPostId`, `platformPostUrl`, `errorMessage`, `errorCategory`. - Left out: the author (`userId`), `mediaItems`, `metadata`, `recycling`, and each platform's custom content, custom media and `platformSpecificData`. Null values are left out too.  Works with both sources. Send either `fields` or `view=summary`: both together return 400. 
        OffsetDateTime updatedSince = OffsetDateTime.parse("2026-10-27T18:00:00Z"); // OffsetDateTime | Only posts whose `updatedAt` is at or after this ISO 8601 timestamp (an offset or `Z` required).  `updatedAt` moves when the post or any of its platforms changes (an edit, a status change, a platform publishing or failing). To keep a copy in sync, send the time your previous sync started instead of reading every page again.  For a stable walk, pair it with `sortBy=created-asc` and follow `pagination.nextCursor` until it is null: the cursor is keyed on (`createdAt`, `_id`), which never change, so a post edited during the walk is neither skipped nor repeated, and it comes back on the next sync.  Combines with the other filters and with `cursor`. Deleted posts are not returned. Not available with `source=external`. 
        String externalId = "cms-article-8812"; // String | Only posts whose `externalId` equals this value exactly (case-sensitive). Returns every matching post, since `externalId` is not unique.  Combines with the other filters. Not available with `source=external`.  Values stored in `metadata` cannot be filtered: set `externalId` on create or update to look a post up by your own id. 
        String source = "zernio"; // String | Which collection to read. `zernio` (default) returns posts authored through Zernio. `external` returns posts synced from the platform (existing/historical posts that were published outside Zernio). Combine with `accountId` and paginate via `page`/`limit` to walk the full synced history (we keep up to the last ~12 months per account).
        String status = "scheduled,failed"; // String | Filter posts to those in one of these statuses. Send one status or a comma-separated list of `draft`, `pending_approval`, `scheduled`, `publishing`, `published`, `partial`, `failed` and `cancelled`.
        String platform = "instagram,twitter,linkedin"; // String | Filter posts to those with at least one destination on one of these platforms. Send one platform or a comma-separated list. Unknown platform names are ignored; when none is known the list is empty.
        String profileId = "profileId_example"; // String | Filter posts to these profiles, drafts filed under them included. Send one profile id (24-char hex ObjectId) or up to 100 comma-separated. A profile you cannot access returns 403. Omit it, or send `all` or an empty value, for every profile.
        String createdBy = "createdBy_example"; // String | Filter posts to those created by a specific team user (24-char hex ObjectId).
        LocalDate fromDate = LocalDate.now(); // LocalDate | Zero-padded YYYY-MM-DD, or a full ISO 8601 datetime. An empty value means no date filter; any other malformed value returns 400. The same name the other date-window filters use (ads, analytics).
        LocalDate toDate = LocalDate.now(); // LocalDate | Zero-padded YYYY-MM-DD, or a full ISO 8601 datetime. An empty value means no date filter; any other malformed value returns 400. The same name the other date-window filters use (ads, analytics).
        LocalDate dateFrom = LocalDate.now(); // LocalDate | Alias of fromDate, kept for existing callers
        LocalDate dateTo = LocalDate.now(); // LocalDate | Alias of toDate, kept for existing callers
        Boolean includeHidden = false; // Boolean | 
        String search = "search_example"; // String | Search posts by text content. Not available with `source=external` (400).
        String tags = "job,engineering"; // String | Comma-separated tags (at most 20). Returns only posts carrying every listed tag, matched exactly and case-sensitively against the tags set when the post was created. An empty value means no tag filter. `tag` is accepted as an alias.
        String sortBy = "scheduled-desc"; // String | Sort order for results.
        String accountId = "accountId_example"; // String | Filter posts to those published via a specific account (24-char hex ObjectId).
        try {
            ApiResponse<PostsListResponse> response = apiInstance.listPostsWithHttpInfo(page, limit, offset, cursor, fields, view, updatedSince, externalId, source, status, platform, profileId, createdBy, fromDate, toDate, dateFrom, dateTo, includeHidden, search, tags, sortBy, accountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#listPosts");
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
| **page** | **Integer**| Page number (1-based) | [optional] [default to 1] |
| **limit** | **Integer**| Page size. Values above the maximum return 400 rather than being clamped. | [optional] [default to 10] |
| **offset** | **Integer**| Row offset. Takes precedence over page when both are sent; the response pagination.page is derived from it. | [optional] |
| **cursor** | **String**| Opaque cursor from a previous response&#39;s &#x60;pagination.nextCursor&#x60;. Returns the next page in the same &#x60;sortBy&#x60; order and takes precedence over &#x60;page&#x60; and &#x60;offset&#x60;.  Each cursor page costs the same however deep it is, unlike &#x60;page&#x60;/&#x60;offset&#x60;, which get slower the further you go. Prefer it to walk a long history.  - Send the same filters and &#x60;sortBy&#x60; as the request that issued it. A cursor from another &#x60;sortBy&#x60; returns 400. - Not available with &#x60;sortBy&#x3D;status&#x60; or &#x60;sortBy&#x3D;platform&#x60;, or with &#x60;source&#x3D;external&#x60;.  | [optional] |
| **fields** | **String**| Comma-separated list of post fields to return. Each post then carries &#x60;_id&#x60; plus only these fields, which makes large pages much cheaper: leave out &#x60;platforms&#x60;, &#x60;content&#x60;, &#x60;mediaItems&#x60; or &#x60;metadata&#x60; when you do not need them.  Accepted: &#x60;userId&#x60;, &#x60;title&#x60;, &#x60;content&#x60;, &#x60;mediaItems&#x60;, &#x60;platforms&#x60;, &#x60;scheduledFor&#x60;, &#x60;timezone&#x60;, &#x60;status&#x60;, &#x60;tags&#x60;, &#x60;hashtags&#x60;, &#x60;mentions&#x60;, &#x60;visibility&#x60;, &#x60;metadata&#x60;, &#x60;externalId&#x60;, &#x60;recycling&#x60;, &#x60;recycledFromPostId&#x60;, &#x60;queuedFromProfile&#x60;, &#x60;queueId&#x60;, &#x60;createdAt&#x60;, &#x60;updatedAt&#x60;.  An unknown field returns 400 naming it. &#x60;fields&#x3D;_id&#x60; returns ids only. Omit it (or send it empty) for the full post. Not available with &#x60;source&#x3D;external&#x60;.  | [optional] |
| **view** | **String**| &#x60;full&#x60; returns the whole post. &#x60;summary&#x60; returns only what an agent needs to read a page of posts:  - Post: &#x60;_id&#x60;, &#x60;title&#x60;, &#x60;content&#x60;, &#x60;externalId&#x60;, &#x60;status&#x60;, &#x60;scheduledFor&#x60;, &#x60;timezone&#x60;, &#x60;tags&#x60;, &#x60;createdAt&#x60;, &#x60;updatedAt&#x60;, and &#x60;contentNotRetained&#x60; when set. - Each platform: &#x60;platform&#x60;, &#x60;status&#x60;, &#x60;accountId&#x60; (the id), &#x60;username&#x60;, &#x60;scheduledFor&#x60;, &#x60;publishedAt&#x60;, &#x60;platformPostId&#x60;, &#x60;platformPostUrl&#x60;, &#x60;errorMessage&#x60;, &#x60;errorCategory&#x60;. - Left out: the author (&#x60;userId&#x60;), &#x60;mediaItems&#x60;, &#x60;metadata&#x60;, &#x60;recycling&#x60;, and each platform&#39;s custom content, custom media and &#x60;platformSpecificData&#x60;. Null values are left out too.  Works with both sources. Send either &#x60;fields&#x60; or &#x60;view&#x3D;summary&#x60;: both together return 400.  | [optional] [default to full] [enum: full, summary] |
| **updatedSince** | **OffsetDateTime**| Only posts whose &#x60;updatedAt&#x60; is at or after this ISO 8601 timestamp (an offset or &#x60;Z&#x60; required).  &#x60;updatedAt&#x60; moves when the post or any of its platforms changes (an edit, a status change, a platform publishing or failing). To keep a copy in sync, send the time your previous sync started instead of reading every page again.  For a stable walk, pair it with &#x60;sortBy&#x3D;created-asc&#x60; and follow &#x60;pagination.nextCursor&#x60; until it is null: the cursor is keyed on (&#x60;createdAt&#x60;, &#x60;_id&#x60;), which never change, so a post edited during the walk is neither skipped nor repeated, and it comes back on the next sync.  Combines with the other filters and with &#x60;cursor&#x60;. Deleted posts are not returned. Not available with &#x60;source&#x3D;external&#x60;.  | [optional] |
| **externalId** | **String**| Only posts whose &#x60;externalId&#x60; equals this value exactly (case-sensitive). Returns every matching post, since &#x60;externalId&#x60; is not unique.  Combines with the other filters. Not available with &#x60;source&#x3D;external&#x60;.  Values stored in &#x60;metadata&#x60; cannot be filtered: set &#x60;externalId&#x60; on create or update to look a post up by your own id.  | [optional] |
| **source** | **String**| Which collection to read. &#x60;zernio&#x60; (default) returns posts authored through Zernio. &#x60;external&#x60; returns posts synced from the platform (existing/historical posts that were published outside Zernio). Combine with &#x60;accountId&#x60; and paginate via &#x60;page&#x60;/&#x60;limit&#x60; to walk the full synced history (we keep up to the last ~12 months per account). | [optional] [default to zernio] [enum: zernio, external] |
| **status** | **String**| Filter posts to those in one of these statuses. Send one status or a comma-separated list of &#x60;draft&#x60;, &#x60;pending_approval&#x60;, &#x60;scheduled&#x60;, &#x60;publishing&#x60;, &#x60;published&#x60;, &#x60;partial&#x60;, &#x60;failed&#x60; and &#x60;cancelled&#x60;. | [optional] |
| **platform** | **String**| Filter posts to those with at least one destination on one of these platforms. Send one platform or a comma-separated list. Unknown platform names are ignored; when none is known the list is empty. | [optional] |
| **profileId** | **String**| Filter posts to these profiles, drafts filed under them included. Send one profile id (24-char hex ObjectId) or up to 100 comma-separated. A profile you cannot access returns 403. Omit it, or send &#x60;all&#x60; or an empty value, for every profile. | [optional] |
| **createdBy** | **String**| Filter posts to those created by a specific team user (24-char hex ObjectId). | [optional] |
| **fromDate** | **LocalDate**| Zero-padded YYYY-MM-DD, or a full ISO 8601 datetime. An empty value means no date filter; any other malformed value returns 400. The same name the other date-window filters use (ads, analytics). | [optional] |
| **toDate** | **LocalDate**| Zero-padded YYYY-MM-DD, or a full ISO 8601 datetime. An empty value means no date filter; any other malformed value returns 400. The same name the other date-window filters use (ads, analytics). | [optional] |
| **dateFrom** | **LocalDate**| Alias of fromDate, kept for existing callers | [optional] |
| **dateTo** | **LocalDate**| Alias of toDate, kept for existing callers | [optional] |
| **includeHidden** | **Boolean**|  | [optional] [default to false] |
| **search** | **String**| Search posts by text content. Not available with &#x60;source&#x3D;external&#x60; (400). | [optional] |
| **tags** | **String**| Comma-separated tags (at most 20). Returns only posts carrying every listed tag, matched exactly and case-sensitively against the tags set when the post was created. An empty value means no tag filter. &#x60;tag&#x60; is accepted as an alias. | [optional] |
| **sortBy** | **String**| Sort order for results. | [optional] [default to scheduled-desc] [enum: scheduled-desc, scheduled-asc, created-desc, created-asc, status, platform] |
| **accountId** | **String**| Filter posts to those published via a specific account (24-char hex ObjectId). | [optional] |

### Return type

ApiResponse<[**PostsListResponse**](PostsListResponse.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Paginated posts |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | The API key, OAuth grant or team member may not perform this operation. Seven cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard. 6. The key has read-only permission and the operation writes (POST, PATCH, PUT or DELETE, or one of the few GETs that bill per call). The error reads \&quot;This API key has read-only permission. Use a read-write key to perform this action.\&quot; Fix: a read-write key. 7. The member behind the key has read-only access (viewer or approver) and the operation writes: the error reads \&quot;Your access is read-only.\&quot; An approver can only approve or reject the posts of their profiles. Fix: a key of a member with write access.  Cases 1 to 5 are restricted keys (zrk_ prefix). An OAuth grant is refused the same way when its scopes do not cover the resource group. &#x60;required_group&#x60; is set when a resource group is the reason.  An AI app&#39;s connection (OAuth) is refused in one line that names the area it lacks and where to get it: reconnecting Zernio in the app when that grants the area, otherwise the Zernio dashboard or an API key with the area enabled.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## pinPost

> PinPostResponse pinPost(postId, pinPostRequest)

Pin post

Pins a published Facebook Page post to the top of its Page. Only Facebook posts can be pinned; any other platform answers 400 &#x60;platform_not_supported&#x60;. Works for posts on Pages connected through Facebook Login. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        PinPostRequest pinPostRequest = new PinPostRequest(); // PinPostRequest | 
        try {
            PinPostResponse result = apiInstance.pinPost(postId, pinPostRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#pinPost");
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
| **postId** | **String**|  | |
| **pinPostRequest** | [**PinPostRequest**](PinPostRequest.md)|  | |

### Return type

[**PinPostResponse**](PinPostResponse.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Pin applied on Facebook |  -  |
| **400** | Invalid request: invalid postId or accountId, the post or the chosen account is not on Facebook (&#x60;platform_not_supported&#x60;), the Facebook entry is not published or has no platform post ID, no access token, or Facebook rejected the change. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post was published to several Facebook accounts and no accountId was sent (ambiguous_account).  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **500** | Facebook API call failed |  -  |

## pinPostWithHttpInfo

> ApiResponse<PinPostResponse> pinPost pinPostWithHttpInfo(postId, pinPostRequest)

Pin post

Pins a published Facebook Page post to the top of its Page. Only Facebook posts can be pinned; any other platform answers 400 &#x60;platform_not_supported&#x60;. Works for posts on Pages connected through Facebook Login. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        PinPostRequest pinPostRequest = new PinPostRequest(); // PinPostRequest | 
        try {
            ApiResponse<PinPostResponse> response = apiInstance.pinPostWithHttpInfo(postId, pinPostRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#pinPost");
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
| **postId** | **String**|  | |
| **pinPostRequest** | [**PinPostRequest**](PinPostRequest.md)|  | |

### Return type

ApiResponse<[**PinPostResponse**](PinPostResponse.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Pin applied on Facebook |  -  |
| **400** | Invalid request: invalid postId or accountId, the post or the chosen account is not on Facebook (&#x60;platform_not_supported&#x60;), the Facebook entry is not published or has no platform post ID, no access token, or Facebook rejected the change. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post was published to several Facebook accounts and no accountId was sent (ambiguous_account).  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **500** | Facebook API call failed |  -  |


## retryPost

> PostRetryResponse retryPost(postId, postRetryRequest)

Retry failed post

Immediately retries publishing a failed or partial post and returns the updated post with a per-platform result.  - Without a body, every failed or pending platform is retried. - On a &#x60;publishing&#x60; post, only the failed platforms are retried, and the waiting ones are left alone. Listing a waiting one in &#x60;platforms&#x60; answers 400 &#x60;invalid_resource_state&#x60; and retries nothing. - Pass &#x60;platforms&#x60; to retry only some of them, for example the one platform that failed on a partial post. Platforms not listed are left alone. - Prefer this over creating the post again, which posts a second time to the platforms that already published. - If a platform&#39;s error says the post may already be live, check the profile before retrying: a retry sends the post again and can publish it twice.  A retry never collides with its own post in the 24-hour duplicate-content check. It still answers 409 when another post with identical content published, or is about to publish, to the same account. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        PostRetryRequest postRetryRequest = new PostRetryRequest(); // PostRetryRequest | 
        try {
            PostRetryResponse result = apiInstance.retryPost(postId, postRetryRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#retryPost");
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
| **postId** | **String**|  | |
| **postRetryRequest** | [**PostRetryRequest**](PostRetryRequest.md)|  | [optional] |

### Return type

[**PostRetryResponse**](PostRetryResponse.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Retry successful |  -  |
| **207** | The retry ran, but publishing did not fully succeed. Covers both a partial publish and a retry in which no platform published.  **207 is a 2xx status**, so &#x60;fetch(...).ok&#x60; is &#x60;true&#x60; and axios resolves. Branch on the status code explicitly.  &#x60;platformResults&#x60; says, per platform, whether this request retried it and how it ended (&#x60;status&#x60;, &#x60;error&#x60;, &#x60;errorCategory&#x60;). &#x60;post.status&#x60; is &#x60;partial&#x60;, &#x60;failed&#x60;, or &#x60;scheduled&#x60; when transient errors will be retried automatically.  |  -  |
| **202** | Balance billing only. The post was saved, but its X platform found the balance at $0 even after auto top-up.  - The X platform is waiting (&#x60;post.platforms[].status: pending&#x60;, &#x60;errorMessage&#x60; says why) instead of publishing. - It publishes within minutes of the balance being funded. - It fails with \&quot;Your balance was $0\&quot; if the balance is still $0 after 24 hours. - Other platforms in &#x60;platformResults&#x60; published or failed as usual.  This is not \&quot;publishing in progress\&quot;: send the user to Billing to add funds. Usually the request is refused with 402 &#x60;insufficient_balance&#x60; before anything is saved; 202 covers a balance that reached $0 during the publish.  |  -  |
| **400** | Invalid request or state. Distinguish by the &#x60;code&#x60; field:  - &#x60;ACCOUNT_NOTIFICATION_ONLY&#x60;: the account of a platform is connected for notifications only (&#x60;purpose&#x3D;notifications&#x60;) and cannot publish. Reconnect it without the purpose, then retry. - &#x60;invalid_field_value&#x60;: the post has no platform matching an entry of &#x60;platforms&#x60;. - &#x60;invalid_resource_state&#x60;: the matching platform is not failed or pending (for example it already published), or it is still waiting on a &#x60;publishing&#x60; post, where only failed platforms can be retried. Nothing is retried, even if a failed platform is listed too.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | Payment required, and the post was not changed. Either the account owner has a failed payment, or (balance billing) the post retries to X and the balance is at $0 after auto top-up tried the saved card: code &#x60;insufficient_balance&#x60; or &#x60;usage_limit_reached&#x60;, add funds at &#x60;funding_url&#x60;, then retry.  Also 402 &#x60;PAYMENT_REQUIRED&#x60; (with &#x60;billingUrl&#x60;) while the account is paused, and 402 &#x60;workspace_billing_required&#x60; on a write by an API key or OAuth token while its workspace has no billing set up. |  -  |
| **403** | Forbidden. Distinguish by the &#x60;code&#x60; field:  - &#x60;ACCOUNT_NOT_ENABLED_FOR_POSTING&#x60;: a target account was connected for ads only (&#x60;enabled: false&#x60;) and cannot be posted to. Connect it as a posting account, then retry. - &#x60;PROFILE_OVER_LIMIT&#x60;: a target account belongs to a profile beyond the plan&#39;s profile limit. - &#x60;account_read_only&#x60;: a target account was connected read-only. &#x60;details.requiredScope&#x60; is &#x60;posting&#x60;. Reconnect it without &#x60;scopes&#x60;, or with &#x60;posting&#x60;, then retry. - &#x60;insufficient_permissions&#x60;: the post is not accessible to the caller.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post is currently publishing, or another post with identical content is already active for the account within 24 hours (&#x60;details&#x60; carries &#x60;platform&#x60;, &#x60;accountId&#x60; and &#x60;existingPostId&#x60;). The post was not changed.  Failed platforms of a publishing post are retried, without this 409, when the others are only waiting for a later time, or for their account to be reconnected or unparked.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **422** | Invalid resource state (&#x60;invalid_resource_state&#x60;): this team does not retain content and the post text was cleared once publishing finished, so the post cannot be changed or published again. Create a new post instead. |  -  |
| **429** | Rate limit exceeded. Possible causes: API rate limit (requests per minute) or account cooldown (temporarily rate-limited due to repeated errors).  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## retryPostWithHttpInfo

> ApiResponse<PostRetryResponse> retryPost retryPostWithHttpInfo(postId, postRetryRequest)

Retry failed post

Immediately retries publishing a failed or partial post and returns the updated post with a per-platform result.  - Without a body, every failed or pending platform is retried. - On a &#x60;publishing&#x60; post, only the failed platforms are retried, and the waiting ones are left alone. Listing a waiting one in &#x60;platforms&#x60; answers 400 &#x60;invalid_resource_state&#x60; and retries nothing. - Pass &#x60;platforms&#x60; to retry only some of them, for example the one platform that failed on a partial post. Platforms not listed are left alone. - Prefer this over creating the post again, which posts a second time to the platforms that already published. - If a platform&#39;s error says the post may already be live, check the profile before retrying: a retry sends the post again and can publish it twice.  A retry never collides with its own post in the 24-hour duplicate-content check. It still answers 409 when another post with identical content published, or is about to publish, to the same account. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        PostRetryRequest postRetryRequest = new PostRetryRequest(); // PostRetryRequest | 
        try {
            ApiResponse<PostRetryResponse> response = apiInstance.retryPostWithHttpInfo(postId, postRetryRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#retryPost");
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
| **postId** | **String**|  | |
| **postRetryRequest** | [**PostRetryRequest**](PostRetryRequest.md)|  | [optional] |

### Return type

ApiResponse<[**PostRetryResponse**](PostRetryResponse.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Retry successful |  -  |
| **207** | The retry ran, but publishing did not fully succeed. Covers both a partial publish and a retry in which no platform published.  **207 is a 2xx status**, so &#x60;fetch(...).ok&#x60; is &#x60;true&#x60; and axios resolves. Branch on the status code explicitly.  &#x60;platformResults&#x60; says, per platform, whether this request retried it and how it ended (&#x60;status&#x60;, &#x60;error&#x60;, &#x60;errorCategory&#x60;). &#x60;post.status&#x60; is &#x60;partial&#x60;, &#x60;failed&#x60;, or &#x60;scheduled&#x60; when transient errors will be retried automatically.  |  -  |
| **202** | Balance billing only. The post was saved, but its X platform found the balance at $0 even after auto top-up.  - The X platform is waiting (&#x60;post.platforms[].status: pending&#x60;, &#x60;errorMessage&#x60; says why) instead of publishing. - It publishes within minutes of the balance being funded. - It fails with \&quot;Your balance was $0\&quot; if the balance is still $0 after 24 hours. - Other platforms in &#x60;platformResults&#x60; published or failed as usual.  This is not \&quot;publishing in progress\&quot;: send the user to Billing to add funds. Usually the request is refused with 402 &#x60;insufficient_balance&#x60; before anything is saved; 202 covers a balance that reached $0 during the publish.  |  -  |
| **400** | Invalid request or state. Distinguish by the &#x60;code&#x60; field:  - &#x60;ACCOUNT_NOTIFICATION_ONLY&#x60;: the account of a platform is connected for notifications only (&#x60;purpose&#x3D;notifications&#x60;) and cannot publish. Reconnect it without the purpose, then retry. - &#x60;invalid_field_value&#x60;: the post has no platform matching an entry of &#x60;platforms&#x60;. - &#x60;invalid_resource_state&#x60;: the matching platform is not failed or pending (for example it already published), or it is still waiting on a &#x60;publishing&#x60; post, where only failed platforms can be retried. Nothing is retried, even if a failed platform is listed too.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | Payment required, and the post was not changed. Either the account owner has a failed payment, or (balance billing) the post retries to X and the balance is at $0 after auto top-up tried the saved card: code &#x60;insufficient_balance&#x60; or &#x60;usage_limit_reached&#x60;, add funds at &#x60;funding_url&#x60;, then retry.  Also 402 &#x60;PAYMENT_REQUIRED&#x60; (with &#x60;billingUrl&#x60;) while the account is paused, and 402 &#x60;workspace_billing_required&#x60; on a write by an API key or OAuth token while its workspace has no billing set up. |  -  |
| **403** | Forbidden. Distinguish by the &#x60;code&#x60; field:  - &#x60;ACCOUNT_NOT_ENABLED_FOR_POSTING&#x60;: a target account was connected for ads only (&#x60;enabled: false&#x60;) and cannot be posted to. Connect it as a posting account, then retry. - &#x60;PROFILE_OVER_LIMIT&#x60;: a target account belongs to a profile beyond the plan&#39;s profile limit. - &#x60;account_read_only&#x60;: a target account was connected read-only. &#x60;details.requiredScope&#x60; is &#x60;posting&#x60;. Reconnect it without &#x60;scopes&#x60;, or with &#x60;posting&#x60;, then retry. - &#x60;insufficient_permissions&#x60;: the post is not accessible to the caller.  |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post is currently publishing, or another post with identical content is already active for the account within 24 hours (&#x60;details&#x60; carries &#x60;platform&#x60;, &#x60;accountId&#x60; and &#x60;existingPostId&#x60;). The post was not changed.  Failed platforms of a publishing post are retried, without this 409, when the others are only waiting for a later time, or for their account to be reconnected or unparked.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **422** | Invalid resource state (&#x60;invalid_resource_state&#x60;): this team does not retain content and the post text was cleared once publishing finished, so the post cannot be changed or published again. Create a new post instead. |  -  |
| **429** | Rate limit exceeded. Possible causes: API rate limit (requests per minute) or account cooldown (temporarily rate-limited due to repeated errors).  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## reviewPost

> PostGetResponse reviewPost(postId, reviewPostRequest)

Approve or reject a post

Approves or rejects a post saved with &#x60;requiresApproval: true&#x60; (status &#x60;pending_approval&#x60;). &#x60;approve&#x60; schedules the post for its &#x60;scheduledFor&#x60; and fires the &#x60;post.scheduled&#x60; webhook. When that time has already passed, the post publishes within a couple of minutes. &#x60;reject&#x60; returns the post to &#x60;draft&#x60;.  Team members who can approve a post get one email every 15 minutes listing the posts sent for their approval.  The decision, the optional &#x60;comment&#x60;, the reviewer&#39;s user id and the time are kept on the post as &#x60;metadata.review&#x60;. Returns 409 when the post is not &#x60;pending_approval&#x60;.  Any team member who can write in one of the post&#39;s profiles may review it, and so may an &#x60;approver&#x60; (a role that can only see and review posts in its profiles). A &#x60;viewer&#x60; cannot. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        ReviewPostRequest reviewPostRequest = new ReviewPostRequest(); // ReviewPostRequest | 
        try {
            PostGetResponse result = apiInstance.reviewPost(postId, reviewPostRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#reviewPost");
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
| **postId** | **String**|  | |
| **reviewPostRequest** | [**ReviewPostRequest**](ReviewPostRequest.md)|  | |

### Return type

[**PostGetResponse**](PostGetResponse.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The reviewed post |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post is not pending_approval (code: invalid_resource_state), for example because it was already approved or rejected. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## reviewPostWithHttpInfo

> ApiResponse<PostGetResponse> reviewPost reviewPostWithHttpInfo(postId, reviewPostRequest)

Approve or reject a post

Approves or rejects a post saved with &#x60;requiresApproval: true&#x60; (status &#x60;pending_approval&#x60;). &#x60;approve&#x60; schedules the post for its &#x60;scheduledFor&#x60; and fires the &#x60;post.scheduled&#x60; webhook. When that time has already passed, the post publishes within a couple of minutes. &#x60;reject&#x60; returns the post to &#x60;draft&#x60;.  Team members who can approve a post get one email every 15 minutes listing the posts sent for their approval.  The decision, the optional &#x60;comment&#x60;, the reviewer&#39;s user id and the time are kept on the post as &#x60;metadata.review&#x60;. Returns 409 when the post is not &#x60;pending_approval&#x60;.  Any team member who can write in one of the post&#39;s profiles may review it, and so may an &#x60;approver&#x60; (a role that can only see and review posts in its profiles). A &#x60;viewer&#x60; cannot. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        ReviewPostRequest reviewPostRequest = new ReviewPostRequest(); // ReviewPostRequest | 
        try {
            ApiResponse<PostGetResponse> response = apiInstance.reviewPostWithHttpInfo(postId, reviewPostRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#reviewPost");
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
| **postId** | **String**|  | |
| **reviewPostRequest** | [**ReviewPostRequest**](ReviewPostRequest.md)|  | |

### Return type

ApiResponse<[**PostGetResponse**](PostGetResponse.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The reviewed post |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post is not pending_approval (code: invalid_resource_state), for example because it was already approved or rejected. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## setPostCommentsEnabled

> SetPostCommentsEnabledResponse setPostCommentsEnabled(postId, setPostCommentsEnabledRequest)

Turn comments on or off

Turns comments on or off on a published Instagram post, Reel or carousel, after publishing. Works for accounts connected through Instagram Login and through Facebook Login.  Only Instagram posts are supported; any other platform answers 400 &#x60;platform_not_supported&#x60;. To turn comments off at publish time instead, send &#x60;commentsEnabled: false&#x60; in the Instagram platform options when creating the post. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        SetPostCommentsEnabledRequest setPostCommentsEnabledRequest = new SetPostCommentsEnabledRequest(); // SetPostCommentsEnabledRequest | 
        try {
            SetPostCommentsEnabledResponse result = apiInstance.setPostCommentsEnabled(postId, setPostCommentsEnabledRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#setPostCommentsEnabled");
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
| **postId** | **String**|  | |
| **setPostCommentsEnabledRequest** | [**SetPostCommentsEnabledRequest**](SetPostCommentsEnabledRequest.md)|  | |

### Return type

[**SetPostCommentsEnabledResponse**](SetPostCommentsEnabledResponse.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Comments setting applied on Instagram |  -  |
| **400** | Invalid request: invalid postId, accountId or enabled, the post or the chosen account is not on Instagram (&#x60;platform_not_supported&#x60;), the Instagram entry is not published or has no platform post ID, no access token, or Instagram rejected the change. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post was published to several Instagram accounts and no accountId was sent (ambiguous_account).  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **500** | Instagram API call failed |  -  |

## setPostCommentsEnabledWithHttpInfo

> ApiResponse<SetPostCommentsEnabledResponse> setPostCommentsEnabled setPostCommentsEnabledWithHttpInfo(postId, setPostCommentsEnabledRequest)

Turn comments on or off

Turns comments on or off on a published Instagram post, Reel or carousel, after publishing. Works for accounts connected through Instagram Login and through Facebook Login.  Only Instagram posts are supported; any other platform answers 400 &#x60;platform_not_supported&#x60;. To turn comments off at publish time instead, send &#x60;commentsEnabled: false&#x60; in the Instagram platform options when creating the post. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        SetPostCommentsEnabledRequest setPostCommentsEnabledRequest = new SetPostCommentsEnabledRequest(); // SetPostCommentsEnabledRequest | 
        try {
            ApiResponse<SetPostCommentsEnabledResponse> response = apiInstance.setPostCommentsEnabledWithHttpInfo(postId, setPostCommentsEnabledRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#setPostCommentsEnabled");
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
| **postId** | **String**|  | |
| **setPostCommentsEnabledRequest** | [**SetPostCommentsEnabledRequest**](SetPostCommentsEnabledRequest.md)|  | |

### Return type

ApiResponse<[**SetPostCommentsEnabledResponse**](SetPostCommentsEnabledResponse.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Comments setting applied on Instagram |  -  |
| **400** | Invalid request: invalid postId, accountId or enabled, the post or the chosen account is not on Instagram (&#x60;platform_not_supported&#x60;), the Instagram entry is not published or has no platform post ID, no access token, or Instagram rejected the change. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post was published to several Instagram accounts and no accountId was sent (ambiguous_account).  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **500** | Instagram API call failed |  -  |


## unpinPost

> PinPostResponse unpinPost(postId, pinPostRequest)

Unpin post

Unpins a published Facebook Page post from the top of its Page. Only Facebook posts can be unpinned; any other platform answers 400 &#x60;platform_not_supported&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        PinPostRequest pinPostRequest = new PinPostRequest(); // PinPostRequest | 
        try {
            PinPostResponse result = apiInstance.unpinPost(postId, pinPostRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#unpinPost");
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
| **postId** | **String**|  | |
| **pinPostRequest** | [**PinPostRequest**](PinPostRequest.md)|  | |

### Return type

[**PinPostResponse**](PinPostResponse.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Unpin applied on Facebook |  -  |
| **400** | Invalid request: invalid postId or accountId, the post or the chosen account is not on Facebook (&#x60;platform_not_supported&#x60;), the Facebook entry is not published or has no platform post ID, no access token, or Facebook rejected the change. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post was published to several Facebook accounts and no accountId was sent (ambiguous_account).  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **500** | Facebook API call failed |  -  |

## unpinPostWithHttpInfo

> ApiResponse<PinPostResponse> unpinPost unpinPostWithHttpInfo(postId, pinPostRequest)

Unpin post

Unpins a published Facebook Page post from the top of its Page. Only Facebook posts can be unpinned; any other platform answers 400 &#x60;platform_not_supported&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        PinPostRequest pinPostRequest = new PinPostRequest(); // PinPostRequest | 
        try {
            ApiResponse<PinPostResponse> response = apiInstance.unpinPostWithHttpInfo(postId, pinPostRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#unpinPost");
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
| **postId** | **String**|  | |
| **pinPostRequest** | [**PinPostRequest**](PinPostRequest.md)|  | |

### Return type

ApiResponse<[**PinPostResponse**](PinPostResponse.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Unpin applied on Facebook |  -  |
| **400** | Invalid request: invalid postId or accountId, the post or the chosen account is not on Facebook (&#x60;platform_not_supported&#x60;), the Facebook entry is not published or has no platform post ID, no access token, or Facebook rejected the change. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post was published to several Facebook accounts and no accountId was sent (ambiguous_account).  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **500** | Facebook API call failed |  -  |


## unpublishPost

> UnpublishPost200Response unpublishPost(postId, unpublishPostRequest)

Unpublish post

Deletes a published post from the specified platform. The post record in Zernio is kept but its status is updated to cancelled. Not supported on Instagram, TikTok, or Snapchat. Threaded posts delete all items. YouTube deletion is permanent. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        UnpublishPostRequest unpublishPostRequest = new UnpublishPostRequest(); // UnpublishPostRequest | 
        try {
            UnpublishPost200Response result = apiInstance.unpublishPost(postId, unpublishPostRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#unpublishPost");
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
| **postId** | **String**|  | |
| **unpublishPostRequest** | [**UnpublishPostRequest**](UnpublishPostRequest.md)|  | |

### Return type

[**UnpublishPost200Response**](UnpublishPost200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Post deleted from platform |  -  |
| **400** | Invalid request: platform not supported for deletion, post not on that platform (or not for the given accountId), not published, no platform post ID, or no access token. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post was published to several accounts on this platform and no accountId was sent (ambiguous_account).  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **500** | Platform API deletion failed |  -  |

## unpublishPostWithHttpInfo

> ApiResponse<UnpublishPost200Response> unpublishPost unpublishPostWithHttpInfo(postId, unpublishPostRequest)

Unpublish post

Deletes a published post from the specified platform. The post record in Zernio is kept but its status is updated to cancelled. Not supported on Instagram, TikTok, or Snapchat. Threaded posts delete all items. YouTube deletion is permanent. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        UnpublishPostRequest unpublishPostRequest = new UnpublishPostRequest(); // UnpublishPostRequest | 
        try {
            ApiResponse<UnpublishPost200Response> response = apiInstance.unpublishPostWithHttpInfo(postId, unpublishPostRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#unpublishPost");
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
| **postId** | **String**|  | |
| **unpublishPostRequest** | [**UnpublishPostRequest**](UnpublishPostRequest.md)|  | |

### Return type

ApiResponse<[**UnpublishPost200Response**](UnpublishPost200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Post deleted from platform |  -  |
| **400** | Invalid request: platform not supported for deletion, post not on that platform (or not for the given accountId), not published, no platform post ID, or no access token. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post was published to several accounts on this platform and no accountId was sent (ambiguous_account).  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  Analytics reads count on a 10-second window holding a sixth of the per-minute limit instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **500** | Platform API deletion failed |  -  |


## updatePost

> PostUpdateResponse updatePost(postId, updatePostRequest)

Update post

Update an existing post. Draft, scheduled, failed, partial, and cancelled posts can be edited. Published posts can only have their recycling config and &#x60;externalId&#x60; updated: to change the text of a live post, use &#x60;POST /v1/posts/{postId}/edit&#x60;.  To promote a draft to scheduled, send &#x60;isDraft: false&#x60; together with &#x60;scheduledFor&#x60; (or &#x60;publishNow: true&#x60;, or &#x60;queuedFromProfile&#x60;). If &#x60;isDraft&#x60; is omitted the post keeps its current draft status, so sending only &#x60;scheduledFor&#x60; to a draft returns 200 but the post remains a draft.  Non-draft updates run the same per-platform validation as post creation (media requirements, platform-specific field rules, etc.) against the resulting platforms, returning 400 on failure. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        UpdatePostRequest updatePostRequest = new UpdatePostRequest(); // UpdatePostRequest | 
        try {
            PostUpdateResponse result = apiInstance.updatePost(postId, updatePostRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#updatePost");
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
| **postId** | **String**|  | |
| **updatePostRequest** | [**UpdatePostRequest**](UpdatePostRequest.md)|  | |

### Return type

[**PostUpdateResponse**](PostUpdateResponse.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Post updated |  -  |
| **207** | The post was updated, but the inline publish that followed did not fully succeed.  **207 is a 2xx status**, so &#x60;fetch(...).ok&#x60; is &#x60;true&#x60; and axios resolves. Branch on the status code explicitly.  Read &#x60;post.status&#x60;: &#x60;partial&#x60; (some platforms published), &#x60;failed&#x60; (none published, terminal), or &#x60;scheduled&#x60; (transient errors, platforms reset to &#x60;pending&#x60;, Zernio retries automatically and this is not a failure). &#x60;platformResults&#x60; is omitted when the attempt aborted before producing per-platform results; &#x60;post.platforms[]&#x60; is always present.  |  -  |
| **202** | Balance billing only. The post was saved, but its X platform found the balance at $0 even after auto top-up.  - The X platform is waiting (&#x60;post.platforms[].status: pending&#x60;, &#x60;errorMessage&#x60; says why) instead of publishing. - It publishes within minutes of the balance being funded. - It fails with \&quot;Your balance was $0\&quot; if the balance is still $0 after 24 hours. - Other platforms in &#x60;platformResults&#x60; published or failed as usual.  This is not \&quot;publishing in progress\&quot;: send the user to Billing to add funds. Usually the request is refused with 402 &#x60;insufficient_balance&#x60; before anything is saved; 202 covers a balance that reached $0 during the publish.  |  -  |
| **402** | Balance billing only. &#x60;publishNow: true&#x60; targets X, and the balance is at $0 after auto top-up tried the saved card (code &#x60;insufficient_balance&#x60; or &#x60;usage_limit_reached&#x60;). The post was not changed. Add funds at &#x60;funding_url&#x60;, then send the request again.  Also 402 &#x60;PAYMENT_REQUIRED&#x60; (with &#x60;billingUrl&#x60;) while the account is paused, and 402 &#x60;workspace_billing_required&#x60; on a write by an API key or OAuth token while its workspace has no billing set up. |  -  |
| **400** | Invalid request. &#x60;code: ACCOUNT_NOTIFICATION_ONLY&#x60; means a target account is connected for notifications only (&#x60;purpose&#x3D;notifications&#x60;) and cannot publish; reconnect it without the purpose to publish with it. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. A target &#x60;accountId&#x60; exists but does not belong to the authenticated user, is disconnected (&#x60;code: ACCOUNT_DISCONNECTED&#x60;), or was connected read-only (&#x60;code: account_read_only&#x60;, &#x60;details.requiredScope: posting&#x60;: reconnect it without &#x60;scopes&#x60;, or with &#x60;posting&#x60;).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The post does not exist, or a target &#x60;accountId&#x60; does not exist (&#x60;code: account_not_found&#x60;: the account was deleted or reconnected under a new ID, so refresh account IDs from &#x60;GET /v1/accounts&#x60;).  Code &#x60;user_not_found&#x60;: the user record behind the request was not found. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention, metrics/insights) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers. Resets at midnight Pacific Time. - **YouTube Analytics answers:** no 429 for that quota. With a saved copy of the report you get 200 with that copy; without one, 503 below. - **YouTube Analytics envelope:** &#x60;503&#x60; with &#x60;code: temporarily_unavailable&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to midnight Pacific (60 seconds for Google&#39;s per-minute throttle). Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once. - **Inbox comment writes:** a platform &#x60;429&#x60; on a reply, edit, hide, unhide, pin, unpin, like, unlike or YouTube moderation (such as TikTok&#39;s on pins) returns 429 &#x60;rate_limited&#x60; with &#x60;Retry-After&#x60; (the platform&#39;s value when sent, else the platform default). - **Meta and Threads comment writes:** Meta&#39;s rate-limit codes (4, 17, 32, 613, 80000-80014 and Threads 80016) return the same 429, even when Meta answers HTTP 400 or 403. - **YouTube comments and likes:** YouTube refuses a spent daily quota with a 403. Reading one post&#39;s comments, replies, deletes, moderation and video likes return it as 429 &#x60;rate_limited&#x60; with &#x60;platform: youtube&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to midnight Pacific.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **503** | An upstream service or database is temporarily unavailable. Retry after the indicated delay. A timed-out write may have completed upstream; check its outcome before resubmitting. |  * Retry-After - Minimum delay in seconds before retrying. <br>  |
| **409** | Conflict. One of:  - &#x60;queue_slot_conflict&#x60;: the requested scheduledFor collides with another post already in that slot of the same queue. Choose a different time, omit scheduledFor to let the queue assign the next open slot, or send queueId: null to schedule outside the queue. - &#x60;invalid_resource_state&#x60;: requiresApproval was sent on a post that is not a draft.  - &#x60;invalid_resource_state&#x60;: &#x60;publishNow: true&#x60; without &#x60;platforms&#x60; on a post whose only platforms left to publish have failed. Use &#x60;POST /v1/posts/{postId}/retry&#x60;.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **422** | Invalid resource state (&#x60;invalid_resource_state&#x60;): this team does not retain content and the post text was cleared once publishing finished, so the post cannot be changed or published again. Create a new post instead. |  -  |

## updatePostWithHttpInfo

> ApiResponse<PostUpdateResponse> updatePost updatePostWithHttpInfo(postId, updatePostRequest)

Update post

Update an existing post. Draft, scheduled, failed, partial, and cancelled posts can be edited. Published posts can only have their recycling config and &#x60;externalId&#x60; updated: to change the text of a live post, use &#x60;POST /v1/posts/{postId}/edit&#x60;.  To promote a draft to scheduled, send &#x60;isDraft: false&#x60; together with &#x60;scheduledFor&#x60; (or &#x60;publishNow: true&#x60;, or &#x60;queuedFromProfile&#x60;). If &#x60;isDraft&#x60; is omitted the post keeps its current draft status, so sending only &#x60;scheduledFor&#x60; to a draft returns 200 but the post remains a draft.  Non-draft updates run the same per-platform validation as post creation (media requirements, platform-specific field rules, etc.) against the resulting platforms, returning 400 on failure. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | 
        UpdatePostRequest updatePostRequest = new UpdatePostRequest(); // UpdatePostRequest | 
        try {
            ApiResponse<PostUpdateResponse> response = apiInstance.updatePostWithHttpInfo(postId, updatePostRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#updatePost");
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
| **postId** | **String**|  | |
| **updatePostRequest** | [**UpdatePostRequest**](UpdatePostRequest.md)|  | |

### Return type

ApiResponse<[**PostUpdateResponse**](PostUpdateResponse.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Post updated |  -  |
| **207** | The post was updated, but the inline publish that followed did not fully succeed.  **207 is a 2xx status**, so &#x60;fetch(...).ok&#x60; is &#x60;true&#x60; and axios resolves. Branch on the status code explicitly.  Read &#x60;post.status&#x60;: &#x60;partial&#x60; (some platforms published), &#x60;failed&#x60; (none published, terminal), or &#x60;scheduled&#x60; (transient errors, platforms reset to &#x60;pending&#x60;, Zernio retries automatically and this is not a failure). &#x60;platformResults&#x60; is omitted when the attempt aborted before producing per-platform results; &#x60;post.platforms[]&#x60; is always present.  |  -  |
| **202** | Balance billing only. The post was saved, but its X platform found the balance at $0 even after auto top-up.  - The X platform is waiting (&#x60;post.platforms[].status: pending&#x60;, &#x60;errorMessage&#x60; says why) instead of publishing. - It publishes within minutes of the balance being funded. - It fails with \&quot;Your balance was $0\&quot; if the balance is still $0 after 24 hours. - Other platforms in &#x60;platformResults&#x60; published or failed as usual.  This is not \&quot;publishing in progress\&quot;: send the user to Billing to add funds. Usually the request is refused with 402 &#x60;insufficient_balance&#x60; before anything is saved; 202 covers a balance that reached $0 during the publish.  |  -  |
| **402** | Balance billing only. &#x60;publishNow: true&#x60; targets X, and the balance is at $0 after auto top-up tried the saved card (code &#x60;insufficient_balance&#x60; or &#x60;usage_limit_reached&#x60;). The post was not changed. Add funds at &#x60;funding_url&#x60;, then send the request again.  Also 402 &#x60;PAYMENT_REQUIRED&#x60; (with &#x60;billingUrl&#x60;) while the account is paused, and 402 &#x60;workspace_billing_required&#x60; on a write by an API key or OAuth token while its workspace has no billing set up. |  -  |
| **400** | Invalid request. &#x60;code: ACCOUNT_NOTIFICATION_ONLY&#x60; means a target account is connected for notifications only (&#x60;purpose&#x3D;notifications&#x60;) and cannot publish; reconnect it without the purpose to publish with it. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. A target &#x60;accountId&#x60; exists but does not belong to the authenticated user, is disconnected (&#x60;code: ACCOUNT_DISCONNECTED&#x60;), or was connected read-only (&#x60;code: account_read_only&#x60;, &#x60;details.requiredScope: posting&#x60;: reconnect it without &#x60;scopes&#x60;, or with &#x60;posting&#x60;).  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The post does not exist, or a target &#x60;accountId&#x60; does not exist (&#x60;code: account_not_found&#x60;: the account was deleted or reconnected under a new ID, so refresh account IDs from &#x60;GET /v1/accounts&#x60;).  Code &#x60;user_not_found&#x60;: the user record behind the request was not found. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention, metrics/insights) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers. Resets at midnight Pacific Time. - **YouTube Analytics answers:** no 429 for that quota. With a saved copy of the report you get 200 with that copy; without one, 503 below. - **YouTube Analytics envelope:** &#x60;503&#x60; with &#x60;code: temporarily_unavailable&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to midnight Pacific (60 seconds for Google&#39;s per-minute throttle). Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once. - **Inbox comment writes:** a platform &#x60;429&#x60; on a reply, edit, hide, unhide, pin, unpin, like, unlike or YouTube moderation (such as TikTok&#39;s on pins) returns 429 &#x60;rate_limited&#x60; with &#x60;Retry-After&#x60; (the platform&#39;s value when sent, else the platform default). - **Meta and Threads comment writes:** Meta&#39;s rate-limit codes (4, 17, 32, 613, 80000-80014 and Threads 80016) return the same 429, even when Meta answers HTTP 400 or 403. - **YouTube comments and likes:** YouTube refuses a spent daily quota with a 403. Reading one post&#39;s comments, replies, deletes, moderation and video likes return it as 429 &#x60;rate_limited&#x60; with &#x60;platform: youtube&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to midnight Pacific.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |
| **503** | An upstream service or database is temporarily unavailable. Retry after the indicated delay. A timed-out write may have completed upstream; check its outcome before resubmitting. |  * Retry-After - Minimum delay in seconds before retrying. <br>  |
| **409** | Conflict. One of:  - &#x60;queue_slot_conflict&#x60;: the requested scheduledFor collides with another post already in that slot of the same queue. Choose a different time, omit scheduledFor to let the queue assign the next open slot, or send queueId: null to schedule outside the queue. - &#x60;invalid_resource_state&#x60;: requiresApproval was sent on a post that is not a draft.  - &#x60;invalid_resource_state&#x60;: &#x60;publishNow: true&#x60; without &#x60;platforms&#x60; on a post whose only platforms left to publish have failed. Use &#x60;POST /v1/posts/{postId}/retry&#x60;.  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **422** | Invalid resource state (&#x60;invalid_resource_state&#x60;): this team does not retain content and the post text was cleared once publishing finished, so the post cannot be changed or published again. Create a new post instead. |  -  |


## updatePostMetadata

> UpdatePostMetadata200Response updatePostMetadata(postId, updatePostMetadataRequest)

Update post metadata

Updates metadata of a published video on the specified platform without re-uploading. Supported on YouTube and Facebook. At least one updatable field is required.  ### Platforms  - YouTube: every field below. - Facebook: &#x60;thumbnailUrl&#x60; only, on a feed video or Reel published through Zernio (post-based mode). It replaces the video&#39;s cover. Any other field, a Story, a non-video post, or direct &#x60;videoId&#x60; mode returns 400. - Instagram: not supported. Meta does not allow changing a Reel or video cover after publishing, so set &#x60;instagramThumbnail&#x60; when creating the post.  ### Two modes  1. Post-based (video published through Zernio): pass the Zernio postId in the URL and platform in the body. 2. Direct video ID (YouTube only, video uploaded outside Zernio): use _ as the postId, and pass videoId + accountId + platform in the body. The accountId is the Zernio account ID for the connected YouTube channel. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | Zernio post ID, or \"_\" when using direct video ID mode
        UpdatePostMetadataRequest updatePostMetadataRequest = new UpdatePostMetadataRequest(); // UpdatePostMetadataRequest | 
        try {
            UpdatePostMetadata200Response result = apiInstance.updatePostMetadata(postId, updatePostMetadataRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#updatePostMetadata");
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
| **postId** | **String**| Zernio post ID, or \&quot;_\&quot; when using direct video ID mode | |
| **updatePostMetadataRequest** | [**UpdatePostMetadataRequest**](UpdatePostMetadataRequest.md)|  | |

### Return type

[**UpdatePostMetadata200Response**](UpdatePostMetadata200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Metadata updated successfully |  -  |
| **400** | Invalid request: unsupported platform, a field the platform does not support (Facebook accepts only thumbnailUrl), post not published, a Facebook post that is not a feed video or Reel, missing fields, validation error, or the thumbnail could not be set. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post was published to several accounts on this platform and no accountId was sent (ambiguous_account).  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **429** | YouTube rate-limited the thumbnail upload for the channel (uploadRateLimitExceeded). Retry later, not immediately.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |
| **500** | Platform API update failed |  -  |
| **503** | Facebook is still processing the video, so the cover cannot be set yet. Retry in a few minutes. |  -  |

## updatePostMetadataWithHttpInfo

> ApiResponse<UpdatePostMetadata200Response> updatePostMetadata updatePostMetadataWithHttpInfo(postId, updatePostMetadataRequest)

Update post metadata

Updates metadata of a published video on the specified platform without re-uploading. Supported on YouTube and Facebook. At least one updatable field is required.  ### Platforms  - YouTube: every field below. - Facebook: &#x60;thumbnailUrl&#x60; only, on a feed video or Reel published through Zernio (post-based mode). It replaces the video&#39;s cover. Any other field, a Story, a non-video post, or direct &#x60;videoId&#x60; mode returns 400. - Instagram: not supported. Meta does not allow changing a Reel or video cover after publishing, so set &#x60;instagramThumbnail&#x60; when creating the post.  ### Two modes  1. Post-based (video published through Zernio): pass the Zernio postId in the URL and platform in the body. 2. Direct video ID (YouTube only, video uploaded outside Zernio): use _ as the postId, and pass videoId + accountId + platform in the body. The accountId is the Zernio account ID for the connected YouTube channel. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.PostsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        PostsApi apiInstance = new PostsApi(defaultClient);
        String postId = "postId_example"; // String | Zernio post ID, or \"_\" when using direct video ID mode
        UpdatePostMetadataRequest updatePostMetadataRequest = new UpdatePostMetadataRequest(); // UpdatePostMetadataRequest | 
        try {
            ApiResponse<UpdatePostMetadata200Response> response = apiInstance.updatePostMetadataWithHttpInfo(postId, updatePostMetadataRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling PostsApi#updatePostMetadata");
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
| **postId** | **String**| Zernio post ID, or \&quot;_\&quot; when using direct video ID mode | |
| **updatePostMetadataRequest** | [**UpdatePostMetadataRequest**](UpdatePostMetadataRequest.md)|  | |

### Return type

ApiResponse<[**UpdatePostMetadata200Response**](UpdatePostMetadata200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Metadata updated successfully |  -  |
| **400** | Invalid request: unsupported platform, a field the platform does not support (Facebook accepts only thumbnailUrl), post not published, a Facebook post that is not a feed video or Reel, missing fields, validation error, or the thumbnail could not be set. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **402** | A billing gate that runs before the operation, for API keys and OAuth tokens. &#x60;code&#x60; says which:  - &#x60;PAYMENT_REQUIRED&#x60; (uppercase): the account or its workspace is paused, for an unpaid bill (pay it at &#x60;billingUrl&#x60;) or by a hold Zernio placed (contact support). The body has no &#x60;type&#x60; and no &#x60;reason&#x60;. - &#x60;workspace_billing_required&#x60;: a write (POST, PUT, PATCH or DELETE, except the POSTs that only read, such as validations and previews) in a workspace with no billing set up yet. Reads keep working. Set up billing for the workspace in the dashboard.  |  -  |
| **403** | Forbidden.  Also 403 &#x60;insufficient_permissions&#x60; when the caller may not perform the operation: a restricted API key or OAuth grant without its resource group (&#x60;required_group&#x60; names it), or, on a write, read-only access. |  -  |
| **404** | The resource does not exist or the caller cannot see it. Some operations send only &#x60;error&#x60;.  Otherwise the body is the error envelope and &#x60;code&#x60; names what was not found, for example &#x60;account_not_found&#x60;, &#x60;profile_not_found&#x60;, &#x60;post_not_found&#x60;, &#x60;workflow_not_found&#x60; or &#x60;resource_not_found&#x60;.  |  -  |
| **409** | The post was published to several accounts on this platform and no accountId was sent (ambiguous_account).  &#x60;account_parked&#x60;: the account is parked. Unpark it in the dashboard or with &#x60;POST /v2/accounts/unpark&#x60;, then retry (https://docs.zernio.com/guides/connecting-accounts#parking). |  -  |
| **429** | YouTube rate-limited the thumbnail upload for the channel (uploadRateLimitExceeded). Retry later, not immediately.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |
| **500** | Platform API update failed |  -  |
| **503** | Facebook is still processing the video, so the cover cannot be set yet. Retry in a few minutes. |  -  |

