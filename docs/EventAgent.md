

# EventAgent

The AI agent behind a conversion: one that converted itself (`involvement: executed`, such as an agentic checkout or an agent browsing for its user) or an assistant that sent the buyer (`referred`, a human conversion with an assistant touch).  What each destination receives, for an executed agent only:  - Meta: `custom_data.agent_name`, `agent_protocol` and `agent_verified`. With no `actionSource`, `action_source` is `chat` for the acp, ucp, shopify_agentic, copilot_checkout and perplexity_buy protocols and `website` for browser. - Custom endpoint: an `agent` object with `agent_name`, `agent_protocol` and `agent_verified`. Klaviyo, Attentive and Mailchimp: the same three event properties. HubSpot and Salesforce: an `Agent` line on the logged activity. - Google, Microsoft, LinkedIn, TikTok, OpenAI Ads and the other ad platforms: nothing, since their APIs have no agent field. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | [**NameEnum**](#NameEnum) | The assistant or agent product. &#x60;other&#x60; for anything else, named in &#x60;vendor&#x60;. |  |
|**vendor** | **String** | The company or product as you know it, e.g. openai, anthropic, Comet. |  [optional] |
|**protocol** | [**ProtocolEnum**](#ProtocolEnum) | How the agent reached you: Agentic Commerce Protocol (acp), Universal Commerce Protocol (ucp), a Shopify AI channel order (shopify_agentic), Copilot Checkout, Perplexity buying, an MCP tool call, a business messaging agent, or an agent driving a browser on your site. |  [optional] |
|**involvement** | [**InvolvementEnum**](#InvolvementEnum) | Defaults to executed when &#x60;protocol&#x60; is given, else referred. |  [optional] |
|**verified** | **Boolean** | Set only by Zernio, after checking a Web Bot Auth or Visa Trusted Agent Protocol signature. A value sent through the API is stored as false. |  [optional] |
|**verificationMethod** | [**VerificationMethodEnum**](#VerificationMethodEnum) |  |  [optional] |
|**sessionId** | **String** | The agent&#39;s session, checkout or conversation id. |  [optional] |
|**runId** | **String** | The agent&#39;s run id, when it has one apart from the session. |  [optional] |



## Enum: NameEnum

| Name | Value |
|---- | -----|
| CHATGPT | &quot;chatgpt&quot; |
| CLAUDE | &quot;claude&quot; |
| PERPLEXITY | &quot;perplexity&quot; |
| GEMINI | &quot;gemini&quot; |
| COPILOT | &quot;copilot&quot; |
| META_AI | &quot;meta_ai&quot; |
| GROK | &quot;grok&quot; |
| DEEPSEEK | &quot;deepseek&quot; |
| OTHER | &quot;other&quot; |



## Enum: ProtocolEnum

| Name | Value |
|---- | -----|
| ACP | &quot;acp&quot; |
| UCP | &quot;ucp&quot; |
| SHOPIFY_AGENTIC | &quot;shopify_agentic&quot; |
| COPILOT_CHECKOUT | &quot;copilot_checkout&quot; |
| PERPLEXITY_BUY | &quot;perplexity_buy&quot; |
| MCP | &quot;mcp&quot; |
| BUSINESS_AGENT | &quot;business_agent&quot; |
| BROWSER | &quot;browser&quot; |



## Enum: InvolvementEnum

| Name | Value |
|---- | -----|
| EXECUTED | &quot;executed&quot; |
| REFERRED | &quot;referred&quot; |



## Enum: VerificationMethodEnum

| Name | Value |
|---- | -----|
| WEB_BOT_AUTH | &quot;web_bot_auth&quot; |
| VISA_TAP | &quot;visa_tap&quot; |
| USER_AGENT | &quot;user_agent&quot; |
| DECLARED | &quot;declared&quot; |



