

# ManagedAdsEnrollmentInfoRequest

While pending: a detail Zernio's review needs from you (also emailed, and reminded after a day). Answer it with `POST /v1/ads/managed/enrollment/info-answer`. Null when there is none.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Send it as &#x60;requestId&#x60; with your answer. |  |
|**request** | **String** | What the review needs. |  |
|**requestedAt** | **OffsetDateTime** |  |  |
|**answer** | **String** | Your answer, once sent. |  |
|**answeredAt** | **OffsetDateTime** |  |  |
|**documentCount** | **Integer** | Number of files attached to your answer (omitted when none). |  [optional] |



