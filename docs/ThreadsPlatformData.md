

# ThreadsPlatformData

Up to 20 images per carousel, or up to 10 items when it includes a video. Videos must be H.264/AAC MP4, max 5 min. Images JPEG/PNG, max 8 MB. Use threadItems for reply chains.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**topicTag** | **String** | Topic tag for post categorization and discoverability on Threads. Must be 1-50 characters, cannot contain periods (.) or ampersands (&amp;). Overrides auto-extraction from content hashtags when provided. |  [optional] |
|**firstComment** | **String** | Optional first comment, posted right after publishing as a reply to the published post. With threadItems, it replies to the root post.  Up to 500 characters (the Threads post limit). The reply is itself a Threads post, so it uses one of the 250 posts a profile may publish per 24 hours.  |  [optional] |
|**isAiGenerated** | **Boolean** | When true, Threads shows its AI info label on the post. Forwarded as is_made_with_ai on text, image, video and carousel posts, and on every post in threadItems. false adds no disclosure and does not stop Threads labeling AI content on its own. |  [optional] |
|**threadItems** | [**List&lt;TwitterPlatformDataThreadItemsInner&gt;**](TwitterPlatformDataThreadItemsInner.md) | Complete sequence of posts in a Threads thread. The first item becomes the root post, subsequent items are chained as replies. When threadItems is provided, the top-level content field is used only for display and search purposes, it is NOT published. You must include your first post as threadItems[0].  |  [optional] |



