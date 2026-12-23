

# Webhook

Individual webhook configuration for receiving real-time notifications

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Unique webhook identifier |  [optional] |
|**name** | **String** | Webhook name (for identification) |  [optional] |
|**url** | **URI** | Webhook endpoint URL |  [optional] |
|**secret** | **String** | Secret key for HMAC-SHA256 signature verification. |  [optional] |
|**events** | [**List&lt;EventsEnum&gt;**](#List&lt;EventsEnum&gt;) | Events subscribed to |  [optional] |
|**isActive** | **Boolean** | Whether webhook delivery is enabled |  [optional] |
|**lastFiredAt** | **OffsetDateTime** | Timestamp of the last successful webhook delivery. On a healthy endpoint it is refreshed at most once every 10 minutes, so it can trail the most recent delivery by up to 10 minutes. |  [optional] |
|**failureCount** | **Integer** | Consecutive terminal delivery failures. Resets to 0 on any successful delivery.  Auto-disable triggers only when the endpoint has had no successful delivery within a 3-day window AND either reaches 20 consecutive terminal failures or has been failing continuously for 3 days. Any success within that window keeps the endpoint enabled, regardless of the count.  |  [optional] |
|**customHeaders** | **Map&lt;String, String&gt;** | Custom headers included in webhook requests |  [optional] |
|**disabledResourceGroups** | [**List&lt;DisabledResourceGroupsEnum&gt;**](#List&lt;DisabledResourceGroupsEnum&gt;) | Resource groups this subscription does not receive (opt-out denylist, same vocabulary and semantics as the field on API keys).  - Absent or empty: the subscription receives every event in &#x60;events&#x60; (how subscriptions created before this field behave). - An event whose group is listed is dropped before delivery, even when still in &#x60;events&#x60;. The same check runs on every replay path (test fire, redelivery, dead-letter requeue). - Edits apply to every event emitted afterwards. Events already queued when the edit landed can still be delivered for up to five minutes after they were enqueued.  |  [optional] |
|**profileIds** | **List&lt;String&gt;** | Profiles this subscription receives events for (allowlist). Absent or empty means every profile, which is how every subscription created before this field existed behaves.  - A scoped subscription only gets events attributable to a listed profile. - An aggregate &#x60;post.*&#x60; event is attributed to the profile of every account the post targets, so a post spanning two scoped endpoints&#39; profiles reaches both. - Events with no profile behind them (&#x60;verification.*&#x60;, &#x60;phone_number.*&#x60;, a legacy post whose accounts were deleted) are not delivered to it.  Applied when the event is emitted: a redelivery replays a delivery already made to this endpoint, and a test fire ignores the list.  |  [optional] |
|**accountIds** | **List&lt;String&gt;** | Connected accounts this subscription receives events for (allowlist). Absent or empty means every account.  - Same semantics as &#x60;profileIds&#x60;, keyed on the account: an aggregate &#x60;post.*&#x60; event is attributed to every account the post targets. - Events that name no connected account (&#x60;verification.*&#x60;, &#x60;phone_number.*&#x60;, and &#x60;whatsapp.number.*&#x60;, which carry the phone number) are not delivered to an account-scoped subscription. - A subscription with both lists must be satisfied on both. - Applied when the event is emitted. A redelivery replays a delivery already made to this endpoint, and a test fire ignores the list. - The shared WhatsApp sandbox account id (listed by &#x60;GET /v1/accounts?includeSandbox&#x3D;true&#x60;) is accepted, so a subscription can receive sandbox traffic only.  |  [optional] |



## Enum: List&lt;EventsEnum&gt;

| Name | Value |
|---- | -----|
| POST_SCHEDULED | &quot;post.scheduled&quot; |
| POST_PENDING_APPROVAL | &quot;post.pending_approval&quot; |
| POST_PUBLISHED | &quot;post.published&quot; |
| POST_FAILED | &quot;post.failed&quot; |
| POST_PARTIAL | &quot;post.partial&quot; |
| POST_CANCELLED | &quot;post.cancelled&quot; |
| POST_RECYCLED | &quot;post.recycled&quot; |
| POST_PLATFORM_PUBLISHED | &quot;post.platform.published&quot; |
| POST_PLATFORM_FAILED | &quot;post.platform.failed&quot; |
| POST_PLATFORM_DELETED | &quot;post.platform.deleted&quot; |
| POST_TIKTOK_URL_RESOLVED | &quot;post.tiktok.url_resolved&quot; |
| POST_EXTERNAL_CREATED | &quot;post.external.created&quot; |
| POST_EXTERNAL_UPDATED | &quot;post.external.updated&quot; |
| POST_EXTERNAL_DELETED | &quot;post.external.deleted&quot; |
| BLOG_ARTICLE_PUBLISHED | &quot;blog.article.published&quot; |
| BLOG_ARTICLE_FAILED | &quot;blog.article.failed&quot; |
| ACCOUNT_CONNECTED | &quot;account.connected&quot; |
| ACCOUNT_DISCONNECTED | &quot;account.disconnected&quot; |
| ACCOUNT_PERMISSIONS_CHANGED | &quot;account.permissions_changed&quot; |
| ACCOUNT_ADS_INITIAL_SYNC_COMPLETED | &quot;account.ads.initial_sync_completed&quot; |
| ACCOUNT_ADS_SYNC_FAILED | &quot;account.ads.sync_failed&quot; |
| ACCOUNT_ADS_SYNC_RECOVERED | &quot;account.ads.sync_recovered&quot; |
| ACCOUNT_RESTRICTED | &quot;account.restricted&quot; |
| ACCOUNT_RECOVERED | &quot;account.recovered&quot; |
| ANALYTICS_SYNCED | &quot;analytics.synced&quot; |
| POST_TRACKING_COMPLETED | &quot;post.tracking_completed&quot; |
| POST_AUTHENTICITY_CHANGED | &quot;post.authenticity_changed&quot; |
| MESSAGE_RECEIVED | &quot;message.received&quot; |
| CONVERSATION_STARTED | &quot;conversation.started&quot; |
| CONVERSATION_CONTROL_CHANGED | &quot;conversation.control_changed&quot; |
| CALL_RECEIVED | &quot;call.received&quot; |
| CALL_ENDED | &quot;call.ended&quot; |
| CALL_FAILED | &quot;call.failed&quot; |
| CALL_PERMISSION_REQUEST | &quot;call.permission_request&quot; |
| CALL_TRANSCRIPT_SEGMENT | &quot;call.transcript_segment&quot; |
| CALL_RECORDING_READY | &quot;call.recording_ready&quot; |
| MESSAGE_SENT | &quot;message.sent&quot; |
| MESSAGE_EDITED | &quot;message.edited&quot; |
| MESSAGE_DELETED | &quot;message.deleted&quot; |
| MESSAGE_DELIVERED | &quot;message.delivered&quot; |
| MESSAGE_READ | &quot;message.read&quot; |
| MESSAGE_PLAYED | &quot;message.played&quot; |
| MESSAGE_HELD | &quot;message.held&quot; |
| MESSAGE_FAILED | &quot;message.failed&quot; |
| REACTION_RECEIVED | &quot;reaction.received&quot; |
| REFERRAL_RECEIVED | &quot;referral.received&quot; |
| COMMENT_RECEIVED | &quot;comment.received&quot; |
| COMMENT_UPDATED | &quot;comment.updated&quot; |
| COMMENT_DELETED | &quot;comment.deleted&quot; |
| MENTION_RECEIVED | &quot;mention.received&quot; |
| REVIEW_NEW | &quot;review.new&quot; |
| REVIEW_UPDATED | &quot;review.updated&quot; |
| REVIEW_DELETED | &quot;review.deleted&quot; |
| REVIEW_RESTORED | &quot;review.restored&quot; |
| LEAD_RECEIVED | &quot;lead.received&quot; |
| CONVERSION_RECEIVED | &quot;conversion.received&quot; |
| TRACKING_SITE_READY | &quot;tracking_site.ready&quot; |
| TRACKING_SITE_STATUS_CHANGED | &quot;tracking_site.status_changed&quot; |
| AD_STATUS_CHANGED | &quot;ad.status_changed&quot; |
| AD_CREATED | &quot;ad.created&quot; |
| AD_UPDATED | &quot;ad.updated&quot; |
| CAMPAIGN_CREATED | &quot;campaign.created&quot; |
| CAMPAIGN_UPDATED | &quot;campaign.updated&quot; |
| AD_SET_CREATED | &quot;ad_set.created&quot; |
| AD_SET_UPDATED | &quot;ad_set.updated&quot; |
| AD_REVIEW_APPROVED | &quot;ad.review.approved&quot; |
| AD_REVIEW_REJECTED | &quot;ad.review.rejected&quot; |
| AD_DELIVERY_ISSUE | &quot;ad.delivery_issue&quot; |
| CAMPAIGN_BUDGET_DEPLETED | &quot;campaign.budget.depleted&quot; |
| AD_ACCOUNT_STATUS_CHANGED | &quot;ad_account.status_changed&quot; |
| CAMPAIGN_STATUS_CHANGED | &quot;campaign.status_changed&quot; |
| AD_VIDEO_PROCESSED | &quot;ad.video.processed&quot; |
| AD_RULE_TRIGGERED | &quot;ad_rule.triggered&quot; |
| MANAGED_ADS_APPLICATION_SUBMITTED | &quot;managed_ads.application.submitted&quot; |
| MANAGED_ADS_APPLICATION_NEEDS_INFO | &quot;managed_ads.application.needs_info&quot; |
| MANAGED_ADS_APPLICATION_APPROVED | &quot;managed_ads.application.approved&quot; |
| MANAGED_ADS_APPLICATION_REJECTED | &quot;managed_ads.application.rejected&quot; |
| MANAGED_ADS_ACCOUNT_OPENED | &quot;managed_ads.account.opened&quot; |
| MANAGED_ADS_ACCOUNT_READY | &quot;managed_ads.account.ready&quot; |
| MANAGED_ADS_ACCOUNT_FAILED | &quot;managed_ads.account.failed&quot; |
| MANAGED_ADS_ACCOUNT_PAUSED | &quot;managed_ads.account.paused&quot; |
| MANAGED_ADS_ACCOUNT_RESUMED | &quot;managed_ads.account.resumed&quot; |
| MANAGED_ADS_ACCOUNT_UNUSED_WARNED | &quot;managed_ads.account.unused_warned&quot; |
| MANAGED_ADS_ACCOUNT_SETTLING | &quot;managed_ads.account.settling&quot; |
| MANAGED_ADS_ACCOUNT_CLOSED | &quot;managed_ads.account.closed&quot; |
| MANAGED_ADS_ACCOUNT_BUDGET_DOWNSIZED | &quot;managed_ads.account.budget_downsized&quot; |
| MANAGED_ADS_VERIFICATION_ACTION_NEEDED | &quot;managed_ads.verification.action_needed&quot; |
| MANAGED_ADS_VERIFICATION_IN_REVIEW | &quot;managed_ads.verification.in_review&quot; |
| MANAGED_ADS_VERIFICATION_VERIFIED | &quot;managed_ads.verification.verified&quot; |
| MANAGED_ADS_VERIFICATION_FAILED | &quot;managed_ads.verification.failed&quot; |
| MANAGED_ADS_BALANCE_LOW | &quot;managed_ads.balance.low&quot; |
| MANAGED_ADS_AD_REVIEW | &quot;managed_ads.ad.review&quot; |
| AUTOMATION_CHECK_COMPLETED | &quot;automation.check.completed&quot; |
| AUTOMATION_ACTION_APPLIED | &quot;automation.action.applied&quot; |
| AUTOMATION_ACTION_FAILED | &quot;automation.action.failed&quot; |
| AUTOMATION_ACTION_UNKNOWN | &quot;automation.action.unknown&quot; |
| AUTOMATION_ALERT_OPENED | &quot;automation.alert.opened&quot; |
| AUTOMATION_ALERT_ESCALATED | &quot;automation.alert.escalated&quot; |
| AUTOMATION_ALERT_RESOLVED | &quot;automation.alert.resolved&quot; |
| WHATSAPP_TEMPLATE_STATUS_UPDATED | &quot;whatsapp.template.status_updated&quot; |
| WHATSAPP_TEMPLATE_CATEGORY_UPDATED | &quot;whatsapp.template.category_updated&quot; |
| WHATSAPP_ACCOUNT_NAME_STATUS_UPDATED | &quot;whatsapp.account.name_status_updated&quot; |
| WHATSAPP_ACCOUNT_QUALITY_UPDATED | &quot;whatsapp.account.quality_updated&quot; |
| WHATSAPP_ACCOUNT_HEALTH_UPDATED | &quot;whatsapp.account.health_updated&quot; |
| WHATSAPP_ACCOUNT_STATUS_UPDATED | &quot;whatsapp.account.status_updated&quot; |
| WHATSAPP_ACCOUNT_ALERT_RECEIVED | &quot;whatsapp.account.alert_received&quot; |
| WHATSAPP_CONTACT_IDENTITY_CHANGED | &quot;whatsapp.contact.identity_changed&quot; |
| WHATSAPP_AUTOMATIC_EVENT | &quot;whatsapp.automatic_event&quot; |
| WHATSAPP_NUMBER_ACTIVATED | &quot;whatsapp.number.activated&quot; |
| WHATSAPP_NUMBER_DECLINED | &quot;whatsapp.number.declined&quot; |
| WHATSAPP_NUMBER_ACTION_REQUIRED | &quot;whatsapp.number.action_required&quot; |
| WHATSAPP_NUMBER_VERIFICATION_REQUIRED | &quot;whatsapp.number.verification_required&quot; |
| WHATSAPP_NUMBER_SUSPENDED | &quot;whatsapp.number.suspended&quot; |
| WHATSAPP_NUMBER_REACTIVATED | &quot;whatsapp.number.reactivated&quot; |
| WHATSAPP_NUMBER_RELEASED | &quot;whatsapp.number.released&quot; |
| WHATSAPP_NUMBER_KYC_SUBMITTED | &quot;whatsapp.number.kyc_submitted&quot; |
| PHONE_NUMBER_STOCK_AVAILABLE | &quot;phone_number.stock_available&quot; |
| VERIFICATION_APPROVED | &quot;verification.approved&quot; |
| VERIFICATION_FAILED | &quot;verification.failed&quot; |
| API_CHANGELOG_PUBLISHED | &quot;api.changelog.published&quot; |
| SMS_REGISTRATION_ACTION_REQUIRED | &quot;sms.registration.action_required&quot; |
| SMS_REGISTRATION_STATUS_UPDATED | &quot;sms.registration.status_updated&quot; |
| BRANDED_CALLING_IDENTITY_STATUS_UPDATED | &quot;branded_calling.identity.status_updated&quot; |
| BRANDED_CALLING_IDENTITY_ACTION_REQUIRED | &quot;branded_calling.identity.action_required&quot; |
| BRANDED_CALLING_NUMBER_STATUS_UPDATED | &quot;branded_calling.number.status_updated&quot; |
| RCS_AGENT_STATUS_UPDATED | &quot;rcs.agent.status_updated&quot; |
| COMMERCE_PRODUCT_CREATED | &quot;commerce.product.created&quot; |
| COMMERCE_PRODUCT_UPDATED | &quot;commerce.product.updated&quot; |
| COMMERCE_PRODUCT_DELETED | &quot;commerce.product.deleted&quot; |
| COMMERCE_ORDER_CREATED | &quot;commerce.order.created&quot; |
| COMMERCE_ORDER_UPDATED | &quot;commerce.order.updated&quot; |
| COMMERCE_ORDER_REFUNDED | &quot;commerce.order.refunded&quot; |
| CONTACT_TAG_ADDED | &quot;contact.tag_added&quot; |
| CONTACT_TAG_REMOVED | &quot;contact.tag_removed&quot; |
| CONTACT_FIELD_CHANGED | &quot;contact.field_changed&quot; |
| SEQUENCE_ENROLLED | &quot;sequence.enrolled&quot; |
| SEQUENCE_EXITED | &quot;sequence.exited&quot; |
| WORKFLOW_RUN_STARTED | &quot;workflow.run.started&quot; |
| WORKFLOW_RUN_COMPLETED | &quot;workflow.run.completed&quot; |
| WORKFLOW_RUN_FAILED | &quot;workflow.run.failed&quot; |
| SUPPORT_RUN_COMPLETED | &quot;support.run.completed&quot; |
| SUPPORT_RUN_FAILED | &quot;support.run.failed&quot; |
| CAMPAIGN_SUBMISSION_RECEIVED | &quot;campaign_submission.received&quot; |
| CAMPAIGN_SUBMISSION_FLAGGED | &quot;campaign_submission.flagged&quot; |
| CAMPAIGN_SUBMISSION_PENDING_REVIEW | &quot;campaign_submission.pending_review&quot; |
| CAMPAIGN_SUBMISSION_APPROVED | &quot;campaign_submission.approved&quot; |
| CAMPAIGN_SUBMISSION_REJECTED | &quot;campaign_submission.rejected&quot; |
| CREATOR_CAMPAIGN_BUDGET_EXHAUSTED | &quot;creator_campaign.budget_exhausted&quot; |
| CREATOR_CAMPAIGN_CLOSED | &quot;creator_campaign.closed&quot; |
| CAMPAIGN_PAYOUT_PAYABLE | &quot;campaign_payout.payable&quot; |
| CAMPAIGN_PAYOUT_SETTLED | &quot;campaign_payout.settled&quot; |
| CAMPAIGN_PAYOUT_FAILED | &quot;campaign_payout.failed&quot; |
| CAMPAIGN_PARTICIPANT_JOINED | &quot;campaign_participant.joined&quot; |
| CAMPAIGN_PARTICIPANT_SUSPENDED | &quot;campaign_participant.suspended&quot; |
| CAMPAIGN_PARTICIPANT_REMOVED | &quot;campaign_participant.removed&quot; |
| ACCOUNT_RATE_LIMITED | &quot;account.rate_limited&quot; |
| ACCOUNT_PRIVACY_REQUEST | &quot;account.privacy_request&quot; |
| CALENDAR_EVENT_CREATED | &quot;calendar.event.created&quot; |
| CALENDAR_EVENT_UPDATED | &quot;calendar.event.updated&quot; |
| CALENDAR_EVENT_DELETED | &quot;calendar.event.deleted&quot; |
| EMAIL_SENT | &quot;email.sent&quot; |
| EMAIL_OPENED | &quot;email.opened&quot; |
| EMAIL_LINK_CLICKED | &quot;email.link_clicked&quot; |
| EMAIL_THREAD_REPLIED | &quot;email.thread_replied&quot; |
| EMAIL_SEND_FAILED | &quot;email.send_failed&quot; |
| EMAIL_BOUNCED | &quot;email.bounced&quot; |
| EMAIL_UPDATED | &quot;email.updated&quot; |
| EMAIL_DELETED | &quot;email.deleted&quot; |
| FILE_CREATED | &quot;file.created&quot; |
| FILE_UPDATED | &quot;file.updated&quot; |
| FILE_DELETED | &quot;file.deleted&quot; |
| FILE_PICKED | &quot;file.picked&quot; |
| CONTACT_UPDATED | &quot;contact.updated&quot; |
| CONTACT_DELETED | &quot;contact.deleted&quot; |
| BALANCE_LOW | &quot;balance.low&quot; |
| BALANCE_EMPTY | &quot;balance.empty&quot; |
| BALANCE_CHARGED | &quot;balance.charged&quot; |
| BALANCE_AUTO_RECHARGE_FAILED | &quot;balance.auto_recharge.failed&quot; |
| BILLING_PUBLISHING_BLOCKED | &quot;billing.publishing_blocked&quot; |
| BILLING_PUBLISHING_UNBLOCKED | &quot;billing.publishing_unblocked&quot; |
| CAMPAIGN_PARTICIPANT_PENDING | &quot;campaign_participant.pending&quot; |
| CAMPAIGN_PARTICIPANT_APPROVED | &quot;campaign_participant.approved&quot; |
| CAMPAIGN_PARTICIPANT_DENIED | &quot;campaign_participant.denied&quot; |
| CAMPAIGN_DRAFT_SUBMITTED | &quot;campaign_draft.submitted&quot; |
| CAMPAIGN_DRAFT_APPROVED | &quot;campaign_draft.approved&quot; |
| CAMPAIGN_DRAFT_REVISION_REQUESTED | &quot;campaign_draft.revision_requested&quot; |
| CAMPAIGN_DRAFT_REJECTED | &quot;campaign_draft.rejected&quot; |
| CAMPAIGN_SAMPLE_REQUESTED | &quot;campaign_sample.requested&quot; |
| CAMPAIGN_SAMPLE_APPROVED | &quot;campaign_sample.approved&quot; |
| CAMPAIGN_SAMPLE_SHIPPED | &quot;campaign_sample.shipped&quot; |
| CAMPAIGN_SAMPLE_DECLINED | &quot;campaign_sample.declined&quot; |
| NOTIFICATION_SENT | &quot;notification.sent&quot; |



## Enum: List&lt;DisabledResourceGroupsEnum&gt;

| Name | Value |
|---- | -----|
| PUBLISHING | &quot;publishing&quot; |
| ENGAGEMENT | &quot;engagement&quot; |
| MESSAGES | &quot;messages&quot; |
| CONTACTS | &quot;contacts&quot; |
| ANALYTICS | &quot;analytics&quot; |
| ADS | &quot;ads&quot; |
| TELEPHONY | &quot;telephony&quot; |
| ACCOUNTS | &quot;accounts&quot; |
| BILLING | &quot;billing&quot; |
| WEBHOOKS | &quot;webhooks&quot; |
| COMMERCE | &quot;commerce&quot; |
| CREATOR_CAMPAIGNS | &quot;creator_campaigns&quot; |
| MONEY | &quot;money&quot; |
| CALENDAR | &quot;calendar&quot; |
| FILES | &quot;files&quot; |



