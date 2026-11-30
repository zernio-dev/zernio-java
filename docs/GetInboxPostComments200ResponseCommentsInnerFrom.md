

# GetInboxPostComments200ResponseCommentsInnerFrom


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**username** | **String** |  |  [optional] |
|**picture** | **String** |  |  [optional] |
|**isOwner** | **Boolean** |  |  [optional] |
|**headline** | **String** | LinkedIn only: the commenter&#39;s headline. Absent when LinkedIn does not return it. |  [optional] |
|**profileUrl** | **URI** | LinkedIn only: the commenter&#39;s public profile URL. Absent when LinkedIn does not return it. |  [optional] |
|**verifiedType** | [**VerifiedTypeEnum**](#VerifiedTypeEnum) | X verified badge type. Only present for X comments. |  [optional] |



## Enum: VerifiedTypeEnum

| Name | Value |
|---- | -----|
| BLUE | &quot;blue&quot; |
| GOVERNMENT | &quot;government&quot; |
| BUSINESS | &quot;business&quot; |
| NONE | &quot;none&quot; |



