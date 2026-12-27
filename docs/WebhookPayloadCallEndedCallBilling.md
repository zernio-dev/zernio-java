

# WebhookPayloadCallEndedCallBilling


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**metaCostUSD** | **BigDecimal** | Meta per-minute charge. Billed by Meta DIRECTLY to your WhatsApp Business Account payment method (your separate Meta invoice). Zernio does NOT charge this. Display only. |  [optional] |
|**telnyxCostUSD** | **BigDecimal** | Component amount. Read billableCostUSD for the Zernio charge. |  [optional] |
|**recordingCostUSD** | **BigDecimal** | Component amount. Read billableCostUSD for the Zernio charge. |  [optional] |
|**billableCostUSD** | **BigDecimal** | The amount Zernio charges you. Meta bills its fees separately. |  [optional] |
|**totalCostUSD** | **BigDecimal** | Combined total of the Zernio charge and any fees billed directly by Meta. |  [optional] |



