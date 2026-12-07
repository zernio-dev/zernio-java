

# ConversionEvent

A single conversion event to relay to the ad platform. All PII fields (email, phone, names) are hashed with SHA-256 server-side using each platform's normalization rules before they leave Zernio. Callers send plaintext. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**eventName** | **String** | Standard event name (Purchase, Lead, CompleteRegistration, AddToCart, InitiateCheckout, AddPaymentInfo, Subscribe, StartTrial, ViewContent, Search, Contact, SubmitApplication, Schedule) or a custom string. Custom strings work only on platforms that accept custom events: Meta, OpenAI Ads and Reddit.  Per-platform behavior:  - Meta: free-form; standard names match Meta&#39;s built-ins. - Google: ignored. The conversion action&#39;s category determines the type. - LinkedIn: ignored. The conversion rule&#39;s &#x60;type&#x60; is locked to the destination. - OpenAI Ads: a fixed subset (Purchase, Lead, AddToCart, ViewContent, InitiateCheckout, CompleteRegistration, Subscribe, StartTrial, Schedule) maps 1:1 onto OpenAI&#39;s own event-type enum. Anything else is sent as a custom event with the name preserved. - Reddit: Purchase, Lead, CompleteRegistration (SIGN_UP), AddToCart, AddToWishlist, ViewContent, Search and PageView (PAGE_VISIT) map onto Reddit&#39;s tracking types. Anything else is sent as a CUSTOM event with the name preserved.  |  |
|**eventTime** | **Integer** | When the conversion happened, in unix seconds. A time in milliseconds (10^11 or more) fails that event alone with &#x60;INVALID_EVENT_TIME&#x60; and a message giving the divisor, for example \&quot;eventTime must be Unix seconds: 1750000000000 looks like milliseconds. Divide it by 1000.\&quot;; the other events still go out. |  |
|**eventId** | **String** | Unique dedup key. Use the same eventId on pixel + CAPI to prevent double-counting. Mapped to:  - Meta: event_id. - Google: transactionId. - LinkedIn: eventId. LinkedIn deduplicates against Insight Tag events with the same eventId; the Insight Tag event wins when both arrive. - Reddit: &#x60;metadata.conversion_id&#x60; (Reddit&#39;s dedup key against Reddit Pixel events).  |  |
|**value** | **BigDecimal** | Conversion value in the specified currency. |  [optional] |
|**currency** | **String** | ISO 4217 currency code. |  [optional] |
|**user** | [**ConversionEventUser**](ConversionEventUser.md) |  |  |
|**items** | [**List&lt;ConversionEventItemsInner&gt;**](ConversionEventItemsInner.md) | Item-level detail for ecommerce events. |  [optional] |
|**sourceUrl** | **URI** | URL where the conversion originated (used by Meta). |  [optional] |
|**campaign** | [**ConversionEventCampaign**](ConversionEventCampaign.md) |  |  [optional] |
|**consent** | [**EventConsent**](EventConsent.md) | This event&#39;s consent. Each signal given here wins over the request&#39;s &#x60;consent&#x60;. |  [optional] |
|**actionSource** | [**ActionSourceEnum**](#ActionSourceEnum) | Where the conversion happened. Used by Meta. Google also requires an event source internally; omitting this field sends OTHER to Google. Send an explicit value for accurate origin reporting. &#x60;business_messaging&#x60; (Meta) marks an event from a WhatsApp, Messenger or Instagram Direct conversation and needs &#x60;messaging&#x60;. |  [optional] |
|**messaging** | [**ConversionEventMessaging**](ConversionEventMessaging.md) |  |  [optional] |
|**platformData** | **Map&lt;String, Object&gt;** | Escape hatch for platform-specific fields we haven&#39;t normalized. On Meta, keys are shallow-merged into &#x60;custom_data&#x60; only: fields Zernio already builds (&#x60;value&#x60;, &#x60;currency&#x60;, &#x60;contents&#x60;, &#x60;num_items&#x60;) always win on collision, and &#x60;user_data&#x60; (hashed match keys) is never touched. Use first-class fields (e.g. &#x60;user.leadId&#x60;) for anything that must reach &#x60;user_data&#x60;.  |  [optional] |
|**agent** | [**EventAgent**](EventAgent.md) | The AI agent behind the event. Stored with the event; see EventAgent for what each destination receives. |  [optional] |



## Enum: ActionSourceEnum

| Name | Value |
|---- | -----|
| WEB | &quot;web&quot; |
| APP | &quot;app&quot; |
| OFFLINE | &quot;offline&quot; |
| CRM | &quot;crm&quot; |
| PHONE_CALL | &quot;phone_call&quot; |
| SYSTEM_GENERATED | &quot;system_generated&quot; |
| BUSINESS_MESSAGING | &quot;business_messaging&quot; |



