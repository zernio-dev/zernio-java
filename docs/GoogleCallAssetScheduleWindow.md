

# GoogleCallAssetScheduleWindow

A window when the call asset can show, in the ad account's time zone. It must end after it starts. Google accepts at most 6 non-overlapping windows per day.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**dayOfWeek** | [**DayOfWeekEnum**](#DayOfWeekEnum) |  |  |
|**startHour** | **Integer** |  |  |
|**startMinute** | [**StartMinuteEnum**](#StartMinuteEnum) |  |  [optional] |
|**endHour** | **Integer** | 24 means midnight at the end of the day, and then endMinute must be 0. |  |
|**endMinute** | [**EndMinuteEnum**](#EndMinuteEnum) |  |  [optional] |



## Enum: DayOfWeekEnum

| Name | Value |
|---- | -----|
| MONDAY | &quot;MONDAY&quot; |
| TUESDAY | &quot;TUESDAY&quot; |
| WEDNESDAY | &quot;WEDNESDAY&quot; |
| THURSDAY | &quot;THURSDAY&quot; |
| FRIDAY | &quot;FRIDAY&quot; |
| SATURDAY | &quot;SATURDAY&quot; |
| SUNDAY | &quot;SUNDAY&quot; |



## Enum: StartMinuteEnum

| Name | Value |
|---- | -----|
| NUMBER_0 | 0 |
| NUMBER_15 | 15 |
| NUMBER_30 | 30 |
| NUMBER_45 | 45 |



## Enum: EndMinuteEnum

| Name | Value |
|---- | -----|
| NUMBER_0 | 0 |
| NUMBER_15 | 15 |
| NUMBER_30 | 30 |
| NUMBER_45 | 45 |



