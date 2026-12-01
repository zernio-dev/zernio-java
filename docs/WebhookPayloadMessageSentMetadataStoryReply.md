

# WebhookPayloadMessageSentMetadataStoryReply

Instagram only. The story this outgoing message replies to, set when the account answered a story from the native Instagram app. Same shape as `storyReply` on message.received. `storyUrl` is a Meta CDN link that expires about 24 hours after the story posted.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**storyId** | **String** | The Instagram story ID the reply answers. |  |
|**storyUrl** | **String** | Meta CDN URL for the story media. Expires about 24 hours after the story posted. |  [optional] |



