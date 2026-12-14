

# GetTikTokCreatorInfo200ResponseCreator


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**nickname** | **String** | Creator display name |  [optional] |
|**avatarUrl** | **String** | Creator avatar URL |  [optional] |
|**isVerified** | **Boolean** | Whether the creator is verified |  [optional] |
|**canPostMore** | **Boolean** | False while a recorded restriction blocks publishing now: the last 3 publishes failed with the same account-level error (such as a ban) and the latest was under 24 hours ago. When TikTok itself says the creator cannot post more, the request fails with rate_limited instead. |  [optional] |



