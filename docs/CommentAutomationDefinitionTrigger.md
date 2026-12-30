

# CommentAutomationDefinitionTrigger


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) | &#x60;comment.keyword&#x60; for a comment on a post or reel. The &#x60;comment.received&#x60; event starts an event automation, not comment to DM. |  |
|**profileId** | **String** |  |  |
|**accountId** | **String** | The account it answers on, on the profile. It cannot change once saved. |  |
|**platformPostId** | **String** | The platform post or story it answers, or the Meta ad id when targetType is ad. With platformPostId and postId both null, it answers every one on the account. Null with a postId: it answers nothing until that post publishes. One active automation per post. |  [optional] |
|**targetType** | [**TargetTypeEnum**](#TargetTypeEnum) | ad: platformPostId is a Meta ad id, an ad of the profile ad accounts running on this account, and a comment on any post of that ad answers: its placement and dynamic creative variants, its story and its Instagram media. comment.keyword on Instagram and Facebook only. |  [optional] |
|**postId** | **String** | A Zernio post. A scheduled one is answered once it publishes. |  [optional] |
|**postTitle** | **String** |  |  [optional] |
|**filter** | [**CommentAutomationFilter**](CommentAutomationFilter.md) |  |  |
|**entry** | **List&lt;String&gt;** | The nodes a run starts at. |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| COMMENT_KEYWORD | &quot;comment.keyword&quot; |
| COMMENT_LIVE | &quot;comment.live&quot; |
| STORY_REPLY | &quot;story.reply&quot; |
| STORY_MENTION | &quot;story.mention&quot; |



## Enum: TargetTypeEnum

| Name | Value |
|---- | -----|
| POST | &quot;post&quot; |
| AD | &quot;ad&quot; |



