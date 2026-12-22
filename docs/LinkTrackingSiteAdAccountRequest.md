

# LinkTrackingSiteAdAccountRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**profileId** | **String** |  |  |
|**accountId** | **String** | The connected ad platform account (&#x60;accountId&#x60; from the ad accounts list). |  |
|**adAccountId** | **String** | &#x60;adAccountId&#x60; from the ad accounts list (null where it is null there). |  |
|**destinationId** | **String** | One of the ad account&#39;s &#x60;destinations&#x60;. |  [optional] |
|**newDestination** | **Boolean** | Create a new purchase destination on the ad account instead of using one. |  [optional] |
|**replaceRuleId** | **String** | A rule of this account to replace once the new one is written. |  [optional] |
|**eventNames** | **List&lt;String&gt;** | Event names to forward; null or left out forwards every event. |  [optional] |
|**sources** | [**List&lt;SourcesEnum&gt;**](#List&lt;SourcesEnum&gt;) | Event sources to forward; null or left out forwards every source. |  [optional] |
|**siteIds** | **List&lt;String&gt;** | Tracking sites of the profile whose events to forward; null or left out forwards every website. |  [optional] |
|**webEventNames** | **List&lt;String&gt;** | Page events from the website forwarded besides conversions, such as &#x60;PageView&#x60;. Left out keeps the rule&#39;s current ones (or the replaced rule&#39;s); null forwards none. |  [optional] |
|**eventValues** | [**Map&lt;String, ForwardingRuleEventValue&gt;**](ForwardingRuleEventValue.md) | The value this destination gets for each event name, keyed by the name as received (before &#x60;eventNameMap&#x60; renames it), such as a &#x60;Lead&#x60; worth 20 EUR and a &#x60;QualifiedLead&#x60; worth 150 EUR. An event listed here ignores &#x60;valueOverride&#x60;; events not listed keep it.  The dashboard&#39;s Value sent section (Ads, Conversions, a destination) sets this map. |  [optional] |
|**excludedUserFields** | [**List&lt;ExcludedUserFieldsEnum&gt;**](#List&lt;ExcludedUserFieldsEnum&gt;) | The event&#39;s &#x60;user&#x60; fields this destination never gets, such as &#x60;email&#x60;. The event is stored, and sent to other rules, with them.  Fewer fields mean fewer matches, and a platform refuses an event left with nothing it can match. Click ids, the page URL, and fields you put in &#x60;platformData&#x60; are sent as they are. |  [optional] |



## Enum: List&lt;SourcesEnum&gt;

| Name | Value |
|---- | -----|
| API | &quot;api&quot; |
| RELAY | &quot;relay&quot; |
| HUBSPOT | &quot;hubspot&quot; |
| META_LEADS | &quot;meta_leads&quot; |
| GOOGLE_LEADS | &quot;google_leads&quot; |
| LINKEDIN_LEADS | &quot;linkedin_leads&quot; |
| TIKTOK_LEADS | &quot;tiktok_leads&quot; |
| SHOPIFY | &quot;shopify&quot; |
| WOOCOMMERCE | &quot;woocommerce&quot; |
| STRIPE | &quot;stripe&quot; |
| PADDLE | &quot;paddle&quot; |
| WHOP | &quot;whop&quot; |
| CHARGEBEE | &quot;chargebee&quot; |
| WEB | &quot;web&quot; |
| SALESFORCE | &quot;salesforce&quot; |
| GOHIGHLEVEL | &quot;gohighlevel&quot; |
| POSTBACK | &quot;postback&quot; |
| FORM_LEADS | &quot;form_leads&quot; |
| AGENTIC_ORDER | &quot;agentic_order&quot; |
| AGENT_CONVERSATION | &quot;agent_conversation&quot; |



## Enum: List&lt;ExcludedUserFieldsEnum&gt;

| Name | Value |
|---- | -----|
| EMAIL | &quot;email&quot; |
| PHONE | &quot;phone&quot; |
| EXTERNAL_ID | &quot;externalId&quot; |
| FIRST_NAME | &quot;firstName&quot; |
| LAST_NAME | &quot;lastName&quot; |
| CITY | &quot;city&quot; |
| STATE | &quot;state&quot; |
| ZIP | &quot;zip&quot; |
| COUNTRY | &quot;country&quot; |
| DOB | &quot;dob&quot; |
| GENDER | &quot;gender&quot; |
| COMPANY_NAME | &quot;companyName&quot; |
| TITLE | &quot;title&quot; |
| IP_ADDRESS | &quot;ipAddress&quot; |
| USER_AGENT | &quot;userAgent&quot; |



