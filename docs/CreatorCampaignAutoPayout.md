

# CreatorCampaignAutoPayout


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**enabled** | **Boolean** |  |  |
|**cadence** | [**CadenceEnum**](#CadenceEnum) | When the payout batch goes out, at 15:00 UTC. &#x60;weekly&#x60;: every Monday. &#x60;daily&#x60;: every day. &#x60;biweekly&#x60;: every other Monday, the Mondays an even number of whole weeks after Monday 1970-01-05 (for example 2026-11-09 and 2026-11-23). |  |



## Enum: CadenceEnum

| Name | Value |
|---- | -----|
| WEEKLY | &quot;weekly&quot; |
| DAILY | &quot;daily&quot; |
| BIWEEKLY | &quot;biweekly&quot; |



