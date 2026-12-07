

# GetAnalyticsAddonAccess200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**hasAccess** | **Boolean** |  |  |
|**required** | **Boolean** | The opposite of &#x60;hasAccess&#x60;: the add-on is needed. |  |
|**reason** | [**ReasonEnum**](#ReasonEnum) | Why there is no access. Absent when &#x60;hasAccess&#x60; is true. |  [optional] |
|**canAddToSubscription** | **Boolean** | The caller has a paid subscription the add-on can be added to. |  |
|**isAppSumoUser** | **Boolean** |  |  |
|**appSumoTier** | [**GetAnalyticsAddonAccess200ResponseAppSumoTier**](GetAnalyticsAddonAccess200ResponseAppSumoTier.md) |  |  |
|**trialAvailable** | **Boolean** | A free trial of the add-on can still be started. |  |
|**plan** | [**GetAnalyticsAddonAccess200ResponsePlan**](GetAnalyticsAddonAccess200ResponsePlan.md) |  |  |
|**analytics** | [**GetAnalyticsAddonAccess200ResponseAnalytics**](GetAnalyticsAddonAccess200ResponseAnalytics.md) |  |  |
|**inheritedFromRootUser** | **Boolean** | Access comes from the team or workspace owner. |  |



## Enum: ReasonEnum

| Name | Value |
|---- | -----|
| FREE_PLAN | &quot;free_plan&quot; |
| APPSUMO_NO_ANALYTICS | &quot;appsumo_no_analytics&quot; |
| NO_ANALYTICS | &quot;no_analytics&quot; |



