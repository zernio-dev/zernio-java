

# TikTokPlatformData

Photo carousels up to 35 images. Video titles up to 2200 chars, photo titles truncated to 90 chars. privacyLevel must match creator_info options. Both camelCase and snake_case accepted.  Creator Inbox (draft mode): Set draft: true to send content to the TikTok Creator Inbox instead of publishing immediately. The creator receives an inbox notification and completes the post using TikTok's editing flow. This maps to TikTok's post_mode: \"MEDIA_UPLOAD\" internally.  Important: The field publish_type is NOT supported. Use draft: true for Creator Inbox flow.  Photo drafts use the /v2/post/publish/content/init/ endpoint with post_mode: \"MEDIA_UPLOAD\". Video drafts use the dedicated /v2/post/publish/inbox/video/init/ endpoint.  When draft: true, the video.upload scope is required. When draft is false or omitted (direct post), the video.publish scope is required. For Creator Inbox, TikTok app version must be 31.8 or higher. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**draft** | **Boolean** | When true, sends the media to the creator&#39;s TikTok inbox (drafts) instead of publishing. The creator finishes the post in the TikTok app.  Video drafts carry the video only: TikTok&#39;s video draft APIs do not apply the caption, cover, privacy or interaction settings, so the creator adds them in the app.  publish_type is not supported; use this field.  |  [optional] |
|**privacyLevel** | **String** | One of the values returned by the TikTok creator info API for the account. Accounts connected through the TikTok for Business app publish videos as public only: a non-public value on a video post is rejected at creation unless draft is true (photo posts keep every level). |  [optional] |
|**allowComment** | **Boolean** | Allow comments on the post |  [optional] |
|**allowDuet** | **Boolean** | Allow duets (required for video posts) |  [optional] |
|**allowStitch** | **Boolean** | Allow stitches (required for video posts) |  [optional] |
|**commercialContentType** | [**CommercialContentTypeEnum**](#CommercialContentTypeEnum) | Type of commercial content disclosure. Sufficient on its own: \&quot;brand_organic\&quot; (\&quot;Your Brand\&quot;) implies isBrandOrganicPost and \&quot;brand_content\&quot; (\&quot;Branded Content\&quot;, paid partnership) implies brandPartnerPromote, so you don&#39;t need to send the boolean flags separately. Branded content cannot be posted with privacyLevel SELF_ONLY.  |  [optional] |
|**brandPartnerPromote** | **Boolean** | Whether the post promotes a brand partner (branded content / paid partnership). Only needed to disclose BOTH types at once (set it alongside commercialContentType \&quot;brand_organic\&quot;), or to override the value implied by commercialContentType.  |  [optional] |
|**isBrandOrganicPost** | **Boolean** | Whether the post promotes the creator&#39;s own brand (brand organic). Only needed to disclose BOTH types at once (set it alongside commercialContentType \&quot;brand_content\&quot;), or to override the value implied by commercialContentType.  |  [optional] |
|**contentPreviewConfirmed** | **Boolean** | User has confirmed they previewed the content |  [optional] |
|**expressConsentGiven** | **Boolean** | User has given express consent for posting |  [optional] |
|**mediaType** | [**MediaTypeEnum**](#MediaTypeEnum) | Optional override. Defaults based on provided media items. |  [optional] |
|**videoCoverTimestampMs** | **Integer** | Optional for video posts. Timestamp in milliseconds to select which frame to use as thumbnail (defaults to 1000ms/1 second). Ignored when the videoCoverImageUrl image becomes the cover, and used when Zernio skips that image (see videoCoverImageUrl). |  [optional] |
|**videoCoverImageUrl** | **URI** | Optional for video posts. URL of a custom thumbnail image (JPG, PNG, or WebP, max 20MB). Any downloadable URL works: we rehost it ourselves. Overrides videoCoverTimestampMs when provided.  The image is stitched as a single frame at the start of the video to serve as the cover.  When the image shape is far from the video shape (it would fill less than half of the frame, for example a landscape cover on a vertical video), or the stitch fails, Zernio skips the image and TikTok uses videoCoverTimestampMs.  Accounts connected through the TikTok for Business app instead hand it to TikTok as the cover, with no stitching, falling back to videoCoverTimestampMs without it.  |  [optional] |
|**photoCoverIndex** | **Integer** | Optional for photo carousels. Index of image to use as cover, 0-based (defaults to 0/first image). |  [optional] |
|**autoAddMusic** | **Boolean** | Lets TikTok add recommended music to photo posts. Defaults to true when omitted without musicSoundInfo; explicit false is respected (photo posts then need music). On non-draft missing-music rejections without musicSoundInfo, Zernio retries with a trending Commercial Music Library clip. With commercial disclosures, use musicSoundInfo instead. |  [optional] |
|**musicSoundInfo** | [**TikTokPlatformDataMusicSoundInfo**](TikTokPlatformDataMusicSoundInfo.md) |  |  [optional] |
|**videoOriginalSoundVolume** | **Integer** | Volume of the video&#39;s own sound when a commercial track is attached (0 to 100). Requires musicSoundInfo. Video posts only. Omitted, TikTok keeps its API default of 0 and the video&#39;s own audio is muted under the track (the TikTok app uses 50). |  [optional] |
|**videoMadeWithAi** | **Boolean** | Set true to disclose AI-generated content.  Accounts connected through the TikTok for Business app carry the disclosure on video posts only. The business photo endpoint has no AI disclosure field, so true on a direct photo post is rejected at creation rather than published undisclosed.  To publish such a photo post, send draft true and set the disclosure in the TikTok app.  |  [optional] |
|**locationId** | **String** | Location tag to attach, as the id of a result from GET /v1/accounts/{accountId}/tiktok/locations. Requires locationName. Ignored on drafts, where TikTok ignores every post_info field.  Accounts connected through the TikTok for Business app and video posts only:  - A developer-app account rejects the post at publish time with a message that says so. - A direct photo post is rejected at creation, since the business photo endpoint has no location field.  |  [optional] |
|**locationName** | **String** | Display name of the location tag, as returned next to its id. Required with locationId; a locationId without it is rejected at creation. |  [optional] |
|**isAdsOnly** | **Boolean** | Set true to publish the video as an \&quot;Only show in ads\&quot; post: it is kept off the profile and exists to be used as a Spark Ad. Accounts connected through the TikTok for Business app and video posts only, with the same rejections as locationId. Ignored on drafts. |  [optional] |
|**description** | **String** | Optional long-form caption for photo posts (max 4000 chars). Recommended when content exceeds 90 chars, as photo titles are auto-truncated. Falls back to the post content when omitted. |  [optional] |



## Enum: CommercialContentTypeEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| BRAND_ORGANIC | &quot;brand_organic&quot; |
| BRAND_CONTENT | &quot;brand_content&quot; |



## Enum: MediaTypeEnum

| Name | Value |
|---- | -----|
| VIDEO | &quot;video&quot; |
| PHOTO | &quot;photo&quot; |



