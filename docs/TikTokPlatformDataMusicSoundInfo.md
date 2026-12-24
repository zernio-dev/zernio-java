

# TikTokPlatformDataMusicSoundInfo

Commercial Music Library track to attach to a video post or photo carousel (carousels use musicSoundId only). Pick musicSoundId from GET /v1/accounts/{accountId}/tiktok/commercial-music.  Business app accounts only; developer-app accounts fail at publish time. Ignored on video drafts; used on photo drafts if TikTok requires music.  On direct posts, published means TikTok accepted the ID: Zernio does not verify playback or regional availability. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**musicSoundId** | **String** | The clip.id of a track from GET /v1/accounts/{accountId}/tiktok/commercial-music (its id publishes too, but viewers may see the sound as unavailable in their country; observed from Germany). TikTok fails the publish with a generic 51065 when given the commercial music id instead. |  |
|**musicSoundVolume** | **Integer** | Track volume. TikTok defaults an omitted volume to 0, which publishes the track silently, so we default to the app&#39;s 50. Video posts only. |  [optional] |
|**musicSoundStart** | **Integer** | Start point of the track in milliseconds (default 0). Video posts only. |  [optional] |
|**musicSoundEnd** | **Integer** | End point of the track in milliseconds (default: the video length). Must be greater than musicSoundStart. Video posts only. |  [optional] |



