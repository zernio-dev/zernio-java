

# GetWhatsAppNumberInfo200ResponsePhone


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**displayPhoneNumber** | **String** |  |  [optional] |
|**verifiedName** | **String** |  |  [optional] |
|**nameStatus** | **String** | APPROVED, AVAILABLE_WITHOUT_REVIEW, PENDING_REVIEW, DECLINED, EXPIRED, NONE |  [optional] |
|**qualityRating** | **String** | GREEN, YELLOW, RED, UNKNOWN |  [optional] |
|**messagingLimitTier** | **String** | TIER_250, TIER_2K, TIER_10K, TIER_100K, TIER_UNLIMITED, UNTIERED, or the legacy TIER_1K |  [optional] |
|**throughput** | [**GetWhatsAppNumberInfo200ResponsePhoneThroughput**](GetWhatsAppNumberInfo200ResponsePhoneThroughput.md) |  |  [optional] |
|**status** | **String** | e.g. CONNECTED |  [optional] |
|**isOfficialBusinessAccount** | **Boolean** |  |  [optional] |
|**platformType** | **String** | e.g. CLOUD_API |  [optional] |
|**healthStatus** | **Object** | Meta&#39;s can_send_message health object (messaging + calling signals) |  [optional] |



