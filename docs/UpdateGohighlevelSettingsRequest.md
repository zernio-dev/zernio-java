

# UpdateGohighlevelSettingsRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**relayConversions** | **Boolean** | Relay LeadConnector CRM events (new contacts, won opportunities, appointments, paid invoices and orders) as conversions with &#x60;source&#x60; &#x60;gohighlevel&#x60;. |  [optional] |
|**writeBackAttribution** | **Boolean** | Write each relayed conversion onto the &#x60;Zernio Conversions&#x60; custom field of the LeadConnector contact. |  [optional] |
|**reportToAds** | **Boolean** | Also forward relayed conversions to the profile&#39;s ad platform destinations. Off stores them only. |  [optional] |
|**syncContacts** | **Boolean** | Match inbox contacts to LeadConnector contacts (phone, then email) and create the ones that do not exist. |  [optional] |
|**logMessages** | **Boolean** | Log inbox messages from every channel on the matched LeadConnector contact, one note per channel and UTC day. |  [optional] |
|**logDeliveryStatus** | **Boolean** | Mark sent, delivered, read and failed on logged outgoing messages. |  [optional] |
|**syncAdLeads** | **Boolean** | Create or update a LeadConnector contact for every lead from the profile&#39;s ad network lead forms (Meta, TikTok, LinkedIn, Google), tagged with the network, campaign and form. |  [optional] |
|**mirrorConversations** | **Boolean** | Put Telegram, LINE, WeChat, iMessage and RCS messages into the contact&#39;s Conversations thread under the Zernio channel, so a LeadConnector user reads and answers them there. Off logs them as notes. |  [optional] |



