

# GetVoiceCallEstimate200ResponseBreakdown


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**telnyxCostUSD** | **BigDecimal** | Connection subtotal for reference. Use billableCostUSD for the quoted charge. |  [optional] |
|**carrierCostUSD** | **BigDecimal** | Routing component of the connection subtotal, excluding call control. |  [optional] |
|**callControlCostUSD** | **BigDecimal** | Call control component of the connection subtotal. Zero on SIP trunks. |  [optional] |
|**recordingCostUSD** | **BigDecimal** | Component amount. Read billableCostUSD for the Zernio charge. |  [optional] |
|**transcriptionCostUSD** | **BigDecimal** | Component amount. Read billableCostUSD for the Zernio charge. |  [optional] |
|**brandedCallUSD** | **BigDecimal** | Branded Calling surcharge, 0 unless &#x60;from&#x60; is a verified branded number calling a US destination. |  [optional] |
|**billableCostUSD** | **BigDecimal** | What Zernio bills for the call. |  [optional] |
|**totalCostUSD** | **BigDecimal** | Equals billableCostUSD (no separate Meta bill on PSTN); kept for shape parity with the WhatsApp estimate. |  [optional] |



