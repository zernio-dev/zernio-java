

# ListTrackingSiteAdAccounts200ResponseAdAccountsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**accountId** | **String** | The connected account (connection) id. |  |
|**platform** | **String** | Such as &#x60;metaads&#x60;, &#x60;googleads&#x60; or &#x60;tiktokads&#x60;. |  |
|**adAccountId** | **String** | The ad account on the platform. Null for a connection with no ad account level. |  |
|**name** | **String** |  |  |
|**destinations** | [**List&lt;ListTrackingSiteAdAccounts200ResponseAdAccountsInnerDestinationsInner&gt;**](ListTrackingSiteAdAccounts200ResponseAdAccountsInnerDestinationsInner.md) |  |  |
|**canCreate** | **Boolean** | Whether Zernio can create a purchase destination on this account (&#x60;newDestination&#x60; on link). |  |
|**picked** | **Boolean** | The ad account chosen for its connection, or the connection&#39;s only one. |  |
|**error** | **String** | Why its destinations could not be read. Reconnect the account, then retry. |  [optional] |
|**deliveryProblem** | **String** | Why the profile&#39;s own events (website, stores, CRM) cannot reach this connection: it was connected by someone outside the profile&#39;s team. Its rules that take those events fail, and new ones are refused, until it is reconnected from an account in the team. |  [optional] |
|**rules** | [**List&lt;ListTrackingSiteAdAccounts200ResponseAdAccountsInnerRulesInner&gt;**](ListTrackingSiteAdAccounts200ResponseAdAccountsInnerRulesInner.md) | The forwarding rules sending this account conversions, one per destination linked. |  |



