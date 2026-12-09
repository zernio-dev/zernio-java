

# RecyclingConfig

Automatic post recycling (reposting at regular intervals). After the post is published, the system creates new scheduled copies at the specified interval until expiration conditions are met.  - Weekly or monthly intervals. - Maximum 10 active recycling posts per account. - YouTube and TikTok are excluded. - Content variations are recommended for X and Pinterest to avoid duplicate flags. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**enabled** | **Boolean** | Set to false to disable recycling on this post |  [optional] |
|**gap** | **Integer** | Number of interval units between each repost. Required when enabling recycling. |  [optional] |
|**gapFreq** | [**GapFreqEnum**](#GapFreqEnum) | Interval unit for the gap. Defaults to &#39;month&#39;. |  [optional] |
|**startDate** | **OffsetDateTime** | The first copy is scheduled one &#x60;gap&#x60; after the later of this date and the post&#39;s publish time. |  [optional] |
|**expireCount** | **Integer** | Stop recycling after this many copies have been created. Send null on update to clear this limit. |  [optional] |
|**expireDate** | **OffsetDateTime** | Stop recycling after this date, regardless of count. Send null on update to clear this limit. |  [optional] |
|**contentVariations** | **List&lt;String&gt;** | Content variations for recycled copies. Each recycle uses the next variation, in round-robin order. Recommended for X and Pinterest to avoid duplicate content flags.  - If omitted, the original post content is used for all recycled copies. - Send an empty array [] to clear existing variations. - Must have 2+ entries when setting variations. - Platform-level customContent still overrides the base content per platform.  |  [optional] |



## Enum: GapFreqEnum

| Name | Value |
|---- | -----|
| WEEK | &quot;week&quot; |
| MONTH | &quot;month&quot; |



