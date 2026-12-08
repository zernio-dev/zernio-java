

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
|**eventNameMap** | **Map&lt;String, String&gt;** | Renames: the event name as received, mapped to the name the destination gets. Null renames nothing. |  [optional] |
|**valueCondition** | [**ForwardingRuleValueCondition**](ForwardingRuleValueCondition.md) |  |  [optional] |
|**valueOverride** | [**ForwardingRuleValueOverride**](ForwardingRuleValueOverride.md) |  |  [optional] |



