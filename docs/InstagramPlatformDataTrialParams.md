

# InstagramPlatformDataTrialParams

Publishes a trial reel, shared to non-followers first, when graduationStrategy is set. Without graduationStrategy the reel is published as a regular reel. Only applies to Reels. Works with Instagram Login and Facebook Login, on accounts with 200 or more followers.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**graduationStrategy** | [**GraduationStrategyEnum**](#GraduationStrategyEnum) | Needed for a trial: without it the reel is published as a regular reel, with no error. MANUAL (graduate from Instagram app) or SS_PERFORMANCE (Instagram graduates it automatically if it performs well, which shares it with followers without any action from you) |  [optional] |



## Enum: GraduationStrategyEnum

| Name | Value |
|---- | -----|
| MANUAL | &quot;MANUAL&quot; |
| SS_PERFORMANCE | &quot;SS_PERFORMANCE&quot; |



