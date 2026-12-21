

# OpenedManagedAdAccountAccount


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The ad account by Zernio&#39;s id (&#x60;managedAdAccountId&#x60;). |  |
|**enrollmentId** | **String** | The business (application) the account was opened for. |  [optional] |
|**accountId** | **String** | The ads account id to use with the other ads endpoints. Null until the account is open. |  |
|**platform** | [**PlatformEnum**](#PlatformEnum) |  |  |
|**adAccountId** | **String** | The ad account id on the network. Null until it is created. |  |
|**name** | **String** |  |  |
|**status** | **ManagedAdAccountStatus** |  |  |
|**currency** | **String** |  |  |
|**timeZone** | **String** |  |  |
|**feeBps** | **Integer** | The Zernio fee on media spend, in basis points. Current managed ad spend has no platform fee. |  |
|**createdAt** | **OffsetDateTime** |  |  |
|**pageConnection** | [**ManagedPageConnection**](ManagedPageConnection.md) |  |  |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| METAADS | &quot;metaads&quot; |
| GOOGLEADS | &quot;googleads&quot; |



