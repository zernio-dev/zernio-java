

# WebhookPayloadCommentCommentAuthor


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Author&#39;s platform ID |  |
|**username** | **String** |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**picture** | **String** |  |  [optional] |
|**isOwnAccount** | **Boolean** | True when this comment was authored by the connected account itself. Absent means not evaluated, never \&quot;not the account\&quot;.  - Instagram and Facebook realtime webhooks: populated (Meta re-delivers the account&#39;s own replies as comments events). - TikTok: TikTok&#39;s own owner flag when Zernio can read the new comment back on arrival (the same read fills username, name and picture). - TikTok, when that read finds nothing: inferred. Comments created through this API are always flagged, and once the account&#39;s own author identifier is known, every author is compared against it. - LinkedIn: populated when author.id is present; true when it equals the actor URN Zernio comments as for this account (organization URN for a page, urn:li:person URN for a member). - YouTube: populated when author.id is present; true when it equals the connected channel&#39;s ID.  |  [optional] |
|**instagramProfile** | [**WebhookPayloadCommentCommentAuthorInstagramProfile**](WebhookPayloadCommentCommentAuthorInstagramProfile.md) |  |  [optional] |



