

# InstagramPlatformData

Feed aspect ratio 0.5625-1.91, carousels up to 20 items, stories require media (no captions). User tag coordinates 0.0-1.0 from top-left. Images over 8 MB and videos over platform limits are auto-compressed.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**contentType** | [**ContentTypeEnum**](#ContentTypeEnum) | Set to &#39;story&#39; to publish as a Story. Default posts become Reels or feed depending on media. |  [optional] |
|**shareToFeed** | **Boolean** | For Reels only. When true (default), the Reel appears on both the Reels tab and your main profile feed. Set to false to post to the Reels tab only. |  [optional] |
|**collaborators** | **List&lt;String&gt;** | Up to 3 Instagram usernames to invite as collaborators (feed/Reels only), the most the Instagram API accepts. Collaborators are supported on Instagram and Facebook Page Reels only. TikTok, YouTube, Threads, LinkedIn, X and Pinterest do not expose collaborators in their public APIs.  A collaborator Instagram rejects does not fail the post on its own: Zernio retries once without the usernames Instagram named (all of them when it names none). If the retry fails, the post fails with that error.  The removal gives no error, and v1 webhooks do not report it: read droppedCollaborators on the Instagram entry of &#x60;GET /v1/posts/{postId}&#x60;. Webhooks created with &#x60;POST /v2/webhooks&#x60; carry it. Invites stay pending until each collaborator accepts; &#x60;GET /v1/accounts/{accountId}/instagram/media/{mediaId}/collaborators&#x60; shows who accepted.  More than 3 usable usernames returns 400. Values that are not Instagram usernames, and collaborators on a Story, are not sent and return a warning.  |  [optional] |
|**droppedCollaborators** | [**List&lt;InstagramPlatformDataDroppedCollaboratorsInner&gt;**](InstagramPlatformDataDroppedCollaboratorsInner.md) | Output only. Set by Zernio when Instagram rejected these collaborators and the retry was sent without them. |  [optional] |
|**firstComment** | **String** | Optional first comment to add after the post is created (not applied to Stories) |  [optional] |
|**trialParams** | [**InstagramPlatformDataTrialParams**](InstagramPlatformDataTrialParams.md) |  |  [optional] |
|**userTags** | [**List&lt;InstagramPlatformDataUserTagsInner&gt;**](InstagramPlatformDataUserTagsInner.md) | Tag Instagram users by username. The tag shape depends on the media:  - Photos: require x/y coordinates. Photo tags without valid coordinates are skipped. - Reels and videos: username only (coordinates are ignored). - Stories: coordinates are optional on image Stories. On video Stories send both x and y: username-only tags have been accepted without showing on the Story, and a tag with only one of x/y is sent username-only. - Carousels: use mediaIndex to target specific slides (defaults to 0); video slides take username-only tags.  |  [optional] |
|**audioName** | **String** | Custom name for original audio in Reels. Replaces the default \&quot;Original Audio\&quot; label. Can only be set once. Unrelated to audioConfiguration, which attaches a catalog track. |  [optional] |
|**audioConfiguration** | [**InstagramPlatformDataAudioConfiguration**](InstagramPlatformDataAudioConfiguration.md) |  |  [optional] |
|**muteAudio** | **Boolean** | Publish the video without sound. Applies to Reels, Stories, and video carousel slides; ignored for images.  Instagram has no mute parameter, so we strip the audio track from the file before handing it to Instagram. The published video is permanently silent, and the original audio cannot be restored from Instagram.  - If the audio cannot be stripped, the post fails rather than publishing with sound. - Videos above 200MB cannot be muted at all, so mute them before uploading.  Unrelated to audioConfiguration.videoVolume, which only lowers the original sound when a catalog track is attached.  |  [optional] |
|**thumbOffset** | **Integer** | Millisecond offset from video start for the Reel cover frame. Ignored when instagramThumbnail or reelCover is provided. Defaults to 0. |  [optional] |
|**instagramThumbnail** | **URI** | Custom cover image URL for Instagram Reels (JPG or PNG, publicly accessible). Overrides thumbOffset when provided. Also accepted as reelCover (alias). The cover cannot be changed after publishing because Meta only allows comment_enabled to be updated on published Instagram media. |  [optional] |
|**reelCover** | **URI** | Alias for instagramThumbnail. If both are provided, instagramThumbnail takes priority. |  [optional] |
|**isAiGenerated** | **Boolean** | When true, the post is labeled by Instagram as containing AI-generated media. Per Meta, this self-disclosure label is for AI-generated media, not AI-written captions. Applies to feed posts, Reels, Stories, and carousels. One label covers the whole carousel, not single slides. The API cannot add or remove it after publishing. |  [optional] |
|**isPaidPartnership** | **Boolean** | When true, Instagram shows the \&quot;Paid partnership\&quot; label on the post. Applies to feed posts, Reels, and carousels; not supported on Stories (400). Requires an Instagram account connected via Facebook Login; classic Instagram Login accounts get a 400 (instagram_paid_partnership_requires_facebook_login). Implied when brandedContentSponsors is set. |  [optional] |
|**brandedContentSponsors** | **List&lt;String&gt;** | Up to 2 brands to tag as sponsors, each an Instagram username (leading @ optional) or a numeric Instagram user ID. Sponsors must be professional (Business or Creator) accounts.  - Usernames are resolved at publish time via the Business Discovery API on the publishing account. A sponsor that cannot be resolved (private, personal, or nonexistent account) fails the post with a user error naming it. - A brand that has pre-approved the creator shows as \&quot;Paid partnership with @brand\&quot; immediately; otherwise the plain label shows and the brand receives an approval request.  Sets isPaidPartnership. Same login and content-type rules as isPaidPartnership.  |  [optional] |
|**commentsEnabled** | **Boolean** | When false, comments are turned off on the post right after it is published (Meta&#39;s comment_enabled on the media object).  - Applies to feed posts, Reels and carousels; ignored for Stories, which have no comments. - Works with both Instagram connection methods. - Best-effort: if the toggle fails after a successful publish, the post still succeeds and stays live with comments on.  |  [optional] |
|**locationId** | **String** | Tags the post with a location: the ID of a Facebook Page that has location data (digits only), sent to Instagram as location_id.  - Applies to feed posts, Reels, and the carousel as a whole. - Stories and individual carousel slides are unsupported (a Story with locationId is rejected with a 400). - A Page without location data, or that does not exist, fails the post with a user error at publish time.  |  [optional] |
|**poll** | [**InstagramPlatformDataPoll**](InstagramPlatformDataPoll.md) |  |  [optional] |
|**pollNotAttached** | **Boolean** | Output only. Set to true by Zernio when Instagram published the post without the poll it was sent. |  [optional] [readonly] |



## Enum: ContentTypeEnum

| Name | Value |
|---- | -----|
| STORY | &quot;story&quot; |



