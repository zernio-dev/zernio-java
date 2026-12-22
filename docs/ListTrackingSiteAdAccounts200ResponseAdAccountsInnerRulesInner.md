

# ListTrackingSiteAdAccounts200ResponseAdAccountsInnerRulesInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The forwarding rule id. |  |
|**destinationId** | **String** |  |  |
|**eventNames** | **List&lt;String&gt;** | Null forwards every event. |  |
|**sources** | **List&lt;String&gt;** | Null forwards events from every source. |  |
|**siteIds** | **List&lt;String&gt;** | Null forwards events from every website of the profile. |  |
|**eventValues** | [**Map&lt;String, ForwardingRuleEventValue&gt;**](ForwardingRuleEventValue.md) | The value this destination gets for each event name, keyed by the name as received (before &#x60;eventNameMap&#x60; renames it), such as a &#x60;Lead&#x60; worth 20 EUR and a &#x60;QualifiedLead&#x60; worth 150 EUR. An event listed here ignores &#x60;valueOverride&#x60;; events not listed keep it.  The dashboard&#39;s Value sent section (Ads, Conversions, a destination) sets this map. |  |
|**excludedUserFields** | [**List&lt;ExcludedUserFieldsEnum&gt;**](#List&lt;ExcludedUserFieldsEnum&gt;) | The event&#39;s &#x60;user&#x60; fields this destination never gets, such as &#x60;email&#x60;. The event is stored, and sent to other rules, with them.  Fewer fields mean fewer matches, and a platform refuses an event left with nothing it can match. Click ids, the page URL, and fields you put in &#x60;platformData&#x60; are sent as they are. |  [optional] |
|**eventNameMap** | **Map&lt;String, String&gt;** | Renames: the event name as received, mapped to the name the destination gets. Null renames nothing. |  [optional] |
|**valueCondition** | [**ForwardingRuleValueCondition**](ForwardingRuleValueCondition.md) |  |  [optional] |
|**valueOverride** | [**ForwardingRuleValueOverride**](ForwardingRuleValueOverride.md) |  |  [optional] |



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



