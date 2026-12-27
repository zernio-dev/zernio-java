

# WebhookPayloadCallEndedCallBilling


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**metaCostUSD** | **BigDecimal** | Meta per-minute charge. Billed by Meta DIRECTLY to your WhatsApp Business Account payment method (your separate Meta invoice). Zernio does NOT charge this. Display only. |  [optional] |
|**telnyxCostUSD** | **BigDecimal** | Your charge for everything except recording and separate Meta fees. |  [optional] |
|**recordingCostUSD** | **BigDecimal** | Your price for recording. |  [optional] |
|**billableCostUSD** | **BigDecimal** | The amount Zernio charges you. Meta bills its fees separately. |  [optional] |
|**totalCostUSD** | **BigDecimal** | Combined total of the Zernio charge and any fees billed directly by Meta. |  [optional] |



