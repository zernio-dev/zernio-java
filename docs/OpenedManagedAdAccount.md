

# OpenedManagedAdAccount

The answer to opening an ad account by Zernio. `conversions` only with `state: open`; `waitingFor`, `takingLonger`, `message` and `enrollment` only with `state: requested`.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**state** | [**StateEnum**](#StateEnum) |  |  |
|**account** | [**OpenedManagedAdAccountAccount**](OpenedManagedAdAccountAccount.md) |  |  |
|**managedByZernio** | **Boolean** | Always true. |  |
|**conversions** | [**OpenedManagedAdAccountConversions**](OpenedManagedAdAccountConversions.md) |  |  [optional] |
|**waitingFor** | [**WaitingForEnum**](#WaitingForEnum) | &#x60;enrollment&#x60;: the workspace&#39;s application is not approved yet. &#x60;funding&#x60;: the request is saved. Add the amount in &#x60;message&#x60; to open the account automatically. &#x60;capacity&#x60;: queued, nothing needed now. &#x60;provisioning&#x60;: being created, usually minutes.  Without enough balance, &#x60;capacity&#x60; can change to &#x60;funding&#x60; when its turn comes. |  [optional] |
|**takingLonger** | **Boolean** | True when opening takes longer than usual; &#x60;message&#x60; says so. |  [optional] |
|**message** | **String** | The sentence to show. |  [optional] |
|**enrollment** | [**OpenedManagedAdAccountEnrollment**](OpenedManagedAdAccountEnrollment.md) |  |  [optional] |



## Enum: StateEnum

| Name | Value |
|---- | -----|
| OPEN | &quot;open&quot; |
| REQUESTED | &quot;requested&quot; |



## Enum: WaitingForEnum

| Name | Value |
|---- | -----|
| ENROLLMENT | &quot;enrollment&quot; |
| CAPACITY | &quot;capacity&quot; |
| PROVISIONING | &quot;provisioning&quot; |
| FUNDING | &quot;funding&quot; |



