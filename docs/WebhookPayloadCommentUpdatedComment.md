

# WebhookPayloadCommentUpdatedComment

The comment as it is after the change, in the shape of a `comment.received` comment (the same optional keys apply), plus `change` and `isHidden`.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Platform comment ID |  |
|**postId** | **String** | Internal post ID (null for posts not published through Zernio) |  |
|**platformPostId** | **String** | Platform&#39;s post ID |  |
|**platform** | **String** | &#x60;facebook&#x60; or &#x60;tiktok&#x60;. |  |
|**text** | **String** | Comment text. After an edit it is the new text. A hide or unhide event can carry no text, and then it is empty. |  |
|**author** | [**WebhookPayloadCommentUpdatedCommentAuthor**](WebhookPayloadCommentUpdatedCommentAuthor.md) |  |  |
|**createdAt** | **OffsetDateTime** | Absent when the platform&#39;s event carries no creation time. |  [optional] |
|**isReply** | **Boolean** | Absent when the platform&#39;s event does not say. |  [optional] |
|**parentCommentId** | **String** |  |  |
|**change** | [**ChangeEnum**](#ChangeEnum) | &#x60;edited&#x60; on Facebook only: TikTok comments cannot be edited. |  |
|**isHidden** | **Boolean** | Whether the comment is hidden after this change. |  |



## Enum: ChangeEnum

| Name | Value |
|---- | -----|
| EDITED | &quot;edited&quot; |
| HIDDEN | &quot;hidden&quot; |
| UNHIDDEN | &quot;unhidden&quot; |



