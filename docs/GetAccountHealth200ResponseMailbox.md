

# GetAccountHealth200ResponseMailbox

Present while the email area cannot work. `status` is also `warning`, with the reason in `issues`.  - `no_mailbox` (Microsoft): the login has no Exchange Online mailbox (no Exchange license, inactive, soft-deleted or on-premises). Mail and calendar requests answer 412 `mailbox_not_available`; files are not affected. Cleared once the mailbox works again. - `gmail_not_enabled` (Google): Gmail answered that it is not enabled for the account (its mail is hosted elsewhere). Mail requests answer 412 `invalid_resource_state` and no `message.received` webhooks are sent; calendar, files and contacts are not affected. Kept until the account reconnects. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) |  |  [optional] |
|**reason** | [**ReasonEnum**](#ReasonEnum) |  |  [optional] |
|**message** | **String** |  |  [optional] |
|**detectedAt** | **OffsetDateTime** | When the provider last answered that the mailbox is unavailable. |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| UNAVAILABLE | &quot;unavailable&quot; |



## Enum: ReasonEnum

| Name | Value |
|---- | -----|
| NO_MAILBOX | &quot;no_mailbox&quot; |
| GMAIL_NOT_ENABLED | &quot;gmail_not_enabled&quot; |



