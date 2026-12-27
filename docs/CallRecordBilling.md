

# CallRecordBilling


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**metaMinutes** | **BigDecimal** |  |  [optional] |
|**telnyxSeconds** | **BigDecimal** |  |  [optional] |
|**transcriptionSeconds** | **BigDecimal** |  |  [optional] |
|**transcriptionCostUSD** | **BigDecimal** | Component amount. Read billableCostUSD for the Zernio charge. |  [optional] |
|**metaCostUSD** | **BigDecimal** | WhatsApp channel only. Meta per-minute charge, billed by Meta directly to your WABA. Display only; not billed by Zernio. |  [optional] |
|**telnyxCostUSD** | **BigDecimal** | Component amount. Read billableCostUSD for the Zernio charge. |  [optional] |
|**recordingCostUSD** | **BigDecimal** | Component amount. Read billableCostUSD for the Zernio charge. |  [optional] |
|**billableCostUSD** | **BigDecimal** | The amount Zernio charges you. Meta bills its fees separately. |  [optional] |
|**totalCostUSD** | **BigDecimal** | Full cost incl. any Meta portion you pay directly. Display only. |  [optional] |
|**currency** | **String** |  |  [optional] |



