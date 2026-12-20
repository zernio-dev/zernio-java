

# PostPlatformError

The platform's own error for this target, so you can see what the platform said (access tokens are redacted). errorMessage stays the human-readable summary; this block is for diagnostics and support tickets.  **Lifecycle**: set when the last attempt failed with an error the platform described (currently Instagram, Facebook and TikTok). Kept while an automatic retry of that failure is pending or running; cleared when the target publishes or is retried manually.  **Instagram**:  - Media processing failures carry no code or subcode, only Meta's status text in message. - On a publish whose outcome is uncertain (for example errorMessage starting \"Instagram did not confirm\"), carries the last media_publish error Meta returned, when it returned one. errorMessage stays the verdict, so do not read this block as a confirmed failure.  **TikTok**:  - Both developer and Business lanes populate `reason` with TikTok's raw `fail_reason` (such as `spam_risk`, `spam_risk_text`, `file_format_check_failed`, `duration_check_failed`, `auth_removed`, `internal`) or developer API error code, `code` with a Business API numeric code when returned, `publishId` with the TikTok `publish_id` / `share_id`, and `requestId` with TikTok's `request_id` / `X-Tt-Logid` when available. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**code** | **Integer** | Numeric platform error code, when the platform sent one (Meta error code or TikTok Business API code). |  [optional] |
|**subcode** | **Integer** | Meta error_subcode, when Meta sent one. |  [optional] |
|**reason** | **String** | Machine-readable failure reason returned by the platform (for example TikTok fail_reason such as spam_risk or file_format_check_failed). |  [optional] |
|**publishId** | **String** | Platform publish or upload id for the failed attempt (TikTok publish_id / share_id), when available. |  [optional] |
|**requestId** | **String** | Platform request or log id (TikTok request_id / X-Tt-Logid) to quote in platform support tickets, when available. |  [optional] |
|**message** | **String** | The platform&#39;s raw error message or media processing status text. |  |



