

# GohighlevelSettingsAdsSetup

What stands between this connection's conversions and the profile's ad accounts. The ad platforms are read only while no forwarding rule takes LeadConnector events.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**ruleTakesGohighlevel** | **Boolean** | A forwarding rule of the profile takes LeadConnector events (its sources include gohighlevel, or it has no sources filter). |  |
|**hasAdAccount** | **Boolean** | The profile has an ad account that can receive conversions. Always true while ruleTakesGohighlevel is true. |  |
|**adAccountsToChoose** | [**List&lt;GohighlevelSettingsAdsSetupAdAccountsToChooseInner&gt;**](GohighlevelSettingsAdsSetupAdAccountsToChooseInner.md) | The ad accounts of each platform where the profile has several and no forwarding rule yet: pick one with a forwarding rule (createForwardingRule). Empty while ruleTakesGohighlevel is true. |  |



