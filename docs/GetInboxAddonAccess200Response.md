

# GetInboxAddonAccess200Response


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
|**subscription** | [**GetInboxAddonAccess200ResponseSubscription**](GetInboxAddonAccess200ResponseSubscription.md) |  |  [optional] |
|**plan** | [**GetAnalyticsAddonAccess200ResponsePlan**](GetAnalyticsAddonAccess200ResponsePlan.md) |  |  |
|**inbox** | [**GetAnalyticsAddonAccess200ResponseAnalytics**](GetAnalyticsAddonAccess200ResponseAnalytics.md) |  |  |
|**inheritedFromRootUser** | **Boolean** | Access comes from the team or workspace owner. |  |



## Enum: ReasonEnum

| Name | Value |
|---- | -----|
| FREE_PLAN | &quot;free_plan&quot; |
| APPSUMO_NO_INBOX | &quot;appsumo_no_inbox&quot; |
| NO_INBOX | &quot;no_inbox&quot; |



