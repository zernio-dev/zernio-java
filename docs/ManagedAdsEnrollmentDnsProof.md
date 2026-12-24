

# ManagedAdsEnrollmentDnsProof

Active or verified DNS TXT domain-ownership check for this application. Add the TXT record and trigger an immediate check with `POST /v2/ads/managed-businesses/{enrollmentId}/verify-dns`. Null when none is active.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**domain** | **String** | The business domain to add the TXT record to. |  |
|**token** | **String** | The exact DNS TXT record value to add. |  |
|**expiresAt** | **OffsetDateTime** | When the 72-hour verification window ends. |  |
|**verifiedAt** | **OffsetDateTime** | When the TXT record was verified, or null while waiting. |  |
|**checkedAt** | **OffsetDateTime** | When Zernio last checked DNS for this record, or null before the first check. |  |
|**lookupFailed** | **Boolean** | True when the last DNS lookup hit a temporary resolver error instead of a missing record. |  |



