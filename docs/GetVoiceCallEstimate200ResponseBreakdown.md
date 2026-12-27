

# GetVoiceCallEstimate200ResponseBreakdown


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**telnyxCostUSD** | **BigDecimal** | Your connection subtotal, including routing and call control. Count it once. |  [optional] |
|**carrierCostUSD** | **BigDecimal** | Your routing charge, included in telnyxCostUSD. |  [optional] |
|**callControlCostUSD** | **BigDecimal** | Your call control charge, included in telnyxCostUSD. Zero on SIP trunks. |  [optional] |
|**recordingCostUSD** | **BigDecimal** | Your price for recording. |  [optional] |
|**transcriptionCostUSD** | **BigDecimal** | Your price for transcription. |  [optional] |
|**brandedCallUSD** | **BigDecimal** | Branded Calling surcharge, 0 unless &#x60;from&#x60; is a verified branded number calling a US destination. |  [optional] |
|**billableCostUSD** | **BigDecimal** | What Zernio bills for the call. |  [optional] |
|**totalCostUSD** | **BigDecimal** | Equals billableCostUSD (no separate Meta bill on PSTN); kept for shape parity with the WhatsApp estimate. |  [optional] |



