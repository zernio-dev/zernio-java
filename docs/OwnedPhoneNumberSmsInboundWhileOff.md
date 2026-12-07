

# OwnedPhoneNumberSmsInboundWhileOff

Present when texts reached this number while SMS was off. They are kept for 30 days and delivered to the Inbox (and the message.received webhook) once SMS is turned on, with their original time; the record clears then. Holds no message content.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**lastAt** | **OffsetDateTime** | When the last such text arrived. |  [optional] |
|**count** | **Integer** | How many arrived since SMS was last turned off. |  [optional] |



