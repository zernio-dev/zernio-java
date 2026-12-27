

# GetWhatsAppCallEstimate200ResponseBreakdown


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**metaMinutes** | **Integer** |  |  [optional] |
|**metaCostUSD** | **BigDecimal** | Estimated Meta per-minute charge, billed by Meta directly to your WABA. Display only; not billed by Zernio. |  [optional] |
|**telnyxCostUSD** | **BigDecimal** | Component amount. Read billableCostUSD for the Zernio charge. |  [optional] |
|**recordingCostUSD** | **BigDecimal** | Component amount. Read billableCostUSD for the Zernio charge. |  [optional] |
|**billableCostUSD** | **BigDecimal** | Estimated Zernio charge for the requested minutes. Meta bills its fees separately. |  [optional] |
|**totalCostUSD** | **BigDecimal** | Estimated full cost incl. the Meta portion you pay directly. Display only. |  [optional] |



