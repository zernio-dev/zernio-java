

# PurchasePhoneNumberRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**profileId** | **String** | Profile for the number, which may already hold other numbers. Without it the number goes to the default profile. The response&#39;s &#x60;profileId&#x60; carries the assignment.  |  |
|**country** | **String** | ISO 3166-1 alpha-2 country for the number (default US). International numbers require usage-based billing. Tier 3/4 countries return 202 { status: \&quot;kyc_required\&quot;, kycUrl }. See GET /v1/phone-numbers/countries. The number is ordered once KYC is submitted: send it with POST /v1/phone-numbers/kyc, or give your customer a hosted form link from POST /v1/phone-numbers/kyc/share.  |  [optional] |
|**numberType** | [**NumberTypeEnum**](#NumberTypeEnum) | Which of the country&#39;s offered number types to order (see &#x60;types[]&#x60; on GET /v1/phone-numbers/countries). Omitted &#x3D; the country&#39;s default type, always the WhatsApp-safe choice.  Capabilities, price and KYC requirements are per (country, type):  - toll_free can never connect WhatsApp (400 when combined with connectWhatsapp:true). - wantsSms:true requires an SMS-capable type.  |  [optional] |
|**areaCode** | **String** | Area code (national destination code, e.g. 11 for Sao Paulo) the number must be in. Omit for any area. Get live options from GET /v1/phone-numbers/availability (areaOptions).  Hard constraint: when the area has no deliverable inventory, the purchase fails with 409 code AREA_CODE_UNAVAILABLE instead of assigning a number from another area. Later replacements stay in this area too.  |  [optional] |
|**claimId** | **String** | Keyless calls only: a &#x60;claimId&#x60; from a keyless GET /v1/phone-numbers/available. The 401 then carries a &#x60;claimUrl&#x60; for that exact number. Ignored when an API key is sent.  |  [optional] |
|**phoneNumber** | **String** | One exact number to buy, in E.164, taken from GET /v1/phone-numbers/available.  If the number is gone, the purchase fails with 409 PHONE_NUMBER_UNAVAILABLE. On instant usage-based orders, the same code applies if you requested WhatsApp now or later and WhatsApp refuses your pick before activation. Nothing was bought. Pick another number.  Only for countries and types that activate instantly: a regulated one (202 kyc_required) returns 400 when phoneNumber is set.  |  [optional] |
|**connectWhatsapp** | **Boolean** | A phone number is the unit; WhatsApp is one optional feature. Omitted defaults to the WhatsApp provisioning path.  Pass false to buy a STANDALONE number (Calls/SMS only): provisioning skips the Meta pre-verify/OTP steps and the number activates immediately. WhatsApp can be connected to a standalone number later from the connect flow.  |  [optional] |
|**wantsSms** | **Boolean** | SMS capability is per-number, not per-country. Pass true to provision from the SMS-capable inventory pool so the number can actually text (see also GET /v1/phone-numbers/available with sms&#x3D;true, and smsAvailable on GET /v1/phone-numbers/countries).  |  [optional] |
|**wantsWhatsapp** | **Boolean** | Declare WhatsApp intent on a STANDALONE purchase (connectWhatsapp:false). The number still activates and bills immediately.  If WhatsApp refuses an auto-assigned number, we try another. On instant usage-based orders with an exact phoneNumber, refusal before activation returns 409 PHONE_NUMBER_UNAVAILABLE.  Ignored on the WhatsApp provisioning path (connectWhatsapp omitted or true), which always delivers a WhatsApp-verified number.  |  [optional] |
|**purchaseIntentId** | **String** | Optional idempotency key. Send the same value when retrying a purchase: if a number was already bought under this key, the API returns { status: \&quot;already_purchased\&quot;, numberId, phoneNumber, profileId } instead of provisioning a second number. Generate a fresh key for each genuinely new purchase.  |  [optional] |
|**allowMultiple** | **Boolean** | Any second purchase within 10 minutes of a previous one is rejected with 409 code PURCHASE_VELOCITY as duplicate protection. Pass true to confirm the additional purchase is intentional (e.g. bulk provisioning).  |  [optional] |



## Enum: NumberTypeEnum

| Name | Value |
|---- | -----|
| LOCAL | &quot;local&quot; |
| MOBILE | &quot;mobile&quot; |
| NATIONAL | &quot;national&quot; |
| TOLL_FREE | &quot;toll_free&quot; |



