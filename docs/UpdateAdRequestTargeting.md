

# UpdateAdRequestTargeting

Targeting update.  - Meta + TikTok: demographics/interests. - Google: keyword and device bid adjustment edits only. - LinkedIn: locations, B2B facets, interests, behaviors, age, gender, languages, audiences. `interests` and `behaviors` take `{ id }` or a bare id; a malformed entry is a 400. - Pinterest / X: return 501.  **Partial update** on Meta, TikTok and LinkedIn: every targeting setting you do not send is preserved.  - Meta: Advantage+ audience, placements, custom audiences, exclusions, interests, languages. - TikTok: languages, interest keywords, devices, behaviours. - LinkedIn: skills, member traits, interface locales, and any facet set in Campaign Manager.  A field you send replaces its platform counterpart, and an empty or null value (for example `audienceInclude: []`, `industries: []` or `gender: \"all\"`) clears only that field.  Any location field (countries, regions, cities, zips, ...) replaces the whole included location set; an update with no location keeps the current locations. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**keywords** | [**List&lt;UpdateAdRequestTargetingKeywordsInner&gt;**](UpdateAdRequestTargetingKeywordsInner.md) | Google only. The FULL desired set of positive keywords for the entire ad group. Omit to leave positives unchanged; [] removes all positives. Negatives are independent.  - Entries are strings (BROAD) or { text, matchType } with matchType exact | phrase | broad. An omitted matchType also defaults to BROAD. - Matching case-insensitive text AND match type keeps the existing criterion ID, status, bid overrides, labels and history, with no mutation. - A changed text or match type uses remove/create, without carrying over the old criterion&#39;s attributes or history.  See Google keyword replacement above for an EXACT-to-BROAD example. Mirrored to GET /v1/ads/keywords immediately.  |  [optional] |
|**negativeKeywords** | [**List&lt;UpdateAdRequestTargetingKeywordsInner&gt;**](UpdateAdRequestTargetingKeywordsInner.md) | Google only. The FULL desired set of negative keywords for the entire ad group, independent of positives.  - Omit to leave negatives unchanged; [] removes all negatives. - Same text/match-type identity and preservation contract as keywords above. - Strings and objects without matchType default to BROAD, so resending an EXACT or PHRASE negative as a bare string requests a different criterion. - Campaign negatives are separate: manage them with /v1/ads/campaigns/{campaignId}/negative-keywords.  |  [optional] |
|**devices** | [**List&lt;UpdateAdRequestTargetingDevicesInner&gt;**](UpdateAdRequestTargetingDevicesInner.md) | Google only. The FULL new set of device bid modifiers for the campaign. Entries are a device name alone (targeted, bid modifier reset to 1) or { device, bidModifier }.  - A supported device you leave out is switched off, written as a bid modifier of 0. Google never removes a device criterion, so an excluded device reads back as bidModifier 0 rather than disappearing. - A set that switches every device off returns 422. - Devices depend on the channel: Search campaigns have MOBILE, DESKTOP and TABLET; Display campaigns also have CONNECTED_TV. Sending a device the campaign does not carry returns 422.  |  [optional] |
|**ageMin** | **Integer** |  |  [optional] |
|**ageMax** | **Integer** |  |  [optional] |
|**countries** | **List&lt;String&gt;** | ISO 3166-1 alpha-2 codes. On Google this is the FULL new country set for the campaign (same contract as &#x60;locations&#x60;); on LinkedIn it replaces the campaign&#39;s geo criteria. |  [optional] |
|**locations** | **Object** |  |  [optional] |
|**languages** | **List&lt;String&gt;** | Google only. The FULL new language set for the campaign, as Google language codes (ISO 639-1, plus variants such as &#x60;zh_CN&#x60;). An unknown code returns 400. |  [optional] |
|**interests** | [**List&lt;UpdateAdRequestTargetingInterestsInner&gt;**](UpdateAdRequestTargetingInterestsInner.md) | Interests from GET /v1/ads/targeting/search, as &#x60;{ id, name? }&#x60; or a bare id. Empty or null clears them. A malformed entry returns 400. |  [optional] |
|**behaviors** | [**List&lt;UpdateAdRequestTargetingInterestsInner&gt;**](UpdateAdRequestTargetingInterestsInner.md) | Behaviors from GET /v1/ads/targeting/search, as &#x60;{ id, name? }&#x60; or a bare id. Empty or null clears them. A malformed entry returns 400. |  [optional] |
|**advantageAudience** | [**UpdateAdRequestTargetingAdvantageAudience**](UpdateAdRequestTargetingAdvantageAudience.md) |  |  [optional] |



