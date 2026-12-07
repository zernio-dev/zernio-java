

# ListAdRuleTemplates200ResponseTemplatesInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  |
|**name** | **String** |  |  |
|**description** | **String** |  |  |
|**level** | **AdRuleLevel** |  |  |
|**conditions** | [**AdRuleConditions**](AdRuleConditions.md) |  |  |
|**actions** | [**List&lt;AdRuleAction&gt;**](AdRuleAction.md) | Each type at most once, and at most one of &#x60;pause&#x60;, &#x60;activate&#x60;, &#x60;adjust_budget&#x60;, &#x60;adjust_bid&#x60;, &#x60;adjust_target&#x60;, &#x60;reallocate_budget&#x60;, &#x60;duplicate&#x60; and &#x60;edit_name&#x60;. |  |
|**goal** | [**GoalEnum**](#GoalEnum) | What the template is for: stop waste, grow what works, act at set times, or only tell you. |  |
|**schedule** | [**AdRuleSchedule**](AdRuleSchedule.md) |  |  |
|**cooldownMinutes** | **Integer** |  |  |
|**platforms** | **List&lt;String&gt;** |  |  |
|**filters** | [**List&lt;AdRuleFiltersInner&gt;**](AdRuleFiltersInner.md) | Narrows the objects the rule checks. Every filter must hold. A campaign rule reads &#x60;name&#x60;, &#x60;campaign_id&#x60;, &#x60;goal&#x60;, &#x60;days_live&#x60;, &#x60;days_since_change&#x60;, &#x60;budget_level&#x60; and &#x60;channel_type&#x60;; an ad set rule all but &#x60;days_since_change&#x60;, plus &#x60;campaign_name&#x60; and &#x60;adset_id&#x60;; an ad rule also &#x60;adset_name&#x60; and &#x60;ad_id&#x60;.  A keyword rule reads &#x60;name&#x60; (the keyword text), &#x60;campaign_name&#x60;, &#x60;adset_name&#x60;, &#x60;campaign_id&#x60;, &#x60;adset_id&#x60;, &#x60;match_type&#x60; and &#x60;blocked_by_negative&#x60;. A search term rule reads those (&#x60;name&#x60; is the term) plus &#x60;search_term_status&#x60;.  |  [optional] |
|**asksForCampaigns** | **Boolean** | Always true when present. Present only on templates that act on every delivering campaign of the ad account: pick the campaigns (&#x60;campaignIds&#x60;) before saving the rule. |  [optional] |



## Enum: GoalEnum

| Name | Value |
|---- | -----|
| PROTECT | &quot;protect&quot; |
| SCALE | &quot;scale&quot; |
| SCHEDULE | &quot;schedule&quot; |
| ALERT | &quot;alert&quot; |



