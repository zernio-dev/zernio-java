

# GetAllAccountsHealth200ResponseAccountsInnerMessagingRestriction

Observed from Meta's own errors on our sends, not a live probe. It lags reality by one message in each direction.  - Facebook/Instagram: error subcodes 2534122, 1893063, 2534029. Set on the first refused send, cleared when a later send succeeds. - WhatsApp: codes 131042 (payment or eligibility), 131031 (account restricted or disabled), 368 (policy block), 131005 (access denied) and 10 with subcode 2593184 (a previous provider still bills the number). Set when a send or delivery status fails with one, cleared when a later message is delivered. - Zernio does not record 131031 or 368 when Meta refuses to send a conversation's first message or an automation template. A later delivery failure is still recorded. - WhatsApp display name: code 131037 (not approved by Meta). Some messages may still go out. It clears once Meta sends a template again, or when a reply is delivered a week after the last refusal.  After subcode 1893063 (Meta refusing the Page's messages), comment automation DMs are held and one is retried at `pausedUntil`: 30 minutes, doubling per refused retry up to 4 hours. Held DMs stay pending and are sent once Meta accepts again, within the 7-day private-reply window. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**code** | **Integer** | WhatsApp Cloud API error code. Null on Facebook and Instagram. |  [optional] |
|**subcode** | **Integer** | Meta error subcode. On WhatsApp usually null, except 2593184 with code 10. |  [optional] |
|**message** | **String** |  |  [optional] |
|**firstSeenAt** | **OffsetDateTime** |  |  [optional] |
|**lastSeenAt** | **OffsetDateTime** |  |  [optional] |
|**pausedUntil** | **OffsetDateTime** | When held automation DMs are next retried. Null when nothing is held. |  [optional] |



