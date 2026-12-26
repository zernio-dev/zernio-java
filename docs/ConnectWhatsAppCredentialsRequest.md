

# ConnectWhatsAppCredentialsRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**profileId** | **String** | Your Zernio profile ID |  |
|**accessToken** | **String** | Permanent System User access token from Meta Business Suite |  |
|**wabaId** | **String** | WhatsApp Business Account ID from Meta |  |
|**phoneNumberId** | **String** | Phone Number ID from Meta WhatsApp Manager |  |
|**pin** | **String** | The 6-digit two-step verification PIN set on the number. Required if you enabled two-step verification for it, otherwise Meta rejects the Cloud API registration with error 133005 and the number cannot send messages. |  [optional] |
|**oauthAppId** | **String** | The issuing WhatsApp app&#39;s Zernio ID (see /v1/connect/oauth-apps). Zernio verifies webhook signatures with that app&#39;s secret. Without oauthAppId, Zernio authenticates the callback with a signed WABA-specific URL and filters events by WABA ID without verifying the Meta app&#39;s body signature. |  [optional] |



