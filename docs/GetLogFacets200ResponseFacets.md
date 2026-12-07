

# GetLogFacets200ResponseFacets


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | **Map&lt;String, Integer&gt;** | Logs per status |  |
|**type** | **Map&lt;String, Integer&gt;** | Logs per log category |  |
|**platform** | **Map&lt;String, Integer&gt;** | Logs per platform |  |
|**route** | **Map&lt;String, Integer&gt;** | Most frequent API routes (route pattern to count) |  |
|**routeTotal** | **Integer** | Distinct routes in the window |  |
|**account** | **Map&lt;String, Integer&gt;** | Most frequent connected accounts (account ID to count) |  |
|**accountTotal** | **Integer** | Distinct accounts in the window |  |
|**error** | **Map&lt;String, Integer&gt;** | Most frequent error messages among failed logs |  |
|**errorTotal** | **Integer** | Distinct error messages in the window |  |
|**statusCode** | **Map&lt;String, Integer&gt;** | Logs per HTTP status code |  |
|**apiKey** | **Map&lt;String, Integer&gt;** | Most frequent API keys by request count (API key ID to count) |  |
|**apiKeyTotal** | **Integer** | Distinct API keys in the window |  |



