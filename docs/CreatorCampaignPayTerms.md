

# CreatorCampaignPayTerms

Which changes to `economics` a `PATCH` takes now. Returned when a single campaign is read or written, not in lists. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**state** | [**StateEnum**](#StateEnum) | &#x60;open&#x60;: any change. &#x60;increase_only&#x60;: a creator joined, so only changes that pay creators more. &#x60;locked&#x60;: none. |  |
|**reason** | [**ReasonEnum**](#ReasonEnum) | &#x60;joined&#x60; with &#x60;increase_only&#x60;. &#x60;started&#x60;, &#x60;earned&#x60; or &#x60;closed&#x60; with &#x60;locked&#x60;. Null while &#x60;open&#x60;. |  |



## Enum: StateEnum

| Name | Value |
|---- | -----|
| OPEN | &quot;open&quot; |
| INCREASE_ONLY | &quot;increase_only&quot; |
| LOCKED | &quot;locked&quot; |



## Enum: ReasonEnum

| Name | Value |
|---- | -----|
| CLOSED | &quot;closed&quot; |
| STARTED | &quot;started&quot; |
| EARNED | &quot;earned&quot; |
| JOINED | &quot;joined&quot; |



