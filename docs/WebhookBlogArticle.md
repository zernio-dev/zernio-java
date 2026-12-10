

# WebhookBlogArticle

The article a blog.article.* event is about. `GET /v2/blogs/{blogId}/articles/{id}` returns all of it.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The platform&#39;s article id. |  |
|**blogId** | **String** | The blog id of &#x60;GET /v2/blogs&#x60;: &#x60;{accountId}.{platformBlogId}&#x60;. |  |
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  |
|**title** | **String** |  |  |
|**handle** | **String** |  |  |
|**url** | **String** | The live address, when the platform gives one (WordPress, Wix, Webflow). |  |
|**publishDate** | **OffsetDateTime** | The time the article was scheduled for. |  |
|**publishedAt** | **OffsetDateTime** | When the platform published it. Null on &#x60;blog.article.failed&#x60;. |  |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| SHOPIFY | &quot;shopify&quot; |
| WORDPRESS | &quot;wordpress&quot; |
| WIX | &quot;wix&quot; |
| WEBFLOW | &quot;webflow&quot; |
| WEBHOOK | &quot;webhook&quot; |



