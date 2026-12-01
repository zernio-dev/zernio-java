

# CtwaMultiResponse

Response returned by `POST /v1/ads/ctwa` when the request used the multi-creative shape (`creatives[]`). N persisted Ad documents share the returned `platformCampaignId` and `platformAdSetId`. `adType` is the union discriminator. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**adType** | [**AdTypeEnum**](#AdTypeEnum) |  |  |
|**ads** | **List&lt;Object&gt;** | The persisted Ad documents (one per creative), all sharing the same &#x60;platformCampaignId&#x60; and &#x60;platformAdSetId&#x60;.  |  |
|**platformCampaignId** | **String** |  |  |
|**platformAdSetId** | **String** |  |  |
|**message** | **String** |  |  |
|**recoveredWrites** | [**List&lt;MetaRecoveredWritesInner&gt;**](MetaRecoveredWritesInner.md) | Meta only, present only when needed. Every object this request did not get confirmed by its first POST: found by name after Meta lost or failed its answer (&#x60;adopted&#x60;), or created by a second POST after a Meta 5xx (&#x60;repostedAfter&#x60;).  A re-POSTed object may have a twin from the first POST that Meta wrote late: check its parent for a duplicate name. Send &#x60;retryOnServerError: false&#x60; to never re-POST.  |  [optional] |
|**warnings** | **List&lt;String&gt;** | Present when Meta created the ad set differently from the request:  - A multi-destination ad set (&#x60;destinations&#x60; including whatsapp) that Meta kept without the requested &#x60;whatsappPhoneNumber&#x60; in its promoted_object, which an existing ad set cannot change. A WhatsApp-only ad set returns no such warning, because every ad routes conversations by the number on its WhatsApp button. - The ad set joined a CBO campaign (&#x60;existingCampaignId&#x60;) whose own bid strategy applies, so a different &#x60;bidStrategy&#x60;, or a &#x60;roasAverageFloor&#x60; that strategy cannot take, was not applied. - An entry starting with &#x60;activation_failed:&#x60; when Meta refused the final switch to ACTIVE. Nothing was deleted; the entry names what was kept PAUSED and what was switched ACTIVE, and quotes Meta&#39;s error and the status calls that switch the PAUSED ones on later. - An entry starting with &#x60;Ignored fields&#x60; (POST /v1/ads/messaging): the request carried fields this endpoint does not accept, listed in &#x60;ignoredFields&#x60;.  |  [optional] |
|**ignoredFields** | **List&lt;String&gt;** | POST /v1/ads/messaging only. Request fields this endpoint does not accept, so nothing was applied from them, top level or per creative (as &#x60;creatives[1].bodies&#x60;). A matching entry is added to &#x60;warnings&#x60;. The request still succeeds. |  [optional] |



## Enum: AdTypeEnum

| Name | Value |
|---- | -----|
| MULTI | &quot;multi&quot; |



