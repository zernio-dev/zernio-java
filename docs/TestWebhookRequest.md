

# TestWebhookRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**webhookId** | **String** | ID of the webhook to test |  |
|**event** | [**EventEnum**](#EventEnum) | Send a sample payload of this event instead of &#x60;webhook.test&#x60;. The sample is marked with &#x60;test: true&#x60;. |  [optional] |



## Enum: EventEnum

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
| ACCOUNT_RATE_LIMITED | &quot;account.rate_limited&quot; |
| ACCOUNT_RESTRICTED | &quot;account.restricted&quot; |
| ACCOUNT_RECOVERED | &quot;account.recovered&quot; |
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
| ANALYTICS_SYNCED | &quot;analytics.synced&quot; |
| POST_TRACKING_COMPLETED | &quot;post.tracking_completed&quot; |
| POST_AUTHENTICITY_CHANGED | &quot;post.authenticity_changed&quot; |
| MESSAGE_RECEIVED | &quot;message.received&quot; |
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
| CONVERSATION_STARTED | &quot;conversation.started&quot; |
| CONVERSATION_CONTROL_CHANGED | &quot;conversation.control_changed&quot; |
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
| CAMPAIGN_PARTICIPANT_PENDING | &quot;campaign_participant.pending&quot; |
| CAMPAIGN_PARTICIPANT_APPROVED | &quot;campaign_participant.approved&quot; |
| CAMPAIGN_PARTICIPANT_DENIED | &quot;campaign_participant.denied&quot; |
| CAMPAIGN_PARTICIPANT_SUSPENDED | &quot;campaign_participant.suspended&quot; |
| CAMPAIGN_PARTICIPANT_REMOVED | &quot;campaign_participant.removed&quot; |
| CAMPAIGN_DRAFT_SUBMITTED | &quot;campaign_draft.submitted&quot; |
| CAMPAIGN_DRAFT_APPROVED | &quot;campaign_draft.approved&quot; |
| CAMPAIGN_DRAFT_REVISION_REQUESTED | &quot;campaign_draft.revision_requested&quot; |
| CAMPAIGN_DRAFT_REJECTED | &quot;campaign_draft.rejected&quot; |
| CAMPAIGN_SAMPLE_REQUESTED | &quot;campaign_sample.requested&quot; |
| CAMPAIGN_SAMPLE_APPROVED | &quot;campaign_sample.approved&quot; |
| CAMPAIGN_SAMPLE_SHIPPED | &quot;campaign_sample.shipped&quot; |
| CAMPAIGN_SAMPLE_DECLINED | &quot;campaign_sample.declined&quot; |
| CALL_RECEIVED | &quot;call.received&quot; |
| CALL_ENDED | &quot;call.ended&quot; |
| CALL_FAILED | &quot;call.failed&quot; |
| CALL_PERMISSION_REQUEST | &quot;call.permission_request&quot; |
| CALL_TRANSCRIPT_SEGMENT | &quot;call.transcript_segment&quot; |
| CALL_RECORDING_READY | &quot;call.recording_ready&quot; |
| COMMENT_RECEIVED | &quot;comment.received&quot; |
| COMMENT_UPDATED | &quot;comment.updated&quot; |
| COMMENT_DELETED | &quot;comment.deleted&quot; |
| MENTION_RECEIVED | &quot;mention.received&quot; |
| REVIEW_NEW | &quot;review.new&quot; |
| REVIEW_UPDATED | &quot;review.updated&quot; |
| REVIEW_DELETED | &quot;review.deleted&quot; |
| REVIEW_RESTORED | &quot;review.restored&quot; |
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
| AUTOMATION_CHECK_COMPLETED | &quot;automation.check.completed&quot; |
| AUTOMATION_ACTION_APPLIED | &quot;automation.action.applied&quot; |
| AUTOMATION_ACTION_FAILED | &quot;automation.action.failed&quot; |
| AUTOMATION_ACTION_UNKNOWN | &quot;automation.action.unknown&quot; |
| AUTOMATION_ALERT_OPENED | &quot;automation.alert.opened&quot; |
| AUTOMATION_ALERT_ESCALATED | &quot;automation.alert.escalated&quot; |
| AUTOMATION_ALERT_RESOLVED | &quot;automation.alert.resolved&quot; |
| LEAD_RECEIVED | &quot;lead.received&quot; |
| CONVERSION_RECEIVED | &quot;conversion.received&quot; |
| TRACKING_SITE_READY | &quot;tracking_site.ready&quot; |
| TRACKING_SITE_STATUS_CHANGED | &quot;tracking_site.status_changed&quot; |
| MANAGED_ADS_APPLICATION_SUBMITTED | &quot;managed_ads.application.submitted&quot; |
| MANAGED_ADS_APPLICATION_NEEDS_INFO | &quot;managed_ads.application.needs_info&quot; |
| MANAGED_ADS_APPLICATION_APPROVED | &quot;managed_ads.application.approved&quot; |
| MANAGED_ADS_APPLICATION_REJECTED | &quot;managed_ads.application.rejected&quot; |
| MANAGED_ADS_ACCOUNT_OPENED | &quot;managed_ads.account.opened&quot; |
| MANAGED_ADS_ACCOUNT_READY | &quot;managed_ads.account.ready&quot; |
| MANAGED_ADS_ACCOUNT_PAUSED | &quot;managed_ads.account.paused&quot; |
| MANAGED_ADS_ACCOUNT_RESUMED | &quot;managed_ads.account.resumed&quot; |
| MANAGED_ADS_VERIFICATION_ACTION_NEEDED | &quot;managed_ads.verification.action_needed&quot; |
| MANAGED_ADS_VERIFICATION_VERIFIED | &quot;managed_ads.verification.verified&quot; |
| MANAGED_ADS_BALANCE_LOW | &quot;managed_ads.balance.low&quot; |
| MANAGED_ADS_AD_REVIEW | &quot;managed_ads.ad.review&quot; |
| WHATSAPP_TEMPLATE_STATUS_UPDATED | &quot;whatsapp.template.status_updated&quot; |
| WHATSAPP_TEMPLATE_CATEGORY_UPDATED | &quot;whatsapp.template.category_updated&quot; |
| WHATSAPP_ACCOUNT_NAME_STATUS_UPDATED | &quot;whatsapp.account.name_status_updated&quot; |
| WHATSAPP_ACCOUNT_QUALITY_UPDATED | &quot;whatsapp.account.quality_updated&quot; |
| WHATSAPP_ACCOUNT_HEALTH_UPDATED | &quot;whatsapp.account.health_updated&quot; |
| WHATSAPP_ACCOUNT_STATUS_UPDATED | &quot;whatsapp.account.status_updated&quot; |
| WHATSAPP_ACCOUNT_ALERT_RECEIVED | &quot;whatsapp.account.alert_received&quot; |
| WHATSAPP_CONTACT_IDENTITY_CHANGED | &quot;whatsapp.contact.identity_changed&quot; |
| WHATSAPP_NUMBER_ACTIVATED | &quot;whatsapp.number.activated&quot; |
| WHATSAPP_NUMBER_DECLINED | &quot;whatsapp.number.declined&quot; |
| WHATSAPP_NUMBER_ACTION_REQUIRED | &quot;whatsapp.number.action_required&quot; |
| WHATSAPP_AUTOMATIC_EVENT | &quot;whatsapp.automatic_event&quot; |
| WHATSAPP_NUMBER_VERIFICATION_REQUIRED | &quot;whatsapp.number.verification_required&quot; |
| WHATSAPP_NUMBER_SUSPENDED | &quot;whatsapp.number.suspended&quot; |
| WHATSAPP_NUMBER_REACTIVATED | &quot;whatsapp.number.reactivated&quot; |
| WHATSAPP_NUMBER_RELEASED | &quot;whatsapp.number.released&quot; |
| WHATSAPP_NUMBER_KYC_SUBMITTED | &quot;whatsapp.number.kyc_submitted&quot; |
| PHONE_NUMBER_STOCK_AVAILABLE | &quot;phone_number.stock_available&quot; |
| SMS_REGISTRATION_ACTION_REQUIRED | &quot;sms.registration.action_required&quot; |
| SMS_REGISTRATION_STATUS_UPDATED | &quot;sms.registration.status_updated&quot; |
| BRANDED_CALLING_IDENTITY_STATUS_UPDATED | &quot;branded_calling.identity.status_updated&quot; |
| BRANDED_CALLING_IDENTITY_ACTION_REQUIRED | &quot;branded_calling.identity.action_required&quot; |
| BRANDED_CALLING_NUMBER_STATUS_UPDATED | &quot;branded_calling.number.status_updated&quot; |
| RCS_AGENT_STATUS_UPDATED | &quot;rcs.agent.status_updated&quot; |
| VERIFICATION_APPROVED | &quot;verification.approved&quot; |
| VERIFICATION_FAILED | &quot;verification.failed&quot; |
| COMMERCE_PRODUCT_CREATED | &quot;commerce.product.created&quot; |
| COMMERCE_PRODUCT_UPDATED | &quot;commerce.product.updated&quot; |
| COMMERCE_PRODUCT_DELETED | &quot;commerce.product.deleted&quot; |
| COMMERCE_ORDER_CREATED | &quot;commerce.order.created&quot; |
| COMMERCE_ORDER_UPDATED | &quot;commerce.order.updated&quot; |
| COMMERCE_ORDER_REFUNDED | &quot;commerce.order.refunded&quot; |
| BALANCE_LOW | &quot;balance.low&quot; |
| BALANCE_EMPTY | &quot;balance.empty&quot; |
| BALANCE_CHARGED | &quot;balance.charged&quot; |
| BALANCE_AUTO_RECHARGE_FAILED | &quot;balance.auto_recharge.failed&quot; |
| BILLING_PUBLISHING_BLOCKED | &quot;billing.publishing_blocked&quot; |
| BILLING_PUBLISHING_UNBLOCKED | &quot;billing.publishing_unblocked&quot; |
| NOTIFICATION_SENT | &quot;notification.sent&quot; |
| API_CHANGELOG_PUBLISHED | &quot;api.changelog.published&quot; |



