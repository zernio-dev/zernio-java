# AdAccountsApi

All URIs are relative to *https://zernio.com/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**addAccountCallAssets**](AdAccountsApi.md#addAccountCallAssets) | **POST** /v1/ads/accounts/call-assets | Add account call assets |
| [**addAccountCallAssetsWithHttpInfo**](AdAccountsApi.md#addAccountCallAssetsWithHttpInfo) | **POST** /v1/ads/accounts/call-assets | Add account call assets |
| [**addAccountCallouts**](AdAccountsApi.md#addAccountCallouts) | **POST** /v1/ads/accounts/callouts | Add account callouts |
| [**addAccountCalloutsWithHttpInfo**](AdAccountsApi.md#addAccountCalloutsWithHttpInfo) | **POST** /v1/ads/accounts/callouts | Add account callouts |
| [**addAccountSitelinks**](AdAccountsApi.md#addAccountSitelinks) | **POST** /v1/ads/accounts/sitelinks | Add account sitelinks |
| [**addAccountSitelinksWithHttpInfo**](AdAccountsApi.md#addAccountSitelinksWithHttpInfo) | **POST** /v1/ads/accounts/sitelinks | Add account sitelinks |
| [**addAccountStructuredSnippets**](AdAccountsApi.md#addAccountStructuredSnippets) | **POST** /v1/ads/accounts/structured-snippets | Add account snippets |
| [**addAccountStructuredSnippetsWithHttpInfo**](AdAccountsApi.md#addAccountStructuredSnippetsWithHttpInfo) | **POST** /v1/ads/accounts/structured-snippets | Add account snippets |
| [**assignAdAccountUser**](AdAccountsApi.md#assignAdAccountUser) | **POST** /v1/ads/accounts/users | Assign a user to an ad account |
| [**assignAdAccountUserWithHttpInfo**](AdAccountsApi.md#assignAdAccountUserWithHttpInfo) | **POST** /v1/ads/accounts/users | Assign a user to an ad account |
| [**assignPageUser**](AdAccountsApi.md#assignPageUser) | **POST** /v1/ads/page-users | Assign a user to a Page |
| [**assignPageUserWithHttpInfo**](AdAccountsApi.md#assignPageUserWithHttpInfo) | **POST** /v1/ads/page-users | Assign a user to a Page |
| [**attachAdLabel**](AdAccountsApi.md#attachAdLabel) | **POST** /v1/ads/labels/{labelId}/assignments | Attach a Google Ads label |
| [**attachAdLabelWithHttpInfo**](AdAccountsApi.md#attachAdLabelWithHttpInfo) | **POST** /v1/ads/labels/{labelId}/assignments | Attach a Google Ads label |
| [**createAdAccount**](AdAccountsApi.md#createAdAccount) | **POST** /v1/ads/accounts | Create ad account |
| [**createAdAccountWithHttpInfo**](AdAccountsApi.md#createAdAccountWithHttpInfo) | **POST** /v1/ads/accounts | Create ad account |
| [**createAdLabel**](AdAccountsApi.md#createAdLabel) | **POST** /v1/ads/labels | Create a Google Ads label |
| [**createAdLabelWithHttpInfo**](AdAccountsApi.md#createAdLabelWithHttpInfo) | **POST** /v1/ads/labels | Create a Google Ads label |
| [**createAdNegativeKeywordList**](AdAccountsApi.md#createAdNegativeKeywordList) | **POST** /v1/ads/accounts/negative-keyword-lists | Create a negative keyword list |
| [**createAdNegativeKeywordListWithHttpInfo**](AdAccountsApi.md#createAdNegativeKeywordListWithHttpInfo) | **POST** /v1/ads/accounts/negative-keyword-lists | Create a negative keyword list |
| [**createCustomConversion**](AdAccountsApi.md#createCustomConversion) | **POST** /v1/accounts/{accountId}/custom-conversions | Create custom conversion |
| [**createCustomConversionWithHttpInfo**](AdAccountsApi.md#createCustomConversionWithHttpInfo) | **POST** /v1/accounts/{accountId}/custom-conversions | Create custom conversion |
| [**createHighDemandPeriod**](AdAccountsApi.md#createHighDemandPeriod) | **POST** /v1/ads/high-demand-periods | Schedule a budget increase |
| [**createHighDemandPeriodWithHttpInfo**](AdAccountsApi.md#createHighDemandPeriodWithHttpInfo) | **POST** /v1/ads/high-demand-periods | Schedule a budget increase |
| [**createValueRuleSet**](AdAccountsApi.md#createValueRuleSet) | **POST** /v1/ads/value-rule-sets | Create a value rule set |
| [**createValueRuleSetWithHttpInfo**](AdAccountsApi.md#createValueRuleSetWithHttpInfo) | **POST** /v1/ads/value-rule-sets | Create a value rule set |
| [**deleteAdComment**](AdAccountsApi.md#deleteAdComment) | **DELETE** /v1/ads/{adId}/comments/{commentId} | Delete an ad comment |
| [**deleteAdCommentWithHttpInfo**](AdAccountsApi.md#deleteAdCommentWithHttpInfo) | **DELETE** /v1/ads/{adId}/comments/{commentId} | Delete an ad comment |
| [**deleteAdNegativeKeywordList**](AdAccountsApi.md#deleteAdNegativeKeywordList) | **DELETE** /v1/ads/accounts/negative-keyword-lists/{listId} | Delete a negative keyword list |
| [**deleteAdNegativeKeywordListWithHttpInfo**](AdAccountsApi.md#deleteAdNegativeKeywordListWithHttpInfo) | **DELETE** /v1/ads/accounts/negative-keyword-lists/{listId} | Delete a negative keyword list |
| [**deleteValueRuleSet**](AdAccountsApi.md#deleteValueRuleSet) | **DELETE** /v1/ads/value-rule-sets/{valueRuleSetId} | Delete a value rule set |
| [**deleteValueRuleSetWithHttpInfo**](AdAccountsApi.md#deleteValueRuleSetWithHttpInfo) | **DELETE** /v1/ads/value-rule-sets/{valueRuleSetId} | Delete a value rule set |
| [**detachAdLabel**](AdAccountsApi.md#detachAdLabel) | **DELETE** /v1/ads/labels/{labelId}/assignments | Detach a Google Ads label |
| [**detachAdLabelWithHttpInfo**](AdAccountsApi.md#detachAdLabelWithHttpInfo) | **DELETE** /v1/ads/labels/{labelId}/assignments | Detach a Google Ads label |
| [**editAdNegativeKeywordListKeywords**](AdAccountsApi.md#editAdNegativeKeywordListKeywords) | **PATCH** /v1/ads/accounts/negative-keyword-lists/{listId}/keywords | Add or remove negative list keywords |
| [**editAdNegativeKeywordListKeywordsWithHttpInfo**](AdAccountsApi.md#editAdNegativeKeywordListKeywordsWithHttpInfo) | **PATCH** /v1/ads/accounts/negative-keyword-lists/{listId}/keywords | Add or remove negative list keywords |
| [**getAdAccountBilling**](AdAccountsApi.md#getAdAccountBilling) | **GET** /v1/ads/accounts/billing | Get ad account billing |
| [**getAdAccountBillingWithHttpInfo**](AdAccountsApi.md#getAdAccountBillingWithHttpInfo) | **GET** /v1/ads/accounts/billing | Get ad account billing |
| [**getAdAccountFinance**](AdAccountsApi.md#getAdAccountFinance) | **GET** /v1/ads/accounts/finance | Ad account finances |
| [**getAdAccountFinanceWithHttpInfo**](AdAccountsApi.md#getAdAccountFinanceWithHttpInfo) | **GET** /v1/ads/accounts/finance | Ad account finances |
| [**getAdAccountHealth**](AdAccountsApi.md#getAdAccountHealth) | **GET** /v1/ads/accounts/health | Check an ad account before creating ads |
| [**getAdAccountHealthWithHttpInfo**](AdAccountsApi.md#getAdAccountHealthWithHttpInfo) | **GET** /v1/ads/accounts/health | Check an ad account before creating ads |
| [**getAdAccountHierarchy**](AdAccountsApi.md#getAdAccountHierarchy) | **GET** /v1/ads/accounts/hierarchy | Get manager account hierarchy |
| [**getAdAccountHierarchyWithHttpInfo**](AdAccountsApi.md#getAdAccountHierarchyWithHttpInfo) | **GET** /v1/ads/accounts/hierarchy | Get manager account hierarchy |
| [**getAdAccountLiveEntities**](AdAccountsApi.md#getAdAccountLiveEntities) | **GET** /v1/ads/accounts/live | Read an ad account&#39;s campaigns and ad sets live |
| [**getAdAccountLiveEntitiesWithHttpInfo**](AdAccountsApi.md#getAdAccountLiveEntitiesWithHttpInfo) | **GET** /v1/ads/accounts/live | Read an ad account&#39;s campaigns and ad sets live |
| [**getAdComments**](AdAccountsApi.md#getAdComments) | **GET** /v1/ads/{adId}/comments | List comments on an ad |
| [**getAdCommentsWithHttpInfo**](AdAccountsApi.md#getAdCommentsWithHttpInfo) | **GET** /v1/ads/{adId}/comments | List comments on an ad |
| [**getAdNegativeKeywordList**](AdAccountsApi.md#getAdNegativeKeywordList) | **GET** /v1/ads/accounts/negative-keyword-lists/{listId} | Get a negative keyword list |
| [**getAdNegativeKeywordListWithHttpInfo**](AdAccountsApi.md#getAdNegativeKeywordListWithHttpInfo) | **GET** /v1/ads/accounts/negative-keyword-lists/{listId} | Get a negative keyword list |
| [**getAdsActivityLog**](AdAccountsApi.md#getAdsActivityLog) | **GET** /v1/ads/activity | Ad account change / audit log |
| [**getAdsActivityLogWithHttpInfo**](AdAccountsApi.md#getAdsActivityLogWithHttpInfo) | **GET** /v1/ads/activity | Ad account change / audit log |
| [**getDsaDefaults**](AdAccountsApi.md#getDsaDefaults) | **GET** /v1/ads/dsa-defaults | Get ad account DSA defaults |
| [**getDsaDefaultsWithHttpInfo**](AdAccountsApi.md#getDsaDefaultsWithHttpInfo) | **GET** /v1/ads/dsa-defaults | Get ad account DSA defaults |
| [**getDsaRecommendations**](AdAccountsApi.md#getDsaRecommendations) | **GET** /v1/ads/dsa-recommendations | Get DSA recommendations |
| [**getDsaRecommendationsWithHttpInfo**](AdAccountsApi.md#getDsaRecommendationsWithHttpInfo) | **GET** /v1/ads/dsa-recommendations | Get DSA recommendations |
| [**getIosFourteenCampaignLimits**](AdAccountsApi.md#getIosFourteenCampaignLimits) | **GET** /v1/ads/ios-fourteen-campaign-limits | Get iOS 14 campaign limits |
| [**getIosFourteenCampaignLimitsWithHttpInfo**](AdAccountsApi.md#getIosFourteenCampaignLimitsWithHttpInfo) | **GET** /v1/ads/ios-fourteen-campaign-limits | Get iOS 14 campaign limits |
| [**getValueRuleSet**](AdAccountsApi.md#getValueRuleSet) | **GET** /v1/ads/value-rule-sets/{valueRuleSetId} | Read a value rule set |
| [**getValueRuleSetWithHttpInfo**](AdAccountsApi.md#getValueRuleSetWithHttpInfo) | **GET** /v1/ads/value-rule-sets/{valueRuleSetId} | Read a value rule set |
| [**hideAdComment**](AdAccountsApi.md#hideAdComment) | **POST** /v1/ads/{adId}/comments/{commentId}/hide | Hide or unhide an ad comment |
| [**hideAdCommentWithHttpInfo**](AdAccountsApi.md#hideAdCommentWithHttpInfo) | **POST** /v1/ads/{adId}/comments/{commentId}/hide | Hide or unhide an ad comment |
| [**inviteAdAccountToManager**](AdAccountsApi.md#inviteAdAccountToManager) | **POST** /v1/ads/accounts/manager-links | Invite a client account to a manager |
| [**inviteAdAccountToManagerWithHttpInfo**](AdAccountsApi.md#inviteAdAccountToManagerWithHttpInfo) | **POST** /v1/ads/accounts/manager-links | Invite a client account to a manager |
| [**inviteAdAccountUser**](AdAccountsApi.md#inviteAdAccountUser) | **POST** /v1/ads/accounts/user-invitations | Invite a user to an ad account by email |
| [**inviteAdAccountUserWithHttpInfo**](AdAccountsApi.md#inviteAdAccountUserWithHttpInfo) | **POST** /v1/ads/accounts/user-invitations | Invite a user to an ad account by email |
| [**listAccountCallAssets**](AdAccountsApi.md#listAccountCallAssets) | **GET** /v1/ads/accounts/call-assets | List account call assets |
| [**listAccountCallAssetsWithHttpInfo**](AdAccountsApi.md#listAccountCallAssetsWithHttpInfo) | **GET** /v1/ads/accounts/call-assets | List account call assets |
| [**listAccountCallouts**](AdAccountsApi.md#listAccountCallouts) | **GET** /v1/ads/accounts/callouts | List account callouts |
| [**listAccountCalloutsWithHttpInfo**](AdAccountsApi.md#listAccountCalloutsWithHttpInfo) | **GET** /v1/ads/accounts/callouts | List account callouts |
| [**listAccountSitelinks**](AdAccountsApi.md#listAccountSitelinks) | **GET** /v1/ads/accounts/sitelinks | List account sitelinks |
| [**listAccountSitelinksWithHttpInfo**](AdAccountsApi.md#listAccountSitelinksWithHttpInfo) | **GET** /v1/ads/accounts/sitelinks | List account sitelinks |
| [**listAccountStructuredSnippets**](AdAccountsApi.md#listAccountStructuredSnippets) | **GET** /v1/ads/accounts/structured-snippets | List account snippets |
| [**listAccountStructuredSnippetsWithHttpInfo**](AdAccountsApi.md#listAccountStructuredSnippetsWithHttpInfo) | **GET** /v1/ads/accounts/structured-snippets | List account snippets |
| [**listAdAccountUserInvitationApprovals**](AdAccountsApi.md#listAdAccountUserInvitationApprovals) | **GET** /v1/ads/accounts/user-invitations/pending-approvals | List invitations awaiting multi-party approval |
| [**listAdAccountUserInvitationApprovalsWithHttpInfo**](AdAccountsApi.md#listAdAccountUserInvitationApprovalsWithHttpInfo) | **GET** /v1/ads/accounts/user-invitations/pending-approvals | List invitations awaiting multi-party approval |
| [**listAdAccountUserInvitations**](AdAccountsApi.md#listAdAccountUserInvitations) | **GET** /v1/ads/accounts/user-invitations | List user access invitations |
| [**listAdAccountUserInvitationsWithHttpInfo**](AdAccountsApi.md#listAdAccountUserInvitationsWithHttpInfo) | **GET** /v1/ads/accounts/user-invitations | List user access invitations |
| [**listAdAccountUsers**](AdAccountsApi.md#listAdAccountUsers) | **GET** /v1/ads/accounts/users | Ad account users |
| [**listAdAccountUsersWithHttpInfo**](AdAccountsApi.md#listAdAccountUsersWithHttpInfo) | **GET** /v1/ads/accounts/users | Ad account users |
| [**listAdAccounts**](AdAccountsApi.md#listAdAccounts) | **GET** /v1/ads/accounts | List ad accounts |
| [**listAdAccountsWithHttpInfo**](AdAccountsApi.md#listAdAccountsWithHttpInfo) | **GET** /v1/ads/accounts | List ad accounts |
| [**listAdLabels**](AdAccountsApi.md#listAdLabels) | **GET** /v1/ads/labels | List ad labels |
| [**listAdLabelsWithHttpInfo**](AdAccountsApi.md#listAdLabelsWithHttpInfo) | **GET** /v1/ads/labels | List ad labels |
| [**listAdNegativeKeywordLists**](AdAccountsApi.md#listAdNegativeKeywordLists) | **GET** /v1/ads/accounts/negative-keyword-lists | List negative keyword lists |
| [**listAdNegativeKeywordListsWithHttpInfo**](AdAccountsApi.md#listAdNegativeKeywordListsWithHttpInfo) | **GET** /v1/ads/accounts/negative-keyword-lists | List negative keyword lists |
| [**listAdStudies**](AdAccountsApi.md#listAdStudies) | **GET** /v1/ads/studies | A/B tests and lift studies |
| [**listAdStudiesWithHttpInfo**](AdAccountsApi.md#listAdStudiesWithHttpInfo) | **GET** /v1/ads/studies | A/B tests and lift studies |
| [**listAdsBusinessCenters**](AdAccountsApi.md#listAdsBusinessCenters) | **GET** /v1/ads/business-centers | List TikTok Business Centers |
| [**listAdsBusinessCentersWithHttpInfo**](AdAccountsApi.md#listAdsBusinessCentersWithHttpInfo) | **GET** /v1/ads/business-centers | List TikTok Business Centers |
| [**listAdsInstagramAccounts**](AdAccountsApi.md#listAdsInstagramAccounts) | **GET** /v1/ads/instagram-accounts | List Instagram ad identities |
| [**listAdsInstagramAccountsWithHttpInfo**](AdAccountsApi.md#listAdsInstagramAccountsWithHttpInfo) | **GET** /v1/ads/instagram-accounts | List Instagram ad identities |
| [**listAdsInstagramPosts**](AdAccountsApi.md#listAdsInstagramPosts) | **GET** /v1/ads/instagram-posts | List Instagram posts to boost |
| [**listAdsInstagramPostsWithHttpInfo**](AdAccountsApi.md#listAdsInstagramPostsWithHttpInfo) | **GET** /v1/ads/instagram-posts | List Instagram posts to boost |
| [**listAdvertisableApplications**](AdAccountsApi.md#listAdvertisableApplications) | **GET** /v1/ads/advertisable-applications | List advertisable apps |
| [**listAdvertisableApplicationsWithHttpInfo**](AdAccountsApi.md#listAdvertisableApplicationsWithHttpInfo) | **GET** /v1/ads/advertisable-applications | List advertisable apps |
| [**listCustomConversions**](AdAccountsApi.md#listCustomConversions) | **GET** /v1/accounts/{accountId}/custom-conversions | List custom conversions |
| [**listCustomConversionsWithHttpInfo**](AdAccountsApi.md#listCustomConversionsWithHttpInfo) | **GET** /v1/accounts/{accountId}/custom-conversions | List custom conversions |
| [**listHighDemandPeriods**](AdAccountsApi.md#listHighDemandPeriods) | **GET** /v1/ads/high-demand-periods | List high-demand periods |
| [**listHighDemandPeriodsWithHttpInfo**](AdAccountsApi.md#listHighDemandPeriodsWithHttpInfo) | **GET** /v1/ads/high-demand-periods | List high-demand periods |
| [**listMetaBusinessUsers**](AdAccountsApi.md#listMetaBusinessUsers) | **GET** /v1/ads/businesses/users | Business users |
| [**listMetaBusinessUsersWithHttpInfo**](AdAccountsApi.md#listMetaBusinessUsersWithHttpInfo) | **GET** /v1/ads/businesses/users | Business users |
| [**listMetaBusinesses**](AdAccountsApi.md#listMetaBusinesses) | **GET** /v1/ads/businesses | Businesses list |
| [**listMetaBusinessesWithHttpInfo**](AdAccountsApi.md#listMetaBusinessesWithHttpInfo) | **GET** /v1/ads/businesses | Businesses list |
| [**listPageUsers**](AdAccountsApi.md#listPageUsers) | **GET** /v1/ads/page-users | Page users of a business |
| [**listPageUsersWithHttpInfo**](AdAccountsApi.md#listPageUsersWithHttpInfo) | **GET** /v1/ads/page-users | Page users of a business |
| [**listTikTokAdPixels**](AdAccountsApi.md#listTikTokAdPixels) | **GET** /v1/ads/pixels | List TikTok ad pixels |
| [**listTikTokAdPixelsWithHttpInfo**](AdAccountsApi.md#listTikTokAdPixelsWithHttpInfo) | **GET** /v1/ads/pixels | List TikTok ad pixels |
| [**listValueRuleSets**](AdAccountsApi.md#listValueRuleSets) | **GET** /v1/ads/value-rule-sets | List value rule sets |
| [**listValueRuleSetsWithHttpInfo**](AdAccountsApi.md#listValueRuleSetsWithHttpInfo) | **GET** /v1/ads/value-rule-sets | List value rule sets |
| [**removeAccountCallAsset**](AdAccountsApi.md#removeAccountCallAsset) | **DELETE** /v1/ads/accounts/call-assets | Remove account call asset |
| [**removeAccountCallAssetWithHttpInfo**](AdAccountsApi.md#removeAccountCallAssetWithHttpInfo) | **DELETE** /v1/ads/accounts/call-assets | Remove account call asset |
| [**removeAccountCallout**](AdAccountsApi.md#removeAccountCallout) | **DELETE** /v1/ads/accounts/callouts | Remove account callout |
| [**removeAccountCalloutWithHttpInfo**](AdAccountsApi.md#removeAccountCalloutWithHttpInfo) | **DELETE** /v1/ads/accounts/callouts | Remove account callout |
| [**removeAccountSitelink**](AdAccountsApi.md#removeAccountSitelink) | **DELETE** /v1/ads/accounts/sitelinks | Remove account sitelink |
| [**removeAccountSitelinkWithHttpInfo**](AdAccountsApi.md#removeAccountSitelinkWithHttpInfo) | **DELETE** /v1/ads/accounts/sitelinks | Remove account sitelink |
| [**removeAccountStructuredSnippet**](AdAccountsApi.md#removeAccountStructuredSnippet) | **DELETE** /v1/ads/accounts/structured-snippets | Remove account snippet |
| [**removeAccountStructuredSnippetWithHttpInfo**](AdAccountsApi.md#removeAccountStructuredSnippetWithHttpInfo) | **DELETE** /v1/ads/accounts/structured-snippets | Remove account snippet |
| [**removeAdAccountUser**](AdAccountsApi.md#removeAdAccountUser) | **DELETE** /v1/ads/accounts/users | Remove a user from an ad account |
| [**removeAdAccountUserWithHttpInfo**](AdAccountsApi.md#removeAdAccountUserWithHttpInfo) | **DELETE** /v1/ads/accounts/users | Remove a user from an ad account |
| [**removeAdLabel**](AdAccountsApi.md#removeAdLabel) | **DELETE** /v1/ads/labels/{labelId} | Remove a Google Ads label |
| [**removeAdLabelWithHttpInfo**](AdAccountsApi.md#removeAdLabelWithHttpInfo) | **DELETE** /v1/ads/labels/{labelId} | Remove a Google Ads label |
| [**removePageUser**](AdAccountsApi.md#removePageUser) | **DELETE** /v1/ads/page-users | Remove a user from a Page |
| [**removePageUserWithHttpInfo**](AdAccountsApi.md#removePageUserWithHttpInfo) | **DELETE** /v1/ads/page-users | Remove a user from a Page |
| [**replaceAdNegativeKeywordListKeywords**](AdAccountsApi.md#replaceAdNegativeKeywordListKeywords) | **PUT** /v1/ads/accounts/negative-keyword-lists/{listId}/keywords | Replace negative list keywords |
| [**replaceAdNegativeKeywordListKeywordsWithHttpInfo**](AdAccountsApi.md#replaceAdNegativeKeywordListKeywordsWithHttpInfo) | **PUT** /v1/ads/accounts/negative-keyword-lists/{listId}/keywords | Replace negative list keywords |
| [**replyToAdComment**](AdAccountsApi.md#replyToAdComment) | **POST** /v1/ads/{adId}/comments/{commentId}/reply | Reply to an ad comment |
| [**replyToAdCommentWithHttpInfo**](AdAccountsApi.md#replyToAdCommentWithHttpInfo) | **POST** /v1/ads/{adId}/comments/{commentId}/reply | Reply to an ad comment |
| [**revokeAdAccountUserInvitation**](AdAccountsApi.md#revokeAdAccountUserInvitation) | **DELETE** /v1/ads/accounts/user-invitations | Revoke a user access invitation |
| [**revokeAdAccountUserInvitationWithHttpInfo**](AdAccountsApi.md#revokeAdAccountUserInvitationWithHttpInfo) | **DELETE** /v1/ads/accounts/user-invitations | Revoke a user access invitation |
| [**setUpAdAccountBilling**](AdAccountsApi.md#setUpAdAccountBilling) | **POST** /v1/ads/accounts/billing | Set up ad account billing (monthly invoicing) |
| [**setUpAdAccountBillingWithHttpInfo**](AdAccountsApi.md#setUpAdAccountBillingWithHttpInfo) | **POST** /v1/ads/accounts/billing | Set up ad account billing (monthly invoicing) |
| [**updateAccountCallAssets**](AdAccountsApi.md#updateAccountCallAssets) | **PUT** /v1/ads/accounts/call-assets | Update account call assets |
| [**updateAccountCallAssetsWithHttpInfo**](AdAccountsApi.md#updateAccountCallAssetsWithHttpInfo) | **PUT** /v1/ads/accounts/call-assets | Update account call assets |
| [**updateAccountCallouts**](AdAccountsApi.md#updateAccountCallouts) | **PUT** /v1/ads/accounts/callouts | Update account callouts |
| [**updateAccountCalloutsWithHttpInfo**](AdAccountsApi.md#updateAccountCalloutsWithHttpInfo) | **PUT** /v1/ads/accounts/callouts | Update account callouts |
| [**updateAccountSitelinks**](AdAccountsApi.md#updateAccountSitelinks) | **PUT** /v1/ads/accounts/sitelinks | Update account sitelinks |
| [**updateAccountSitelinksWithHttpInfo**](AdAccountsApi.md#updateAccountSitelinksWithHttpInfo) | **PUT** /v1/ads/accounts/sitelinks | Update account sitelinks |
| [**updateAccountStructuredSnippets**](AdAccountsApi.md#updateAccountStructuredSnippets) | **PUT** /v1/ads/accounts/structured-snippets | Update account snippets |
| [**updateAccountStructuredSnippetsWithHttpInfo**](AdAccountsApi.md#updateAccountStructuredSnippetsWithHttpInfo) | **PUT** /v1/ads/accounts/structured-snippets | Update account snippets |
| [**updateAdAccount**](AdAccountsApi.md#updateAdAccount) | **PATCH** /v1/ads/accounts | Update ad account settings |
| [**updateAdAccountWithHttpInfo**](AdAccountsApi.md#updateAdAccountWithHttpInfo) | **PATCH** /v1/ads/accounts | Update ad account settings |
| [**updateAdAccountManagerLink**](AdAccountsApi.md#updateAdAccountManagerLink) | **PATCH** /v1/ads/accounts/manager-links | Accept, decline, cancel or end a manager link |
| [**updateAdAccountManagerLinkWithHttpInfo**](AdAccountsApi.md#updateAdAccountManagerLinkWithHttpInfo) | **PATCH** /v1/ads/accounts/manager-links | Accept, decline, cancel or end a manager link |
| [**updateAdLabel**](AdAccountsApi.md#updateAdLabel) | **PATCH** /v1/ads/labels/{labelId} | Update a Google Ads label |
| [**updateAdLabelWithHttpInfo**](AdAccountsApi.md#updateAdLabelWithHttpInfo) | **PATCH** /v1/ads/labels/{labelId} | Update a Google Ads label |
| [**updateAdNegativeKeywordList**](AdAccountsApi.md#updateAdNegativeKeywordList) | **PUT** /v1/ads/accounts/negative-keyword-lists/{listId} | Rename a negative keyword list |
| [**updateAdNegativeKeywordListWithHttpInfo**](AdAccountsApi.md#updateAdNegativeKeywordListWithHttpInfo) | **PUT** /v1/ads/accounts/negative-keyword-lists/{listId} | Rename a negative keyword list |
| [**updateValueRuleSet**](AdAccountsApi.md#updateValueRuleSet) | **PUT** /v1/ads/value-rule-sets/{valueRuleSetId} | Replace a value rule set |
| [**updateValueRuleSetWithHttpInfo**](AdAccountsApi.md#updateValueRuleSetWithHttpInfo) | **PUT** /v1/ads/value-rule-sets/{valueRuleSetId} | Replace a value rule set |
| [**withdrawAdAccountUserInvitationApproval**](AdAccountsApi.md#withdrawAdAccountUserInvitationApproval) | **DELETE** /v1/ads/accounts/user-invitations/pending-approvals | Withdraw an invitation awaiting multi-party approval |
| [**withdrawAdAccountUserInvitationApprovalWithHttpInfo**](AdAccountsApi.md#withdrawAdAccountUserInvitationApprovalWithHttpInfo) | **DELETE** /v1/ads/accounts/user-invitations/pending-approvals | Withdraw an invitation awaiting multi-party approval |



## addAccountCallAssets

> AddAccountCallAssets201Response addAccountCallAssets(addAccountCallAssetsRequest)

Add account call assets

Creates call assets (phone numbers) and attaches them at account level in Google Ads so they can show on ads across all campaigns.  Creates assets and customer_asset links for this Google customer. Links apply at account level. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        AddAccountCallAssetsRequest addAccountCallAssetsRequest = new AddAccountCallAssetsRequest(); // AddAccountCallAssetsRequest | 
        try {
            AddAccountCallAssets201Response result = apiInstance.addAccountCallAssets(addAccountCallAssetsRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#addAccountCallAssets");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **addAccountCallAssetsRequest** | [**AddAccountCallAssetsRequest**](AddAccountCallAssetsRequest.md)|  | |

### Return type

[**AddAccountCallAssets201Response**](AddAccountCallAssets201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **201** | Assets created and attached. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## addAccountCallAssetsWithHttpInfo

> ApiResponse<AddAccountCallAssets201Response> addAccountCallAssets addAccountCallAssetsWithHttpInfo(addAccountCallAssetsRequest)

Add account call assets

Creates call assets (phone numbers) and attaches them at account level in Google Ads so they can show on ads across all campaigns.  Creates assets and customer_asset links for this Google customer. Links apply at account level. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        AddAccountCallAssetsRequest addAccountCallAssetsRequest = new AddAccountCallAssetsRequest(); // AddAccountCallAssetsRequest | 
        try {
            ApiResponse<AddAccountCallAssets201Response> response = apiInstance.addAccountCallAssetsWithHttpInfo(addAccountCallAssetsRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#addAccountCallAssets");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **addAccountCallAssetsRequest** | [**AddAccountCallAssetsRequest**](AddAccountCallAssetsRequest.md)|  | |

### Return type

ApiResponse<[**AddAccountCallAssets201Response**](AddAccountCallAssets201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **201** | Assets created and attached. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## addAccountCallouts

> AddAccountCallouts201Response addAccountCallouts(addAccountCalloutsRequest)

Add account callouts

Creates callouts and attaches them at account level in Google Ads so they can show on ads across all campaigns.  Creates assets and customer_asset links for this Google customer. Links apply at account level. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        AddAccountCalloutsRequest addAccountCalloutsRequest = new AddAccountCalloutsRequest(); // AddAccountCalloutsRequest | 
        try {
            AddAccountCallouts201Response result = apiInstance.addAccountCallouts(addAccountCalloutsRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#addAccountCallouts");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **addAccountCalloutsRequest** | [**AddAccountCalloutsRequest**](AddAccountCalloutsRequest.md)|  | |

### Return type

[**AddAccountCallouts201Response**](AddAccountCallouts201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **201** | Assets created and attached. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## addAccountCalloutsWithHttpInfo

> ApiResponse<AddAccountCallouts201Response> addAccountCallouts addAccountCalloutsWithHttpInfo(addAccountCalloutsRequest)

Add account callouts

Creates callouts and attaches them at account level in Google Ads so they can show on ads across all campaigns.  Creates assets and customer_asset links for this Google customer. Links apply at account level. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        AddAccountCalloutsRequest addAccountCalloutsRequest = new AddAccountCalloutsRequest(); // AddAccountCalloutsRequest | 
        try {
            ApiResponse<AddAccountCallouts201Response> response = apiInstance.addAccountCalloutsWithHttpInfo(addAccountCalloutsRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#addAccountCallouts");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **addAccountCalloutsRequest** | [**AddAccountCalloutsRequest**](AddAccountCalloutsRequest.md)|  | |

### Return type

ApiResponse<[**AddAccountCallouts201Response**](AddAccountCallouts201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **201** | Assets created and attached. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## addAccountSitelinks

> AddAccountSitelinks201Response addAccountSitelinks(addAccountSitelinksRequest)

Add account sitelinks

Creates sitelinks and attaches them at account level in Google Ads so they can show on ads across all campaigns.  Creates assets and customer_asset links for this Google customer. Links apply at account level. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        AddAccountSitelinksRequest addAccountSitelinksRequest = new AddAccountSitelinksRequest(); // AddAccountSitelinksRequest | 
        try {
            AddAccountSitelinks201Response result = apiInstance.addAccountSitelinks(addAccountSitelinksRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#addAccountSitelinks");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **addAccountSitelinksRequest** | [**AddAccountSitelinksRequest**](AddAccountSitelinksRequest.md)|  | |

### Return type

[**AddAccountSitelinks201Response**](AddAccountSitelinks201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **201** | Assets created and attached. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## addAccountSitelinksWithHttpInfo

> ApiResponse<AddAccountSitelinks201Response> addAccountSitelinks addAccountSitelinksWithHttpInfo(addAccountSitelinksRequest)

Add account sitelinks

Creates sitelinks and attaches them at account level in Google Ads so they can show on ads across all campaigns.  Creates assets and customer_asset links for this Google customer. Links apply at account level. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        AddAccountSitelinksRequest addAccountSitelinksRequest = new AddAccountSitelinksRequest(); // AddAccountSitelinksRequest | 
        try {
            ApiResponse<AddAccountSitelinks201Response> response = apiInstance.addAccountSitelinksWithHttpInfo(addAccountSitelinksRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#addAccountSitelinks");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **addAccountSitelinksRequest** | [**AddAccountSitelinksRequest**](AddAccountSitelinksRequest.md)|  | |

### Return type

ApiResponse<[**AddAccountSitelinks201Response**](AddAccountSitelinks201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **201** | Assets created and attached. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## addAccountStructuredSnippets

> AddAccountStructuredSnippets201Response addAccountStructuredSnippets(addAccountStructuredSnippetsRequest)

Add account snippets

Creates structured snippets and attaches them at account level in Google Ads so they can show on ads across all campaigns.  Creates assets and customer_asset links for this Google customer. Links apply at account level. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        AddAccountStructuredSnippetsRequest addAccountStructuredSnippetsRequest = new AddAccountStructuredSnippetsRequest(); // AddAccountStructuredSnippetsRequest | 
        try {
            AddAccountStructuredSnippets201Response result = apiInstance.addAccountStructuredSnippets(addAccountStructuredSnippetsRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#addAccountStructuredSnippets");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **addAccountStructuredSnippetsRequest** | [**AddAccountStructuredSnippetsRequest**](AddAccountStructuredSnippetsRequest.md)|  | |

### Return type

[**AddAccountStructuredSnippets201Response**](AddAccountStructuredSnippets201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **201** | Assets created and attached. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## addAccountStructuredSnippetsWithHttpInfo

> ApiResponse<AddAccountStructuredSnippets201Response> addAccountStructuredSnippets addAccountStructuredSnippetsWithHttpInfo(addAccountStructuredSnippetsRequest)

Add account snippets

Creates structured snippets and attaches them at account level in Google Ads so they can show on ads across all campaigns.  Creates assets and customer_asset links for this Google customer. Links apply at account level. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        AddAccountStructuredSnippetsRequest addAccountStructuredSnippetsRequest = new AddAccountStructuredSnippetsRequest(); // AddAccountStructuredSnippetsRequest | 
        try {
            ApiResponse<AddAccountStructuredSnippets201Response> response = apiInstance.addAccountStructuredSnippetsWithHttpInfo(addAccountStructuredSnippetsRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#addAccountStructuredSnippets");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **addAccountStructuredSnippetsRequest** | [**AddAccountStructuredSnippetsRequest**](AddAccountStructuredSnippetsRequest.md)|  | |

### Return type

ApiResponse<[**AddAccountStructuredSnippets201Response**](AddAccountStructuredSnippets201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **201** | Assets created and attached. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## assignAdAccountUser

> AssignAdAccountUser201Response assignAdAccountUser(assignAdAccountUserRequest)

Assign a user to an ad account

Gives a person in your business portfolio access to a Meta ad account, as admin, advertiser, analyst or draft editor.  &#x60;MANAGE&#x60; is admin, &#x60;ADVERTISE&#x60; creates and edits ads, &#x60;ANALYZE&#x60; reads reports, &#x60;DRAFT&#x60; edits drafts only. Assigning an already assigned user replaces their task set. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        AssignAdAccountUserRequest assignAdAccountUserRequest = new AssignAdAccountUserRequest(); // AssignAdAccountUserRequest | 
        try {
            AssignAdAccountUser201Response result = apiInstance.assignAdAccountUser(assignAdAccountUserRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#assignAdAccountUser");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **assignAdAccountUserRequest** | [**AssignAdAccountUserRequest**](AssignAdAccountUserRequest.md)|  | |

### Return type

[**AssignAdAccountUser201Response**](AssignAdAccountUser201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | Account not found, or Meta could not load the user or ad account. |  -  |
| **201** | User assigned |  -  |
| **400** | Invalid input, or Meta rejected the request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Meta refused: the token lacks business_management or business admin access.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## assignAdAccountUserWithHttpInfo

> ApiResponse<AssignAdAccountUser201Response> assignAdAccountUser assignAdAccountUserWithHttpInfo(assignAdAccountUserRequest)

Assign a user to an ad account

Gives a person in your business portfolio access to a Meta ad account, as admin, advertiser, analyst or draft editor.  &#x60;MANAGE&#x60; is admin, &#x60;ADVERTISE&#x60; creates and edits ads, &#x60;ANALYZE&#x60; reads reports, &#x60;DRAFT&#x60; edits drafts only. Assigning an already assigned user replaces their task set. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        AssignAdAccountUserRequest assignAdAccountUserRequest = new AssignAdAccountUserRequest(); // AssignAdAccountUserRequest | 
        try {
            ApiResponse<AssignAdAccountUser201Response> response = apiInstance.assignAdAccountUserWithHttpInfo(assignAdAccountUserRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#assignAdAccountUser");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **assignAdAccountUserRequest** | [**AssignAdAccountUserRequest**](AssignAdAccountUserRequest.md)|  | |

### Return type

ApiResponse<[**AssignAdAccountUser201Response**](AssignAdAccountUser201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | Account not found, or Meta could not load the user or ad account. |  -  |
| **201** | User assigned |  -  |
| **400** | Invalid input, or Meta rejected the request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Meta refused: the token lacks business_management or business admin access.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## assignPageUser

> AssignPageUser201Response assignPageUser(assignPageUserRequest)

Assign a user to a Page

Gives a person in your business portfolio tasks on a Facebook Page, such as advertising, so they can run ads for it.  The Page can be one the portfolio owns or was granted as a partner. Meta does not assign partner admins automatically, so after an owner shares a Page the partner calls this for the people whose tokens will advertise for it.  - &#x60;ADVERTISE&#x60; is what ad creation needs. - Assigning an already assigned user replaces their task set. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        AssignPageUserRequest assignPageUserRequest = new AssignPageUserRequest(); // AssignPageUserRequest | 
        try {
            AssignPageUser201Response result = apiInstance.assignPageUser(assignPageUserRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#assignPageUser");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **assignPageUserRequest** | [**AssignPageUserRequest**](AssignPageUserRequest.md)|  | |

### Return type

[**AssignPageUser201Response**](AssignPageUser201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | Account not found, or Meta could not load the user or Page. |  -  |
| **201** | User assigned |  -  |
| **400** | Invalid input, or Meta rejected the request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Meta refused: the token lacks business_management or business admin access. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## assignPageUserWithHttpInfo

> ApiResponse<AssignPageUser201Response> assignPageUser assignPageUserWithHttpInfo(assignPageUserRequest)

Assign a user to a Page

Gives a person in your business portfolio tasks on a Facebook Page, such as advertising, so they can run ads for it.  The Page can be one the portfolio owns or was granted as a partner. Meta does not assign partner admins automatically, so after an owner shares a Page the partner calls this for the people whose tokens will advertise for it.  - &#x60;ADVERTISE&#x60; is what ad creation needs. - Assigning an already assigned user replaces their task set. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        AssignPageUserRequest assignPageUserRequest = new AssignPageUserRequest(); // AssignPageUserRequest | 
        try {
            ApiResponse<AssignPageUser201Response> response = apiInstance.assignPageUserWithHttpInfo(assignPageUserRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#assignPageUser");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **assignPageUserRequest** | [**AssignPageUserRequest**](AssignPageUserRequest.md)|  | |

### Return type

ApiResponse<[**AssignPageUser201Response**](AssignPageUser201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | Account not found, or Meta could not load the user or Page. |  -  |
| **201** | User assigned |  -  |
| **400** | Invalid input, or Meta rejected the request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Meta refused: the token lacks business_management or business admin access. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## attachAdLabel

> AttachAdLabel200Response attachAdLabel(labelId, googleAdLabelAssignments)

Attach a Google Ads label

Attaches a Google Ads label to campaigns, ad groups, ads and keywords in one call, skipping any that already have it.  The label goes to campaigns, ad groups, ads and keywords (Google CampaignLabel, AdGroupLabel, AdGroupAdLabel and AdGroupCriterionLabel) in one mutate.  Idempotent: a target that already carries the label is counted in &#x60;unchanged&#x60; instead of failing the call.  ### Ids  All ids are Google&#39;s own. Ads and keywords use the composite id Google puts in their resource names:  - Ads: &#x60;{adGroupId}~{adId}&#x60; - Keywords: &#x60;{adGroupId}~{criterionId}&#x60; (the tail of &#x60;resourceName&#x60; on &#x60;GET /v1/ads/keywords&#x60;) 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String labelId = "labelId_example"; // String | Google label id
        GoogleAdLabelAssignments googleAdLabelAssignments = new GoogleAdLabelAssignments(); // GoogleAdLabelAssignments | 
        try {
            AttachAdLabel200Response result = apiInstance.attachAdLabel(labelId, googleAdLabelAssignments);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#attachAdLabel");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **labelId** | **String**| Google label id | |
| **googleAdLabelAssignments** | [**GoogleAdLabelAssignments**](GoogleAdLabelAssignments.md)|  | |

### Return type

[**AttachAdLabel200Response**](AttachAdLabel200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Label attached |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | Label not found on this customer, or account unavailable |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## attachAdLabelWithHttpInfo

> ApiResponse<AttachAdLabel200Response> attachAdLabel attachAdLabelWithHttpInfo(labelId, googleAdLabelAssignments)

Attach a Google Ads label

Attaches a Google Ads label to campaigns, ad groups, ads and keywords in one call, skipping any that already have it.  The label goes to campaigns, ad groups, ads and keywords (Google CampaignLabel, AdGroupLabel, AdGroupAdLabel and AdGroupCriterionLabel) in one mutate.  Idempotent: a target that already carries the label is counted in &#x60;unchanged&#x60; instead of failing the call.  ### Ids  All ids are Google&#39;s own. Ads and keywords use the composite id Google puts in their resource names:  - Ads: &#x60;{adGroupId}~{adId}&#x60; - Keywords: &#x60;{adGroupId}~{criterionId}&#x60; (the tail of &#x60;resourceName&#x60; on &#x60;GET /v1/ads/keywords&#x60;) 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String labelId = "labelId_example"; // String | Google label id
        GoogleAdLabelAssignments googleAdLabelAssignments = new GoogleAdLabelAssignments(); // GoogleAdLabelAssignments | 
        try {
            ApiResponse<AttachAdLabel200Response> response = apiInstance.attachAdLabelWithHttpInfo(labelId, googleAdLabelAssignments);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#attachAdLabel");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **labelId** | **String**| Google label id | |
| **googleAdLabelAssignments** | [**GoogleAdLabelAssignments**](GoogleAdLabelAssignments.md)|  | |

### Return type

ApiResponse<[**AttachAdLabel200Response**](AttachAdLabel200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Label attached |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | Label not found on this customer, or account unavailable |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## createAdAccount

> CreateAdAccount200Response createAdAccount(createAdAccountRequest, idempotencyKey)

Create ad account

Creates a new Meta ad account in the user&#39;s own business portfolio, or a Google Ads client account under a manager (MCC) account the connection reaches. Billing must then be set up on the platform.  **Meta** (omit &#x60;platform&#x60; or send &#x60;meta&#x60;).  Creates a durable Meta ad account in the end user&#39;s own business portfolio using their connected Meta Ads token.  ### Meta requirements  - An active metaads accountId - Ads access - business_management permission - Business admin access  Discover portfolios with GET /v1/ads/businesses. System-user tokens may return an empty businesses list; supply the known business ID in that case.  ### Meta billing and limits  The self-serve account starts without a payment method. The user must add a payment method in Ads Manager before ads can deliver. Zernio cannot add payment methods.  Meta may require business verification and limits how many accounts a business can create. Closing an account does not guarantee more capacity. An ad account cannot truly be deleted, even after closing it and removing it from a business.  ### Meta fields  - timezoneId is Meta&#39;s numeric ID, not an IANA timezone name. Select it from https://developers.facebook.com/docs/marketing-api/reference/ad-account/timezone-ids/. For example, 1 is America/Los_Angeles. - Meta validates supported currencies and IDs. - endAdvertiser, mediaAgency and partner default to NONE for the self-serve flow.  ### Meta connection scope  The new account is added atomically to an existing scoped ad-account allowlist. Unrestricted connections stay unrestricted. Reconnecting the same Meta identity preserves this scope unless a caller explicitly replaces it.  Discovery is nudged immediately. Use the returned adAccountId with the existing ads endpoints.  ### Meta retries and failures  Zernio never retries creation. Send an Idempotency-Key to make a resend safe: the same key and body replay the original 201 without creating again. Without a key every request creates a new account. Unknown body fields are rejected. The Meta flow has no validateOnly or dry-run option.  - After a timeout or a 502 with details.creationStatus&#x3D;unknown, check the business in Ads Manager before attempting another creation. An Idempotency-Key does not cover that 502. - A 201 with connectionUpdated&#x3D;false means the account exists but needs reconnecting via GET /v1/connect/facebook/ads, with adAccountIds containing the returned ID and the previous scoped IDs. Do not repeat the create call.  **Google** (send &#x60;platform: google&#x60;).  Google only creates accounts through a manager account. The new client account is created under &#x60;managerCustomerId&#x60;, which must be a manager the Google user behind the googleads &#x60;accountId&#x60; reaches (directly or as a sub-manager). List them with GET /v1/ads/accounts/hierarchy.  Whose manager it is (the integrator&#39;s or the end user&#39;s) is the caller&#39;s choice: pass the connection that reaches it.  ### Google fields and limits  - &#x60;currency&#x60; (ISO 4217) and &#x60;timeZone&#x60; (IANA name, for example Europe/Madrid) cannot be changed after creation. - The account starts without billing: set it up in Google Ads before ads can serve. - Google caps how many accounts a manager can create and how many active client accounts it can hold.  ### Google result and retries  The new customer is added to the connection (and to a scoped connection&#39;s allowlist). Discovery is nudged immediately, and the returned adAccountId works with every other ads endpoint.  &#x60;validateOnly: true&#x60; asks Google to validate the request without creating anything and returns 200.  Zernio never retries creation. Send an Idempotency-Key to make a resend safe: the same key and body replay the original 201 without creating again. Without a key every request creates a new account.  - A validateOnly call and the real create need different keys. - After a 502 with details.creationStatus&#x3D;unknown, check the manager in Google Ads before trying again: an Idempotency-Key does not cover that 502. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        CreateAdAccountRequest createAdAccountRequest = new CreateAdAccountRequest(); // CreateAdAccountRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            CreateAdAccount200Response result = apiInstance.createAdAccount(createAdAccountRequest, idempotencyKey);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#createAdAccount");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createAdAccountRequest** | [**CreateAdAccountRequest**](CreateAdAccountRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

[**CreateAdAccount200Response**](CreateAdAccount200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying (code ads_connection_required). Also returned when a request with the same Idempotency-Key is still in progress: retry shortly. |  -  |
| **422** | Idempotency-Key reused with a different request |  -  |
| **200** | Google validateOnly request accepted by Google. Nothing was created. |  -  |
| **201** | Ad account created. Check connectionUpdated and the billing instructions. |  -  |
| **400** | Invalid input, a managerCustomerId the connection does not reach, or a Meta or Google rejection. For Meta, details.reason identifies creation_limit, business_verification_required, unsupported_currency, unsupported_timezone or business_unavailable when recognized. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access denied, Meta permission missing (details.reason may be business_management_required, business_admin_required or business_access_required), or Google denied the connection&#39;s user permission on managerCustomerId. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads rate limit or quota reached before the account was created. Retry later. |  -  |
| **501** | platform google was sent with an accountId that is not a googleads connection. |  -  |
| **502** | Creation outcome unknown (details.creationStatus&#x3D;unknown). Check Ads Manager or the Google Ads manager account before repeating this non-idempotent request. A Google validateOnly request answers 502 without creationStatus when Google did not respond; that is safe to retry. |  -  |

## createAdAccountWithHttpInfo

> ApiResponse<CreateAdAccount200Response> createAdAccount createAdAccountWithHttpInfo(createAdAccountRequest, idempotencyKey)

Create ad account

Creates a new Meta ad account in the user&#39;s own business portfolio, or a Google Ads client account under a manager (MCC) account the connection reaches. Billing must then be set up on the platform.  **Meta** (omit &#x60;platform&#x60; or send &#x60;meta&#x60;).  Creates a durable Meta ad account in the end user&#39;s own business portfolio using their connected Meta Ads token.  ### Meta requirements  - An active metaads accountId - Ads access - business_management permission - Business admin access  Discover portfolios with GET /v1/ads/businesses. System-user tokens may return an empty businesses list; supply the known business ID in that case.  ### Meta billing and limits  The self-serve account starts without a payment method. The user must add a payment method in Ads Manager before ads can deliver. Zernio cannot add payment methods.  Meta may require business verification and limits how many accounts a business can create. Closing an account does not guarantee more capacity. An ad account cannot truly be deleted, even after closing it and removing it from a business.  ### Meta fields  - timezoneId is Meta&#39;s numeric ID, not an IANA timezone name. Select it from https://developers.facebook.com/docs/marketing-api/reference/ad-account/timezone-ids/. For example, 1 is America/Los_Angeles. - Meta validates supported currencies and IDs. - endAdvertiser, mediaAgency and partner default to NONE for the self-serve flow.  ### Meta connection scope  The new account is added atomically to an existing scoped ad-account allowlist. Unrestricted connections stay unrestricted. Reconnecting the same Meta identity preserves this scope unless a caller explicitly replaces it.  Discovery is nudged immediately. Use the returned adAccountId with the existing ads endpoints.  ### Meta retries and failures  Zernio never retries creation. Send an Idempotency-Key to make a resend safe: the same key and body replay the original 201 without creating again. Without a key every request creates a new account. Unknown body fields are rejected. The Meta flow has no validateOnly or dry-run option.  - After a timeout or a 502 with details.creationStatus&#x3D;unknown, check the business in Ads Manager before attempting another creation. An Idempotency-Key does not cover that 502. - A 201 with connectionUpdated&#x3D;false means the account exists but needs reconnecting via GET /v1/connect/facebook/ads, with adAccountIds containing the returned ID and the previous scoped IDs. Do not repeat the create call.  **Google** (send &#x60;platform: google&#x60;).  Google only creates accounts through a manager account. The new client account is created under &#x60;managerCustomerId&#x60;, which must be a manager the Google user behind the googleads &#x60;accountId&#x60; reaches (directly or as a sub-manager). List them with GET /v1/ads/accounts/hierarchy.  Whose manager it is (the integrator&#39;s or the end user&#39;s) is the caller&#39;s choice: pass the connection that reaches it.  ### Google fields and limits  - &#x60;currency&#x60; (ISO 4217) and &#x60;timeZone&#x60; (IANA name, for example Europe/Madrid) cannot be changed after creation. - The account starts without billing: set it up in Google Ads before ads can serve. - Google caps how many accounts a manager can create and how many active client accounts it can hold.  ### Google result and retries  The new customer is added to the connection (and to a scoped connection&#39;s allowlist). Discovery is nudged immediately, and the returned adAccountId works with every other ads endpoint.  &#x60;validateOnly: true&#x60; asks Google to validate the request without creating anything and returns 200.  Zernio never retries creation. Send an Idempotency-Key to make a resend safe: the same key and body replay the original 201 without creating again. Without a key every request creates a new account.  - A validateOnly call and the real create need different keys. - After a 502 with details.creationStatus&#x3D;unknown, check the manager in Google Ads before trying again: an Idempotency-Key does not cover that 502. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        CreateAdAccountRequest createAdAccountRequest = new CreateAdAccountRequest(); // CreateAdAccountRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            ApiResponse<CreateAdAccount200Response> response = apiInstance.createAdAccountWithHttpInfo(createAdAccountRequest, idempotencyKey);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#createAdAccount");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createAdAccountRequest** | [**CreateAdAccountRequest**](CreateAdAccountRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

ApiResponse<[**CreateAdAccount200Response**](CreateAdAccount200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying (code ads_connection_required). Also returned when a request with the same Idempotency-Key is still in progress: retry shortly. |  -  |
| **422** | Idempotency-Key reused with a different request |  -  |
| **200** | Google validateOnly request accepted by Google. Nothing was created. |  -  |
| **201** | Ad account created. Check connectionUpdated and the billing instructions. |  -  |
| **400** | Invalid input, a managerCustomerId the connection does not reach, or a Meta or Google rejection. For Meta, details.reason identifies creation_limit, business_verification_required, unsupported_currency, unsupported_timezone or business_unavailable when recognized. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access denied, Meta permission missing (details.reason may be business_management_required, business_admin_required or business_access_required), or Google denied the connection&#39;s user permission on managerCustomerId. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads rate limit or quota reached before the account was created. Retry later. |  -  |
| **501** | platform google was sent with an accountId that is not a googleads connection. |  -  |
| **502** | Creation outcome unknown (details.creationStatus&#x3D;unknown). Check Ads Manager or the Google Ads manager account before repeating this non-idempotent request. A Google validateOnly request answers 502 without creationStatus when Google did not respond; that is safe to retry. |  -  |


## createAdLabel

> CreateAdLabel201Response createAdLabel(createAdLabelRequest)

Create a Google Ads label

Creates a Google Ads label you can then attach to campaigns, ad groups, ads and keywords to organize and filter them.  Attach it to campaigns, ad groups, ads and keywords with &#x60;POST /v1/ads/labels/{labelId}/assignments&#x60;. Label names are unique per customer; a duplicate is a 400. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        CreateAdLabelRequest createAdLabelRequest = new CreateAdLabelRequest(); // CreateAdLabelRequest | 
        try {
            CreateAdLabel201Response result = apiInstance.createAdLabel(createAdLabelRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#createAdLabel");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createAdLabelRequest** | [**CreateAdLabelRequest**](CreateAdLabelRequest.md)|  | |

### Return type

[**CreateAdLabel201Response**](CreateAdLabel201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Label created |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## createAdLabelWithHttpInfo

> ApiResponse<CreateAdLabel201Response> createAdLabel createAdLabelWithHttpInfo(createAdLabelRequest)

Create a Google Ads label

Creates a Google Ads label you can then attach to campaigns, ad groups, ads and keywords to organize and filter them.  Attach it to campaigns, ad groups, ads and keywords with &#x60;POST /v1/ads/labels/{labelId}/assignments&#x60;. Label names are unique per customer; a duplicate is a 400. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        CreateAdLabelRequest createAdLabelRequest = new CreateAdLabelRequest(); // CreateAdLabelRequest | 
        try {
            ApiResponse<CreateAdLabel201Response> response = apiInstance.createAdLabelWithHttpInfo(createAdLabelRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#createAdLabel");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createAdLabelRequest** | [**CreateAdLabelRequest**](CreateAdLabelRequest.md)|  | |

### Return type

ApiResponse<[**CreateAdLabel201Response**](CreateAdLabel201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Label created |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## createAdNegativeKeywordList

> CreateAdNegativeKeywordList201Response createAdNegativeKeywordList(createAdNegativeKeywordListRequest, idempotencyKey)

Create a negative keyword list

Creates a shared Google Ads negative keyword list, optionally with starting keywords; it is not attached to any campaign yet.  Creates one Google Ads shared negative keyword list with optional initial keywords in a single atomic mutation. Daily quota is reserved for every mutate item, so large batches may return 429 before any change. This operation is not idempotent. The list is not attached to any campaign. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        CreateAdNegativeKeywordListRequest createAdNegativeKeywordListRequest = new CreateAdNegativeKeywordListRequest(); // CreateAdNegativeKeywordListRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            CreateAdNegativeKeywordList201Response result = apiInstance.createAdNegativeKeywordList(createAdNegativeKeywordListRequest, idempotencyKey);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#createAdNegativeKeywordList");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createAdNegativeKeywordListRequest** | [**CreateAdNegativeKeywordListRequest**](CreateAdNegativeKeywordListRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

[**CreateAdNegativeKeywordList201Response**](CreateAdNegativeKeywordList201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Successful response. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access and permission to the selected account are required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | Ambiguous campaign or account selection. Use a profile-scoped key. A list still attached to a campaign may also be rejected by Google. The account may also be inactive or need reconnection (code ads_connection_required). Reconnect it and read GET /v1/accounts for its current ID before retrying. |  -  |
| **422** | Google Ads connection is missing or unavailable. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Available only on Google Ads. |  -  |

## createAdNegativeKeywordListWithHttpInfo

> ApiResponse<CreateAdNegativeKeywordList201Response> createAdNegativeKeywordList createAdNegativeKeywordListWithHttpInfo(createAdNegativeKeywordListRequest, idempotencyKey)

Create a negative keyword list

Creates a shared Google Ads negative keyword list, optionally with starting keywords; it is not attached to any campaign yet.  Creates one Google Ads shared negative keyword list with optional initial keywords in a single atomic mutation. Daily quota is reserved for every mutate item, so large batches may return 429 before any change. This operation is not idempotent. The list is not attached to any campaign. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        CreateAdNegativeKeywordListRequest createAdNegativeKeywordListRequest = new CreateAdNegativeKeywordListRequest(); // CreateAdNegativeKeywordListRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            ApiResponse<CreateAdNegativeKeywordList201Response> response = apiInstance.createAdNegativeKeywordListWithHttpInfo(createAdNegativeKeywordListRequest, idempotencyKey);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#createAdNegativeKeywordList");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createAdNegativeKeywordListRequest** | [**CreateAdNegativeKeywordListRequest**](CreateAdNegativeKeywordListRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

ApiResponse<[**CreateAdNegativeKeywordList201Response**](CreateAdNegativeKeywordList201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Successful response. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access and permission to the selected account are required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | Ambiguous campaign or account selection. Use a profile-scoped key. A list still attached to a campaign may also be rejected by Google. The account may also be inactive or need reconnection (code ads_connection_required). Reconnect it and read GET /v1/accounts for its current ID before retrying. |  -  |
| **422** | Google Ads connection is missing or unavailable. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Available only on Google Ads. |  -  |


## createCustomConversion

> CustomConversionResult createCustomConversion(accountId, createCustomConversionRequest)

Create custom conversion

The first path of &#x60;POST /v1/ads/conversions/custom-conversions&#x60; (&#x60;createAdCustomConversion&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Meta ads SocialAccount id.
        CreateCustomConversionRequest createCustomConversionRequest = new CreateCustomConversionRequest(); // CreateCustomConversionRequest | 
        try {
            CustomConversionResult result = apiInstance.createCustomConversion(accountId, createCustomConversionRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#createCustomConversion");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Meta ads SocialAccount id. | |
| **createCustomConversionRequest** | [**CreateCustomConversionRequest**](CreateCustomConversionRequest.md)|  | |

### Return type

[**CustomConversionResult**](CustomConversionResult.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | An existing custom conversion was reused |  -  |
| **201** | Custom conversion created |  -  |
| **400** | Invalid input, or Meta rejected the conversion (bad rule, per-account cap reached) |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required, or the token lacks the ads permissions.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |

## createCustomConversionWithHttpInfo

> ApiResponse<CustomConversionResult> createCustomConversion createCustomConversionWithHttpInfo(accountId, createCustomConversionRequest)

Create custom conversion

The first path of &#x60;POST /v1/ads/conversions/custom-conversions&#x60; (&#x60;createAdCustomConversion&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Meta ads SocialAccount id.
        CreateCustomConversionRequest createCustomConversionRequest = new CreateCustomConversionRequest(); // CreateCustomConversionRequest | 
        try {
            ApiResponse<CustomConversionResult> response = apiInstance.createCustomConversionWithHttpInfo(accountId, createCustomConversionRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#createCustomConversion");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Meta ads SocialAccount id. | |
| **createCustomConversionRequest** | [**CreateCustomConversionRequest**](CreateCustomConversionRequest.md)|  | |

### Return type

ApiResponse<[**CustomConversionResult**](CustomConversionResult.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | An existing custom conversion was reused |  -  |
| **201** | Custom conversion created |  -  |
| **400** | Invalid input, or Meta rejected the conversion (bad rule, per-account cap reached) |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required, or the token lacks the ads permissions.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |


## createHighDemandPeriod

> CreateHighDemandPeriod201Response createHighDemandPeriod(createHighDemandPeriodRequest)

Schedule a budget increase

Schedules a temporary budget increase on a Meta campaign or ad set for a busy period, like Black Friday or a launch.  Same target rule as the GET: exactly one of &#x60;campaignId&#x60; / &#x60;adSetId&#x60;.  ### Meta constraints  - &#x60;timeStart&#x60; / &#x60;timeEnd&#x60; must fall on a 15-minute boundary. - A campaign cannot mix &#x60;ABSOLUTE&#x60; and &#x60;MULTIPLIER&#x60; across its schedules. The second type is rejected with \&quot;Can&#39;t mix your budget scaling selection\&quot;. - Window rules (must sit inside the campaign&#39;s run dates, minimum lead time, no overlap) are Meta&#39;s, and its message is forwarded verbatim. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        CreateHighDemandPeriodRequest createHighDemandPeriodRequest = new CreateHighDemandPeriodRequest(); // CreateHighDemandPeriodRequest | 
        try {
            CreateHighDemandPeriod201Response result = apiInstance.createHighDemandPeriod(createHighDemandPeriodRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#createHighDemandPeriod");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createHighDemandPeriodRequest** | [**CreateHighDemandPeriodRequest**](CreateHighDemandPeriodRequest.md)|  | |

### Return type

[**CreateHighDemandPeriod201Response**](CreateHighDemandPeriod201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **201** | Budget schedule created |  -  |
| **400** | Invalid input, or Meta rejected the schedule |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## createHighDemandPeriodWithHttpInfo

> ApiResponse<CreateHighDemandPeriod201Response> createHighDemandPeriod createHighDemandPeriodWithHttpInfo(createHighDemandPeriodRequest)

Schedule a budget increase

Schedules a temporary budget increase on a Meta campaign or ad set for a busy period, like Black Friday or a launch.  Same target rule as the GET: exactly one of &#x60;campaignId&#x60; / &#x60;adSetId&#x60;.  ### Meta constraints  - &#x60;timeStart&#x60; / &#x60;timeEnd&#x60; must fall on a 15-minute boundary. - A campaign cannot mix &#x60;ABSOLUTE&#x60; and &#x60;MULTIPLIER&#x60; across its schedules. The second type is rejected with \&quot;Can&#39;t mix your budget scaling selection\&quot;. - Window rules (must sit inside the campaign&#39;s run dates, minimum lead time, no overlap) are Meta&#39;s, and its message is forwarded verbatim. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        CreateHighDemandPeriodRequest createHighDemandPeriodRequest = new CreateHighDemandPeriodRequest(); // CreateHighDemandPeriodRequest | 
        try {
            ApiResponse<CreateHighDemandPeriod201Response> response = apiInstance.createHighDemandPeriodWithHttpInfo(createHighDemandPeriodRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#createHighDemandPeriod");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createHighDemandPeriodRequest** | [**CreateHighDemandPeriodRequest**](CreateHighDemandPeriodRequest.md)|  | |

### Return type

ApiResponse<[**CreateHighDemandPeriod201Response**](CreateHighDemandPeriod201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **201** | Budget schedule created |  -  |
| **400** | Invalid input, or Meta rejected the schedule |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## createValueRuleSet

> CreateValueRuleSet201Response createValueRuleSet(createValueRuleSetRequest)

Create a value rule set

Creates a Meta value rule set that raises or lowers bids for chosen audience segments, ready to attach to ad sets.  Creates a value rule set on the ad account (Meta&#39;s &#x60;POST /act_X/value_rule_set&#x60;). Attach the returned id to an ad set with &#x60;valueRuleSetId&#x60; on &#x60;POST /v1/ads/create&#x60; or &#x60;PUT /v1/ads/ad-sets/{adSetId}&#x60;.  ### Rule order is semantic  Rules are evaluated in array order and only the first matching rule adjusts the bid for an overlapping audience.  ### Adjustment  &#x60;adjustValue&#x60; is an unsigned magnitude in percent; the direction lives in &#x60;adjustSign&#x60;. There is no signed field and 0 is out of range.  - &#x60;INCREASE&#x60; accepts 1-1000. - &#x60;DECREASE&#x60; accepts 1-90.  ### Criteria  &#x60;criteriaValueTypes&#x60; is positionally paired with &#x60;criteriaValues&#x60; (same length, same order). Every type is the literal &#x60;\&quot;NONE\&quot;&#x60; except on &#x60;LOCATION&#x60;.  &#x60;LOCATION&#x60; uses &#x60;LOCATION_COUNTRY&#x60; / &#x60;LOCATION_REGION&#x60; / &#x60;LOCATION_CITY&#x60; / &#x60;LOCATION_COMSCORE_MARKET&#x60; and may mix them within one criterion. Location values are Targeting-Search keys: a two-letter country code for &#x60;LOCATION_COUNTRY&#x60;, a numeric key for the rest.  &#x60;LOCATION_DMA&#x60; was replaced by &#x60;LOCATION_COMSCORE_MARKET&#x60; on 2026-06-22 and rules using DMAs are no longer active, so this API rejects it.  &#x60;AUDIENCE_LABEL&#x60; values (e.g. &#x60;HIGH_VALUE&#x60;) are applied to a Custom Audience in Ads Manager. There is no API to provision them, so label strings are passed through unvalidated and a typo produces a rule that never fires.  ### Read-only in Ads Manager  Ads Manager turns a rule set read-only (this API stays editable) when a rule uses:  - more than 2 criteria - a custom age range - the placements &#x60;FB_MARKETPLACE&#x60;, &#x60;FB_SEARCH&#x60;, &#x60;FB_VIDEO&#x60; or &#x60;IG_EXPLORE&#x60;  ### Limits  - 6 rule sets per ad account (enforced by Meta, not here) - 10 rules per set - 4 criteria per rule 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        CreateValueRuleSetRequest createValueRuleSetRequest = new CreateValueRuleSetRequest(); // CreateValueRuleSetRequest | 
        try {
            CreateValueRuleSet201Response result = apiInstance.createValueRuleSet(createValueRuleSetRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#createValueRuleSet");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createValueRuleSetRequest** | [**CreateValueRuleSetRequest**](CreateValueRuleSetRequest.md)|  | |

### Return type

[**CreateValueRuleSet201Response**](CreateValueRuleSet201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **201** | Value rule set created |  -  |
| **400** | Invalid input, or Meta rejected the create (per-account rule-set cap, ineligible criteria, or an account that is not enabled for value rules) |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## createValueRuleSetWithHttpInfo

> ApiResponse<CreateValueRuleSet201Response> createValueRuleSet createValueRuleSetWithHttpInfo(createValueRuleSetRequest)

Create a value rule set

Creates a Meta value rule set that raises or lowers bids for chosen audience segments, ready to attach to ad sets.  Creates a value rule set on the ad account (Meta&#39;s &#x60;POST /act_X/value_rule_set&#x60;). Attach the returned id to an ad set with &#x60;valueRuleSetId&#x60; on &#x60;POST /v1/ads/create&#x60; or &#x60;PUT /v1/ads/ad-sets/{adSetId}&#x60;.  ### Rule order is semantic  Rules are evaluated in array order and only the first matching rule adjusts the bid for an overlapping audience.  ### Adjustment  &#x60;adjustValue&#x60; is an unsigned magnitude in percent; the direction lives in &#x60;adjustSign&#x60;. There is no signed field and 0 is out of range.  - &#x60;INCREASE&#x60; accepts 1-1000. - &#x60;DECREASE&#x60; accepts 1-90.  ### Criteria  &#x60;criteriaValueTypes&#x60; is positionally paired with &#x60;criteriaValues&#x60; (same length, same order). Every type is the literal &#x60;\&quot;NONE\&quot;&#x60; except on &#x60;LOCATION&#x60;.  &#x60;LOCATION&#x60; uses &#x60;LOCATION_COUNTRY&#x60; / &#x60;LOCATION_REGION&#x60; / &#x60;LOCATION_CITY&#x60; / &#x60;LOCATION_COMSCORE_MARKET&#x60; and may mix them within one criterion. Location values are Targeting-Search keys: a two-letter country code for &#x60;LOCATION_COUNTRY&#x60;, a numeric key for the rest.  &#x60;LOCATION_DMA&#x60; was replaced by &#x60;LOCATION_COMSCORE_MARKET&#x60; on 2026-06-22 and rules using DMAs are no longer active, so this API rejects it.  &#x60;AUDIENCE_LABEL&#x60; values (e.g. &#x60;HIGH_VALUE&#x60;) are applied to a Custom Audience in Ads Manager. There is no API to provision them, so label strings are passed through unvalidated and a typo produces a rule that never fires.  ### Read-only in Ads Manager  Ads Manager turns a rule set read-only (this API stays editable) when a rule uses:  - more than 2 criteria - a custom age range - the placements &#x60;FB_MARKETPLACE&#x60;, &#x60;FB_SEARCH&#x60;, &#x60;FB_VIDEO&#x60; or &#x60;IG_EXPLORE&#x60;  ### Limits  - 6 rule sets per ad account (enforced by Meta, not here) - 10 rules per set - 4 criteria per rule 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        CreateValueRuleSetRequest createValueRuleSetRequest = new CreateValueRuleSetRequest(); // CreateValueRuleSetRequest | 
        try {
            ApiResponse<CreateValueRuleSet201Response> response = apiInstance.createValueRuleSetWithHttpInfo(createValueRuleSetRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#createValueRuleSet");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createValueRuleSetRequest** | [**CreateValueRuleSetRequest**](CreateValueRuleSetRequest.md)|  | |

### Return type

ApiResponse<[**CreateValueRuleSet201Response**](CreateValueRuleSet201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **201** | Value rule set created |  -  |
| **400** | Invalid input, or Meta rejected the create (per-account rule-set cap, ineligible criteria, or an account that is not enabled for value rules) |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## deleteAdComment

> ReplyToAdComment200Response deleteAdComment(adId, commentId, since, until)

Delete an ad comment

Delete your own TikTok ad comment or reply. TikTok must return can_delete&#x3D;true for the comment. Other users&#39; comments can be hidden instead.  Requires Ads access. The ad is resolved within the caller&#39;s accessible profiles.  ### Identity resolution  Unknown identity and video item fields are resolved only when needed for this action, then persisted for reuse. Comment-specific fields take precedence.  ### Comment lookup  Before moderation, Zernio verifies that the comment belongs to this ad using TikTok&#39;s ad-group comment listing.  - The default search window is the last 30 days. - Use since/until for older comments, with at most 30 days between the dates. - Lookups scan at most 2,000 ad-group comments; narrow the date window if exceeded.  ### Errors  - 404 ad_not_found: TikTok no longer returns the ad needed to resolve identity. Check deletion or archival in TikTok Ads Manager. Listing can still succeed. - 403 feature_not_available: unsupported or unavailable identity. - 403 insufficient_permissions: denied access to ad details. Comes with reconnect guidance and the upstream platformError. - 501 feature_not_available (Meta): with guidance to use the existing inbox comment endpoints and the account/post IDs from GET /v1/ads/{adId}/comments. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String adId = "adId_example"; // String | Internal Zernio ad ID or indexed platform ad ID.
        String commentId = "commentId_example"; // String | TikTok comment ID from the ad comment listing. A Meta comment ID (post_comment) answers 501 with the inbox comment endpoints to use.
        LocalDate since = LocalDate.now(); // LocalDate | Start date of the comment lookup window. Defaults to 30 days before until.
        LocalDate until = LocalDate.now(); // LocalDate | End date of the comment lookup window. Defaults to today in UTC.
        try {
            ReplyToAdComment200Response result = apiInstance.deleteAdComment(adId, commentId, since, until);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#deleteAdComment");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **adId** | **String**| Internal Zernio ad ID or indexed platform ad ID. | |
| **commentId** | **String**| TikTok comment ID from the ad comment listing. A Meta comment ID (post_comment) answers 501 with the inbox comment endpoints to use. | |
| **since** | **LocalDate**| Start date of the comment lookup window. Defaults to 30 days before until. | [optional] |
| **until** | **LocalDate**| End date of the comment lookup window. Defaults to today in UTC. | [optional] |

### Return type

[**ReplyToAdComment200Response**](ReplyToAdComment200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Comment action completed. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access, own-comment deletion or supported identity is unavailable (feature_not_available), or TikTok denies ad-detail access (insufficient_permissions). |  -  |
| **404** | Ad is inaccessible or unavailable on TikTok for identity resolution (ad_not_found), or the comment was not found on this ad in the selected date window (resource_not_found). |  -  |
| **422** | TikTok Ads connection is unavailable. |  -  |
| **501** | Moderation on this route supports TikTok. Use the inbox comment routes for Meta. |  -  |
| **502** | TikTok rejected the request or was unavailable. Inspect platformError for its code and message. |  -  |

## deleteAdCommentWithHttpInfo

> ApiResponse<ReplyToAdComment200Response> deleteAdComment deleteAdCommentWithHttpInfo(adId, commentId, since, until)

Delete an ad comment

Delete your own TikTok ad comment or reply. TikTok must return can_delete&#x3D;true for the comment. Other users&#39; comments can be hidden instead.  Requires Ads access. The ad is resolved within the caller&#39;s accessible profiles.  ### Identity resolution  Unknown identity and video item fields are resolved only when needed for this action, then persisted for reuse. Comment-specific fields take precedence.  ### Comment lookup  Before moderation, Zernio verifies that the comment belongs to this ad using TikTok&#39;s ad-group comment listing.  - The default search window is the last 30 days. - Use since/until for older comments, with at most 30 days between the dates. - Lookups scan at most 2,000 ad-group comments; narrow the date window if exceeded.  ### Errors  - 404 ad_not_found: TikTok no longer returns the ad needed to resolve identity. Check deletion or archival in TikTok Ads Manager. Listing can still succeed. - 403 feature_not_available: unsupported or unavailable identity. - 403 insufficient_permissions: denied access to ad details. Comes with reconnect guidance and the upstream platformError. - 501 feature_not_available (Meta): with guidance to use the existing inbox comment endpoints and the account/post IDs from GET /v1/ads/{adId}/comments. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String adId = "adId_example"; // String | Internal Zernio ad ID or indexed platform ad ID.
        String commentId = "commentId_example"; // String | TikTok comment ID from the ad comment listing. A Meta comment ID (post_comment) answers 501 with the inbox comment endpoints to use.
        LocalDate since = LocalDate.now(); // LocalDate | Start date of the comment lookup window. Defaults to 30 days before until.
        LocalDate until = LocalDate.now(); // LocalDate | End date of the comment lookup window. Defaults to today in UTC.
        try {
            ApiResponse<ReplyToAdComment200Response> response = apiInstance.deleteAdCommentWithHttpInfo(adId, commentId, since, until);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#deleteAdComment");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **adId** | **String**| Internal Zernio ad ID or indexed platform ad ID. | |
| **commentId** | **String**| TikTok comment ID from the ad comment listing. A Meta comment ID (post_comment) answers 501 with the inbox comment endpoints to use. | |
| **since** | **LocalDate**| Start date of the comment lookup window. Defaults to 30 days before until. | [optional] |
| **until** | **LocalDate**| End date of the comment lookup window. Defaults to today in UTC. | [optional] |

### Return type

ApiResponse<[**ReplyToAdComment200Response**](ReplyToAdComment200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Comment action completed. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access, own-comment deletion or supported identity is unavailable (feature_not_available), or TikTok denies ad-detail access (insufficient_permissions). |  -  |
| **404** | Ad is inaccessible or unavailable on TikTok for identity resolution (ad_not_found), or the comment was not found on this ad in the selected date window (resource_not_found). |  -  |
| **422** | TikTok Ads connection is unavailable. |  -  |
| **501** | Moderation on this route supports TikTok. Use the inbox comment routes for Meta. |  -  |
| **502** | TikTok rejected the request or was unavailable. Inspect platformError for its code and message. |  -  |


## deleteAdNegativeKeywordList

> DeleteAdNegativeKeywordList200Response deleteAdNegativeKeywordList(listId, accountId, stage, idempotencyKey, adAccountId, customerId, platform)

Delete a negative keyword list

Deletes a shared Google Ads negative keyword list; detach it from every campaign first.  Detach it from all campaigns first; an in-use list is rejected. Only NEGATIVE_KEYWORDS shared sets are supported. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String listId = "listId_example"; // String | 
        String accountId = "accountId_example"; // String | 
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        String adAccountId = "adAccountId_example"; // String | 
        String customerId = "customerId_example"; // String | 
        String platform = "facebook"; // String | 
        try {
            DeleteAdNegativeKeywordList200Response result = apiInstance.deleteAdNegativeKeywordList(listId, accountId, stage, idempotencyKey, adAccountId, customerId, platform);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#deleteAdNegativeKeywordList");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **listId** | **String**|  | |
| **accountId** | **String**|  | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |
| **adAccountId** | **String**|  | [optional] |
| **customerId** | **String**|  | [optional] |
| **platform** | **String**|  | [optional] [enum: facebook, instagram, tiktok, linkedin, pinterest, google, twitter, openai, reddit] |

### Return type

[**DeleteAdNegativeKeywordList200Response**](DeleteAdNegativeKeywordList200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful response. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. One of:  - Ads access and permission to the selected account are required. - Code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix &#x60;ad_account_not_selected&#x60;, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | Ambiguous campaign or account selection. Use a profile-scoped key. A list still attached to a campaign may also be rejected by Google. The account may also be inactive or need reconnection (code ads_connection_required). Reconnect it and read GET /v1/accounts for its current ID before retrying. |  -  |
| **422** | Google Ads connection is missing or unavailable. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Available only on Google Ads. |  -  |

## deleteAdNegativeKeywordListWithHttpInfo

> ApiResponse<DeleteAdNegativeKeywordList200Response> deleteAdNegativeKeywordList deleteAdNegativeKeywordListWithHttpInfo(listId, accountId, stage, idempotencyKey, adAccountId, customerId, platform)

Delete a negative keyword list

Deletes a shared Google Ads negative keyword list; detach it from every campaign first.  Detach it from all campaigns first; an in-use list is rejected. Only NEGATIVE_KEYWORDS shared sets are supported. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String listId = "listId_example"; // String | 
        String accountId = "accountId_example"; // String | 
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        String adAccountId = "adAccountId_example"; // String | 
        String customerId = "customerId_example"; // String | 
        String platform = "facebook"; // String | 
        try {
            ApiResponse<DeleteAdNegativeKeywordList200Response> response = apiInstance.deleteAdNegativeKeywordListWithHttpInfo(listId, accountId, stage, idempotencyKey, adAccountId, customerId, platform);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#deleteAdNegativeKeywordList");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **listId** | **String**|  | |
| **accountId** | **String**|  | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |
| **adAccountId** | **String**|  | [optional] |
| **customerId** | **String**|  | [optional] |
| **platform** | **String**|  | [optional] [enum: facebook, instagram, tiktok, linkedin, pinterest, google, twitter, openai, reddit] |

### Return type

ApiResponse<[**DeleteAdNegativeKeywordList200Response**](DeleteAdNegativeKeywordList200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful response. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. One of:  - Ads access and permission to the selected account are required. - Code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix &#x60;ad_account_not_selected&#x60;, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | Ambiguous campaign or account selection. Use a profile-scoped key. A list still attached to a campaign may also be rejected by Google. The account may also be inactive or need reconnection (code ads_connection_required). Reconnect it and read GET /v1/accounts for its current ID before retrying. |  -  |
| **422** | Google Ads connection is missing or unavailable. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Available only on Google Ads. |  -  |


## deleteValueRuleSet

> DeleteValueRuleSet200Response deleteValueRuleSet(valueRuleSetId, accountId, stage)

Delete a value rule set

Deletes a Meta value rule set (detach it from ad sets first, since they are not changed here).  Deletes the rule set (Meta&#39;s &#x60;POST /{value-rule-set-id}/delete_rule_set&#x60;, a custom action edge rather than an HTTP DELETE on its side). Ad sets pointing at it are not modified here; detach them first with &#x60;valueRulesApplied: false&#x60; on &#x60;PUT /v1/ads/ad-sets/{adSetId}&#x60;.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String valueRuleSetId = "valueRuleSetId_example"; // String | Platform value rule set id.
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        try {
            DeleteValueRuleSet200Response result = apiInstance.deleteValueRuleSet(valueRuleSetId, accountId, stage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#deleteValueRuleSet");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **valueRuleSetId** | **String**| Platform value rule set id. | |
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |

### Return type

[**DeleteValueRuleSet200Response**](DeleteValueRuleSet200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Value rule set deleted |  -  |
| **400** | Invalid input, or Meta rejected the delete. A bad id comes back as GraphMethodException code 100 / subcode 33, which reads like a permission error rather than a 404. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## deleteValueRuleSetWithHttpInfo

> ApiResponse<DeleteValueRuleSet200Response> deleteValueRuleSet deleteValueRuleSetWithHttpInfo(valueRuleSetId, accountId, stage)

Delete a value rule set

Deletes a Meta value rule set (detach it from ad sets first, since they are not changed here).  Deletes the rule set (Meta&#39;s &#x60;POST /{value-rule-set-id}/delete_rule_set&#x60;, a custom action edge rather than an HTTP DELETE on its side). Ad sets pointing at it are not modified here; detach them first with &#x60;valueRulesApplied: false&#x60; on &#x60;PUT /v1/ads/ad-sets/{adSetId}&#x60;.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String valueRuleSetId = "valueRuleSetId_example"; // String | Platform value rule set id.
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        try {
            ApiResponse<DeleteValueRuleSet200Response> response = apiInstance.deleteValueRuleSetWithHttpInfo(valueRuleSetId, accountId, stage);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#deleteValueRuleSet");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **valueRuleSetId** | **String**| Platform value rule set id. | |
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |

### Return type

ApiResponse<[**DeleteValueRuleSet200Response**](DeleteValueRuleSet200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Value rule set deleted |  -  |
| **400** | Invalid input, or Meta rejected the delete. A bad id comes back as GraphMethodException code 100 / subcode 33, which reads like a permission error rather than a 404. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## detachAdLabel

> DetachAdLabel200Response detachAdLabel(labelId, accountId, stage, adAccountId, customerId, campaignIds, adSetIds, adIds, keywordIds)

Detach a Google Ads label

Removes a Google Ads label from the campaigns, ad groups, ads or keywords you name, skipping any that do not have it.  Idempotent; a target without the label is counted in &#x60;unchanged&#x60;. Fields go in the query string. A JSON body with the same fields is also accepted and, when sent, the query string is ignored. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String labelId = "labelId_example"; // String | Google label id
        String accountId = "accountId_example"; // String | Zernio Google Ads connection id.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        List<String> campaignIds = Arrays.asList(); // List<String> | Google campaign ids. Repeat the parameter or pass a comma-separated list.
        List<String> adSetIds = Arrays.asList(); // List<String> | Google ad group ids. Repeat the parameter or pass a comma-separated list.
        List<String> adIds = Arrays.asList(); // List<String> | Google ad group ad ids, {adGroupId}~{adId}. Repeat the parameter or pass a comma-separated list.
        List<String> keywordIds = Arrays.asList(); // List<String> | Google keyword criterion ids, {adGroupId}~{criterionId}. Repeat the parameter or pass a comma-separated list.
        try {
            DetachAdLabel200Response result = apiInstance.detachAdLabel(labelId, accountId, stage, adAccountId, customerId, campaignIds, adSetIds, adIds, keywordIds);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#detachAdLabel");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **labelId** | **String**| Google label id | |
| **accountId** | **String**| Zernio Google Ads connection id. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |
| **campaignIds** | [**List&lt;String&gt;**](String.md)| Google campaign ids. Repeat the parameter or pass a comma-separated list. | [optional] |
| **adSetIds** | [**List&lt;String&gt;**](String.md)| Google ad group ids. Repeat the parameter or pass a comma-separated list. | [optional] |
| **adIds** | [**List&lt;String&gt;**](String.md)| Google ad group ad ids, {adGroupId}~{adId}. Repeat the parameter or pass a comma-separated list. | [optional] |
| **keywordIds** | [**List&lt;String&gt;**](String.md)| Google keyword criterion ids, {adGroupId}~{criterionId}. Repeat the parameter or pass a comma-separated list. | [optional] |

### Return type

[**DetachAdLabel200Response**](DetachAdLabel200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Label detached |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | Label not found on this customer, or account unavailable |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## detachAdLabelWithHttpInfo

> ApiResponse<DetachAdLabel200Response> detachAdLabel detachAdLabelWithHttpInfo(labelId, accountId, stage, adAccountId, customerId, campaignIds, adSetIds, adIds, keywordIds)

Detach a Google Ads label

Removes a Google Ads label from the campaigns, ad groups, ads or keywords you name, skipping any that do not have it.  Idempotent; a target without the label is counted in &#x60;unchanged&#x60;. Fields go in the query string. A JSON body with the same fields is also accepted and, when sent, the query string is ignored. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String labelId = "labelId_example"; // String | Google label id
        String accountId = "accountId_example"; // String | Zernio Google Ads connection id.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        List<String> campaignIds = Arrays.asList(); // List<String> | Google campaign ids. Repeat the parameter or pass a comma-separated list.
        List<String> adSetIds = Arrays.asList(); // List<String> | Google ad group ids. Repeat the parameter or pass a comma-separated list.
        List<String> adIds = Arrays.asList(); // List<String> | Google ad group ad ids, {adGroupId}~{adId}. Repeat the parameter or pass a comma-separated list.
        List<String> keywordIds = Arrays.asList(); // List<String> | Google keyword criterion ids, {adGroupId}~{criterionId}. Repeat the parameter or pass a comma-separated list.
        try {
            ApiResponse<DetachAdLabel200Response> response = apiInstance.detachAdLabelWithHttpInfo(labelId, accountId, stage, adAccountId, customerId, campaignIds, adSetIds, adIds, keywordIds);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#detachAdLabel");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **labelId** | **String**| Google label id | |
| **accountId** | **String**| Zernio Google Ads connection id. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |
| **campaignIds** | [**List&lt;String&gt;**](String.md)| Google campaign ids. Repeat the parameter or pass a comma-separated list. | [optional] |
| **adSetIds** | [**List&lt;String&gt;**](String.md)| Google ad group ids. Repeat the parameter or pass a comma-separated list. | [optional] |
| **adIds** | [**List&lt;String&gt;**](String.md)| Google ad group ad ids, {adGroupId}~{adId}. Repeat the parameter or pass a comma-separated list. | [optional] |
| **keywordIds** | [**List&lt;String&gt;**](String.md)| Google keyword criterion ids, {adGroupId}~{criterionId}. Repeat the parameter or pass a comma-separated list. | [optional] |

### Return type

ApiResponse<[**DetachAdLabel200Response**](DetachAdLabel200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Label detached |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | Label not found on this customer, or account unavailable |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## editAdNegativeKeywordListKeywords

> ReplaceAdNegativeKeywordListKeywords200Response editAdNegativeKeywordListKeywords(listId, editAdNegativeKeywordListKeywordsRequest, idempotencyKey)

Add or remove negative list keywords

Adds and removes single keywords in a shared Google Ads negative keyword list without resending the full set, affecting every campaign that uses the list.  - &#x60;remove&#x60; matches by normalized text and match type, and wins over &#x60;add&#x60; for the same keyword. - Keywords already in the list are not added twice; keywords not in it are skipped on remove. - Creates and removals are applied atomically in one mutation.  ### Quota  Each create or removal consumes one daily operation; the entire batch must fit the remaining quota. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String listId = "listId_example"; // String | 
        EditAdNegativeKeywordListKeywordsRequest editAdNegativeKeywordListKeywordsRequest = new EditAdNegativeKeywordListKeywordsRequest(); // EditAdNegativeKeywordListKeywordsRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            ReplaceAdNegativeKeywordListKeywords200Response result = apiInstance.editAdNegativeKeywordListKeywords(listId, editAdNegativeKeywordListKeywordsRequest, idempotencyKey);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#editAdNegativeKeywordListKeywords");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **listId** | **String**|  | |
| **editAdNegativeKeywordListKeywordsRequest** | [**EditAdNegativeKeywordListKeywordsRequest**](EditAdNegativeKeywordListKeywordsRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

[**ReplaceAdNegativeKeywordListKeywords200Response**](ReplaceAdNegativeKeywordListKeywords200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful response. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access and permission to the selected account are required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | Ambiguous campaign or account selection. Use a profile-scoped key. A list still attached to a campaign may also be rejected by Google. The account may also be inactive or need reconnection (code ads_connection_required). Reconnect it and read GET /v1/accounts for its current ID before retrying. |  -  |
| **422** | Google Ads connection is missing or unavailable. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Available only on Google Ads. |  -  |

## editAdNegativeKeywordListKeywordsWithHttpInfo

> ApiResponse<ReplaceAdNegativeKeywordListKeywords200Response> editAdNegativeKeywordListKeywords editAdNegativeKeywordListKeywordsWithHttpInfo(listId, editAdNegativeKeywordListKeywordsRequest, idempotencyKey)

Add or remove negative list keywords

Adds and removes single keywords in a shared Google Ads negative keyword list without resending the full set, affecting every campaign that uses the list.  - &#x60;remove&#x60; matches by normalized text and match type, and wins over &#x60;add&#x60; for the same keyword. - Keywords already in the list are not added twice; keywords not in it are skipped on remove. - Creates and removals are applied atomically in one mutation.  ### Quota  Each create or removal consumes one daily operation; the entire batch must fit the remaining quota. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String listId = "listId_example"; // String | 
        EditAdNegativeKeywordListKeywordsRequest editAdNegativeKeywordListKeywordsRequest = new EditAdNegativeKeywordListKeywordsRequest(); // EditAdNegativeKeywordListKeywordsRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            ApiResponse<ReplaceAdNegativeKeywordListKeywords200Response> response = apiInstance.editAdNegativeKeywordListKeywordsWithHttpInfo(listId, editAdNegativeKeywordListKeywordsRequest, idempotencyKey);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#editAdNegativeKeywordListKeywords");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **listId** | **String**|  | |
| **editAdNegativeKeywordListKeywordsRequest** | [**EditAdNegativeKeywordListKeywordsRequest**](EditAdNegativeKeywordListKeywordsRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

ApiResponse<[**ReplaceAdNegativeKeywordListKeywords200Response**](ReplaceAdNegativeKeywordListKeywords200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful response. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access and permission to the selected account are required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | Ambiguous campaign or account selection. Use a profile-scoped key. A list still attached to a campaign may also be rejected by Google. The account may also be inactive or need reconnection (code ads_connection_required). Reconnect it and read GET /v1/accounts for its current ID before retrying. |  -  |
| **422** | Google Ads connection is missing or unavailable. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Available only on Google Ads. |  -  |


## getAdAccountBilling

> GetAdAccountBilling200Response getAdAccountBilling(accountId, adAccountId)

Get ad account billing

Reads the payments accounts a Google Ads account can be billed to, plus its billing setups and account budgets.  ### Payments accounts  Payments accounts come from Google&#39;s PaymentsAccountService, read as the manager above the customer. They are the monthly invoicing (consolidated billing) accounts of that manager.  An empty &#x60;paymentsAccounts&#x60; means the manager has no monthly invoicing, so billing cannot be set up through the API and has to be added in Google Ads.  ### Billing setups and budgets  Billing setups and account budgets are read live from Google with their status. Results are cached for 10 minutes and dropped on every setup through Zernio. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Google Ads customer id, digits only. Defaults to the connection's selected customer.
        try {
            GetAdAccountBilling200Response result = apiInstance.getAdAccountBilling(accountId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdAccountBilling");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Google Ads customer id, digits only. Defaults to the connection&#39;s selected customer. | [optional] |

### Return type

[**GetAdAccountBilling200Response**](GetAdAccountBilling200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Billing state of the customer |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## getAdAccountBillingWithHttpInfo

> ApiResponse<GetAdAccountBilling200Response> getAdAccountBilling getAdAccountBillingWithHttpInfo(accountId, adAccountId)

Get ad account billing

Reads the payments accounts a Google Ads account can be billed to, plus its billing setups and account budgets.  ### Payments accounts  Payments accounts come from Google&#39;s PaymentsAccountService, read as the manager above the customer. They are the monthly invoicing (consolidated billing) accounts of that manager.  An empty &#x60;paymentsAccounts&#x60; means the manager has no monthly invoicing, so billing cannot be set up through the API and has to be added in Google Ads.  ### Billing setups and budgets  Billing setups and account budgets are read live from Google with their status. Results are cached for 10 minutes and dropped on every setup through Zernio. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Google Ads customer id, digits only. Defaults to the connection's selected customer.
        try {
            ApiResponse<GetAdAccountBilling200Response> response = apiInstance.getAdAccountBillingWithHttpInfo(accountId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdAccountBilling");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Google Ads customer id, digits only. Defaults to the connection&#39;s selected customer. | [optional] |

### Return type

ApiResponse<[**GetAdAccountBilling200Response**](GetAdAccountBilling200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Billing state of the customer |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## getAdAccountFinance

> GetAdAccountFinance200Response getAdAccountFinance(accountId, adAccountId)

Ad account finances

Shows a Meta ad account&#39;s balance, total spend, spend cap and funding source.  Finances of one Meta ad account: prepaid &#x60;balance&#x60;, lifetime &#x60;amountSpent&#x60;, account &#x60;spendCap&#x60; (null &#x3D; no cap) and the &#x60;fundingSource&#x60;. Money values are converted from Meta&#39;s minor units to whole units of &#x60;currency&#x60;.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        try {
            GetAdAccountFinance200Response result = apiInstance.getAdAccountFinance(accountId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdAccountFinance");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |

### Return type

[**GetAdAccountFinance200Response**](GetAdAccountFinance200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Account finances |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## getAdAccountFinanceWithHttpInfo

> ApiResponse<GetAdAccountFinance200Response> getAdAccountFinance getAdAccountFinanceWithHttpInfo(accountId, adAccountId)

Ad account finances

Shows a Meta ad account&#39;s balance, total spend, spend cap and funding source.  Finances of one Meta ad account: prepaid &#x60;balance&#x60;, lifetime &#x60;amountSpent&#x60;, account &#x60;spendCap&#x60; (null &#x3D; no cap) and the &#x60;fundingSource&#x60;. Money values are converted from Meta&#39;s minor units to whole units of &#x60;currency&#x60;.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        try {
            ApiResponse<GetAdAccountFinance200Response> response = apiInstance.getAdAccountFinanceWithHttpInfo(accountId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdAccountFinance");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |

### Return type

ApiResponse<[**GetAdAccountFinance200Response**](GetAdAccountFinance200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Account finances |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## getAdAccountHealth

> GetAdAccountHealth200Response getAdAccountHealth(accountId, adAccountId)

Check an ad account before creating ads

Checks whether a Meta ad account can run ads right now, with a fix link for each problem.  ### What is checked  - the account status - the payment method - the account spending limit - the Facebook Page and its Instagram account - the Page&#39;s Lead Ads terms - the newest pixel event - the WhatsApp number linked to the Page - the last refusal Meta gave a create or boost for a reason only the account owner can fix (&#x60;last_refusal&#x60;, see below)  Each check reads on its own: one this connection cannot see comes back &#x60;unknown&#x60; instead of failing the request.  ### Remembered refusals  Meta cannot be asked about a code 31 security check up front. So &#x60;last_refusal&#x60; reports the last refusal of this kind that a create or boost met:  - a code 31 security check or a temporary block, remembered for the connection (&#x60;accountId&#x60;) - a payment method, the non-discrimination policy or a disabled account, remembered for the ad account  It stays until a later create succeeds, or for 7 days (1 day for a temporary block).  ### Reading the result  - &#x60;ready&#x60; is &#x60;false&#x60; when a create or boost would be refused. &#x60;blockers&#x60; lists why, each with the &#x60;code&#x60; a refused create returns (&#x60;ad_account_unusable&#x60;, &#x60;ad_account_payment_required&#x60;, &#x60;linked_account_required&#x60;, &#x60;meta_security_check_required&#x60;, &#x60;ad_account_policy_not_accepted&#x60;, ...), a &#x60;hint&#x60; and a &#x60;fix&#x60; link. - &#x60;status&#x60; is &#x60;blocked&#x60; when any check is &#x60;error&#x60;, &#x60;attention&#x60; when one is &#x60;warning&#x60;, else &#x60;ok&#x60;. It also counts problems that stop delivery but not a create, such as a reached spending limit, so &#x60;status&#x60; can be &#x60;blocked&#x60; while &#x60;ready&#x60; is &#x60;true&#x60;. - A check that is not &#x60;ok&#x60; carries the &#x60;code&#x60; of the create refusal it explains, when there is one: &#x60;lead_terms&#x60; (&#x60;missing&#x60;) carries &#x60;lead_ads_terms_not_accepted&#x60;, which only lead ads hit. - &#x60;missing&#x60; marks an optional asset that is not set up (a pixel): only the ads that need it are affected. - &#x60;whatsapp&#x60; is &#x60;ok&#x60; with the number when Meta returns it, else &#x60;unknown&#x60;: Meta does not share a Page&#39;s WhatsApp number with every app, so an empty field is not proof that no number is linked. - An unsettled balance (&#x60;account_status&#x60; 3) is a &#x60;warning&#x60;: Meta still accepts creates on it while a payment method is set. - A &#x60;fix.url&#x60; is either a Meta page or a Zernio dashboard path (starting with &#x60;/&#x60;).  ### validateOnly  &#x60;POST /v1/ads/create&#x60; and &#x60;POST /v1/ads/boost&#x60; with &#x60;validateOnly: true&#x60; run the account status and payment checks first. A blocked account answers the same &#x60;code&#x60; with &#x60;details.hint&#x60; and &#x60;details.fix&#x60;, without a Meta dry run (Meta counts dry runs as ad writes).  They read the account state cached for up to 5 minutes. This endpoint always reads it fresh and refreshes that cache. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "act_123"; // String | Meta ad account id (act_<n>).
        try {
            GetAdAccountHealth200Response result = apiInstance.getAdAccountHealth(accountId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdAccountHealth");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |

### Return type

[**GetAdAccountHealth200Response**](GetAdAccountHealth200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Account checks |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## getAdAccountHealthWithHttpInfo

> ApiResponse<GetAdAccountHealth200Response> getAdAccountHealth getAdAccountHealthWithHttpInfo(accountId, adAccountId)

Check an ad account before creating ads

Checks whether a Meta ad account can run ads right now, with a fix link for each problem.  ### What is checked  - the account status - the payment method - the account spending limit - the Facebook Page and its Instagram account - the Page&#39;s Lead Ads terms - the newest pixel event - the WhatsApp number linked to the Page - the last refusal Meta gave a create or boost for a reason only the account owner can fix (&#x60;last_refusal&#x60;, see below)  Each check reads on its own: one this connection cannot see comes back &#x60;unknown&#x60; instead of failing the request.  ### Remembered refusals  Meta cannot be asked about a code 31 security check up front. So &#x60;last_refusal&#x60; reports the last refusal of this kind that a create or boost met:  - a code 31 security check or a temporary block, remembered for the connection (&#x60;accountId&#x60;) - a payment method, the non-discrimination policy or a disabled account, remembered for the ad account  It stays until a later create succeeds, or for 7 days (1 day for a temporary block).  ### Reading the result  - &#x60;ready&#x60; is &#x60;false&#x60; when a create or boost would be refused. &#x60;blockers&#x60; lists why, each with the &#x60;code&#x60; a refused create returns (&#x60;ad_account_unusable&#x60;, &#x60;ad_account_payment_required&#x60;, &#x60;linked_account_required&#x60;, &#x60;meta_security_check_required&#x60;, &#x60;ad_account_policy_not_accepted&#x60;, ...), a &#x60;hint&#x60; and a &#x60;fix&#x60; link. - &#x60;status&#x60; is &#x60;blocked&#x60; when any check is &#x60;error&#x60;, &#x60;attention&#x60; when one is &#x60;warning&#x60;, else &#x60;ok&#x60;. It also counts problems that stop delivery but not a create, such as a reached spending limit, so &#x60;status&#x60; can be &#x60;blocked&#x60; while &#x60;ready&#x60; is &#x60;true&#x60;. - A check that is not &#x60;ok&#x60; carries the &#x60;code&#x60; of the create refusal it explains, when there is one: &#x60;lead_terms&#x60; (&#x60;missing&#x60;) carries &#x60;lead_ads_terms_not_accepted&#x60;, which only lead ads hit. - &#x60;missing&#x60; marks an optional asset that is not set up (a pixel): only the ads that need it are affected. - &#x60;whatsapp&#x60; is &#x60;ok&#x60; with the number when Meta returns it, else &#x60;unknown&#x60;: Meta does not share a Page&#39;s WhatsApp number with every app, so an empty field is not proof that no number is linked. - An unsettled balance (&#x60;account_status&#x60; 3) is a &#x60;warning&#x60;: Meta still accepts creates on it while a payment method is set. - A &#x60;fix.url&#x60; is either a Meta page or a Zernio dashboard path (starting with &#x60;/&#x60;).  ### validateOnly  &#x60;POST /v1/ads/create&#x60; and &#x60;POST /v1/ads/boost&#x60; with &#x60;validateOnly: true&#x60; run the account status and payment checks first. A blocked account answers the same &#x60;code&#x60; with &#x60;details.hint&#x60; and &#x60;details.fix&#x60;, without a Meta dry run (Meta counts dry runs as ad writes).  They read the account state cached for up to 5 minutes. This endpoint always reads it fresh and refreshes that cache. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "act_123"; // String | Meta ad account id (act_<n>).
        try {
            ApiResponse<GetAdAccountHealth200Response> response = apiInstance.getAdAccountHealthWithHttpInfo(accountId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdAccountHealth");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |

### Return type

ApiResponse<[**GetAdAccountHealth200Response**](GetAdAccountHealth200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Account checks |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## getAdAccountHierarchy

> GetAdAccountHierarchy200Response getAdAccountHierarchy(accountId, adAccountId, customerId)

Get manager account hierarchy

Shows the Google Ads manager (MCC) and client account tree for a connection, including pending invitations and link status.  ### How the tree is built  It starts from every customer the Google user behind the connection can access directly and walks each tree to any depth with &#x60;customer_client&#x60;. It then reads each manager&#39;s own client links, so every client carries its direct parent, the &#x60;managerLinkId&#x60; and the link status.  - Invitations a manager sent that the client has not accepted yet appear as clients with &#x60;linkStatus: PENDING&#x60; (Google returns no name or currency for them). - Refused, canceled and ended links are history and are omitted. - A directly accessible account that is also nested in another tree appears only once, inside that tree.  ### Response fields  - &#x60;managerLinks&#x60; (on a root): the managers linked to that account, including invitations it can still accept with PATCH /v1/ads/accounts/manager-links. - &#x60;directCustomers&#x60;: every account the Google user accesses directly (the ones this connection can accept or decline invitations for) with their pending invitations, including accounts that are also nested in a tree. - &#x60;unavailable&#x60;: customers Google refuses to read (for example a cancelled account), with Google&#39;s reason, instead of failing the call. - &#x60;truncated&#x60;: true when more exist than the limit. Up to 50 roots and 50 managers per root are read. - &#x60;cachedAt&#x60; and &#x60;stale&#x60;: the response is cached for 10 minutes per connection.  When the connection is scoped to specific ad accounts, client accounts outside that scope are hidden (managers stay visible). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Only return the tree rooted at this customer id (digits only). It must be an account the Google user accesses directly. Omit to list every tree.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for consistency with the other Google Ads account endpoints.
        try {
            GetAdAccountHierarchy200Response result = apiInstance.getAdAccountHierarchy(accountId, adAccountId, customerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdAccountHierarchy");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Only return the tree rooted at this customer id (digits only). It must be an account the Google user accesses directly. Omit to list every tree. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for consistency with the other Google Ads account endpoints. | [optional] |

### Return type

[**GetAdAccountHierarchy200Response**](GetAdAccountHierarchy200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Manager and client hierarchy |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## getAdAccountHierarchyWithHttpInfo

> ApiResponse<GetAdAccountHierarchy200Response> getAdAccountHierarchy getAdAccountHierarchyWithHttpInfo(accountId, adAccountId, customerId)

Get manager account hierarchy

Shows the Google Ads manager (MCC) and client account tree for a connection, including pending invitations and link status.  ### How the tree is built  It starts from every customer the Google user behind the connection can access directly and walks each tree to any depth with &#x60;customer_client&#x60;. It then reads each manager&#39;s own client links, so every client carries its direct parent, the &#x60;managerLinkId&#x60; and the link status.  - Invitations a manager sent that the client has not accepted yet appear as clients with &#x60;linkStatus: PENDING&#x60; (Google returns no name or currency for them). - Refused, canceled and ended links are history and are omitted. - A directly accessible account that is also nested in another tree appears only once, inside that tree.  ### Response fields  - &#x60;managerLinks&#x60; (on a root): the managers linked to that account, including invitations it can still accept with PATCH /v1/ads/accounts/manager-links. - &#x60;directCustomers&#x60;: every account the Google user accesses directly (the ones this connection can accept or decline invitations for) with their pending invitations, including accounts that are also nested in a tree. - &#x60;unavailable&#x60;: customers Google refuses to read (for example a cancelled account), with Google&#39;s reason, instead of failing the call. - &#x60;truncated&#x60;: true when more exist than the limit. Up to 50 roots and 50 managers per root are read. - &#x60;cachedAt&#x60; and &#x60;stale&#x60;: the response is cached for 10 minutes per connection.  When the connection is scoped to specific ad accounts, client accounts outside that scope are hidden (managers stay visible). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Only return the tree rooted at this customer id (digits only). It must be an account the Google user accesses directly. Omit to list every tree.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for consistency with the other Google Ads account endpoints.
        try {
            ApiResponse<GetAdAccountHierarchy200Response> response = apiInstance.getAdAccountHierarchyWithHttpInfo(accountId, adAccountId, customerId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdAccountHierarchy");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Only return the tree rooted at this customer id (digits only). It must be an account the Google user accesses directly. Omit to list every tree. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for consistency with the other Google Ads account endpoints. | [optional] |

### Return type

ApiResponse<[**GetAdAccountHierarchy200Response**](GetAdAccountHierarchy200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Manager and client hierarchy |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## getAdAccountLiveEntities

> GetAdAccountLiveEntities200Response getAdAccountLiveEntities(accountId, adAccountId, status, level, limit, after)

Read an ad account&#39;s campaigns and ad sets live

Reads an ad account&#39;s campaigns and ad sets straight from Meta, TikTok or Pinterest, so checks like budget limits see current values.  It reads one Meta ad account, TikTok advertiser or Pinterest ad account **live from the platform**, so it is cheap enough to run before every write. For example, a per-ad-account spend ceiling that must see the current daily / lifetime budget rather than the synced copy.  - Meta: a single Graph call per request (the account&#39;s &#x60;/campaigns&#x60; and &#x60;/adsets&#x60; edges, filtered by &#x60;effective_status&#x60;). - TikTok: one &#x60;campaign/get&#x60; and one &#x60;adgroup/get&#x60; page (TikTok ad groups are returned as &#x60;adSets&#x60;). - Pinterest: one page of the ad account&#39;s &#x60;/campaigns&#x60; and &#x60;/ad_groups&#x60; (Pinterest ad groups are returned as &#x60;adSets&#x60;), plus the ad account for its currency.  Other platforms answer 501 rather than serving synced data.  ### Live vs synced  GET /v1/ads/campaigns and GET /v1/ads/ad-sets serve Zernio&#39;s synced store, refreshed by background sync (typically 15 to 60 minutes behind Meta). Their &#x60;live&#x3D;true&#x60; re-reads only the on/off switches of at most 20 objects.  This endpoint returns what Meta reports at &#x60;readAt&#x60;, for every matching campaign and ad set, and stores nothing.  ### Budgets  Budgets and bid amounts are in whole units of &#x60;currency&#x60;, the same units as the synced rows (Meta&#39;s minor units and Pinterest&#39;s micro-currency units are converted; TikTok already reports whole units).  A campaign with a campaign budget (Meta Advantage+ campaign budget, TikTok or Pinterest campaign budget optimization) carries &#x60;budget&#x60;; otherwise each ad set carries its own.  ### Paging  Each level returns at most &#x60;limit&#x60; rows. When more match, &#x60;paging.&lt;level&gt;.after&#x60; is a cursor: pass it back as &#x60;after&#x60; together with &#x60;level&#x60; to read the next page of that level only.  TikTok pages by number, so a TikTok cursor must be sent with the same &#x60;limit&#x60; that produced it (another &#x60;limit&#x60; is a 400).  Pinterest returns at most 250 rows per page, so a &#x60;limit&#x60; above 250 returns 250 and a cursor for the rest.  ### TikTok specifics  &#x60;status&#x60; maps to TikTok&#39;s &#x60;primary_status&#x60; filter, which takes one value:  - ACTIVE &#x3D; delivering (&#x60;STATUS_DELIVERY_OK&#x60;) - PAUSED &#x3D; switched off (&#x60;STATUS_DISABLE&#x60;) - DELETED &#x3D; &#x60;STATUS_DELETE&#x60; - omitted &#x3D; every status except deleted (&#x60;STATUS_NOT_DELETE&#x60;, which includes enabled entities that are not delivering, such as an ad group in review)  Several values, or IN_PROCESS, WITH_ISSUES, CAMPAIGN_PAUSED and ARCHIVED, are a 400.  Response fields on TikTok:  - &#x60;budgetRemaining&#x60; and &#x60;spendCap&#x60; are always null (TikTok reports neither). - Campaign &#x60;bidStrategy&#x60; is null (TikTok bids per ad group). - Ad set &#x60;bidStrategy&#x60; is normalized to the Meta vocabulary like GET /v1/ads. - &#x60;promotedObject&#x60; is &#x60;{ pixelId, customEventType, applicationId, customConversionId }&#x60; (the keys TikTok has set, as POST /v1/ads/create takes them). - &#x60;targeting&#x60; holds TikTok&#39;s targeting fields verbatim.  ### Pinterest specifics  &#x60;status&#x60; maps to Pinterest&#39;s &#x60;entity_statuses&#x60; filter: ACTIVE, PAUSED and ARCHIVED, several allowed. Omitted, it reads ACTIVE and PAUSED. IN_PROCESS, WITH_ISSUES, CAMPAIGN_PAUSED and DELETED are a 400.  Response fields on Pinterest:  - &#x60;platformCampaignStatus&#x60; / &#x60;platformAdSetStatus&#x60; are Pinterest&#39;s &#x60;summary_status&#x60; (RUNNING, PAUSED, NOT_STARTED, COMPLETED, ADVERTISER_DISABLED, ARCHIVED...); &#x60;configuredStatus&#x60; is its &#x60;status&#x60; (ACTIVE, PAUSED, ARCHIVED). - &#x60;status&#x60; (Zernio) follows &#x60;summary_status&#x60; when the entity no longer delivers: COMPLETED &#x3D; completed, ADVERTISER_DISABLED &#x3D; paused, ARCHIVED &#x3D; cancelled; otherwise it follows &#x60;configuredStatus&#x60;. - Campaign &#x60;budget&#x60; is set only under campaign budget optimization (&#x60;daily_spend_cap&#x60;, else &#x60;lifetime_spend_cap&#x60;). Without it, that cap is a spending limit returned as &#x60;spendCap&#x60;, and each ad set carries its own &#x60;budget&#x60; (&#x60;budget_in_micro_currency&#x60; with &#x60;budget_type&#x60;). - Campaign &#x60;schedule&#x60; holds the campaign&#39;s own start and end dates. - &#x60;budgetRemaining&#x60;, campaign &#x60;bidStrategy&#x60; and &#x60;promotedObject&#x60; are always null. - Ad set &#x60;bidStrategy&#x60; is &#x60;bid_strategy_type&#x60; normalized to the Meta vocabulary (AUTOMATIC_BID &#x3D; LOWEST_COST_WITHOUT_CAP, MAX_BID &#x3D; LOWEST_COST_WITH_BID_CAP, TARGET_AVG &#x3D; COST_CAP); &#x60;optimizationGoal&#x60; is the conversion event the ad group optimizes for; &#x60;targeting&#x60; is &#x60;targeting_spec&#x60; verbatim.  ### Errors  A failed platform read is an error, never an empty list: 401 &#x60;reconnect_required&#x60; when the platform rejects the connection&#39;s token, 429 on its rate limit, and &#x60;platform_api_error&#x60; with the platform&#39;s own message and payload otherwise (its 4xx status, or 502). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the platform token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>), TikTok advertiser id (digits) or Pinterest ad account id (digits).
        String status = "ACTIVE"; // String | Comma-separated Meta `effective_status` values to keep: ACTIVE, PAUSED, IN_PROCESS, WITH_ISSUES, DELETED, ARCHIVED, and CAMPAIGN_PAUSED (ad sets only; the campaigns level ignores it). Defaults to every status except DELETED and ARCHIVED. An unknown value is a 400.  TikTok takes a single value: ACTIVE, PAUSED or DELETED. Pinterest takes ACTIVE, PAUSED and ARCHIVED (see the description).
        String level = "campaign"; // String | Read only one level. Required with `after`. Both levels are read when omitted.
        Integer limit = 200; // Integer | Maximum rows per level in this response.
        String after = "after_example"; // String | Cursor from `paging.campaigns.after` or `paging.adSets.after` of a previous response. Requires `level` (and on TikTok the same `limit`).
        try {
            GetAdAccountLiveEntities200Response result = apiInstance.getAdAccountLiveEntities(accountId, adAccountId, status, level, limit, after);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdAccountLiveEntities");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the platform token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;), TikTok advertiser id (digits) or Pinterest ad account id (digits). | |
| **status** | **String**| Comma-separated Meta &#x60;effective_status&#x60; values to keep: ACTIVE, PAUSED, IN_PROCESS, WITH_ISSUES, DELETED, ARCHIVED, and CAMPAIGN_PAUSED (ad sets only; the campaigns level ignores it). Defaults to every status except DELETED and ARCHIVED. An unknown value is a 400.  TikTok takes a single value: ACTIVE, PAUSED or DELETED. Pinterest takes ACTIVE, PAUSED and ARCHIVED (see the description). | [optional] |
| **level** | **String**| Read only one level. Required with &#x60;after&#x60;. Both levels are read when omitted. | [optional] [enum: campaign, adSet] |
| **limit** | **Integer**| Maximum rows per level in this response. | [optional] [default to 200] |
| **after** | **String**| Cursor from &#x60;paging.campaigns.after&#x60; or &#x60;paging.adSets.after&#x60; of a previous response. Requires &#x60;level&#x60; (and on TikTok the same &#x60;limit&#x60;). | [optional] |

### Return type

[**GetAdAccountLiveEntities200Response**](GetAdAccountLiveEntities200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Live campaigns and ad sets |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans). |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Platform rate limit reached; retry later (after the indicated delay on Meta). |  -  |
| **501** | The platform has no bulk live read (Meta, TikTok and Pinterest today). Use the synced GET /v1/ads/campaigns and GET /v1/ads/ad-sets there. |  -  |
| **502** | The platform did not return the ad account or its currency (for example a deleted ad account). |  -  |

## getAdAccountLiveEntitiesWithHttpInfo

> ApiResponse<GetAdAccountLiveEntities200Response> getAdAccountLiveEntities getAdAccountLiveEntitiesWithHttpInfo(accountId, adAccountId, status, level, limit, after)

Read an ad account&#39;s campaigns and ad sets live

Reads an ad account&#39;s campaigns and ad sets straight from Meta, TikTok or Pinterest, so checks like budget limits see current values.  It reads one Meta ad account, TikTok advertiser or Pinterest ad account **live from the platform**, so it is cheap enough to run before every write. For example, a per-ad-account spend ceiling that must see the current daily / lifetime budget rather than the synced copy.  - Meta: a single Graph call per request (the account&#39;s &#x60;/campaigns&#x60; and &#x60;/adsets&#x60; edges, filtered by &#x60;effective_status&#x60;). - TikTok: one &#x60;campaign/get&#x60; and one &#x60;adgroup/get&#x60; page (TikTok ad groups are returned as &#x60;adSets&#x60;). - Pinterest: one page of the ad account&#39;s &#x60;/campaigns&#x60; and &#x60;/ad_groups&#x60; (Pinterest ad groups are returned as &#x60;adSets&#x60;), plus the ad account for its currency.  Other platforms answer 501 rather than serving synced data.  ### Live vs synced  GET /v1/ads/campaigns and GET /v1/ads/ad-sets serve Zernio&#39;s synced store, refreshed by background sync (typically 15 to 60 minutes behind Meta). Their &#x60;live&#x3D;true&#x60; re-reads only the on/off switches of at most 20 objects.  This endpoint returns what Meta reports at &#x60;readAt&#x60;, for every matching campaign and ad set, and stores nothing.  ### Budgets  Budgets and bid amounts are in whole units of &#x60;currency&#x60;, the same units as the synced rows (Meta&#39;s minor units and Pinterest&#39;s micro-currency units are converted; TikTok already reports whole units).  A campaign with a campaign budget (Meta Advantage+ campaign budget, TikTok or Pinterest campaign budget optimization) carries &#x60;budget&#x60;; otherwise each ad set carries its own.  ### Paging  Each level returns at most &#x60;limit&#x60; rows. When more match, &#x60;paging.&lt;level&gt;.after&#x60; is a cursor: pass it back as &#x60;after&#x60; together with &#x60;level&#x60; to read the next page of that level only.  TikTok pages by number, so a TikTok cursor must be sent with the same &#x60;limit&#x60; that produced it (another &#x60;limit&#x60; is a 400).  Pinterest returns at most 250 rows per page, so a &#x60;limit&#x60; above 250 returns 250 and a cursor for the rest.  ### TikTok specifics  &#x60;status&#x60; maps to TikTok&#39;s &#x60;primary_status&#x60; filter, which takes one value:  - ACTIVE &#x3D; delivering (&#x60;STATUS_DELIVERY_OK&#x60;) - PAUSED &#x3D; switched off (&#x60;STATUS_DISABLE&#x60;) - DELETED &#x3D; &#x60;STATUS_DELETE&#x60; - omitted &#x3D; every status except deleted (&#x60;STATUS_NOT_DELETE&#x60;, which includes enabled entities that are not delivering, such as an ad group in review)  Several values, or IN_PROCESS, WITH_ISSUES, CAMPAIGN_PAUSED and ARCHIVED, are a 400.  Response fields on TikTok:  - &#x60;budgetRemaining&#x60; and &#x60;spendCap&#x60; are always null (TikTok reports neither). - Campaign &#x60;bidStrategy&#x60; is null (TikTok bids per ad group). - Ad set &#x60;bidStrategy&#x60; is normalized to the Meta vocabulary like GET /v1/ads. - &#x60;promotedObject&#x60; is &#x60;{ pixelId, customEventType, applicationId, customConversionId }&#x60; (the keys TikTok has set, as POST /v1/ads/create takes them). - &#x60;targeting&#x60; holds TikTok&#39;s targeting fields verbatim.  ### Pinterest specifics  &#x60;status&#x60; maps to Pinterest&#39;s &#x60;entity_statuses&#x60; filter: ACTIVE, PAUSED and ARCHIVED, several allowed. Omitted, it reads ACTIVE and PAUSED. IN_PROCESS, WITH_ISSUES, CAMPAIGN_PAUSED and DELETED are a 400.  Response fields on Pinterest:  - &#x60;platformCampaignStatus&#x60; / &#x60;platformAdSetStatus&#x60; are Pinterest&#39;s &#x60;summary_status&#x60; (RUNNING, PAUSED, NOT_STARTED, COMPLETED, ADVERTISER_DISABLED, ARCHIVED...); &#x60;configuredStatus&#x60; is its &#x60;status&#x60; (ACTIVE, PAUSED, ARCHIVED). - &#x60;status&#x60; (Zernio) follows &#x60;summary_status&#x60; when the entity no longer delivers: COMPLETED &#x3D; completed, ADVERTISER_DISABLED &#x3D; paused, ARCHIVED &#x3D; cancelled; otherwise it follows &#x60;configuredStatus&#x60;. - Campaign &#x60;budget&#x60; is set only under campaign budget optimization (&#x60;daily_spend_cap&#x60;, else &#x60;lifetime_spend_cap&#x60;). Without it, that cap is a spending limit returned as &#x60;spendCap&#x60;, and each ad set carries its own &#x60;budget&#x60; (&#x60;budget_in_micro_currency&#x60; with &#x60;budget_type&#x60;). - Campaign &#x60;schedule&#x60; holds the campaign&#39;s own start and end dates. - &#x60;budgetRemaining&#x60;, campaign &#x60;bidStrategy&#x60; and &#x60;promotedObject&#x60; are always null. - Ad set &#x60;bidStrategy&#x60; is &#x60;bid_strategy_type&#x60; normalized to the Meta vocabulary (AUTOMATIC_BID &#x3D; LOWEST_COST_WITHOUT_CAP, MAX_BID &#x3D; LOWEST_COST_WITH_BID_CAP, TARGET_AVG &#x3D; COST_CAP); &#x60;optimizationGoal&#x60; is the conversion event the ad group optimizes for; &#x60;targeting&#x60; is &#x60;targeting_spec&#x60; verbatim.  ### Errors  A failed platform read is an error, never an empty list: 401 &#x60;reconnect_required&#x60; when the platform rejects the connection&#39;s token, 429 on its rate limit, and &#x60;platform_api_error&#x60; with the platform&#39;s own message and payload otherwise (its 4xx status, or 502). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the platform token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>), TikTok advertiser id (digits) or Pinterest ad account id (digits).
        String status = "ACTIVE"; // String | Comma-separated Meta `effective_status` values to keep: ACTIVE, PAUSED, IN_PROCESS, WITH_ISSUES, DELETED, ARCHIVED, and CAMPAIGN_PAUSED (ad sets only; the campaigns level ignores it). Defaults to every status except DELETED and ARCHIVED. An unknown value is a 400.  TikTok takes a single value: ACTIVE, PAUSED or DELETED. Pinterest takes ACTIVE, PAUSED and ARCHIVED (see the description).
        String level = "campaign"; // String | Read only one level. Required with `after`. Both levels are read when omitted.
        Integer limit = 200; // Integer | Maximum rows per level in this response.
        String after = "after_example"; // String | Cursor from `paging.campaigns.after` or `paging.adSets.after` of a previous response. Requires `level` (and on TikTok the same `limit`).
        try {
            ApiResponse<GetAdAccountLiveEntities200Response> response = apiInstance.getAdAccountLiveEntitiesWithHttpInfo(accountId, adAccountId, status, level, limit, after);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdAccountLiveEntities");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the platform token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;), TikTok advertiser id (digits) or Pinterest ad account id (digits). | |
| **status** | **String**| Comma-separated Meta &#x60;effective_status&#x60; values to keep: ACTIVE, PAUSED, IN_PROCESS, WITH_ISSUES, DELETED, ARCHIVED, and CAMPAIGN_PAUSED (ad sets only; the campaigns level ignores it). Defaults to every status except DELETED and ARCHIVED. An unknown value is a 400.  TikTok takes a single value: ACTIVE, PAUSED or DELETED. Pinterest takes ACTIVE, PAUSED and ARCHIVED (see the description). | [optional] |
| **level** | **String**| Read only one level. Required with &#x60;after&#x60;. Both levels are read when omitted. | [optional] [enum: campaign, adSet] |
| **limit** | **Integer**| Maximum rows per level in this response. | [optional] [default to 200] |
| **after** | **String**| Cursor from &#x60;paging.campaigns.after&#x60; or &#x60;paging.adSets.after&#x60; of a previous response. Requires &#x60;level&#x60; (and on TikTok the same &#x60;limit&#x60;). | [optional] |

### Return type

ApiResponse<[**GetAdAccountLiveEntities200Response**](GetAdAccountLiveEntities200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Live campaigns and ad sets |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans). |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Platform rate limit reached; retry later (after the indicated delay on Meta). |  -  |
| **501** | The platform has no bulk live read (Meta, TikTok and Pinterest today). Use the synced GET /v1/ads/campaigns and GET /v1/ads/ad-sets there. |  -  |
| **502** | The platform did not return the ad account or its currency (for example a deleted ad account). |  -  |


## getAdComments

> GetAdComments200Response getAdComments(adId, placement, limit, since, until, cursor)

List comments on an ad

Lists the comments on an ad&#39;s post, including dark posts that never ran organically, so you can moderate ad engagement.  Useful for moderating or analyzing engagement on dark posts (ad creatives that never went live organically). The regular GET /v1/inbox/comments/{postId} endpoint cannot serve these because dark posts are not in Zernio&#39;s post database.  Requires the Ads add-on. Response shape matches GET /v1/inbox/comments/{postId}.  ### Ad identifiers  The &#x60;{adId}&#x60; path segment accepts any identifier dialect Zernio indexes for the ad, so the caller doesn&#39;t need a translation step:  - Zernio internal &#x60;_id&#x60; (24-char hex) - The numeric &#x60;platformAdId&#x60; (the value shipped in &#x60;comment.received&#x60; webhooks as &#x60;comment.ad.id&#x60;) - The creative&#39;s &#x60;effective_object_story_id&#x60; / &#x60;effective_instagram_media_id&#x60;  ### Meta (Facebook and Instagram)  An ad that runs on both Facebook feed and Instagram feed has two separate underlying posts with separate comment threads (the creative&#39;s effective_object_story_id and effective_instagram_media_id).  Use the &#x60;placement&#x60; query param to pick one. With no param the Instagram side is returned when it exists, otherwise Facebook. The identifiers are read from the ad record (persisted during sync) with a Marketing-API fallback for ads that predate the field.  #### Placement variants  Comments can land on extra posts Meta creates for placement variants, which the creative does not report. These are read too, merged newest first:  - Instagram: every media a &#x60;comment.received&#x60; for this ad arrived on. - Facebook: every dark post matched to this ad by its copy.  With more than one post, &#x60;pagination.cursor&#x60; is a Zernio cursor covering all of them: pass it back unchanged.  #### Instagram account requirement  For Instagram-placed comments, the Instagram account that runs the ad must be connected to Zernio, because those comments are read through that account&#39;s token.  If no connected Instagram account on the profile can read the ad&#39;s media, the call returns ads_connection_required. The Facebook side, if any, is still readable via ?placement&#x3D;facebook.  ### TikTok  TikTok uses the connected TikTok Ads advertiser token and supports both paid video ads and Spark Ads. &#x60;placement&#x60; is Meta-only and returns a 400 for TikTok.  #### Date window and pagination  &#x60;since&#x60; and &#x60;until&#x60; select a date window of at most 30 days; the default is the last 30 days.  TikTok searches by ad group, so Zernio filters each page to this ad. A page can be empty while &#x60;pagination.hasMore&#x60; is true. Reuse &#x60;pagination.cursor&#x60; with the same &#x60;limit&#x60;; the cursor retains the date window.  For Smart+ ads TikTok does not report which ad a comment came from, so Zernio matches by the ad&#39;s video item. A Smart+ ad without a video item ID returns every Smart+ comment of its ad group.  #### Lookups  Listing needs no identity or video item ID. &#x60;meta.tiktokItemId: null&#x60; does not prevent listing.  When the ad group is stored, each page makes one comment-list call and no ad-detail lookup, including for external ads that TikTok no longer returns from ad details. If the ad group is missing, Zernio fetches ad details:  - 404 ad_not_found: details are unavailable - 400 ad_not_commentable: no ad group  #### Replies and moderation flags  TikTok returns replies as separate comments with &#x60;parentId&#x60;; nested reply fetching is not supported.  - &#x60;canReply&#x60;: requires a first-level comment, comment-management permission, a video item ID and a supported TT_USER or CUSTOMIZED_USER identity. - &#x60;canDelete&#x60;: requires TikTok&#39;s own-comment deletion capability, a video item ID and a supported identity. - &#x60;canHide&#x60;: true, because visibility changes need only advertiser and comment IDs. - &#x60;canLike&#x60;: false.  &#x60;canReply&#x60; and &#x60;canDelete&#x60; are both false when identity or item is unknown. Listing uses stored and comment-specific fields without fetching identity. A direct reply or delete request can lazily resolve missing fields and succeed even after a false flag.  Use the ad comment reply, hide and delete operations below to moderate TikTok comments.  ### LinkedIn  Comments are read from the post the ad promotes (the creative&#39;s post URN, stored during sync), through a connected LinkedIn account: the Company Page behind any of your team&#39;s ads connections to the ad account first, then a connected personal profile.  Each comment&#39;s &#x60;from&#x60; carries the commenter&#39;s &#x60;name&#x60;, &#x60;headline&#x60; and &#x60;profileUrl&#x60;.  - 400 &#x60;ad_not_commentable&#x60;: LinkedIn did not return the ad&#39;s post (common on paused or older ads). - 422 &#x60;linked_account_required&#x60;: no connected LinkedIn account stands behind the ads connection. - 403 &#x60;ad_not_commentable&#x60;: no connected account can read the post. A Company Page reads its own posts only, so a Thought Leader ad (a post written by a person) needs that person&#39;s LinkedIn profile connected.  &#x60;meta.postUrn&#x60; and &#x60;meta.linkedinAccountId&#x60; can be passed to /v1/inbox/comments/{postId} to reply or delete. &#x60;placement&#x60;, &#x60;since&#x60; and &#x60;until&#x60; do not apply.  ### Other platforms  Other platforms return feature_not_available. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String adId = "adId_example"; // String | Internal Zernio ad ID or indexed platform ad/post ID.
        String placement = "facebook"; // String | Which side of the ad to return comments for. Omit to default to the Instagram side when present, else Facebook. Returns ad_not_commentable if the ad has no such placement.
        Integer limit = 25; // Integer | 
        LocalDate since = LocalDate.now(); // LocalDate | TikTok-only start date. Defaults to 30 days before until. Maximum window is 30 days.
        LocalDate until = LocalDate.now(); // LocalDate | TikTok-only end date. Defaults to today in UTC.
        String cursor = "cursor_example"; // String | Pagination cursor from a previous response.
        try {
            GetAdComments200Response result = apiInstance.getAdComments(adId, placement, limit, since, until, cursor);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdComments");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **adId** | **String**| Internal Zernio ad ID or indexed platform ad/post ID. | |
| **placement** | **String**| Which side of the ad to return comments for. Omit to default to the Instagram side when present, else Facebook. Returns ad_not_commentable if the ad has no such placement. | [optional] [enum: facebook, instagram] |
| **limit** | **Integer**|  | [optional] [default to 25] |
| **since** | **LocalDate**| TikTok-only start date. Defaults to 30 days before until. Maximum window is 30 days. | [optional] |
| **until** | **LocalDate**| TikTok-only end date. Defaults to today in UTC. | [optional] |
| **cursor** | **String**| Pagination cursor from a previous response. | [optional] |

### Return type

[**GetAdComments200Response**](GetAdComments200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Comments on the ad. |  -  |
| **400** | Invalid ad ID format, or the ad&#39;s creative format does not expose a commentable underlying post (code ad_not_commentable).  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (legacy plans need the Ads add-on; included by default on usage-based plans), or ad platform is not Meta, TikTok or LinkedIn (code feature_not_available), or no connected LinkedIn account can read the post a LinkedIn ad promotes (code ad_not_commentable).  |  -  |
| **404** | Resource not found |  -  |
| **422** | Ads account token unavailable, or (for Instagram-placed ads) no connected Instagram account on the profile can read the ad&#39;s media (code ads_connection_required), or (for LinkedIn ads) no connected LinkedIn account stands behind the ads connection (code linked_account_required).  |  -  |

## getAdCommentsWithHttpInfo

> ApiResponse<GetAdComments200Response> getAdComments getAdCommentsWithHttpInfo(adId, placement, limit, since, until, cursor)

List comments on an ad

Lists the comments on an ad&#39;s post, including dark posts that never ran organically, so you can moderate ad engagement.  Useful for moderating or analyzing engagement on dark posts (ad creatives that never went live organically). The regular GET /v1/inbox/comments/{postId} endpoint cannot serve these because dark posts are not in Zernio&#39;s post database.  Requires the Ads add-on. Response shape matches GET /v1/inbox/comments/{postId}.  ### Ad identifiers  The &#x60;{adId}&#x60; path segment accepts any identifier dialect Zernio indexes for the ad, so the caller doesn&#39;t need a translation step:  - Zernio internal &#x60;_id&#x60; (24-char hex) - The numeric &#x60;platformAdId&#x60; (the value shipped in &#x60;comment.received&#x60; webhooks as &#x60;comment.ad.id&#x60;) - The creative&#39;s &#x60;effective_object_story_id&#x60; / &#x60;effective_instagram_media_id&#x60;  ### Meta (Facebook and Instagram)  An ad that runs on both Facebook feed and Instagram feed has two separate underlying posts with separate comment threads (the creative&#39;s effective_object_story_id and effective_instagram_media_id).  Use the &#x60;placement&#x60; query param to pick one. With no param the Instagram side is returned when it exists, otherwise Facebook. The identifiers are read from the ad record (persisted during sync) with a Marketing-API fallback for ads that predate the field.  #### Placement variants  Comments can land on extra posts Meta creates for placement variants, which the creative does not report. These are read too, merged newest first:  - Instagram: every media a &#x60;comment.received&#x60; for this ad arrived on. - Facebook: every dark post matched to this ad by its copy.  With more than one post, &#x60;pagination.cursor&#x60; is a Zernio cursor covering all of them: pass it back unchanged.  #### Instagram account requirement  For Instagram-placed comments, the Instagram account that runs the ad must be connected to Zernio, because those comments are read through that account&#39;s token.  If no connected Instagram account on the profile can read the ad&#39;s media, the call returns ads_connection_required. The Facebook side, if any, is still readable via ?placement&#x3D;facebook.  ### TikTok  TikTok uses the connected TikTok Ads advertiser token and supports both paid video ads and Spark Ads. &#x60;placement&#x60; is Meta-only and returns a 400 for TikTok.  #### Date window and pagination  &#x60;since&#x60; and &#x60;until&#x60; select a date window of at most 30 days; the default is the last 30 days.  TikTok searches by ad group, so Zernio filters each page to this ad. A page can be empty while &#x60;pagination.hasMore&#x60; is true. Reuse &#x60;pagination.cursor&#x60; with the same &#x60;limit&#x60;; the cursor retains the date window.  For Smart+ ads TikTok does not report which ad a comment came from, so Zernio matches by the ad&#39;s video item. A Smart+ ad without a video item ID returns every Smart+ comment of its ad group.  #### Lookups  Listing needs no identity or video item ID. &#x60;meta.tiktokItemId: null&#x60; does not prevent listing.  When the ad group is stored, each page makes one comment-list call and no ad-detail lookup, including for external ads that TikTok no longer returns from ad details. If the ad group is missing, Zernio fetches ad details:  - 404 ad_not_found: details are unavailable - 400 ad_not_commentable: no ad group  #### Replies and moderation flags  TikTok returns replies as separate comments with &#x60;parentId&#x60;; nested reply fetching is not supported.  - &#x60;canReply&#x60;: requires a first-level comment, comment-management permission, a video item ID and a supported TT_USER or CUSTOMIZED_USER identity. - &#x60;canDelete&#x60;: requires TikTok&#39;s own-comment deletion capability, a video item ID and a supported identity. - &#x60;canHide&#x60;: true, because visibility changes need only advertiser and comment IDs. - &#x60;canLike&#x60;: false.  &#x60;canReply&#x60; and &#x60;canDelete&#x60; are both false when identity or item is unknown. Listing uses stored and comment-specific fields without fetching identity. A direct reply or delete request can lazily resolve missing fields and succeed even after a false flag.  Use the ad comment reply, hide and delete operations below to moderate TikTok comments.  ### LinkedIn  Comments are read from the post the ad promotes (the creative&#39;s post URN, stored during sync), through a connected LinkedIn account: the Company Page behind any of your team&#39;s ads connections to the ad account first, then a connected personal profile.  Each comment&#39;s &#x60;from&#x60; carries the commenter&#39;s &#x60;name&#x60;, &#x60;headline&#x60; and &#x60;profileUrl&#x60;.  - 400 &#x60;ad_not_commentable&#x60;: LinkedIn did not return the ad&#39;s post (common on paused or older ads). - 422 &#x60;linked_account_required&#x60;: no connected LinkedIn account stands behind the ads connection. - 403 &#x60;ad_not_commentable&#x60;: no connected account can read the post. A Company Page reads its own posts only, so a Thought Leader ad (a post written by a person) needs that person&#39;s LinkedIn profile connected.  &#x60;meta.postUrn&#x60; and &#x60;meta.linkedinAccountId&#x60; can be passed to /v1/inbox/comments/{postId} to reply or delete. &#x60;placement&#x60;, &#x60;since&#x60; and &#x60;until&#x60; do not apply.  ### Other platforms  Other platforms return feature_not_available. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String adId = "adId_example"; // String | Internal Zernio ad ID or indexed platform ad/post ID.
        String placement = "facebook"; // String | Which side of the ad to return comments for. Omit to default to the Instagram side when present, else Facebook. Returns ad_not_commentable if the ad has no such placement.
        Integer limit = 25; // Integer | 
        LocalDate since = LocalDate.now(); // LocalDate | TikTok-only start date. Defaults to 30 days before until. Maximum window is 30 days.
        LocalDate until = LocalDate.now(); // LocalDate | TikTok-only end date. Defaults to today in UTC.
        String cursor = "cursor_example"; // String | Pagination cursor from a previous response.
        try {
            ApiResponse<GetAdComments200Response> response = apiInstance.getAdCommentsWithHttpInfo(adId, placement, limit, since, until, cursor);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdComments");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **adId** | **String**| Internal Zernio ad ID or indexed platform ad/post ID. | |
| **placement** | **String**| Which side of the ad to return comments for. Omit to default to the Instagram side when present, else Facebook. Returns ad_not_commentable if the ad has no such placement. | [optional] [enum: facebook, instagram] |
| **limit** | **Integer**|  | [optional] [default to 25] |
| **since** | **LocalDate**| TikTok-only start date. Defaults to 30 days before until. Maximum window is 30 days. | [optional] |
| **until** | **LocalDate**| TikTok-only end date. Defaults to today in UTC. | [optional] |
| **cursor** | **String**| Pagination cursor from a previous response. | [optional] |

### Return type

ApiResponse<[**GetAdComments200Response**](GetAdComments200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Comments on the ad. |  -  |
| **400** | Invalid ad ID format, or the ad&#39;s creative format does not expose a commentable underlying post (code ad_not_commentable).  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (legacy plans need the Ads add-on; included by default on usage-based plans), or ad platform is not Meta, TikTok or LinkedIn (code feature_not_available), or no connected LinkedIn account can read the post a LinkedIn ad promotes (code ad_not_commentable).  |  -  |
| **404** | Resource not found |  -  |
| **422** | Ads account token unavailable, or (for Instagram-placed ads) no connected Instagram account on the profile can read the ad&#39;s media (code ads_connection_required), or (for LinkedIn ads) no connected LinkedIn account stands behind the ads connection (code linked_account_required).  |  -  |


## getAdNegativeKeywordList

> GetAdNegativeKeywordList200Response getAdNegativeKeywordList(listId, accountId, adAccountId, customerId, platform)

Get a negative keyword list

Shows one shared Google Ads negative keyword list with all of its keywords.  Google Ads shared negative keyword lists (shared_set type NEGATIVE_KEYWORDS). Reads are cached for 10 minutes; quota exhaustion may return the last successful result for up to 7 days with stale&#x3D;true. Customer selection is limited to this connection and its account scope. Includes the keywords and their criterion ids. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String listId = "listId_example"; // String | 
        String accountId = "accountId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String customerId = "customerId_example"; // String | 
        String platform = "facebook"; // String | 
        try {
            GetAdNegativeKeywordList200Response result = apiInstance.getAdNegativeKeywordList(listId, accountId, adAccountId, customerId, platform);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdNegativeKeywordList");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **listId** | **String**|  | |
| **accountId** | **String**|  | |
| **adAccountId** | **String**|  | [optional] |
| **customerId** | **String**|  | [optional] |
| **platform** | **String**|  | [optional] [enum: facebook, instagram, tiktok, linkedin, pinterest, google, twitter, openai, reddit] |

### Return type

[**GetAdNegativeKeywordList200Response**](GetAdNegativeKeywordList200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful response. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access and permission to the selected account are required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | Ambiguous campaign or account selection. Use a profile-scoped key. A list still attached to a campaign may also be rejected by Google. The account may also be inactive or need reconnection (code ads_connection_required). Reconnect it and read GET /v1/accounts for its current ID before retrying. |  -  |
| **422** | Google Ads connection is missing or unavailable. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Available only on Google Ads. |  -  |

## getAdNegativeKeywordListWithHttpInfo

> ApiResponse<GetAdNegativeKeywordList200Response> getAdNegativeKeywordList getAdNegativeKeywordListWithHttpInfo(listId, accountId, adAccountId, customerId, platform)

Get a negative keyword list

Shows one shared Google Ads negative keyword list with all of its keywords.  Google Ads shared negative keyword lists (shared_set type NEGATIVE_KEYWORDS). Reads are cached for 10 minutes; quota exhaustion may return the last successful result for up to 7 days with stale&#x3D;true. Customer selection is limited to this connection and its account scope. Includes the keywords and their criterion ids. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String listId = "listId_example"; // String | 
        String accountId = "accountId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String customerId = "customerId_example"; // String | 
        String platform = "facebook"; // String | 
        try {
            ApiResponse<GetAdNegativeKeywordList200Response> response = apiInstance.getAdNegativeKeywordListWithHttpInfo(listId, accountId, adAccountId, customerId, platform);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdNegativeKeywordList");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **listId** | **String**|  | |
| **accountId** | **String**|  | |
| **adAccountId** | **String**|  | [optional] |
| **customerId** | **String**|  | [optional] |
| **platform** | **String**|  | [optional] [enum: facebook, instagram, tiktok, linkedin, pinterest, google, twitter, openai, reddit] |

### Return type

ApiResponse<[**GetAdNegativeKeywordList200Response**](GetAdNegativeKeywordList200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful response. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access and permission to the selected account are required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | Ambiguous campaign or account selection. Use a profile-scoped key. A list still attached to a campaign may also be rejected by Google. The account may also be inactive or need reconnection (code ads_connection_required). Reconnect it and read GET /v1/accounts for its current ID before retrying. |  -  |
| **422** | Google Ads connection is missing or unavailable. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Available only on Google Ads. |  -  |


## getAdsActivityLog

> GetAdsActivityLog200Response getAdsActivityLog(accountId, adAccountId, since, until, objectId, limit, after)

Ad account change / audit log

Shows who changed what in an ad account and when, as an audit log of edits to campaigns, ad sets and ads.  ### Google  Reads the customer&#39;s &#x60;change_event&#x60; history, newest first. &#x60;adAccountId&#x60; is the numeric customer id.  Google keeps 30 days of it, counted to the hour, so &#x60;since&#x60; defaults to 28 days ago on the account&#39;s clock, the oldest whole day always inside them, and an older &#x60;since&#x60; returns 400. &#x60;until&#x60; defaults to today.  Each change is mapped onto the Meta row shape:  - &#x60;event_type&#x60; &#x3D; resource_change_operation (CREATE, UPDATE, REMOVE) - &#x60;event_time&#x60; &#x3D; change_date_time - &#x60;actor_name&#x60; &#x3D; user_email - &#x60;object_type&#x60; &#x3D; change_resource_type - &#x60;object_id&#x60; &#x3D; the last numeric id of &#x60;object_resource_name&#x60; - &#x60;application_name&#x60; &#x3D; client_type - &#x60;changed_fields&#x60; (array) - &#x60;extra_data&#x60; &#x3D; a JSON string &#x60;{ old, new }&#x60; with Google&#39;s old and new resource  #### Pagination  Pass &#x60;paging.after&#x60; back as &#x60;after&#x60; for the next page; it is null when nothing older is left.  A page never splits a change batch (the changes of one request share an &#x60;event_time&#x60;). So a page can hold fewer rows than &#x60;limit&#x60; while more follow, or more when one batch is larger than &#x60;limit&#x60;.  ### Meta  Account-level audit log from Meta&#39;s &#x60;/act_X/activities&#x60;: who changed what and when (creates, edits, status flips, budget changes...). Includes Meta&#39;s translated event names and the structured before/after in &#x60;extra_data&#x60;. Rows are returned verbatim.  Meta has no server-side per-object filter on this edge, so &#x60;objectId&#x60; filters the returned page client-side. Combine it with paging to walk history for one campaign/ad set/ad. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>), or the Google customer id (digits only).
        LocalDate since = LocalDate.now(); // LocalDate | Start of range (YYYY-MM-DD). Google: at most 28 days ago, the default.
        LocalDate until = LocalDate.now(); // LocalDate | End of range (YYYY-MM-DD).
        String objectId = "objectId_example"; // String | Client-side filter to one object id (campaign, ad set / ad group or ad).
        Integer limit = 50; // Integer | Rows per page
        String after = "after_example"; // String | Cursor from paging.after of the previous page.
        try {
            GetAdsActivityLog200Response result = apiInstance.getAdsActivityLog(accountId, adAccountId, since, until, objectId, limit, after);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdsActivityLog");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;), or the Google customer id (digits only). | |
| **since** | **LocalDate**| Start of range (YYYY-MM-DD). Google: at most 28 days ago, the default. | [optional] |
| **until** | **LocalDate**| End of range (YYYY-MM-DD). | [optional] |
| **objectId** | **String**| Client-side filter to one object id (campaign, ad set / ad group or ad). | [optional] |
| **limit** | **Integer**| Rows per page | [optional] [default to 50] |
| **after** | **String**| Cursor from paging.after of the previous page. | [optional] |

### Return type

[**GetAdsActivityLog200Response**](GetAdsActivityLog200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Activity rows (raw Meta shape; Google changes mapped onto it) |  -  |
| **400** | Invalid input, a Google since older than 30 days, or the platform rejected the query |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) and Google |  -  |

## getAdsActivityLogWithHttpInfo

> ApiResponse<GetAdsActivityLog200Response> getAdsActivityLog getAdsActivityLogWithHttpInfo(accountId, adAccountId, since, until, objectId, limit, after)

Ad account change / audit log

Shows who changed what in an ad account and when, as an audit log of edits to campaigns, ad sets and ads.  ### Google  Reads the customer&#39;s &#x60;change_event&#x60; history, newest first. &#x60;adAccountId&#x60; is the numeric customer id.  Google keeps 30 days of it, counted to the hour, so &#x60;since&#x60; defaults to 28 days ago on the account&#39;s clock, the oldest whole day always inside them, and an older &#x60;since&#x60; returns 400. &#x60;until&#x60; defaults to today.  Each change is mapped onto the Meta row shape:  - &#x60;event_type&#x60; &#x3D; resource_change_operation (CREATE, UPDATE, REMOVE) - &#x60;event_time&#x60; &#x3D; change_date_time - &#x60;actor_name&#x60; &#x3D; user_email - &#x60;object_type&#x60; &#x3D; change_resource_type - &#x60;object_id&#x60; &#x3D; the last numeric id of &#x60;object_resource_name&#x60; - &#x60;application_name&#x60; &#x3D; client_type - &#x60;changed_fields&#x60; (array) - &#x60;extra_data&#x60; &#x3D; a JSON string &#x60;{ old, new }&#x60; with Google&#39;s old and new resource  #### Pagination  Pass &#x60;paging.after&#x60; back as &#x60;after&#x60; for the next page; it is null when nothing older is left.  A page never splits a change batch (the changes of one request share an &#x60;event_time&#x60;). So a page can hold fewer rows than &#x60;limit&#x60; while more follow, or more when one batch is larger than &#x60;limit&#x60;.  ### Meta  Account-level audit log from Meta&#39;s &#x60;/act_X/activities&#x60;: who changed what and when (creates, edits, status flips, budget changes...). Includes Meta&#39;s translated event names and the structured before/after in &#x60;extra_data&#x60;. Rows are returned verbatim.  Meta has no server-side per-object filter on this edge, so &#x60;objectId&#x60; filters the returned page client-side. Combine it with paging to walk history for one campaign/ad set/ad. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>), or the Google customer id (digits only).
        LocalDate since = LocalDate.now(); // LocalDate | Start of range (YYYY-MM-DD). Google: at most 28 days ago, the default.
        LocalDate until = LocalDate.now(); // LocalDate | End of range (YYYY-MM-DD).
        String objectId = "objectId_example"; // String | Client-side filter to one object id (campaign, ad set / ad group or ad).
        Integer limit = 50; // Integer | Rows per page
        String after = "after_example"; // String | Cursor from paging.after of the previous page.
        try {
            ApiResponse<GetAdsActivityLog200Response> response = apiInstance.getAdsActivityLogWithHttpInfo(accountId, adAccountId, since, until, objectId, limit, after);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getAdsActivityLog");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;), or the Google customer id (digits only). | |
| **since** | **LocalDate**| Start of range (YYYY-MM-DD). Google: at most 28 days ago, the default. | [optional] |
| **until** | **LocalDate**| End of range (YYYY-MM-DD). | [optional] |
| **objectId** | **String**| Client-side filter to one object id (campaign, ad set / ad group or ad). | [optional] |
| **limit** | **Integer**| Rows per page | [optional] [default to 50] |
| **after** | **String**| Cursor from paging.after of the previous page. | [optional] |

### Return type

ApiResponse<[**GetAdsActivityLog200Response**](GetAdsActivityLog200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Activity rows (raw Meta shape; Google changes mapped onto it) |  -  |
| **400** | Invalid input, a Google since older than 30 days, or the platform rejected the query |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) and Google |  -  |


## getDsaDefaults

> GetDsaDefaults200Response getDsaDefaults(accountId, adAccountId)

Get ad account DSA defaults

Shows the default EU DSA beneficiary and payor set on a Meta ad account.  Returns the default DSA beneficiary and payor currently set on a Meta ad account, whether they were set via &#x60;PATCH /v1/ads/accounts&#x60; or in Meta Ads Manager. Fields are omitted when no default is configured. Meta accounts only. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Account ID (metaads, or a facebook/instagram posting account)
        String adAccountId = "adAccountId_example"; // String | Meta ad account ID (act_...)
        try {
            GetDsaDefaults200Response result = apiInstance.getDsaDefaults(accountId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getDsaDefaults");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Account ID (metaads, or a facebook/instagram posting account) | |
| **adAccountId** | **String**| Meta ad account ID (act_...) | |

### Return type

[**GetDsaDefaults200Response**](GetDsaDefaults200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Current DSA defaults (empty object when none are set) |  -  |
| **400** | Non-Meta adAccountId |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |

## getDsaDefaultsWithHttpInfo

> ApiResponse<GetDsaDefaults200Response> getDsaDefaults getDsaDefaultsWithHttpInfo(accountId, adAccountId)

Get ad account DSA defaults

Shows the default EU DSA beneficiary and payor set on a Meta ad account.  Returns the default DSA beneficiary and payor currently set on a Meta ad account, whether they were set via &#x60;PATCH /v1/ads/accounts&#x60; or in Meta Ads Manager. Fields are omitted when no default is configured. Meta accounts only. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Account ID (metaads, or a facebook/instagram posting account)
        String adAccountId = "adAccountId_example"; // String | Meta ad account ID (act_...)
        try {
            ApiResponse<GetDsaDefaults200Response> response = apiInstance.getDsaDefaultsWithHttpInfo(accountId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getDsaDefaults");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Account ID (metaads, or a facebook/instagram posting account) | |
| **adAccountId** | **String**| Meta ad account ID (act_...) | |

### Return type

ApiResponse<[**GetDsaDefaults200Response**](GetDsaDefaults200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Current DSA defaults (empty object when none are set) |  -  |
| **400** | Non-Meta adAccountId |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |


## getDsaRecommendations

> GetDsaRecommendations200Response getDsaRecommendations(accountId, adAccountId)

Get DSA recommendations

Suggests beneficiary and payor names for a Meta ad account&#39;s EU DSA disclosures, for your user to pick from.  Returns Meta&#39;s suggested beneficiary/payor names for an ad account, derived by Meta from the account&#39;s recent activity. Useful for prefilling &#x60;dsaBeneficiary&#x60;/&#x60;dsaPayor&#x60; inputs, or the defaults sent to &#x60;PATCH /v1/ads/accounts&#x60;, in your own UI.  Meta returns a single flat list. Entries are not labeled as beneficiary or payor, and since these are legal disclosures Zernio never applies them automatically: let your user pick the right entity. The list may be empty for accounts with little activity. Meta accounts only. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Account ID (metaads, or a facebook/instagram posting account)
        String adAccountId = "adAccountId_example"; // String | Meta ad account ID (act_...)
        try {
            GetDsaRecommendations200Response result = apiInstance.getDsaRecommendations(accountId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getDsaRecommendations");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Account ID (metaads, or a facebook/instagram posting account) | |
| **adAccountId** | **String**| Meta ad account ID (act_...) | |

### Return type

[**GetDsaRecommendations200Response**](GetDsaRecommendations200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Suggested DSA strings (may be empty when Meta has no recommendations) |  -  |
| **400** | Non-Meta adAccountId |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |

## getDsaRecommendationsWithHttpInfo

> ApiResponse<GetDsaRecommendations200Response> getDsaRecommendations getDsaRecommendationsWithHttpInfo(accountId, adAccountId)

Get DSA recommendations

Suggests beneficiary and payor names for a Meta ad account&#39;s EU DSA disclosures, for your user to pick from.  Returns Meta&#39;s suggested beneficiary/payor names for an ad account, derived by Meta from the account&#39;s recent activity. Useful for prefilling &#x60;dsaBeneficiary&#x60;/&#x60;dsaPayor&#x60; inputs, or the defaults sent to &#x60;PATCH /v1/ads/accounts&#x60;, in your own UI.  Meta returns a single flat list. Entries are not labeled as beneficiary or payor, and since these are legal disclosures Zernio never applies them automatically: let your user pick the right entity. The list may be empty for accounts with little activity. Meta accounts only. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Account ID (metaads, or a facebook/instagram posting account)
        String adAccountId = "adAccountId_example"; // String | Meta ad account ID (act_...)
        try {
            ApiResponse<GetDsaRecommendations200Response> response = apiInstance.getDsaRecommendationsWithHttpInfo(accountId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getDsaRecommendations");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Account ID (metaads, or a facebook/instagram posting account) | |
| **adAccountId** | **String**| Meta ad account ID (act_...) | |

### Return type

ApiResponse<[**GetDsaRecommendations200Response**](GetDsaRecommendations200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Suggested DSA strings (may be empty when Meta has no recommendations) |  -  |
| **400** | Non-Meta adAccountId |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |


## getIosFourteenCampaignLimits

> GetIosFourteenCampaignLimits200Response getIosFourteenCampaignLimits(accountId, adAccountId, applicationId)

Get iOS 14 campaign limits

Shows Meta&#39;s iOS 14 campaign limits for an app on an ad account (it does not confirm the app is set up for iOS promotion).  applicationId is sent as Meta app_id. This read does not establish that the application is configured for iOS promotion. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Meta Ads or Facebook SocialAccount ID.
        String adAccountId = "adAccountId_example"; // String | Meta ad account ID including the act_ prefix.
        String applicationId = "applicationId_example"; // String | Meta application ID from advertisable-applications.
        try {
            GetIosFourteenCampaignLimits200Response result = apiInstance.getIosFourteenCampaignLimits(accountId, adAccountId, applicationId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getIosFourteenCampaignLimits");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Meta Ads or Facebook SocialAccount ID. | |
| **adAccountId** | **String**| Meta ad account ID including the act_ prefix. | |
| **applicationId** | **String**| Meta application ID from advertisable-applications. | |

### Return type

[**GetIosFourteenCampaignLimits200Response**](GetIosFourteenCampaignLimits200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Application campaign limits. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The account or Meta asset is not accessible.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **501** | Only supported on Meta Ads and Facebook accounts. |  -  |

## getIosFourteenCampaignLimitsWithHttpInfo

> ApiResponse<GetIosFourteenCampaignLimits200Response> getIosFourteenCampaignLimits getIosFourteenCampaignLimitsWithHttpInfo(accountId, adAccountId, applicationId)

Get iOS 14 campaign limits

Shows Meta&#39;s iOS 14 campaign limits for an app on an ad account (it does not confirm the app is set up for iOS promotion).  applicationId is sent as Meta app_id. This read does not establish that the application is configured for iOS promotion. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Meta Ads or Facebook SocialAccount ID.
        String adAccountId = "adAccountId_example"; // String | Meta ad account ID including the act_ prefix.
        String applicationId = "applicationId_example"; // String | Meta application ID from advertisable-applications.
        try {
            ApiResponse<GetIosFourteenCampaignLimits200Response> response = apiInstance.getIosFourteenCampaignLimitsWithHttpInfo(accountId, adAccountId, applicationId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getIosFourteenCampaignLimits");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Meta Ads or Facebook SocialAccount ID. | |
| **adAccountId** | **String**| Meta ad account ID including the act_ prefix. | |
| **applicationId** | **String**| Meta application ID from advertisable-applications. | |

### Return type

ApiResponse<[**GetIosFourteenCampaignLimits200Response**](GetIosFourteenCampaignLimits200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Application campaign limits. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The account or Meta asset is not accessible.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **501** | Only supported on Meta Ads and Facebook accounts. |  -  |


## getValueRuleSet

> GetValueRuleSet200Response getValueRuleSet(valueRuleSetId, accountId)

Read a value rule set

Shows one Meta value rule set with all its rules and criteria, the first step before editing it.  Reads one value rule set including every nested rule id and criterion id. This is step one of any edit: &#x60;PUT&#x60; is a full replace, so you need the ids before you can keep the objects you are not changing.  Meta&#39;s own read returns &#x60;GENDER&#x60; values lowercase (&#x60;\&quot;male\&quot;&#x60;) while writes require &#x60;\&quot;MALE\&quot;&#x60;. Values are passed through untouched, so never case-compare a stored rule against a fetched one.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String valueRuleSetId = "valueRuleSetId_example"; // String | Platform value rule set id.
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        try {
            GetValueRuleSet200Response result = apiInstance.getValueRuleSet(valueRuleSetId, accountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getValueRuleSet");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **valueRuleSetId** | **String**| Platform value rule set id. | |
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |

### Return type

[**GetValueRuleSet200Response**](GetValueRuleSet200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Value rule set |  -  |
| **400** | Invalid input, or Meta rejected the read. A bad id comes back as GraphMethodException code 100 / subcode 33, which cannot be told apart from a permission problem. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## getValueRuleSetWithHttpInfo

> ApiResponse<GetValueRuleSet200Response> getValueRuleSet getValueRuleSetWithHttpInfo(valueRuleSetId, accountId)

Read a value rule set

Shows one Meta value rule set with all its rules and criteria, the first step before editing it.  Reads one value rule set including every nested rule id and criterion id. This is step one of any edit: &#x60;PUT&#x60; is a full replace, so you need the ids before you can keep the objects you are not changing.  Meta&#39;s own read returns &#x60;GENDER&#x60; values lowercase (&#x60;\&quot;male\&quot;&#x60;) while writes require &#x60;\&quot;MALE\&quot;&#x60;. Values are passed through untouched, so never case-compare a stored rule against a fetched one.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String valueRuleSetId = "valueRuleSetId_example"; // String | Platform value rule set id.
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        try {
            ApiResponse<GetValueRuleSet200Response> response = apiInstance.getValueRuleSetWithHttpInfo(valueRuleSetId, accountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#getValueRuleSet");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **valueRuleSetId** | **String**| Platform value rule set id. | |
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |

### Return type

ApiResponse<[**GetValueRuleSet200Response**](GetValueRuleSet200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Value rule set |  -  |
| **400** | Invalid input, or Meta rejected the read. A bad id comes back as GraphMethodException code 100 / subcode 33, which cannot be told apart from a permission problem. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## hideAdComment

> HideAdComment200Response hideAdComment(adId, commentId, hideAdCommentRequest, since, until)

Hide or unhide an ad comment

Hide or restore a TikTok ad comment. Send hidden&#x3D;true to hide it or hidden&#x3D;false to make it public again.  Identity and video item ID are not required; no identity lookup is performed.  Requires Ads access. The ad is resolved within the caller&#39;s accessible profiles.  ### Comment lookup  Before moderation, Zernio verifies that the comment belongs to this ad using TikTok&#39;s ad-group comment listing.  - The default search window is the last 30 days. - Use since/until for older comments, with at most 30 days between the dates. - Lookups scan at most 2,000 ad-group comments; narrow the date window if exceeded.  ### Meta  Meta returns 501 feature_not_available with guidance to use the existing inbox comment endpoints and the account/post IDs from GET /v1/ads/{adId}/comments. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String adId = "adId_example"; // String | Internal Zernio ad ID or indexed platform ad ID.
        String commentId = "commentId_example"; // String | TikTok comment ID from the ad comment listing. A Meta comment ID (post_comment) answers 501 with the inbox comment endpoints to use.
        HideAdCommentRequest hideAdCommentRequest = new HideAdCommentRequest(); // HideAdCommentRequest | 
        LocalDate since = LocalDate.now(); // LocalDate | Start date of the comment lookup window. Defaults to 30 days before until.
        LocalDate until = LocalDate.now(); // LocalDate | End date of the comment lookup window. Defaults to today in UTC.
        try {
            HideAdComment200Response result = apiInstance.hideAdComment(adId, commentId, hideAdCommentRequest, since, until);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#hideAdComment");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **adId** | **String**| Internal Zernio ad ID or indexed platform ad ID. | |
| **commentId** | **String**| TikTok comment ID from the ad comment listing. A Meta comment ID (post_comment) answers 501 with the inbox comment endpoints to use. | |
| **hideAdCommentRequest** | [**HideAdCommentRequest**](HideAdCommentRequest.md)|  | |
| **since** | **LocalDate**| Start date of the comment lookup window. Defaults to 30 days before until. | [optional] |
| **until** | **LocalDate**| End date of the comment lookup window. Defaults to today in UTC. | [optional] |

### Return type

[**HideAdComment200Response**](HideAdComment200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Comment action completed. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access or the required TikTok comment capability is unavailable. |  -  |
| **404** | Ad is inaccessible or the comment was not found on this ad in the selected date window. |  -  |
| **422** | TikTok Ads connection is unavailable. |  -  |
| **501** | Moderation on this route supports TikTok. Use the inbox comment routes for Meta. |  -  |
| **502** | TikTok rejected the request or was unavailable. Inspect platformError for its code and message. |  -  |

## hideAdCommentWithHttpInfo

> ApiResponse<HideAdComment200Response> hideAdComment hideAdCommentWithHttpInfo(adId, commentId, hideAdCommentRequest, since, until)

Hide or unhide an ad comment

Hide or restore a TikTok ad comment. Send hidden&#x3D;true to hide it or hidden&#x3D;false to make it public again.  Identity and video item ID are not required; no identity lookup is performed.  Requires Ads access. The ad is resolved within the caller&#39;s accessible profiles.  ### Comment lookup  Before moderation, Zernio verifies that the comment belongs to this ad using TikTok&#39;s ad-group comment listing.  - The default search window is the last 30 days. - Use since/until for older comments, with at most 30 days between the dates. - Lookups scan at most 2,000 ad-group comments; narrow the date window if exceeded.  ### Meta  Meta returns 501 feature_not_available with guidance to use the existing inbox comment endpoints and the account/post IDs from GET /v1/ads/{adId}/comments. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String adId = "adId_example"; // String | Internal Zernio ad ID or indexed platform ad ID.
        String commentId = "commentId_example"; // String | TikTok comment ID from the ad comment listing. A Meta comment ID (post_comment) answers 501 with the inbox comment endpoints to use.
        HideAdCommentRequest hideAdCommentRequest = new HideAdCommentRequest(); // HideAdCommentRequest | 
        LocalDate since = LocalDate.now(); // LocalDate | Start date of the comment lookup window. Defaults to 30 days before until.
        LocalDate until = LocalDate.now(); // LocalDate | End date of the comment lookup window. Defaults to today in UTC.
        try {
            ApiResponse<HideAdComment200Response> response = apiInstance.hideAdCommentWithHttpInfo(adId, commentId, hideAdCommentRequest, since, until);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#hideAdComment");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **adId** | **String**| Internal Zernio ad ID or indexed platform ad ID. | |
| **commentId** | **String**| TikTok comment ID from the ad comment listing. A Meta comment ID (post_comment) answers 501 with the inbox comment endpoints to use. | |
| **hideAdCommentRequest** | [**HideAdCommentRequest**](HideAdCommentRequest.md)|  | |
| **since** | **LocalDate**| Start date of the comment lookup window. Defaults to 30 days before until. | [optional] |
| **until** | **LocalDate**| End date of the comment lookup window. Defaults to today in UTC. | [optional] |

### Return type

ApiResponse<[**HideAdComment200Response**](HideAdComment200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Comment action completed. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access or the required TikTok comment capability is unavailable. |  -  |
| **404** | Ad is inaccessible or the comment was not found on this ad in the selected date window. |  -  |
| **422** | TikTok Ads connection is unavailable. |  -  |
| **501** | Moderation on this route supports TikTok. Use the inbox comment routes for Meta. |  -  |
| **502** | TikTok rejected the request or was unavailable. Inspect platformError for its code and message. |  -  |


## inviteAdAccountToManager

> GoogleAdsManagerLink inviteAdAccountToManager(inviteAdAccountToManagerRequest)

Invite a client account to a manager

Invites a Google Ads account to be managed by one of your manager accounts; the link stays pending until the client accepts.  Sends a manager-to-client link invitation from &#x60;managerCustomerId&#x60; to &#x60;clientCustomerId&#x60; (Google&#39;s CustomerClientLinkService).  - The manager must be one the connection&#39;s Google user reaches, directly or under another manager (see GET /v1/ads/accounts/hierarchy). - The client can be any Google Ads account.  The link stays &#x60;PENDING&#x60; until someone with access to the client accepts it in Google Ads or through PATCH on this path.  Not idempotent: Google refuses a second invitation while one is pending. Send &#x60;validateOnly: true&#x60; to have Google check the request without sending anything. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        InviteAdAccountToManagerRequest inviteAdAccountToManagerRequest = new InviteAdAccountToManagerRequest(); // InviteAdAccountToManagerRequest | 
        try {
            GoogleAdsManagerLink result = apiInstance.inviteAdAccountToManager(inviteAdAccountToManagerRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#inviteAdAccountToManager");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **inviteAdAccountToManagerRequest** | [**InviteAdAccountToManagerRequest**](InviteAdAccountToManagerRequest.md)|  | |

### Return type

[**GoogleAdsManagerLink**](GoogleAdsManagerLink.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Invitation sent |  -  |
| **200** | Validated only (validateOnly true), nothing sent |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## inviteAdAccountToManagerWithHttpInfo

> ApiResponse<GoogleAdsManagerLink> inviteAdAccountToManager inviteAdAccountToManagerWithHttpInfo(inviteAdAccountToManagerRequest)

Invite a client account to a manager

Invites a Google Ads account to be managed by one of your manager accounts; the link stays pending until the client accepts.  Sends a manager-to-client link invitation from &#x60;managerCustomerId&#x60; to &#x60;clientCustomerId&#x60; (Google&#39;s CustomerClientLinkService).  - The manager must be one the connection&#39;s Google user reaches, directly or under another manager (see GET /v1/ads/accounts/hierarchy). - The client can be any Google Ads account.  The link stays &#x60;PENDING&#x60; until someone with access to the client accepts it in Google Ads or through PATCH on this path.  Not idempotent: Google refuses a second invitation while one is pending. Send &#x60;validateOnly: true&#x60; to have Google check the request without sending anything. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        InviteAdAccountToManagerRequest inviteAdAccountToManagerRequest = new InviteAdAccountToManagerRequest(); // InviteAdAccountToManagerRequest | 
        try {
            ApiResponse<GoogleAdsManagerLink> response = apiInstance.inviteAdAccountToManagerWithHttpInfo(inviteAdAccountToManagerRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#inviteAdAccountToManager");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **inviteAdAccountToManagerRequest** | [**InviteAdAccountToManagerRequest**](InviteAdAccountToManagerRequest.md)|  | |

### Return type

ApiResponse<[**GoogleAdsManagerLink**](GoogleAdsManagerLink.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Invitation sent |  -  |
| **200** | Validated only (validateOnly true), nothing sent |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## inviteAdAccountUser

> GoogleAdsUserAccessInvitationResult inviteAdAccountUser(inviteAdAccountUserRequest)

Invite a user to an ad account by email

Emails someone an invitation to a Google Ads account with the access role you choose, for example to hand a client account you created under your manager to its owner.  It creates a user access invitation (Google&#39;s CustomerUserAccessInvitationService) on &#x60;adAccountId&#x60;. The recipient accepts from the email, possibly with another Google account.  ### Access needed  The connection&#39;s Google user needs admin access to that account, directly or through a manager above it. That is the case for an account created with POST /v1/ads/accounts.  ### Multi-party approval  When Google requires multi-party approval, nothing is sent until a second admin of the account approves the request in Google Ads.  The response then has &#x60;status: PENDING_APPROVAL&#x60; and a &#x60;multiPartyAuthReviewId&#x60; instead of an &#x60;invitationId&#x60;. DELETE /v1/ads/accounts/user-invitations/pending-approvals withdraws it.  ### Retries and validation  Not idempotent: Google refuses a second invitation while the email has one pending or awaiting approval.  Google has no server-side check for this call. So &#x60;validateOnly: true&#x60; reads the account&#39;s invitations with the same credentials (proving the account is reachable) and fails if the email already has a pending one, without sending anything. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        InviteAdAccountUserRequest inviteAdAccountUserRequest = new InviteAdAccountUserRequest(); // InviteAdAccountUserRequest | 
        try {
            GoogleAdsUserAccessInvitationResult result = apiInstance.inviteAdAccountUser(inviteAdAccountUserRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#inviteAdAccountUser");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **inviteAdAccountUserRequest** | [**InviteAdAccountUserRequest**](InviteAdAccountUserRequest.md)|  | |

### Return type

[**GoogleAdsUserAccessInvitationResult**](GoogleAdsUserAccessInvitationResult.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Invitation sent, or held for multi-party approval |  -  |
| **200** | Validated only (validateOnly true), nothing sent |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## inviteAdAccountUserWithHttpInfo

> ApiResponse<GoogleAdsUserAccessInvitationResult> inviteAdAccountUser inviteAdAccountUserWithHttpInfo(inviteAdAccountUserRequest)

Invite a user to an ad account by email

Emails someone an invitation to a Google Ads account with the access role you choose, for example to hand a client account you created under your manager to its owner.  It creates a user access invitation (Google&#39;s CustomerUserAccessInvitationService) on &#x60;adAccountId&#x60;. The recipient accepts from the email, possibly with another Google account.  ### Access needed  The connection&#39;s Google user needs admin access to that account, directly or through a manager above it. That is the case for an account created with POST /v1/ads/accounts.  ### Multi-party approval  When Google requires multi-party approval, nothing is sent until a second admin of the account approves the request in Google Ads.  The response then has &#x60;status: PENDING_APPROVAL&#x60; and a &#x60;multiPartyAuthReviewId&#x60; instead of an &#x60;invitationId&#x60;. DELETE /v1/ads/accounts/user-invitations/pending-approvals withdraws it.  ### Retries and validation  Not idempotent: Google refuses a second invitation while the email has one pending or awaiting approval.  Google has no server-side check for this call. So &#x60;validateOnly: true&#x60; reads the account&#39;s invitations with the same credentials (proving the account is reachable) and fails if the email already has a pending one, without sending anything. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        InviteAdAccountUserRequest inviteAdAccountUserRequest = new InviteAdAccountUserRequest(); // InviteAdAccountUserRequest | 
        try {
            ApiResponse<GoogleAdsUserAccessInvitationResult> response = apiInstance.inviteAdAccountUserWithHttpInfo(inviteAdAccountUserRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#inviteAdAccountUser");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **inviteAdAccountUserRequest** | [**InviteAdAccountUserRequest**](InviteAdAccountUserRequest.md)|  | |

### Return type

ApiResponse<[**GoogleAdsUserAccessInvitationResult**](GoogleAdsUserAccessInvitationResult.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Invitation sent, or held for multi-party approval |  -  |
| **200** | Validated only (validateOnly true), nothing sent |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## listAccountCallAssets

> ListAccountCallAssets200Response listAccountCallAssets(accountId, adAccountId, customerId)

List account call assets

Lists the call assets (phone numbers) attached at account level in Google Ads, which can show on ads across all campaigns.  Fresh reads are cached for 10 minutes; exhausted quota may return the last successful read with stale&#x3D;true. Inherited assets are not included. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String customerId = "customerId_example"; // String | 
        try {
            ListAccountCallAssets200Response result = apiInstance.listAccountCallAssets(accountId, adAccountId, customerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAccountCallAssets");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**|  | |
| **adAccountId** | **String**|  | [optional] |
| **customerId** | **String**|  | [optional] |

### Return type

[**ListAccountCallAssets200Response**](ListAccountCallAssets200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## listAccountCallAssetsWithHttpInfo

> ApiResponse<ListAccountCallAssets200Response> listAccountCallAssets listAccountCallAssetsWithHttpInfo(accountId, adAccountId, customerId)

List account call assets

Lists the call assets (phone numbers) attached at account level in Google Ads, which can show on ads across all campaigns.  Fresh reads are cached for 10 minutes; exhausted quota may return the last successful read with stale&#x3D;true. Inherited assets are not included. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String customerId = "customerId_example"; // String | 
        try {
            ApiResponse<ListAccountCallAssets200Response> response = apiInstance.listAccountCallAssetsWithHttpInfo(accountId, adAccountId, customerId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAccountCallAssets");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**|  | |
| **adAccountId** | **String**|  | [optional] |
| **customerId** | **String**|  | [optional] |

### Return type

ApiResponse<[**ListAccountCallAssets200Response**](ListAccountCallAssets200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## listAccountCallouts

> ListAccountCallouts200Response listAccountCallouts(accountId, adAccountId, customerId)

List account callouts

Lists the callouts attached at account level in Google Ads, which can show on ads across all campaigns.  Fresh reads are cached for 10 minutes; exhausted quota may return the last successful read with stale&#x3D;true. Inherited assets are not included. Preserves Google RMF C.75 account-level callouts. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String customerId = "customerId_example"; // String | 
        try {
            ListAccountCallouts200Response result = apiInstance.listAccountCallouts(accountId, adAccountId, customerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAccountCallouts");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**|  | |
| **adAccountId** | **String**|  | [optional] |
| **customerId** | **String**|  | [optional] |

### Return type

[**ListAccountCallouts200Response**](ListAccountCallouts200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## listAccountCalloutsWithHttpInfo

> ApiResponse<ListAccountCallouts200Response> listAccountCallouts listAccountCalloutsWithHttpInfo(accountId, adAccountId, customerId)

List account callouts

Lists the callouts attached at account level in Google Ads, which can show on ads across all campaigns.  Fresh reads are cached for 10 minutes; exhausted quota may return the last successful read with stale&#x3D;true. Inherited assets are not included. Preserves Google RMF C.75 account-level callouts. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String customerId = "customerId_example"; // String | 
        try {
            ApiResponse<ListAccountCallouts200Response> response = apiInstance.listAccountCalloutsWithHttpInfo(accountId, adAccountId, customerId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAccountCallouts");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**|  | |
| **adAccountId** | **String**|  | [optional] |
| **customerId** | **String**|  | [optional] |

### Return type

ApiResponse<[**ListAccountCallouts200Response**](ListAccountCallouts200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## listAccountSitelinks

> ListAccountSitelinks200Response listAccountSitelinks(accountId, adAccountId, customerId)

List account sitelinks

Lists the sitelinks attached at account level in Google Ads, which can show on ads across all campaigns.  Fresh reads are cached for 10 minutes; exhausted quota may return the last successful read with stale&#x3D;true. Inherited assets are not included. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String customerId = "customerId_example"; // String | 
        try {
            ListAccountSitelinks200Response result = apiInstance.listAccountSitelinks(accountId, adAccountId, customerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAccountSitelinks");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**|  | |
| **adAccountId** | **String**|  | [optional] |
| **customerId** | **String**|  | [optional] |

### Return type

[**ListAccountSitelinks200Response**](ListAccountSitelinks200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## listAccountSitelinksWithHttpInfo

> ApiResponse<ListAccountSitelinks200Response> listAccountSitelinks listAccountSitelinksWithHttpInfo(accountId, adAccountId, customerId)

List account sitelinks

Lists the sitelinks attached at account level in Google Ads, which can show on ads across all campaigns.  Fresh reads are cached for 10 minutes; exhausted quota may return the last successful read with stale&#x3D;true. Inherited assets are not included. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String customerId = "customerId_example"; // String | 
        try {
            ApiResponse<ListAccountSitelinks200Response> response = apiInstance.listAccountSitelinksWithHttpInfo(accountId, adAccountId, customerId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAccountSitelinks");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**|  | |
| **adAccountId** | **String**|  | [optional] |
| **customerId** | **String**|  | [optional] |

### Return type

ApiResponse<[**ListAccountSitelinks200Response**](ListAccountSitelinks200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## listAccountStructuredSnippets

> ListAccountStructuredSnippets200Response listAccountStructuredSnippets(accountId, adAccountId, customerId)

List account snippets

Lists the structured snippets attached at account level in Google Ads, which can show on ads across all campaigns.  Fresh reads are cached for 10 minutes; exhausted quota may return the last successful read with stale&#x3D;true. Inherited assets are not included. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String customerId = "customerId_example"; // String | 
        try {
            ListAccountStructuredSnippets200Response result = apiInstance.listAccountStructuredSnippets(accountId, adAccountId, customerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAccountStructuredSnippets");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**|  | |
| **adAccountId** | **String**|  | [optional] |
| **customerId** | **String**|  | [optional] |

### Return type

[**ListAccountStructuredSnippets200Response**](ListAccountStructuredSnippets200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## listAccountStructuredSnippetsWithHttpInfo

> ApiResponse<ListAccountStructuredSnippets200Response> listAccountStructuredSnippets listAccountStructuredSnippetsWithHttpInfo(accountId, adAccountId, customerId)

List account snippets

Lists the structured snippets attached at account level in Google Ads, which can show on ads across all campaigns.  Fresh reads are cached for 10 minutes; exhausted quota may return the last successful read with stale&#x3D;true. Inherited assets are not included. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String customerId = "customerId_example"; // String | 
        try {
            ApiResponse<ListAccountStructuredSnippets200Response> response = apiInstance.listAccountStructuredSnippetsWithHttpInfo(accountId, adAccountId, customerId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAccountStructuredSnippets");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**|  | |
| **adAccountId** | **String**|  | [optional] |
| **customerId** | **String**|  | [optional] |

### Return type

ApiResponse<[**ListAccountStructuredSnippets200Response**](ListAccountStructuredSnippets200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## listAdAccountUserInvitationApprovals

> ListAdAccountUserInvitationApprovals200Response listAdAccountUserInvitationApprovals(accountId, adAccountId)

List invitations awaiting multi-party approval

Lists the email invitations to a Google Ads account that Google is holding until a second admin approves them.  When Google requires multi-party approval, POST /v1/ads/accounts/user-invitations answers &#x60;status: PENDING_APPROVAL&#x60; and sends nothing. Those requests are not in GET /v1/ads/accounts/user-invitations.  This reads Google&#39;s &#x60;multi_party_auth_review&#x60; resource for the ones still &#x60;PENDING&#x60; that target an invitation. Approved, rejected, revoked and expired reviews are not listed.  ### Caching  Results are cached for 10 minutes and dropped on every invite or withdrawal through Zernio. An approval or rejection made in Google Ads can take that long to show. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Google Ads customer id, digits only. Defaults to the connection's selected customer.
        try {
            ListAdAccountUserInvitationApprovals200Response result = apiInstance.listAdAccountUserInvitationApprovals(accountId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdAccountUserInvitationApprovals");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Google Ads customer id, digits only. Defaults to the connection&#39;s selected customer. | [optional] |

### Return type

[**ListAdAccountUserInvitationApprovals200Response**](ListAdAccountUserInvitationApprovals200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Invitations awaiting approval on the customer |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## listAdAccountUserInvitationApprovalsWithHttpInfo

> ApiResponse<ListAdAccountUserInvitationApprovals200Response> listAdAccountUserInvitationApprovals listAdAccountUserInvitationApprovalsWithHttpInfo(accountId, adAccountId)

List invitations awaiting multi-party approval

Lists the email invitations to a Google Ads account that Google is holding until a second admin approves them.  When Google requires multi-party approval, POST /v1/ads/accounts/user-invitations answers &#x60;status: PENDING_APPROVAL&#x60; and sends nothing. Those requests are not in GET /v1/ads/accounts/user-invitations.  This reads Google&#39;s &#x60;multi_party_auth_review&#x60; resource for the ones still &#x60;PENDING&#x60; that target an invitation. Approved, rejected, revoked and expired reviews are not listed.  ### Caching  Results are cached for 10 minutes and dropped on every invite or withdrawal through Zernio. An approval or rejection made in Google Ads can take that long to show. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Google Ads customer id, digits only. Defaults to the connection's selected customer.
        try {
            ApiResponse<ListAdAccountUserInvitationApprovals200Response> response = apiInstance.listAdAccountUserInvitationApprovalsWithHttpInfo(accountId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdAccountUserInvitationApprovals");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Google Ads customer id, digits only. Defaults to the connection&#39;s selected customer. | [optional] |

### Return type

ApiResponse<[**ListAdAccountUserInvitationApprovals200Response**](ListAdAccountUserInvitationApprovals200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Invitations awaiting approval on the customer |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## listAdAccountUserInvitations

> ListAdAccountUserInvitations200Response listAdAccountUserInvitations(accountId, adAccountId)

List user access invitations

Lists the email invitations to a Google Ads account, with their role and status.  Reads Google&#39;s &#x60;customer_user_access_invitation&#x60; resource for one customer. Listed invitations are:  - &#x60;PENDING&#x60; - &#x60;DECLINED&#x60; - &#x60;EXPIRED&#x60; (Google expires them 20 days after sending)  ### Not listed  - An accepted invitation becomes a user of the account and leaves this list, which can take Google up to 24 hours. - An invitation still waiting for multi-party approval is not listed until a second admin approves it. GET /v1/ads/accounts/user-invitations/pending-approvals lists those.  Results are cached for 10 minutes and dropped on every invite or revoke through Zernio. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Google Ads customer id, digits only. Defaults to the connection's selected customer.
        try {
            ListAdAccountUserInvitations200Response result = apiInstance.listAdAccountUserInvitations(accountId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdAccountUserInvitations");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Google Ads customer id, digits only. Defaults to the connection&#39;s selected customer. | [optional] |

### Return type

[**ListAdAccountUserInvitations200Response**](ListAdAccountUserInvitations200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Invitations of the customer |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## listAdAccountUserInvitationsWithHttpInfo

> ApiResponse<ListAdAccountUserInvitations200Response> listAdAccountUserInvitations listAdAccountUserInvitationsWithHttpInfo(accountId, adAccountId)

List user access invitations

Lists the email invitations to a Google Ads account, with their role and status.  Reads Google&#39;s &#x60;customer_user_access_invitation&#x60; resource for one customer. Listed invitations are:  - &#x60;PENDING&#x60; - &#x60;DECLINED&#x60; - &#x60;EXPIRED&#x60; (Google expires them 20 days after sending)  ### Not listed  - An accepted invitation becomes a user of the account and leaves this list, which can take Google up to 24 hours. - An invitation still waiting for multi-party approval is not listed until a second admin approves it. GET /v1/ads/accounts/user-invitations/pending-approvals lists those.  Results are cached for 10 minutes and dropped on every invite or revoke through Zernio. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Google Ads customer id, digits only. Defaults to the connection's selected customer.
        try {
            ApiResponse<ListAdAccountUserInvitations200Response> response = apiInstance.listAdAccountUserInvitationsWithHttpInfo(accountId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdAccountUserInvitations");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Google Ads customer id, digits only. Defaults to the connection&#39;s selected customer. | [optional] |

### Return type

ApiResponse<[**ListAdAccountUserInvitations200Response**](ListAdAccountUserInvitations200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Invitations of the customer |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## listAdAccountUsers

> ListAdAccountUsers200Response listAdAccountUsers(accountId, adAccountId, businessId)

Ad account users

Lists the people in a business portfolio assigned to a Meta ad account, with what each can do.  Ids are business-scoped user ids (see &#x60;GET /v1/ads/businesses/users&#x60;). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        String businessId = "businessId_example"; // String | Business portfolio whose people to list.
        try {
            ListAdAccountUsers200Response result = apiInstance.listAdAccountUsers(accountId, adAccountId, businessId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdAccountUsers");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |
| **businessId** | **String**| Business portfolio whose people to list. | |

### Return type

[**ListAdAccountUsers200Response**](ListAdAccountUsers200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Assigned users |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Meta refused: the token lacks business_management or business admin access.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## listAdAccountUsersWithHttpInfo

> ApiResponse<ListAdAccountUsers200Response> listAdAccountUsers listAdAccountUsersWithHttpInfo(accountId, adAccountId, businessId)

Ad account users

Lists the people in a business portfolio assigned to a Meta ad account, with what each can do.  Ids are business-scoped user ids (see &#x60;GET /v1/ads/businesses/users&#x60;). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        String businessId = "businessId_example"; // String | Business portfolio whose people to list.
        try {
            ApiResponse<ListAdAccountUsers200Response> response = apiInstance.listAdAccountUsersWithHttpInfo(accountId, adAccountId, businessId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdAccountUsers");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |
| **businessId** | **String**| Business portfolio whose people to list. | |

### Return type

ApiResponse<[**ListAdAccountUsers200Response**](ListAdAccountUsers200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Assigned users |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Meta refused: the token lacks business_management or business admin access.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## listAdAccounts

> ListAdAccounts200Response listAdAccounts(accountId, adAccountId, limit, inScopeOnly, live)

List ad accounts

Lists the ad accounts a connection can manage, such as Meta ad accounts, TikTok advertisers or Google Ads customers.  Returns the platform ad accounts available for the given account (e.g. Meta ad accounts, TikTok advertiser IDs, Google Ads customer IDs).  ### Meta  Meta business-login accounts use their own system-user token.  Fresh Meta discovery includes businessId and businessName from the owning Business Manager when available. Cached entries gain these fields after the next discovery refresh.  ### TikTok agencies  1. Zernio enumerates every advertiser under every Business Center the token can read (paginated server-side). 2. It then chunks the lookup against TikTok&#39;s &#x60;/advertiser/info/&#x60; endpoint (which has a per-call cap of ≤100 IDs).  Solo advertisers without a BC fall back to the OAuth-time &#x60;advertiser_ids&#x60; list. The result is cached for 1h on the SocialAccount and lazy-refreshed on first call after expiry.  ### Google Ads  Responds &#x60;429&#x60; when Google&#39;s API quota is temporarily exhausted (instead of an empty list). Retry after a delay.  ### Reddit Ads (&#x60;redditads&#x60;)  Every Reddit ad account the connected Reddit user can reach, with &#x60;businessId&#x60;, &#x60;approvalStatus&#x60; (Reddit&#39;s &#x60;admin_approval&#x60;), &#x60;timezone&#x60; and &#x60;type&#x60;.  ### Selection (&#x60;selected&#x60;)  Every listed ad account carries &#x60;selected&#x60;: whether it is in the connection&#39;s ad-account selection. That is the ad accounts picked at connect time or in the dashboard picker, the ones Zernio syncs. On a connection without a selection every ad account is &#x60;selected: true&#x60;.  Writes through /v1/ads endpoints to an ad account with &#x60;selected: false&#x60; answer &#x60;403 ad_account_not_selected&#x60;. Add it to the selection first (dashboard picker, or &#x60;GET /v1/connect/{platform}/ads&#x60; with &#x60;adAccountIds&#x60;).  The list includes unselected ad accounts by default, except on a Meta or TikTok connection with a selection, which lists them only with &#x60;live&#x3D;true&#x60;. Pass &#x60;inScopeOnly&#x3D;true&#x60; to get only the ones this connection can use. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Account ID
        String adAccountId = "adAccountId_example"; // String | Filter response to a single platform ad account ID (e.g. `act_123` for Meta, advertiser_id for TikTok). Returns at most one item.
        Integer limit = 56; // Integer | Clamp the returned `accounts[]` length. Useful for typeahead pickers on agency tokens with hundreds of advertisers.
        Boolean inScopeOnly = false; // Boolean | `true` returns only the ad accounts this connection accepts as `adAccountId` on the other /v1/ads endpoints, i.e. those inside its ad-account selection (every item then has `selected: true`).  Without it, every ad account the login can reach is listed and `selected` flags selection membership. Exception: a Meta or TikTok connection with a selection lists unselected ad accounts only with `live=true`.  - Meta, LinkedIn, X, Reddit and TikTok: drops the ad accounts with `selected: false`; a connection without a selection keeps them all. - Google Ads: also drops customers the login reaches that are not on this connection (for example ones selected on another connection of the same login), which those endpoints answer with a 400. - Pinterest: no selection, so the list is unchanged.
        Boolean live = false; // Boolean | `true` lists the ad accounts the login reaches live from the platform instead of the stored catalog.  A Meta or TikTok connection with an ad-account selection stores only its selected ad accounts, so without `live=true` it lists only those (a stale catalog falls back to a live listing). With it, every reachable ad account is listed, the others with `selected: false`.
        try {
            ListAdAccounts200Response result = apiInstance.listAdAccounts(accountId, adAccountId, limit, inScopeOnly, live);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdAccounts");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Account ID | |
| **adAccountId** | **String**| Filter response to a single platform ad account ID (e.g. &#x60;act_123&#x60; for Meta, advertiser_id for TikTok). Returns at most one item. | [optional] |
| **limit** | **Integer**| Clamp the returned &#x60;accounts[]&#x60; length. Useful for typeahead pickers on agency tokens with hundreds of advertisers. | [optional] |
| **inScopeOnly** | **Boolean**| &#x60;true&#x60; returns only the ad accounts this connection accepts as &#x60;adAccountId&#x60; on the other /v1/ads endpoints, i.e. those inside its ad-account selection (every item then has &#x60;selected: true&#x60;).  Without it, every ad account the login can reach is listed and &#x60;selected&#x60; flags selection membership. Exception: a Meta or TikTok connection with a selection lists unselected ad accounts only with &#x60;live&#x3D;true&#x60;.  - Meta, LinkedIn, X, Reddit and TikTok: drops the ad accounts with &#x60;selected: false&#x60;; a connection without a selection keeps them all. - Google Ads: also drops customers the login reaches that are not on this connection (for example ones selected on another connection of the same login), which those endpoints answer with a 400. - Pinterest: no selection, so the list is unchanged. | [optional] [default to false] |
| **live** | **Boolean**| &#x60;true&#x60; lists the ad accounts the login reaches live from the platform instead of the stored catalog.  A Meta or TikTok connection with an ad-account selection stores only its selected ad accounts, so without &#x60;live&#x3D;true&#x60; it lists only those (a stale catalog falls back to a live listing). With it, every reachable ad account is listed, the others with &#x60;selected: false&#x60;. | [optional] [default to false] |

### Return type

[**ListAdAccounts200Response**](ListAdAccounts200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **400** | Invalid request |  -  |
| **200** | Ad accounts |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **422** | Platform ads connection required (TikTok Ads, X Ads, code &#x60;ads_connection_required&#x60;), or Instagram missing linked Facebook account. Code &#x60;ads_no_ad_accounts&#x60;: the TikTok Ads connection is in place but its login has no advertiser accounts; create one in TikTok Ads Manager or grant access to it, then reconnect. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |

## listAdAccountsWithHttpInfo

> ApiResponse<ListAdAccounts200Response> listAdAccounts listAdAccountsWithHttpInfo(accountId, adAccountId, limit, inScopeOnly, live)

List ad accounts

Lists the ad accounts a connection can manage, such as Meta ad accounts, TikTok advertisers or Google Ads customers.  Returns the platform ad accounts available for the given account (e.g. Meta ad accounts, TikTok advertiser IDs, Google Ads customer IDs).  ### Meta  Meta business-login accounts use their own system-user token.  Fresh Meta discovery includes businessId and businessName from the owning Business Manager when available. Cached entries gain these fields after the next discovery refresh.  ### TikTok agencies  1. Zernio enumerates every advertiser under every Business Center the token can read (paginated server-side). 2. It then chunks the lookup against TikTok&#39;s &#x60;/advertiser/info/&#x60; endpoint (which has a per-call cap of ≤100 IDs).  Solo advertisers without a BC fall back to the OAuth-time &#x60;advertiser_ids&#x60; list. The result is cached for 1h on the SocialAccount and lazy-refreshed on first call after expiry.  ### Google Ads  Responds &#x60;429&#x60; when Google&#39;s API quota is temporarily exhausted (instead of an empty list). Retry after a delay.  ### Reddit Ads (&#x60;redditads&#x60;)  Every Reddit ad account the connected Reddit user can reach, with &#x60;businessId&#x60;, &#x60;approvalStatus&#x60; (Reddit&#39;s &#x60;admin_approval&#x60;), &#x60;timezone&#x60; and &#x60;type&#x60;.  ### Selection (&#x60;selected&#x60;)  Every listed ad account carries &#x60;selected&#x60;: whether it is in the connection&#39;s ad-account selection. That is the ad accounts picked at connect time or in the dashboard picker, the ones Zernio syncs. On a connection without a selection every ad account is &#x60;selected: true&#x60;.  Writes through /v1/ads endpoints to an ad account with &#x60;selected: false&#x60; answer &#x60;403 ad_account_not_selected&#x60;. Add it to the selection first (dashboard picker, or &#x60;GET /v1/connect/{platform}/ads&#x60; with &#x60;adAccountIds&#x60;).  The list includes unselected ad accounts by default, except on a Meta or TikTok connection with a selection, which lists them only with &#x60;live&#x3D;true&#x60;. Pass &#x60;inScopeOnly&#x3D;true&#x60; to get only the ones this connection can use. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Account ID
        String adAccountId = "adAccountId_example"; // String | Filter response to a single platform ad account ID (e.g. `act_123` for Meta, advertiser_id for TikTok). Returns at most one item.
        Integer limit = 56; // Integer | Clamp the returned `accounts[]` length. Useful for typeahead pickers on agency tokens with hundreds of advertisers.
        Boolean inScopeOnly = false; // Boolean | `true` returns only the ad accounts this connection accepts as `adAccountId` on the other /v1/ads endpoints, i.e. those inside its ad-account selection (every item then has `selected: true`).  Without it, every ad account the login can reach is listed and `selected` flags selection membership. Exception: a Meta or TikTok connection with a selection lists unselected ad accounts only with `live=true`.  - Meta, LinkedIn, X, Reddit and TikTok: drops the ad accounts with `selected: false`; a connection without a selection keeps them all. - Google Ads: also drops customers the login reaches that are not on this connection (for example ones selected on another connection of the same login), which those endpoints answer with a 400. - Pinterest: no selection, so the list is unchanged.
        Boolean live = false; // Boolean | `true` lists the ad accounts the login reaches live from the platform instead of the stored catalog.  A Meta or TikTok connection with an ad-account selection stores only its selected ad accounts, so without `live=true` it lists only those (a stale catalog falls back to a live listing). With it, every reachable ad account is listed, the others with `selected: false`.
        try {
            ApiResponse<ListAdAccounts200Response> response = apiInstance.listAdAccountsWithHttpInfo(accountId, adAccountId, limit, inScopeOnly, live);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdAccounts");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Account ID | |
| **adAccountId** | **String**| Filter response to a single platform ad account ID (e.g. &#x60;act_123&#x60; for Meta, advertiser_id for TikTok). Returns at most one item. | [optional] |
| **limit** | **Integer**| Clamp the returned &#x60;accounts[]&#x60; length. Useful for typeahead pickers on agency tokens with hundreds of advertisers. | [optional] |
| **inScopeOnly** | **Boolean**| &#x60;true&#x60; returns only the ad accounts this connection accepts as &#x60;adAccountId&#x60; on the other /v1/ads endpoints, i.e. those inside its ad-account selection (every item then has &#x60;selected: true&#x60;).  Without it, every ad account the login can reach is listed and &#x60;selected&#x60; flags selection membership. Exception: a Meta or TikTok connection with a selection lists unselected ad accounts only with &#x60;live&#x3D;true&#x60;.  - Meta, LinkedIn, X, Reddit and TikTok: drops the ad accounts with &#x60;selected: false&#x60;; a connection without a selection keeps them all. - Google Ads: also drops customers the login reaches that are not on this connection (for example ones selected on another connection of the same login), which those endpoints answer with a 400. - Pinterest: no selection, so the list is unchanged. | [optional] [default to false] |
| **live** | **Boolean**| &#x60;true&#x60; lists the ad accounts the login reaches live from the platform instead of the stored catalog.  A Meta or TikTok connection with an ad-account selection stores only its selected ad accounts, so without &#x60;live&#x3D;true&#x60; it lists only those (a stale catalog falls back to a live listing). With it, every reachable ad account is listed, the others with &#x60;selected: false&#x60;. | [optional] [default to false] |

### Return type

ApiResponse<[**ListAdAccounts200Response**](ListAdAccounts200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **400** | Invalid request |  -  |
| **200** | Ad accounts |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **422** | Platform ads connection required (TikTok Ads, X Ads, code &#x60;ads_connection_required&#x60;), or Instagram missing linked Facebook account. Code &#x60;ads_no_ad_accounts&#x60;: the TikTok Ads connection is in place but its login has no advertiser accounts; create one in TikTok Ads Manager or grant access to it, then reconnect. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |


## listAdLabels

> ListAdLabels200Response listAdLabels(accountId, adAccountId, customerId, limit, after)

List ad labels

Lists the labels used to organise campaigns and ads in an ad account.  ### Meta  Pass &#x60;adAccountId&#x3D;act_&lt;n&gt;&#x60;. Rows are Meta&#39;s &#x60;/act_X/adlabels&#x60; returned verbatim (id, name, created/updated time), paginated with &#x60;limit&#x60; / &#x60;after&#x60;.  ### Google Ads  Pass the numeric customer id as &#x60;adAccountId&#x60; (optional when the connection has a single customer).  - Returns every non-removed label as a &#x60;GoogleAdLabel&#x60; in one page (&#x60;paging.after&#x60; is always null). - Reads are cached for 10 minutes. - When the shared Google quota is exhausted, the last successful result is served with &#x60;stale: true&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id. For Meta, the posting or ads variant used to resolve the token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>), or the Google Ads customer id (digits only).
        String customerId = "customerId_example"; // String | Google only. Alias of adAccountId, kept for existing callers.
        Integer limit = 25; // Integer | Meta only. Rows per page.
        String after = "after_example"; // String | Meta only. Cursor from paging.after of the previous page.
        try {
            ListAdLabels200Response result = apiInstance.listAdLabels(accountId, adAccountId, customerId, limit, after);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdLabels");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id. For Meta, the posting or ads variant used to resolve the token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;), or the Google Ads customer id (digits only). | [optional] |
| **customerId** | **String**| Google only. Alias of adAccountId, kept for existing callers. | [optional] |
| **limit** | **Integer**| Meta only. Rows per page. | [optional] [default to 25] |
| **after** | **String**| Meta only. Cursor from paging.after of the previous page. | [optional] |

### Return type

[**ListAdLabels200Response**](ListAdLabels200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Ad labels |  -  |
| **400** | Invalid request |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta and Google Ads accounts |  -  |

## listAdLabelsWithHttpInfo

> ApiResponse<ListAdLabels200Response> listAdLabels listAdLabelsWithHttpInfo(accountId, adAccountId, customerId, limit, after)

List ad labels

Lists the labels used to organise campaigns and ads in an ad account.  ### Meta  Pass &#x60;adAccountId&#x3D;act_&lt;n&gt;&#x60;. Rows are Meta&#39;s &#x60;/act_X/adlabels&#x60; returned verbatim (id, name, created/updated time), paginated with &#x60;limit&#x60; / &#x60;after&#x60;.  ### Google Ads  Pass the numeric customer id as &#x60;adAccountId&#x60; (optional when the connection has a single customer).  - Returns every non-removed label as a &#x60;GoogleAdLabel&#x60; in one page (&#x60;paging.after&#x60; is always null). - Reads are cached for 10 minutes. - When the shared Google quota is exhausted, the last successful result is served with &#x60;stale: true&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id. For Meta, the posting or ads variant used to resolve the token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>), or the Google Ads customer id (digits only).
        String customerId = "customerId_example"; // String | Google only. Alias of adAccountId, kept for existing callers.
        Integer limit = 25; // Integer | Meta only. Rows per page.
        String after = "after_example"; // String | Meta only. Cursor from paging.after of the previous page.
        try {
            ApiResponse<ListAdLabels200Response> response = apiInstance.listAdLabelsWithHttpInfo(accountId, adAccountId, customerId, limit, after);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdLabels");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id. For Meta, the posting or ads variant used to resolve the token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;), or the Google Ads customer id (digits only). | [optional] |
| **customerId** | **String**| Google only. Alias of adAccountId, kept for existing callers. | [optional] |
| **limit** | **Integer**| Meta only. Rows per page. | [optional] [default to 25] |
| **after** | **String**| Meta only. Cursor from paging.after of the previous page. | [optional] |

### Return type

ApiResponse<[**ListAdLabels200Response**](ListAdLabels200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Ad labels |  -  |
| **400** | Invalid request |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta and Google Ads accounts |  -  |


## listAdNegativeKeywordLists

> ListAdNegativeKeywordLists200Response listAdNegativeKeywordLists(accountId, adAccountId, customerId, platform)

List negative keyword lists

Lists the shared negative keyword lists in a Google Ads account, which you can apply to many campaigns at once.  Google Ads shared negative keyword lists (shared_set type NEGATIVE_KEYWORDS). Reads are cached for 10 minutes; quota exhaustion may return the last successful result for up to 7 days with stale&#x3D;true. Customer selection is limited to this connection and its account scope. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String customerId = "customerId_example"; // String | 
        String platform = "facebook"; // String | 
        try {
            ListAdNegativeKeywordLists200Response result = apiInstance.listAdNegativeKeywordLists(accountId, adAccountId, customerId, platform);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdNegativeKeywordLists");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**|  | |
| **adAccountId** | **String**|  | [optional] |
| **customerId** | **String**|  | [optional] |
| **platform** | **String**|  | [optional] [enum: facebook, instagram, tiktok, linkedin, pinterest, google, twitter, openai, reddit] |

### Return type

[**ListAdNegativeKeywordLists200Response**](ListAdNegativeKeywordLists200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful response. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access and permission to the selected account are required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | Ambiguous campaign or account selection. Use a profile-scoped key. A list still attached to a campaign may also be rejected by Google. The account may also be inactive or need reconnection (code ads_connection_required). Reconnect it and read GET /v1/accounts for its current ID before retrying. |  -  |
| **422** | Google Ads connection is missing or unavailable. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Available only on Google Ads. |  -  |

## listAdNegativeKeywordListsWithHttpInfo

> ApiResponse<ListAdNegativeKeywordLists200Response> listAdNegativeKeywordLists listAdNegativeKeywordListsWithHttpInfo(accountId, adAccountId, customerId, platform)

List negative keyword lists

Lists the shared negative keyword lists in a Google Ads account, which you can apply to many campaigns at once.  Google Ads shared negative keyword lists (shared_set type NEGATIVE_KEYWORDS). Reads are cached for 10 minutes; quota exhaustion may return the last successful result for up to 7 days with stale&#x3D;true. Customer selection is limited to this connection and its account scope. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String customerId = "customerId_example"; // String | 
        String platform = "facebook"; // String | 
        try {
            ApiResponse<ListAdNegativeKeywordLists200Response> response = apiInstance.listAdNegativeKeywordListsWithHttpInfo(accountId, adAccountId, customerId, platform);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdNegativeKeywordLists");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**|  | |
| **adAccountId** | **String**|  | [optional] |
| **customerId** | **String**|  | [optional] |
| **platform** | **String**|  | [optional] [enum: facebook, instagram, tiktok, linkedin, pinterest, google, twitter, openai, reddit] |

### Return type

ApiResponse<[**ListAdNegativeKeywordLists200Response**](ListAdNegativeKeywordLists200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful response. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access and permission to the selected account are required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | Ambiguous campaign or account selection. Use a profile-scoped key. A list still attached to a campaign may also be rejected by Google. The account may also be inactive or need reconnection (code ads_connection_required). Reconnect it and read GET /v1/accounts for its current ID before retrying. |  -  |
| **422** | Google Ads connection is missing or unavailable. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Available only on Google Ads. |  -  |


## listAdStudies

> ListAdStudies200Response listAdStudies(accountId, adAccountId, fields, limit, after)

A/B tests and lift studies

Lists the A/B tests and lift studies on a Meta ad account, with their timing and test groups.  Lists the ad account&#39;s A/B tests and lift studies (Meta&#39;s &#x60;/act_X/ad_studies&#x60;), rows returned verbatim. The default projection covers id, name, type, timing and cells with split percentages; &#x60;fields&#x60; is a raw-passthrough override.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        String fields = "id,name,type,cells{id,name,treatment_percentage}"; // String | Comma-separated Graph field override. Supports nested {} projections and Graph field modifiers, so a nested edge can be paged explicitly: without a .limit() modifier the expansion runs at the Meta default page size and the tail is dropped silently.
        Integer limit = 25; // Integer | Rows per page
        String after = "after_example"; // String | Cursor from paging.after of the previous page.
        try {
            ListAdStudies200Response result = apiInstance.listAdStudies(accountId, adAccountId, fields, limit, after);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdStudies");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |
| **fields** | **String**| Comma-separated Graph field override. Supports nested {} projections and Graph field modifiers, so a nested edge can be paged explicitly: without a .limit() modifier the expansion runs at the Meta default page size and the tail is dropped silently. | [optional] |
| **limit** | **Integer**| Rows per page | [optional] [default to 25] |
| **after** | **String**| Cursor from paging.after of the previous page. | [optional] |

### Return type

[**ListAdStudies200Response**](ListAdStudies200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Ad studies (raw Meta shape) |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## listAdStudiesWithHttpInfo

> ApiResponse<ListAdStudies200Response> listAdStudies listAdStudiesWithHttpInfo(accountId, adAccountId, fields, limit, after)

A/B tests and lift studies

Lists the A/B tests and lift studies on a Meta ad account, with their timing and test groups.  Lists the ad account&#39;s A/B tests and lift studies (Meta&#39;s &#x60;/act_X/ad_studies&#x60;), rows returned verbatim. The default projection covers id, name, type, timing and cells with split percentages; &#x60;fields&#x60; is a raw-passthrough override.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        String fields = "id,name,type,cells{id,name,treatment_percentage}"; // String | Comma-separated Graph field override. Supports nested {} projections and Graph field modifiers, so a nested edge can be paged explicitly: without a .limit() modifier the expansion runs at the Meta default page size and the tail is dropped silently.
        Integer limit = 25; // Integer | Rows per page
        String after = "after_example"; // String | Cursor from paging.after of the previous page.
        try {
            ApiResponse<ListAdStudies200Response> response = apiInstance.listAdStudiesWithHttpInfo(accountId, adAccountId, fields, limit, after);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdStudies");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |
| **fields** | **String**| Comma-separated Graph field override. Supports nested {} projections and Graph field modifiers, so a nested edge can be paged explicitly: without a .limit() modifier the expansion runs at the Meta default page size and the tail is dropped silently. | [optional] |
| **limit** | **Integer**| Rows per page | [optional] [default to 25] |
| **after** | **String**| Cursor from paging.after of the previous page. | [optional] |

### Return type

ApiResponse<[**ListAdStudies200Response**](ListAdStudies200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Ad studies (raw Meta shape) |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## listAdsBusinessCenters

> ListAdsBusinessCenters200Response listAdsBusinessCenters(accountId)

List TikTok Business Centers

Returns the TikTok Business Centers (BCs) the connected &#x60;tiktokads&#x60; account can read. Each BC reports its advertiser count so callers can build agency-style pickers without re-walking &#x60;/v1/ads/accounts&#x60; per BC.  TikTok-only. Solo advertisers (non-agency tokens) return an empty array. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | ID of the `tiktokads` (or parent `tiktok` posting) SocialAccount
        try {
            ListAdsBusinessCenters200Response result = apiInstance.listAdsBusinessCenters(accountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdsBusinessCenters");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| ID of the &#x60;tiktokads&#x60; (or parent &#x60;tiktok&#x60; posting) SocialAccount | |

### Return type

[**ListAdsBusinessCenters200Response**](ListAdsBusinessCenters200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Business centers |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | TikTok Ads not connected |  -  |

## listAdsBusinessCentersWithHttpInfo

> ApiResponse<ListAdsBusinessCenters200Response> listAdsBusinessCenters listAdsBusinessCentersWithHttpInfo(accountId)

List TikTok Business Centers

Returns the TikTok Business Centers (BCs) the connected &#x60;tiktokads&#x60; account can read. Each BC reports its advertiser count so callers can build agency-style pickers without re-walking &#x60;/v1/ads/accounts&#x60; per BC.  TikTok-only. Solo advertisers (non-agency tokens) return an empty array. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | ID of the `tiktokads` (or parent `tiktok` posting) SocialAccount
        try {
            ApiResponse<ListAdsBusinessCenters200Response> response = apiInstance.listAdsBusinessCentersWithHttpInfo(accountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdsBusinessCenters");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| ID of the &#x60;tiktokads&#x60; (or parent &#x60;tiktok&#x60; posting) SocialAccount | |

### Return type

ApiResponse<[**ListAdsBusinessCenters200Response**](ListAdsBusinessCenters200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Business centers |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | TikTok Ads not connected |  -  |


## listAdsInstagramAccounts

> ListAdsInstagramAccounts200Response listAdsInstagramAccounts(accountId, adAccountId)

List Instagram ad identities

Lists the Instagram accounts a Meta ad connection can run ads as, so you can pick the identity for a new ad.  Discovers identities through connected_instagram_accounts, Page linkage and Page-backed identities, with a best-effort business fallback. Business permission errors do not fail discovery. The resolved object uses the same profile-scoped resolver as ad creation; null means no identity was resolved. Format-specific observed-actor fallbacks at creative creation are not predicted.  Instagram accounts and Pages that other businesses share with the ad account&#39;s business as partner assets are listed with source business_partner, and Pages the ad account promotes with source promote_pages. These reads are best effort: a failure there never fails discovery. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Meta Ads or Facebook SocialAccount ID.
        String adAccountId = "adAccountId_example"; // String | Meta ad account ID including the act_ prefix.
        try {
            ListAdsInstagramAccounts200Response result = apiInstance.listAdsInstagramAccounts(accountId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdsInstagramAccounts");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Meta Ads or Facebook SocialAccount ID. | |
| **adAccountId** | **String**| Meta ad account ID including the act_ prefix. | |

### Return type

[**ListAdsInstagramAccounts200Response**](ListAdsInstagramAccounts200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Instagram identities and Page linkage. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The account or Meta asset is not accessible. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **501** | Only supported on Meta Ads and Facebook accounts. |  -  |

## listAdsInstagramAccountsWithHttpInfo

> ApiResponse<ListAdsInstagramAccounts200Response> listAdsInstagramAccounts listAdsInstagramAccountsWithHttpInfo(accountId, adAccountId)

List Instagram ad identities

Lists the Instagram accounts a Meta ad connection can run ads as, so you can pick the identity for a new ad.  Discovers identities through connected_instagram_accounts, Page linkage and Page-backed identities, with a best-effort business fallback. Business permission errors do not fail discovery. The resolved object uses the same profile-scoped resolver as ad creation; null means no identity was resolved. Format-specific observed-actor fallbacks at creative creation are not predicted.  Instagram accounts and Pages that other businesses share with the ad account&#39;s business as partner assets are listed with source business_partner, and Pages the ad account promotes with source promote_pages. These reads are best effort: a failure there never fails discovery. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Meta Ads or Facebook SocialAccount ID.
        String adAccountId = "adAccountId_example"; // String | Meta ad account ID including the act_ prefix.
        try {
            ApiResponse<ListAdsInstagramAccounts200Response> response = apiInstance.listAdsInstagramAccountsWithHttpInfo(accountId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdsInstagramAccounts");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Meta Ads or Facebook SocialAccount ID. | |
| **adAccountId** | **String**| Meta ad account ID including the act_ prefix. | |

### Return type

ApiResponse<[**ListAdsInstagramAccounts200Response**](ListAdsInstagramAccounts200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Instagram identities and Page linkage. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The account or Meta asset is not accessible. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **501** | Only supported on Meta Ads and Facebook accounts. |  -  |


## listAdsInstagramPosts

> ListAdsInstagramPosts200Response listAdsInstagramPosts(accountId, adAccountId, igUserId, limit, after)

List Instagram posts to boost

Lists posts from the Instagram account a Meta ad connection can reach, so you can boost one as an ad.  An existing Instagram post can be boosted this way without connecting the Instagram account separately. Each &#x60;posts[].id&#x60; is the existing-post id to send as &#x60;platformPostId&#x60; when creating the ad; Meta turns it into &#x60;source_instagram_media_id&#x60; on the creative.  Identity resolution reuses the same resolver as &#x60;/v1/ads/instagram-accounts&#x60;. &#x60;igUserId&#x60; is always checked against the identities the connection can reach and is never trusted as sent.  ### When no identity is reachable  The endpoint fails instead of returning an empty list, and the two causes stay apart:  - &#x60;403 reconnect_required&#x60;: the connection predates Instagram access, and the account must be reconnected granting Instagram access. Meta then omits &#x60;instagram_business_account&#x60; from the Page read rather than erroring, so it looks identical to having no data. - &#x60;422 instagram_business_account_unresolved&#x60;: the Page genuinely has no Instagram professional account linked. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Meta Ads, Facebook or Instagram SocialAccount ID.
        String adAccountId = "adAccountId_example"; // String | Meta ad account ID including the act_ prefix. Narrows identity resolution to the Instagram accounts reachable from this ad account.
        String igUserId = "igUserId_example"; // String | Instagram identity to list. Must be one this connection can reach, otherwise the request is rejected with a 400.
        Integer limit = 25; // Integer | Number of posts to return per page.
        String after = "after_example"; // String | Opaque Meta cursor from a previous response's paging.after.
        try {
            ListAdsInstagramPosts200Response result = apiInstance.listAdsInstagramPosts(accountId, adAccountId, igUserId, limit, after);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdsInstagramPosts");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Meta Ads, Facebook or Instagram SocialAccount ID. | |
| **adAccountId** | **String**| Meta ad account ID including the act_ prefix. Narrows identity resolution to the Instagram accounts reachable from this ad account. | [optional] |
| **igUserId** | **String**| Instagram identity to list. Must be one this connection can reach, otherwise the request is rejected with a 400. | [optional] |
| **limit** | **Integer**| Number of posts to return per page. | [optional] [default to 25] |
| **after** | **String**| Opaque Meta cursor from a previous response&#39;s paging.after. | [optional] |

### Return type

[**ListAdsInstagramPosts200Response**](ListAdsInstagramPosts200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Instagram posts available to boost. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The connection predates Instagram access (code reconnect_required) and must be reconnected, or the Meta asset is not accessible. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | The Facebook Page has no linked Instagram professional account (code instagram_business_account_unresolved), or the connection has no Page selected and no adAccountId was passed (code linked_account_required). |  -  |
| **501** | Only supported on Meta Ads, Facebook and Instagram accounts. |  -  |

## listAdsInstagramPostsWithHttpInfo

> ApiResponse<ListAdsInstagramPosts200Response> listAdsInstagramPosts listAdsInstagramPostsWithHttpInfo(accountId, adAccountId, igUserId, limit, after)

List Instagram posts to boost

Lists posts from the Instagram account a Meta ad connection can reach, so you can boost one as an ad.  An existing Instagram post can be boosted this way without connecting the Instagram account separately. Each &#x60;posts[].id&#x60; is the existing-post id to send as &#x60;platformPostId&#x60; when creating the ad; Meta turns it into &#x60;source_instagram_media_id&#x60; on the creative.  Identity resolution reuses the same resolver as &#x60;/v1/ads/instagram-accounts&#x60;. &#x60;igUserId&#x60; is always checked against the identities the connection can reach and is never trusted as sent.  ### When no identity is reachable  The endpoint fails instead of returning an empty list, and the two causes stay apart:  - &#x60;403 reconnect_required&#x60;: the connection predates Instagram access, and the account must be reconnected granting Instagram access. Meta then omits &#x60;instagram_business_account&#x60; from the Page read rather than erroring, so it looks identical to having no data. - &#x60;422 instagram_business_account_unresolved&#x60;: the Page genuinely has no Instagram professional account linked. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Meta Ads, Facebook or Instagram SocialAccount ID.
        String adAccountId = "adAccountId_example"; // String | Meta ad account ID including the act_ prefix. Narrows identity resolution to the Instagram accounts reachable from this ad account.
        String igUserId = "igUserId_example"; // String | Instagram identity to list. Must be one this connection can reach, otherwise the request is rejected with a 400.
        Integer limit = 25; // Integer | Number of posts to return per page.
        String after = "after_example"; // String | Opaque Meta cursor from a previous response's paging.after.
        try {
            ApiResponse<ListAdsInstagramPosts200Response> response = apiInstance.listAdsInstagramPostsWithHttpInfo(accountId, adAccountId, igUserId, limit, after);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdsInstagramPosts");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Meta Ads, Facebook or Instagram SocialAccount ID. | |
| **adAccountId** | **String**| Meta ad account ID including the act_ prefix. Narrows identity resolution to the Instagram accounts reachable from this ad account. | [optional] |
| **igUserId** | **String**| Instagram identity to list. Must be one this connection can reach, otherwise the request is rejected with a 400. | [optional] |
| **limit** | **Integer**| Number of posts to return per page. | [optional] [default to 25] |
| **after** | **String**| Opaque Meta cursor from a previous response&#39;s paging.after. | [optional] |

### Return type

ApiResponse<[**ListAdsInstagramPosts200Response**](ListAdsInstagramPosts200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Instagram posts available to boost. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The connection predates Instagram access (code reconnect_required) and must be reconnected, or the Meta asset is not accessible. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | The Facebook Page has no linked Instagram professional account (code instagram_business_account_unresolved), or the connection has no Page selected and no adAccountId was passed (code linked_account_required). |  -  |
| **501** | Only supported on Meta Ads, Facebook and Instagram accounts. |  -  |


## listAdvertisableApplications

> ListAdvertisableApplications200Response listAdvertisableApplications(accountId, adAccountId)

List advertisable apps

Lists the mobile apps a Meta ad account can promote, with their platforms and store links, for app install campaigns.  Lists applications available to a Meta ad account, their supported platforms and unmodified object store URLs. A listed app still needs a configured mobile platform and store URL to run install promotion. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Meta Ads or Facebook SocialAccount ID.
        String adAccountId = "adAccountId_example"; // String | Meta ad account ID including the act_ prefix.
        try {
            ListAdvertisableApplications200Response result = apiInstance.listAdvertisableApplications(accountId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdvertisableApplications");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Meta Ads or Facebook SocialAccount ID. | |
| **adAccountId** | **String**| Meta ad account ID including the act_ prefix. | |

### Return type

[**ListAdvertisableApplications200Response**](ListAdvertisableApplications200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Applications available for promotion. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The account or Meta asset is not accessible.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **501** | Only supported on Meta Ads and Facebook accounts. |  -  |

## listAdvertisableApplicationsWithHttpInfo

> ApiResponse<ListAdvertisableApplications200Response> listAdvertisableApplications listAdvertisableApplicationsWithHttpInfo(accountId, adAccountId)

List advertisable apps

Lists the mobile apps a Meta ad account can promote, with their platforms and store links, for app install campaigns.  Lists applications available to a Meta ad account, their supported platforms and unmodified object store URLs. A listed app still needs a configured mobile platform and store URL to run install promotion. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Meta Ads or Facebook SocialAccount ID.
        String adAccountId = "adAccountId_example"; // String | Meta ad account ID including the act_ prefix.
        try {
            ApiResponse<ListAdvertisableApplications200Response> response = apiInstance.listAdvertisableApplicationsWithHttpInfo(accountId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listAdvertisableApplications");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Meta Ads or Facebook SocialAccount ID. | |
| **adAccountId** | **String**| Meta ad account ID including the act_ prefix. | |

### Return type

ApiResponse<[**ListAdvertisableApplications200Response**](ListAdvertisableApplications200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Applications available for promotion. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The account or Meta asset is not accessible.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **501** | Only supported on Meta Ads and Facebook accounts. |  -  |


## listCustomConversions

> ListAdCustomConversions200Response listCustomConversions(accountId, adAccountId)

List custom conversions

The first path of &#x60;GET /v1/ads/conversions/custom-conversions&#x60; (&#x60;listAdCustomConversions&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Meta ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        try {
            ListAdCustomConversions200Response result = apiInstance.listCustomConversions(accountId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listCustomConversions");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Meta ads SocialAccount id. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |

### Return type

[**ListAdCustomConversions200Response**](ListAdCustomConversions200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Custom conversions |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required, or the token lacks the ads permissions.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected. |  -  |

## listCustomConversionsWithHttpInfo

> ApiResponse<ListAdCustomConversions200Response> listCustomConversions listCustomConversionsWithHttpInfo(accountId, adAccountId)

List custom conversions

The first path of &#x60;GET /v1/ads/conversions/custom-conversions&#x60; (&#x60;listAdCustomConversions&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Meta ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        try {
            ApiResponse<ListAdCustomConversions200Response> response = apiInstance.listCustomConversionsWithHttpInfo(accountId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listCustomConversions");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Meta ads SocialAccount id. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |

### Return type

ApiResponse<[**ListAdCustomConversions200Response**](ListAdCustomConversions200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Custom conversions |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required, or the token lacks the ads permissions.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected. |  -  |


## listHighDemandPeriods

> ListHighDemandPeriods200Response listHighDemandPeriods(accountId, campaignId, adSetId, limit, after)

List high-demand periods

Lists the scheduled budget increases set on a Meta campaign or ad set.  Scheduled budget increases (Meta&#39;s budget-scheduling API). The Graph edge lives on the campaign and ad-set nodes only, so exactly one of &#x60;campaignId&#x60; / &#x60;adSetId&#x60; (platform ids) is required. Rows returned verbatim (budget_value, budget_value_type, time window, recurrence).

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String campaignId = "campaignId_example"; // String | Platform campaign id. Exactly one of campaignId / adSetId.
        String adSetId = "adSetId_example"; // String | Platform ad set id. Exactly one of campaignId / adSetId.
        Integer limit = 25; // Integer | Rows per page
        String after = "after_example"; // String | Cursor from paging.after of the previous page.
        try {
            ListHighDemandPeriods200Response result = apiInstance.listHighDemandPeriods(accountId, campaignId, adSetId, limit, after);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listHighDemandPeriods");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **campaignId** | **String**| Platform campaign id. Exactly one of campaignId / adSetId. | [optional] |
| **adSetId** | **String**| Platform ad set id. Exactly one of campaignId / adSetId. | [optional] |
| **limit** | **Integer**| Rows per page | [optional] [default to 25] |
| **after** | **String**| Cursor from paging.after of the previous page. | [optional] |

### Return type

[**ListHighDemandPeriods200Response**](ListHighDemandPeriods200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Budget schedules (raw Meta shape) |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## listHighDemandPeriodsWithHttpInfo

> ApiResponse<ListHighDemandPeriods200Response> listHighDemandPeriods listHighDemandPeriodsWithHttpInfo(accountId, campaignId, adSetId, limit, after)

List high-demand periods

Lists the scheduled budget increases set on a Meta campaign or ad set.  Scheduled budget increases (Meta&#39;s budget-scheduling API). The Graph edge lives on the campaign and ad-set nodes only, so exactly one of &#x60;campaignId&#x60; / &#x60;adSetId&#x60; (platform ids) is required. Rows returned verbatim (budget_value, budget_value_type, time window, recurrence).

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String campaignId = "campaignId_example"; // String | Platform campaign id. Exactly one of campaignId / adSetId.
        String adSetId = "adSetId_example"; // String | Platform ad set id. Exactly one of campaignId / adSetId.
        Integer limit = 25; // Integer | Rows per page
        String after = "after_example"; // String | Cursor from paging.after of the previous page.
        try {
            ApiResponse<ListHighDemandPeriods200Response> response = apiInstance.listHighDemandPeriodsWithHttpInfo(accountId, campaignId, adSetId, limit, after);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listHighDemandPeriods");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **campaignId** | **String**| Platform campaign id. Exactly one of campaignId / adSetId. | [optional] |
| **adSetId** | **String**| Platform ad set id. Exactly one of campaignId / adSetId. | [optional] |
| **limit** | **Integer**| Rows per page | [optional] [default to 25] |
| **after** | **String**| Cursor from paging.after of the previous page. | [optional] |

### Return type

ApiResponse<[**ListHighDemandPeriods200Response**](ListHighDemandPeriods200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Budget schedules (raw Meta shape) |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## listMetaBusinessUsers

> ListMetaBusinessUsers200Response listMetaBusinessUsers(accountId, businessId)

Business users

Lists the people and system users of a Meta business portfolio, with the ids you need to assign them to Pages or ad accounts.  People and system users of a Meta business portfolio, with the business-scoped ids that &#x60;POST /v1/ads/accounts/users&#x60; and &#x60;POST /v1/ads/page-users&#x60; take. The connected Meta user must be an admin of the portfolio.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String businessId = "businessId_example"; // String | Meta business portfolio id.
        try {
            ListMetaBusinessUsers200Response result = apiInstance.listMetaBusinessUsers(accountId, businessId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listMetaBusinessUsers");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **businessId** | **String**| Meta business portfolio id. | |

### Return type

[**ListMetaBusinessUsers200Response**](ListMetaBusinessUsers200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Business users |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Meta refused: the token lacks business_management or business admin access. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## listMetaBusinessUsersWithHttpInfo

> ApiResponse<ListMetaBusinessUsers200Response> listMetaBusinessUsers listMetaBusinessUsersWithHttpInfo(accountId, businessId)

Business users

Lists the people and system users of a Meta business portfolio, with the ids you need to assign them to Pages or ad accounts.  People and system users of a Meta business portfolio, with the business-scoped ids that &#x60;POST /v1/ads/accounts/users&#x60; and &#x60;POST /v1/ads/page-users&#x60; take. The connected Meta user must be an admin of the portfolio.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String businessId = "businessId_example"; // String | Meta business portfolio id.
        try {
            ApiResponse<ListMetaBusinessUsers200Response> response = apiInstance.listMetaBusinessUsersWithHttpInfo(accountId, businessId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listMetaBusinessUsers");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **businessId** | **String**| Meta business portfolio id. | |

### Return type

ApiResponse<[**ListMetaBusinessUsers200Response**](ListMetaBusinessUsers200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Business users |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Meta refused: the token lacks business_management or business admin access. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## listMetaBusinesses

> ListMetaBusinesses200Response listMetaBusinesses(accountId, limit, after)

Businesses list

Lists the Meta business portfolios the connected user belongs to, with their verification status.  Business Manager portfolios the connected Meta user belongs to (Meta&#39;s &#x60;/me/businesses&#x60;), rows returned verbatim (id, name, verification_status, created_time). Token-scoped, so no &#x60;adAccountId&#x60; is needed. For TikTok Business Centers use &#x60;GET /v1/ads/business-centers&#x60;.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        Integer limit = 25; // Integer | Rows per page
        String after = "after_example"; // String | Cursor from paging.after of the previous page.
        try {
            ListMetaBusinesses200Response result = apiInstance.listMetaBusinesses(accountId, limit, after);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listMetaBusinesses");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **limit** | **Integer**| Rows per page | [optional] [default to 25] |
| **after** | **String**| Cursor from paging.after of the previous page. | [optional] |

### Return type

[**ListMetaBusinesses200Response**](ListMetaBusinesses200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Businesses (raw Meta shape) |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## listMetaBusinessesWithHttpInfo

> ApiResponse<ListMetaBusinesses200Response> listMetaBusinesses listMetaBusinessesWithHttpInfo(accountId, limit, after)

Businesses list

Lists the Meta business portfolios the connected user belongs to, with their verification status.  Business Manager portfolios the connected Meta user belongs to (Meta&#39;s &#x60;/me/businesses&#x60;), rows returned verbatim (id, name, verification_status, created_time). Token-scoped, so no &#x60;adAccountId&#x60; is needed. For TikTok Business Centers use &#x60;GET /v1/ads/business-centers&#x60;.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        Integer limit = 25; // Integer | Rows per page
        String after = "after_example"; // String | Cursor from paging.after of the previous page.
        try {
            ApiResponse<ListMetaBusinesses200Response> response = apiInstance.listMetaBusinessesWithHttpInfo(accountId, limit, after);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listMetaBusinesses");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **limit** | **Integer**| Rows per page | [optional] [default to 25] |
| **after** | **String**| Cursor from paging.after of the previous page. | [optional] |

### Return type

ApiResponse<[**ListMetaBusinesses200Response**](ListMetaBusinesses200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Businesses (raw Meta shape) |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## listPageUsers

> ListPageUsers200Response listPageUsers(accountId, pageId, businessId)

Page users of a business

Lists the people in a business portfolio who are assigned to a Facebook Page it owns or was shared as a partner.  People of a business portfolio assigned to a Facebook Page the portfolio owns or was granted as a partner (&#x60;POST /v1/accounts/{accountId}/business-partners&#x60; on the owner side).

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String pageId = "pageId_example"; // String | Facebook Page id.
        String businessId = "businessId_example"; // String | Business portfolio whose people to list.
        try {
            ListPageUsers200Response result = apiInstance.listPageUsers(accountId, pageId, businessId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listPageUsers");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **pageId** | **String**| Facebook Page id. | |
| **businessId** | **String**| Business portfolio whose people to list. | |

### Return type

[**ListPageUsers200Response**](ListPageUsers200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Assigned users |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Meta refused: the token lacks business_management or business admin access. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## listPageUsersWithHttpInfo

> ApiResponse<ListPageUsers200Response> listPageUsers listPageUsersWithHttpInfo(accountId, pageId, businessId)

Page users of a business

Lists the people in a business portfolio who are assigned to a Facebook Page it owns or was shared as a partner.  People of a business portfolio assigned to a Facebook Page the portfolio owns or was granted as a partner (&#x60;POST /v1/accounts/{accountId}/business-partners&#x60; on the owner side).

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String pageId = "pageId_example"; // String | Facebook Page id.
        String businessId = "businessId_example"; // String | Business portfolio whose people to list.
        try {
            ApiResponse<ListPageUsers200Response> response = apiInstance.listPageUsersWithHttpInfo(accountId, pageId, businessId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listPageUsers");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **pageId** | **String**| Facebook Page id. | |
| **businessId** | **String**| Business portfolio whose people to list. | |

### Return type

ApiResponse<[**ListPageUsers200Response**](ListPageUsers200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Assigned users |  -  |
| **400** | Invalid input, or Meta rejected the query |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Meta refused: the token lacks business_management or business admin access. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## listTikTokAdPixels

> ListTikTokAdPixels200Response listTikTokAdPixels(accountId, adAccountId, advertiserId, code)

List TikTok ad pixels

Lists pixels and their supported optimization events for a connected TikTok Ads account. The advertiser defaults to the first advertiser on the connection. Reconnect if Pixel Management permission has not been granted.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount ID.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (TikTok advertiser id, digits only). Defaults to the first advertiser on the connection.
        String advertiserId = "advertiserId_example"; // String | Alias of adAccountId, kept for existing callers
        String code = "code_example"; // String | Filter by a Pixel Code.
        try {
            ListTikTokAdPixels200Response result = apiInstance.listTikTokAdPixels(accountId, adAccountId, advertiserId, code);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listTikTokAdPixels");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount ID. | |
| **adAccountId** | **String**| Platform ad account ID (TikTok advertiser id, digits only). Defaults to the first advertiser on the connection. | [optional] |
| **advertiserId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |
| **code** | **String**| Filter by a Pixel Code. | [optional] |

### Return type

[**ListTikTokAdPixels200Response**](ListTikTokAdPixels200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | TikTok pixels. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **422** | Pixel Management permission is missing (code reconnect_required). Reconnect TikTok Ads to grant it. |  -  |

## listTikTokAdPixelsWithHttpInfo

> ApiResponse<ListTikTokAdPixels200Response> listTikTokAdPixels listTikTokAdPixelsWithHttpInfo(accountId, adAccountId, advertiserId, code)

List TikTok ad pixels

Lists pixels and their supported optimization events for a connected TikTok Ads account. The advertiser defaults to the first advertiser on the connection. Reconnect if Pixel Management permission has not been granted.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount ID.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (TikTok advertiser id, digits only). Defaults to the first advertiser on the connection.
        String advertiserId = "advertiserId_example"; // String | Alias of adAccountId, kept for existing callers
        String code = "code_example"; // String | Filter by a Pixel Code.
        try {
            ApiResponse<ListTikTokAdPixels200Response> response = apiInstance.listTikTokAdPixelsWithHttpInfo(accountId, adAccountId, advertiserId, code);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listTikTokAdPixels");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount ID. | |
| **adAccountId** | **String**| Platform ad account ID (TikTok advertiser id, digits only). Defaults to the first advertiser on the connection. | [optional] |
| **advertiserId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |
| **code** | **String**| Filter by a Pixel Code. | [optional] |

### Return type

ApiResponse<[**ListTikTokAdPixels200Response**](ListTikTokAdPixels200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | TikTok pixels. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **422** | Pixel Management permission is missing (code reconnect_required). Reconnect TikTok Ads to grant it. |  -  |


## listValueRuleSets

> ListValueRuleSets200Response listValueRuleSets(accountId, adAccountId, limit, after)

List value rule sets

Lists a Meta ad account&#39;s value rule sets, which raise or lower bids for audience segments you value differently.  Lists the ad account&#39;s value rule sets (Meta&#39;s &#x60;/act_X/value_rule_set&#x60;). A value rule set adjusts the auction bid up or down for audience segments you value differently; attach one to an ad set with &#x60;valueRuleSetId&#x60; on &#x60;POST /v1/ads/create&#x60; or &#x60;PUT /v1/ads/ad-sets/{adSetId}&#x60;.  Rows are returned in the same camelCase shape the &#x60;PUT&#x60; body takes, ids included, so a set round-trips 1:1: **the update is a full replace, not a patch**, so you GET, mutate and send the whole thing back.  Limits: 6 rule sets per ad account, 10 rules per set, 4 criteria per rule.  **Rule order is semantic.** Rules are evaluated in array order and only the FIRST matching rule adjusts the bid for an overlapping audience. The order you send is the order that is stored and returned.  Eligibility: value rule sets apply only to ad sets on the &#x60;LOWEST_COST_WITHOUT_CAP&#x60; (auto-bid) or &#x60;COST_CAP&#x60; bid strategies. Meta rejects the rest server-side.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        Integer limit = 25; // Integer | Rows per page
        String after = "after_example"; // String | Cursor from paging.after of the previous page. Meta does not document paging on this edge; `after` comes back null when it omits cursors.
        try {
            ListValueRuleSets200Response result = apiInstance.listValueRuleSets(accountId, adAccountId, limit, after);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listValueRuleSets");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |
| **limit** | **Integer**| Rows per page | [optional] [default to 25] |
| **after** | **String**| Cursor from paging.after of the previous page. Meta does not document paging on this edge; &#x60;after&#x60; comes back null when it omits cursors. | [optional] |

### Return type

[**ListValueRuleSets200Response**](ListValueRuleSets200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Value rule sets |  -  |
| **400** | Invalid input, or Meta rejected the query. Meta answers a bad rule-set id with GraphMethodException code 100 / subcode 33, which is indistinguishable between not-found, no-permission, and account-not-enabled. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## listValueRuleSetsWithHttpInfo

> ApiResponse<ListValueRuleSets200Response> listValueRuleSets listValueRuleSetsWithHttpInfo(accountId, adAccountId, limit, after)

List value rule sets

Lists a Meta ad account&#39;s value rule sets, which raise or lower bids for audience segments you value differently.  Lists the ad account&#39;s value rule sets (Meta&#39;s &#x60;/act_X/value_rule_set&#x60;). A value rule set adjusts the auction bid up or down for audience segments you value differently; attach one to an ad set with &#x60;valueRuleSetId&#x60; on &#x60;POST /v1/ads/create&#x60; or &#x60;PUT /v1/ads/ad-sets/{adSetId}&#x60;.  Rows are returned in the same camelCase shape the &#x60;PUT&#x60; body takes, ids included, so a set round-trips 1:1: **the update is a full replace, not a patch**, so you GET, mutate and send the whole thing back.  Limits: 6 rule sets per ad account, 10 rules per set, 4 criteria per rule.  **Rule order is semantic.** Rules are evaluated in array order and only the FIRST matching rule adjusts the bid for an overlapping audience. The order you send is the order that is stored and returned.  Eligibility: value rule sets apply only to ad sets on the &#x60;LOWEST_COST_WITHOUT_CAP&#x60; (auto-bid) or &#x60;COST_CAP&#x60; bid strategies. Meta rejects the rest server-side.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        Integer limit = 25; // Integer | Rows per page
        String after = "after_example"; // String | Cursor from paging.after of the previous page. Meta does not document paging on this edge; `after` comes back null when it omits cursors.
        try {
            ApiResponse<ListValueRuleSets200Response> response = apiInstance.listValueRuleSetsWithHttpInfo(accountId, adAccountId, limit, after);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#listValueRuleSets");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id (posting or ads variant) used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |
| **limit** | **Integer**| Rows per page | [optional] [default to 25] |
| **after** | **String**| Cursor from paging.after of the previous page. Meta does not document paging on this edge; &#x60;after&#x60; comes back null when it omits cursors. | [optional] |

### Return type

ApiResponse<[**ListValueRuleSets200Response**](ListValueRuleSets200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Value rule sets |  -  |
| **400** | Invalid input, or Meta rejected the query. Meta answers a bad rule-set id with GraphMethodException code 100 / subcode 33, which is indistinguishable between not-found, no-permission, and account-not-enabled. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## removeAccountCallAsset

> RemoveAccountCallout200Response removeAccountCallAsset(accountId, assetId, stage, adAccountId, customerId)

Remove account call asset

Detaches a call asset from the Google Ads account level, leaving it on any campaigns or ad groups that still use it.  Removes the customer_asset attachment only. The underlying shared asset and its campaign or ad-group attachments remain. Fields go in the query string. A JSON body with the same fields is also accepted and, when sent, the query string is ignored. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Google Ads connection id.
        String assetId = "assetId_example"; // String | Numeric Google Ads asset id.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        try {
            RemoveAccountCallout200Response result = apiInstance.removeAccountCallAsset(accountId, assetId, stage, adAccountId, customerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#removeAccountCallAsset");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Google Ads connection id. | |
| **assetId** | **String**| Numeric Google Ads asset id. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |

### Return type

[**RemoveAccountCallout200Response**](RemoveAccountCallout200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## removeAccountCallAssetWithHttpInfo

> ApiResponse<RemoveAccountCallout200Response> removeAccountCallAsset removeAccountCallAssetWithHttpInfo(accountId, assetId, stage, adAccountId, customerId)

Remove account call asset

Detaches a call asset from the Google Ads account level, leaving it on any campaigns or ad groups that still use it.  Removes the customer_asset attachment only. The underlying shared asset and its campaign or ad-group attachments remain. Fields go in the query string. A JSON body with the same fields is also accepted and, when sent, the query string is ignored. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Google Ads connection id.
        String assetId = "assetId_example"; // String | Numeric Google Ads asset id.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        try {
            ApiResponse<RemoveAccountCallout200Response> response = apiInstance.removeAccountCallAssetWithHttpInfo(accountId, assetId, stage, adAccountId, customerId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#removeAccountCallAsset");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Google Ads connection id. | |
| **assetId** | **String**| Numeric Google Ads asset id. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |

### Return type

ApiResponse<[**RemoveAccountCallout200Response**](RemoveAccountCallout200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## removeAccountCallout

> RemoveAccountCallout200Response removeAccountCallout(accountId, assetId, stage, adAccountId, customerId)

Remove account callout

Detaches a callout from the Google Ads account level, leaving it on any campaigns or ad groups that still use it.  Removes the customer_asset attachment only. The underlying shared asset and its campaign or ad-group attachments remain. Fields go in the query string. A JSON body with the same fields is also accepted and, when sent, the query string is ignored. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Google Ads connection id.
        String assetId = "assetId_example"; // String | Numeric Google Ads asset id.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        try {
            RemoveAccountCallout200Response result = apiInstance.removeAccountCallout(accountId, assetId, stage, adAccountId, customerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#removeAccountCallout");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Google Ads connection id. | |
| **assetId** | **String**| Numeric Google Ads asset id. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |

### Return type

[**RemoveAccountCallout200Response**](RemoveAccountCallout200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## removeAccountCalloutWithHttpInfo

> ApiResponse<RemoveAccountCallout200Response> removeAccountCallout removeAccountCalloutWithHttpInfo(accountId, assetId, stage, adAccountId, customerId)

Remove account callout

Detaches a callout from the Google Ads account level, leaving it on any campaigns or ad groups that still use it.  Removes the customer_asset attachment only. The underlying shared asset and its campaign or ad-group attachments remain. Fields go in the query string. A JSON body with the same fields is also accepted and, when sent, the query string is ignored. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Google Ads connection id.
        String assetId = "assetId_example"; // String | Numeric Google Ads asset id.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        try {
            ApiResponse<RemoveAccountCallout200Response> response = apiInstance.removeAccountCalloutWithHttpInfo(accountId, assetId, stage, adAccountId, customerId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#removeAccountCallout");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Google Ads connection id. | |
| **assetId** | **String**| Numeric Google Ads asset id. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |

### Return type

ApiResponse<[**RemoveAccountCallout200Response**](RemoveAccountCallout200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## removeAccountSitelink

> RemoveAccountCallout200Response removeAccountSitelink(accountId, assetId, stage, adAccountId, customerId)

Remove account sitelink

Detaches a sitelink from the Google Ads account level, leaving it on any campaigns or ad groups that still use it.  Removes the customer_asset attachment only. The underlying shared asset and its campaign or ad-group attachments remain. Fields go in the query string. A JSON body with the same fields is also accepted and, when sent, the query string is ignored. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Google Ads connection id.
        String assetId = "assetId_example"; // String | Numeric Google Ads asset id.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        try {
            RemoveAccountCallout200Response result = apiInstance.removeAccountSitelink(accountId, assetId, stage, adAccountId, customerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#removeAccountSitelink");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Google Ads connection id. | |
| **assetId** | **String**| Numeric Google Ads asset id. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |

### Return type

[**RemoveAccountCallout200Response**](RemoveAccountCallout200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## removeAccountSitelinkWithHttpInfo

> ApiResponse<RemoveAccountCallout200Response> removeAccountSitelink removeAccountSitelinkWithHttpInfo(accountId, assetId, stage, adAccountId, customerId)

Remove account sitelink

Detaches a sitelink from the Google Ads account level, leaving it on any campaigns or ad groups that still use it.  Removes the customer_asset attachment only. The underlying shared asset and its campaign or ad-group attachments remain. Fields go in the query string. A JSON body with the same fields is also accepted and, when sent, the query string is ignored. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Google Ads connection id.
        String assetId = "assetId_example"; // String | Numeric Google Ads asset id.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        try {
            ApiResponse<RemoveAccountCallout200Response> response = apiInstance.removeAccountSitelinkWithHttpInfo(accountId, assetId, stage, adAccountId, customerId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#removeAccountSitelink");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Google Ads connection id. | |
| **assetId** | **String**| Numeric Google Ads asset id. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |

### Return type

ApiResponse<[**RemoveAccountCallout200Response**](RemoveAccountCallout200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## removeAccountStructuredSnippet

> RemoveAccountCallout200Response removeAccountStructuredSnippet(accountId, assetId, stage, adAccountId, customerId)

Remove account snippet

Detaches a structured snippet from the Google Ads account level, leaving it on any campaigns or ad groups that still use it.  Removes the customer_asset attachment only. The underlying shared asset and its campaign or ad-group attachments remain. Fields go in the query string. A JSON body with the same fields is also accepted and, when sent, the query string is ignored. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Google Ads connection id.
        String assetId = "assetId_example"; // String | Numeric Google Ads asset id.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        try {
            RemoveAccountCallout200Response result = apiInstance.removeAccountStructuredSnippet(accountId, assetId, stage, adAccountId, customerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#removeAccountStructuredSnippet");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Google Ads connection id. | |
| **assetId** | **String**| Numeric Google Ads asset id. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |

### Return type

[**RemoveAccountCallout200Response**](RemoveAccountCallout200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## removeAccountStructuredSnippetWithHttpInfo

> ApiResponse<RemoveAccountCallout200Response> removeAccountStructuredSnippet removeAccountStructuredSnippetWithHttpInfo(accountId, assetId, stage, adAccountId, customerId)

Remove account snippet

Detaches a structured snippet from the Google Ads account level, leaving it on any campaigns or ad groups that still use it.  Removes the customer_asset attachment only. The underlying shared asset and its campaign or ad-group attachments remain. Fields go in the query string. A JSON body with the same fields is also accepted and, when sent, the query string is ignored. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio Google Ads connection id.
        String assetId = "assetId_example"; // String | Numeric Google Ads asset id.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        try {
            ApiResponse<RemoveAccountCallout200Response> response = apiInstance.removeAccountStructuredSnippetWithHttpInfo(accountId, assetId, stage, adAccountId, customerId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#removeAccountStructuredSnippet");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio Google Ads connection id. | |
| **assetId** | **String**| Numeric Google Ads asset id. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |

### Return type

ApiResponse<[**RemoveAccountCallout200Response**](RemoveAccountCallout200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## removeAdAccountUser

> RemoveAdAccountUser200Response removeAdAccountUser(accountId, adAccountId, userId, stage)

Remove a user from an ad account

Removes a person&#39;s access to a Meta ad account assigned through your business portfolio. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        String userId = "userId_example"; // String | Business-scoped user id.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        try {
            RemoveAdAccountUser200Response result = apiInstance.removeAdAccountUser(accountId, adAccountId, userId, stage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#removeAdAccountUser");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |
| **userId** | **String**| Business-scoped user id. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |

### Return type

[**RemoveAdAccountUser200Response**](RemoveAdAccountUser200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | Account not found, or Meta could not load the user or ad account. |  -  |
| **200** | User removed |  -  |
| **400** | Invalid input, or Meta rejected the request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. One of:  - Meta refused: the token lacks business_management or business admin access. - Code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix &#x60;ad_account_not_selected&#x60;, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## removeAdAccountUserWithHttpInfo

> ApiResponse<RemoveAdAccountUser200Response> removeAdAccountUser removeAdAccountUserWithHttpInfo(accountId, adAccountId, userId, stage)

Remove a user from an ad account

Removes a person&#39;s access to a Meta ad account assigned through your business portfolio. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id used to resolve the Meta token.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        String userId = "userId_example"; // String | Business-scoped user id.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        try {
            ApiResponse<RemoveAdAccountUser200Response> response = apiInstance.removeAdAccountUserWithHttpInfo(accountId, adAccountId, userId, stage);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#removeAdAccountUser");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id used to resolve the Meta token. | |
| **adAccountId** | **String**| Meta ad account id (act_&lt;n&gt;). | |
| **userId** | **String**| Business-scoped user id. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |

### Return type

ApiResponse<[**RemoveAdAccountUser200Response**](RemoveAdAccountUser200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | Account not found, or Meta could not load the user or ad account. |  -  |
| **200** | User removed |  -  |
| **400** | Invalid input, or Meta rejected the request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. One of:  - Meta refused: the token lacks business_management or business admin access. - Code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix &#x60;ad_account_not_selected&#x60;, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## removeAdLabel

> RemoveAdLabel200Response removeAdLabel(labelId, accountId, stage, adAccountId, customerId)

Remove a Google Ads label

Deletes a Google Ads label and removes it from everything it was attached to.  Google drops it from every campaign, ad group, ad and keyword it was attached to. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String labelId = "labelId_example"; // String | Google label id
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (Google Ads)
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String adAccountId = "adAccountId_example"; // String | Google customer id. Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId
        try {
            RemoveAdLabel200Response result = apiInstance.removeAdLabel(labelId, accountId, stage, adAccountId, customerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#removeAdLabel");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **labelId** | **String**| Google label id | |
| **accountId** | **String**| Zernio SocialAccount id (Google Ads) | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **adAccountId** | **String**| Google customer id. Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId | [optional] |

### Return type

[**RemoveAdLabel200Response**](RemoveAdLabel200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Label removed |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | Label not found on this customer, or account unavailable |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## removeAdLabelWithHttpInfo

> ApiResponse<RemoveAdLabel200Response> removeAdLabel removeAdLabelWithHttpInfo(labelId, accountId, stage, adAccountId, customerId)

Remove a Google Ads label

Deletes a Google Ads label and removes it from everything it was attached to.  Google drops it from every campaign, ad group, ad and keyword it was attached to. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String labelId = "labelId_example"; // String | Google label id
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (Google Ads)
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String adAccountId = "adAccountId_example"; // String | Google customer id. Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId
        try {
            ApiResponse<RemoveAdLabel200Response> response = apiInstance.removeAdLabelWithHttpInfo(labelId, accountId, stage, adAccountId, customerId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#removeAdLabel");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **labelId** | **String**| Google label id | |
| **accountId** | **String**| Zernio SocialAccount id (Google Ads) | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **adAccountId** | **String**| Google customer id. Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId | [optional] |

### Return type

ApiResponse<[**RemoveAdLabel200Response**](RemoveAdLabel200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Label removed |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | Label not found on this customer, or account unavailable |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## removePageUser

> RemovePageUser200Response removePageUser(accountId, pageId, userId, stage)

Remove a user from a Page

Removes a person&#39;s access to a Facebook Page assigned through your business portfolio. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id used to resolve the Meta token.
        String pageId = "pageId_example"; // String | Facebook Page id.
        String userId = "userId_example"; // String | Business-scoped user id.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        try {
            RemovePageUser200Response result = apiInstance.removePageUser(accountId, pageId, userId, stage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#removePageUser");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id used to resolve the Meta token. | |
| **pageId** | **String**| Facebook Page id. | |
| **userId** | **String**| Business-scoped user id. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |

### Return type

[**RemovePageUser200Response**](RemovePageUser200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | Account not found, or Meta could not load the user or Page. |  -  |
| **200** | User removed |  -  |
| **400** | Invalid input, or Meta rejected the request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Meta refused: the token lacks business_management or business admin access. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## removePageUserWithHttpInfo

> ApiResponse<RemovePageUser200Response> removePageUser removePageUserWithHttpInfo(accountId, pageId, userId, stage)

Remove a user from a Page

Removes a person&#39;s access to a Facebook Page assigned through your business portfolio. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id used to resolve the Meta token.
        String pageId = "pageId_example"; // String | Facebook Page id.
        String userId = "userId_example"; // String | Business-scoped user id.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        try {
            ApiResponse<RemovePageUser200Response> response = apiInstance.removePageUserWithHttpInfo(accountId, pageId, userId, stage);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#removePageUser");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Zernio SocialAccount id used to resolve the Meta token. | |
| **pageId** | **String**| Facebook Page id. | |
| **userId** | **String**| Business-scoped user id. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |

### Return type

ApiResponse<[**RemovePageUser200Response**](RemovePageUser200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | Account not found, or Meta could not load the user or Page. |  -  |
| **200** | User removed |  -  |
| **400** | Invalid input, or Meta rejected the request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Meta refused: the token lacks business_management or business admin access. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## replaceAdNegativeKeywordListKeywords

> ReplaceAdNegativeKeywordListKeywords200Response replaceAdNegativeKeywordListKeywords(listId, replaceAdNegativeKeywordListKeywordsRequest, idempotencyKey)

Replace negative list keywords

Replaces all keywords in a shared Google Ads negative keyword list (or clears it), affecting every campaign that uses the list.  - Existing keywords are diffed by normalized text and match type. - Creates and removals are applied atomically in one mutation. Unchanged criteria retain their ids. - Send an empty keywords array to clear the list. - Changes affect every campaign using this list.  ### Quota  Each create or removal consumes one daily operation; the entire batch must fit the remaining quota. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String listId = "listId_example"; // String | 
        ReplaceAdNegativeKeywordListKeywordsRequest replaceAdNegativeKeywordListKeywordsRequest = new ReplaceAdNegativeKeywordListKeywordsRequest(); // ReplaceAdNegativeKeywordListKeywordsRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            ReplaceAdNegativeKeywordListKeywords200Response result = apiInstance.replaceAdNegativeKeywordListKeywords(listId, replaceAdNegativeKeywordListKeywordsRequest, idempotencyKey);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#replaceAdNegativeKeywordListKeywords");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **listId** | **String**|  | |
| **replaceAdNegativeKeywordListKeywordsRequest** | [**ReplaceAdNegativeKeywordListKeywordsRequest**](ReplaceAdNegativeKeywordListKeywordsRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

[**ReplaceAdNegativeKeywordListKeywords200Response**](ReplaceAdNegativeKeywordListKeywords200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful response. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access and permission to the selected account are required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | Ambiguous campaign or account selection. Use a profile-scoped key. A list still attached to a campaign may also be rejected by Google. The account may also be inactive or need reconnection (code ads_connection_required). Reconnect it and read GET /v1/accounts for its current ID before retrying. |  -  |
| **422** | Google Ads connection is missing or unavailable. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Available only on Google Ads. |  -  |

## replaceAdNegativeKeywordListKeywordsWithHttpInfo

> ApiResponse<ReplaceAdNegativeKeywordListKeywords200Response> replaceAdNegativeKeywordListKeywords replaceAdNegativeKeywordListKeywordsWithHttpInfo(listId, replaceAdNegativeKeywordListKeywordsRequest, idempotencyKey)

Replace negative list keywords

Replaces all keywords in a shared Google Ads negative keyword list (or clears it), affecting every campaign that uses the list.  - Existing keywords are diffed by normalized text and match type. - Creates and removals are applied atomically in one mutation. Unchanged criteria retain their ids. - Send an empty keywords array to clear the list. - Changes affect every campaign using this list.  ### Quota  Each create or removal consumes one daily operation; the entire batch must fit the remaining quota. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String listId = "listId_example"; // String | 
        ReplaceAdNegativeKeywordListKeywordsRequest replaceAdNegativeKeywordListKeywordsRequest = new ReplaceAdNegativeKeywordListKeywordsRequest(); // ReplaceAdNegativeKeywordListKeywordsRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            ApiResponse<ReplaceAdNegativeKeywordListKeywords200Response> response = apiInstance.replaceAdNegativeKeywordListKeywordsWithHttpInfo(listId, replaceAdNegativeKeywordListKeywordsRequest, idempotencyKey);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#replaceAdNegativeKeywordListKeywords");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **listId** | **String**|  | |
| **replaceAdNegativeKeywordListKeywordsRequest** | [**ReplaceAdNegativeKeywordListKeywordsRequest**](ReplaceAdNegativeKeywordListKeywordsRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

ApiResponse<[**ReplaceAdNegativeKeywordListKeywords200Response**](ReplaceAdNegativeKeywordListKeywords200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful response. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access and permission to the selected account are required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | Ambiguous campaign or account selection. Use a profile-scoped key. A list still attached to a campaign may also be rejected by Google. The account may also be inactive or need reconnection (code ads_connection_required). Reconnect it and read GET /v1/accounts for its current ID before retrying. |  -  |
| **422** | Google Ads connection is missing or unavailable. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Available only on Google Ads. |  -  |


## replyToAdComment

> ReplyToAdComment200Response replyToAdComment(adId, commentId, replyToAdCommentRequest, since, until)

Reply to an ad comment

Reply to a first-level TikTok ad comment. Replies to replies are rejected. The response commentId identifies the new reply.  This operation is not idempotent; do not blindly retry an uncertain response.  ### Requirements  - Requires Ads access. The ad is resolved within the caller&#39;s accessible profiles. - Requires a TT_USER or CUSTOMIZED_USER identity with comment-management permission.  ### Identity resolution  Unknown identity and video item fields are resolved only when needed for this action, then persisted for reuse. Comment-specific fields take precedence.  - 404 ad_not_found: TikTok no longer returns the ad needed to resolve identity. Check deletion or archival in TikTok Ads Manager. Listing can still succeed. - 403 feature_not_available: unsupported or unavailable identity. - 403 insufficient_permissions: denied access to ad details, with reconnect guidance and the upstream platformError.  ### Comment verification  Before moderation, Zernio verifies that the comment belongs to this ad using TikTok&#39;s ad-group comment listing.  - The default search window is the last 30 days. - Use since/until for older comments, with at most 30 days between the dates. - Lookups scan at most 2,000 ad-group comments; narrow the date window if exceeded.  ### Meta  Meta returns 501 feature_not_available with guidance to use the existing inbox comment endpoints and the account/post IDs from GET /v1/ads/{adId}/comments. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String adId = "adId_example"; // String | Internal Zernio ad ID or indexed platform ad ID.
        String commentId = "commentId_example"; // String | TikTok comment ID from the ad comment listing. A Meta comment ID (post_comment) answers 501 with the inbox comment endpoints to use.
        ReplyToAdCommentRequest replyToAdCommentRequest = new ReplyToAdCommentRequest(); // ReplyToAdCommentRequest | 
        LocalDate since = LocalDate.now(); // LocalDate | Start date of the comment lookup window. Defaults to 30 days before until.
        LocalDate until = LocalDate.now(); // LocalDate | End date of the comment lookup window. Defaults to today in UTC.
        try {
            ReplyToAdComment200Response result = apiInstance.replyToAdComment(adId, commentId, replyToAdCommentRequest, since, until);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#replyToAdComment");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **adId** | **String**| Internal Zernio ad ID or indexed platform ad ID. | |
| **commentId** | **String**| TikTok comment ID from the ad comment listing. A Meta comment ID (post_comment) answers 501 with the inbox comment endpoints to use. | |
| **replyToAdCommentRequest** | [**ReplyToAdCommentRequest**](ReplyToAdCommentRequest.md)|  | |
| **since** | **LocalDate**| Start date of the comment lookup window. Defaults to 30 days before until. | [optional] |
| **until** | **LocalDate**| End date of the comment lookup window. Defaults to today in UTC. | [optional] |

### Return type

[**ReplyToAdComment200Response**](ReplyToAdComment200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Comment action completed. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access or supported identity is unavailable (feature_not_available), or TikTok denies ad-detail access or comment-management permission (insufficient_permissions). Grant permission and reconnect the TikTok Ads account before retrying. |  -  |
| **404** | Ad is inaccessible or unavailable on TikTok for identity resolution (ad_not_found), or the comment was not found on this ad in the selected date window (resource_not_found). |  -  |
| **422** | TikTok Ads connection is unavailable. |  -  |
| **501** | Moderation on this route supports TikTok. Use the inbox comment routes for Meta. |  -  |
| **502** | TikTok rejected the request or was unavailable. Inspect platformError for its code and message. |  -  |

## replyToAdCommentWithHttpInfo

> ApiResponse<ReplyToAdComment200Response> replyToAdComment replyToAdCommentWithHttpInfo(adId, commentId, replyToAdCommentRequest, since, until)

Reply to an ad comment

Reply to a first-level TikTok ad comment. Replies to replies are rejected. The response commentId identifies the new reply.  This operation is not idempotent; do not blindly retry an uncertain response.  ### Requirements  - Requires Ads access. The ad is resolved within the caller&#39;s accessible profiles. - Requires a TT_USER or CUSTOMIZED_USER identity with comment-management permission.  ### Identity resolution  Unknown identity and video item fields are resolved only when needed for this action, then persisted for reuse. Comment-specific fields take precedence.  - 404 ad_not_found: TikTok no longer returns the ad needed to resolve identity. Check deletion or archival in TikTok Ads Manager. Listing can still succeed. - 403 feature_not_available: unsupported or unavailable identity. - 403 insufficient_permissions: denied access to ad details, with reconnect guidance and the upstream platformError.  ### Comment verification  Before moderation, Zernio verifies that the comment belongs to this ad using TikTok&#39;s ad-group comment listing.  - The default search window is the last 30 days. - Use since/until for older comments, with at most 30 days between the dates. - Lookups scan at most 2,000 ad-group comments; narrow the date window if exceeded.  ### Meta  Meta returns 501 feature_not_available with guidance to use the existing inbox comment endpoints and the account/post IDs from GET /v1/ads/{adId}/comments. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String adId = "adId_example"; // String | Internal Zernio ad ID or indexed platform ad ID.
        String commentId = "commentId_example"; // String | TikTok comment ID from the ad comment listing. A Meta comment ID (post_comment) answers 501 with the inbox comment endpoints to use.
        ReplyToAdCommentRequest replyToAdCommentRequest = new ReplyToAdCommentRequest(); // ReplyToAdCommentRequest | 
        LocalDate since = LocalDate.now(); // LocalDate | Start date of the comment lookup window. Defaults to 30 days before until.
        LocalDate until = LocalDate.now(); // LocalDate | End date of the comment lookup window. Defaults to today in UTC.
        try {
            ApiResponse<ReplyToAdComment200Response> response = apiInstance.replyToAdCommentWithHttpInfo(adId, commentId, replyToAdCommentRequest, since, until);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#replyToAdComment");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **adId** | **String**| Internal Zernio ad ID or indexed platform ad ID. | |
| **commentId** | **String**| TikTok comment ID from the ad comment listing. A Meta comment ID (post_comment) answers 501 with the inbox comment endpoints to use. | |
| **replyToAdCommentRequest** | [**ReplyToAdCommentRequest**](ReplyToAdCommentRequest.md)|  | |
| **since** | **LocalDate**| Start date of the comment lookup window. Defaults to 30 days before until. | [optional] |
| **until** | **LocalDate**| End date of the comment lookup window. Defaults to today in UTC. | [optional] |

### Return type

ApiResponse<[**ReplyToAdComment200Response**](ReplyToAdComment200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Comment action completed. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access or supported identity is unavailable (feature_not_available), or TikTok denies ad-detail access or comment-management permission (insufficient_permissions). Grant permission and reconnect the TikTok Ads account before retrying. |  -  |
| **404** | Ad is inaccessible or unavailable on TikTok for identity resolution (ad_not_found), or the comment was not found on this ad in the selected date window (resource_not_found). |  -  |
| **422** | TikTok Ads connection is unavailable. |  -  |
| **501** | Moderation on this route supports TikTok. Use the inbox comment routes for Meta. |  -  |
| **502** | TikTok rejected the request or was unavailable. Inspect platformError for its code and message. |  -  |


## revokeAdAccountUserInvitation

> RevokeAdAccountUserInvitation200Response revokeAdAccountUserInvitation(accountId, adAccountId, invitationId, stage)

Revoke a user access invitation

Withdraws an email invitation to a Google Ads account that has not been accepted yet.  Removes the invitation &#x60;invitationId&#x60; (from GET on this path) from &#x60;adAccountId&#x60;. It no longer works from the email, and the address can be invited again.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Google Ads customer id, digits only.
        String invitationId = "invitationId_example"; // String | Numeric invitation id from GET /v1/ads/accounts/user-invitations.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        try {
            RevokeAdAccountUserInvitation200Response result = apiInstance.revokeAdAccountUserInvitation(accountId, adAccountId, invitationId, stage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#revokeAdAccountUserInvitation");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Google Ads customer id, digits only. | |
| **invitationId** | **String**| Numeric invitation id from GET /v1/ads/accounts/user-invitations. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |

### Return type

[**RevokeAdAccountUserInvitation200Response**](RevokeAdAccountUserInvitation200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Invitation revoked |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## revokeAdAccountUserInvitationWithHttpInfo

> ApiResponse<RevokeAdAccountUserInvitation200Response> revokeAdAccountUserInvitation revokeAdAccountUserInvitationWithHttpInfo(accountId, adAccountId, invitationId, stage)

Revoke a user access invitation

Withdraws an email invitation to a Google Ads account that has not been accepted yet.  Removes the invitation &#x60;invitationId&#x60; (from GET on this path) from &#x60;adAccountId&#x60;. It no longer works from the email, and the address can be invited again.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Google Ads customer id, digits only.
        String invitationId = "invitationId_example"; // String | Numeric invitation id from GET /v1/ads/accounts/user-invitations.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        try {
            ApiResponse<RevokeAdAccountUserInvitation200Response> response = apiInstance.revokeAdAccountUserInvitationWithHttpInfo(accountId, adAccountId, invitationId, stage);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#revokeAdAccountUserInvitation");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Google Ads customer id, digits only. | |
| **invitationId** | **String**| Numeric invitation id from GET /v1/ads/accounts/user-invitations. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |

### Return type

ApiResponse<[**RevokeAdAccountUserInvitation200Response**](RevokeAdAccountUserInvitation200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Invitation revoked |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## setUpAdAccountBilling

> SetUpAdAccountBilling200Response setUpAdAccountBilling(setUpAdAccountBillingRequest)

Set up ad account billing (monthly invoicing)

Bills a Google Ads account to a monthly invoicing payments account of a manager above it, and proposes its account budget, so the account can serve without anyone opening Google Ads.  ### Monthly invoicing only  Google&#39;s API cannot add a card or other payment method. So &#x60;paymentsAccountId&#x60; must be one of the manager&#39;s monthly invoicing (consolidated billing) payments accounts listed by GET /v1/ads/accounts/billing.  A manager without monthly invoicing has none, and billing has to be added in Google Ads instead.  ### What it creates  1. A billing setup (Google&#39;s BillingSetupService) that starts now on that payments account. 2. An account budget proposal that starts now and never ends: unlimited by default, or capped at &#x60;spendingLimit&#x60; in the account currency.  Google reviews the budget offline, usually within an hour. Until then the setup reads &#x60;APPROVED_HELD&#x60; and ads do not serve.  ### Existing billing  This call never replaces existing billing. It is refused with 409 when:  - the customer&#39;s current billing setup already has a budget; - the customer is billed to another payments account.  A current setup on the same payments account without a budget (for example after a budget rejection) is reused, so resending the same request finishes it.  ### Retries and validation  Not idempotent and never retried: after a 502 with details.creationStatus&#x3D;unknown, read GET /v1/ads/accounts/billing before retrying.  Google has no dry run for billing setups. So &#x60;validateOnly: true&#x60; checks the payments account and the existing billing without creating anything, and asks Google to validate the budget when a setup would be reused. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        SetUpAdAccountBillingRequest setUpAdAccountBillingRequest = new SetUpAdAccountBillingRequest(); // SetUpAdAccountBillingRequest | 
        try {
            SetUpAdAccountBilling200Response result = apiInstance.setUpAdAccountBilling(setUpAdAccountBillingRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#setUpAdAccountBilling");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **setUpAdAccountBillingRequest** | [**SetUpAdAccountBillingRequest**](SetUpAdAccountBillingRequest.md)|  | |

### Return type

[**SetUpAdAccountBilling200Response**](SetUpAdAccountBilling200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Billing setup created (or reused) and account budget proposed. |  -  |
| **200** | validateOnly: checks passed, nothing created. billingSetupId is set when an existing setup would be reused. |  -  |
| **400** | Invalid input, a payments account the customer cannot use (the message lists the available ones), or a Google rejection. A rejected budget after a created setup carries details.billingSetupId: resend the same request to finish. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The customer already has billing: a current billing setup with a budget, or one on another payments account. Nothing is changed. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |
| **502** | Google did not confirm the billing setup (details.creationStatus&#x3D;unknown) or the budget proposal. Read GET /v1/ads/accounts/billing before retrying. |  -  |

## setUpAdAccountBillingWithHttpInfo

> ApiResponse<SetUpAdAccountBilling200Response> setUpAdAccountBilling setUpAdAccountBillingWithHttpInfo(setUpAdAccountBillingRequest)

Set up ad account billing (monthly invoicing)

Bills a Google Ads account to a monthly invoicing payments account of a manager above it, and proposes its account budget, so the account can serve without anyone opening Google Ads.  ### Monthly invoicing only  Google&#39;s API cannot add a card or other payment method. So &#x60;paymentsAccountId&#x60; must be one of the manager&#39;s monthly invoicing (consolidated billing) payments accounts listed by GET /v1/ads/accounts/billing.  A manager without monthly invoicing has none, and billing has to be added in Google Ads instead.  ### What it creates  1. A billing setup (Google&#39;s BillingSetupService) that starts now on that payments account. 2. An account budget proposal that starts now and never ends: unlimited by default, or capped at &#x60;spendingLimit&#x60; in the account currency.  Google reviews the budget offline, usually within an hour. Until then the setup reads &#x60;APPROVED_HELD&#x60; and ads do not serve.  ### Existing billing  This call never replaces existing billing. It is refused with 409 when:  - the customer&#39;s current billing setup already has a budget; - the customer is billed to another payments account.  A current setup on the same payments account without a budget (for example after a budget rejection) is reused, so resending the same request finishes it.  ### Retries and validation  Not idempotent and never retried: after a 502 with details.creationStatus&#x3D;unknown, read GET /v1/ads/accounts/billing before retrying.  Google has no dry run for billing setups. So &#x60;validateOnly: true&#x60; checks the payments account and the existing billing without creating anything, and asks Google to validate the budget when a setup would be reused. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        SetUpAdAccountBillingRequest setUpAdAccountBillingRequest = new SetUpAdAccountBillingRequest(); // SetUpAdAccountBillingRequest | 
        try {
            ApiResponse<SetUpAdAccountBilling200Response> response = apiInstance.setUpAdAccountBillingWithHttpInfo(setUpAdAccountBillingRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#setUpAdAccountBilling");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **setUpAdAccountBillingRequest** | [**SetUpAdAccountBillingRequest**](SetUpAdAccountBillingRequest.md)|  | |

### Return type

ApiResponse<[**SetUpAdAccountBilling200Response**](SetUpAdAccountBilling200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Billing setup created (or reused) and account budget proposed. |  -  |
| **200** | validateOnly: checks passed, nothing created. billingSetupId is set when an existing setup would be reused. |  -  |
| **400** | Invalid input, a payments account the customer cannot use (the message lists the available ones), or a Google rejection. A rejected budget after a created setup carries details.billingSetupId: resend the same request to finish. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The customer already has billing: a current billing setup with a budget, or one on another payments account. Nothing is changed. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |
| **502** | Google did not confirm the billing setup (details.creationStatus&#x3D;unknown) or the budget proposal. Read GET /v1/ads/accounts/billing before retrying. |  -  |


## updateAccountCallAssets

> UpdateAccountCallouts200Response updateAccountCallAssets(updateAccountCallAssetsRequest)

Update account call assets

Edits existing Google Ads call assets in place; the change applies everywhere that call asset is used.  Send updates with assetResourceName and the fields to change. An asset is shared: changes affect every attachment using it. Send countryCode and phoneNumber on every update. Omitted optional fields stay unchanged. The operation consumes the Google operations budget and invalidates affected cached lists. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        UpdateAccountCallAssetsRequest updateAccountCallAssetsRequest = new UpdateAccountCallAssetsRequest(); // UpdateAccountCallAssetsRequest | 
        try {
            UpdateAccountCallouts200Response result = apiInstance.updateAccountCallAssets(updateAccountCallAssetsRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAccountCallAssets");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **updateAccountCallAssetsRequest** | [**UpdateAccountCallAssetsRequest**](UpdateAccountCallAssetsRequest.md)|  | |

### Return type

[**UpdateAccountCallouts200Response**](UpdateAccountCallouts200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## updateAccountCallAssetsWithHttpInfo

> ApiResponse<UpdateAccountCallouts200Response> updateAccountCallAssets updateAccountCallAssetsWithHttpInfo(updateAccountCallAssetsRequest)

Update account call assets

Edits existing Google Ads call assets in place; the change applies everywhere that call asset is used.  Send updates with assetResourceName and the fields to change. An asset is shared: changes affect every attachment using it. Send countryCode and phoneNumber on every update. Omitted optional fields stay unchanged. The operation consumes the Google operations budget and invalidates affected cached lists. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        UpdateAccountCallAssetsRequest updateAccountCallAssetsRequest = new UpdateAccountCallAssetsRequest(); // UpdateAccountCallAssetsRequest | 
        try {
            ApiResponse<UpdateAccountCallouts200Response> response = apiInstance.updateAccountCallAssetsWithHttpInfo(updateAccountCallAssetsRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAccountCallAssets");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **updateAccountCallAssetsRequest** | [**UpdateAccountCallAssetsRequest**](UpdateAccountCallAssetsRequest.md)|  | |

### Return type

ApiResponse<[**UpdateAccountCallouts200Response**](UpdateAccountCallouts200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## updateAccountCallouts

> UpdateAccountCallouts200Response updateAccountCallouts(updateAccountCalloutsRequest)

Update account callouts

Edits existing Google Ads callouts in place; the change applies everywhere that callout is used.  Send updates with assetResourceName and the fields to change. An asset is shared: changes affect every attachment using it. Omitted fields stay unchanged. The operation consumes the Google operations budget and invalidates affected cached lists. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        UpdateAccountCalloutsRequest updateAccountCalloutsRequest = new UpdateAccountCalloutsRequest(); // UpdateAccountCalloutsRequest | 
        try {
            UpdateAccountCallouts200Response result = apiInstance.updateAccountCallouts(updateAccountCalloutsRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAccountCallouts");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **updateAccountCalloutsRequest** | [**UpdateAccountCalloutsRequest**](UpdateAccountCalloutsRequest.md)|  | |

### Return type

[**UpdateAccountCallouts200Response**](UpdateAccountCallouts200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## updateAccountCalloutsWithHttpInfo

> ApiResponse<UpdateAccountCallouts200Response> updateAccountCallouts updateAccountCalloutsWithHttpInfo(updateAccountCalloutsRequest)

Update account callouts

Edits existing Google Ads callouts in place; the change applies everywhere that callout is used.  Send updates with assetResourceName and the fields to change. An asset is shared: changes affect every attachment using it. Omitted fields stay unchanged. The operation consumes the Google operations budget and invalidates affected cached lists. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        UpdateAccountCalloutsRequest updateAccountCalloutsRequest = new UpdateAccountCalloutsRequest(); // UpdateAccountCalloutsRequest | 
        try {
            ApiResponse<UpdateAccountCallouts200Response> response = apiInstance.updateAccountCalloutsWithHttpInfo(updateAccountCalloutsRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAccountCallouts");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **updateAccountCalloutsRequest** | [**UpdateAccountCalloutsRequest**](UpdateAccountCalloutsRequest.md)|  | |

### Return type

ApiResponse<[**UpdateAccountCallouts200Response**](UpdateAccountCallouts200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## updateAccountSitelinks

> UpdateAccountCallouts200Response updateAccountSitelinks(updateAccountSitelinksRequest)

Update account sitelinks

Edits existing Google Ads sitelinks in place; the change applies everywhere that sitelink is used.  Send updates with assetResourceName and the fields to change. An asset is shared: changes affect every attachment using it. Omitted fields stay unchanged. The operation consumes the Google operations budget and invalidates affected cached lists. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        UpdateAccountSitelinksRequest updateAccountSitelinksRequest = new UpdateAccountSitelinksRequest(); // UpdateAccountSitelinksRequest | 
        try {
            UpdateAccountCallouts200Response result = apiInstance.updateAccountSitelinks(updateAccountSitelinksRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAccountSitelinks");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **updateAccountSitelinksRequest** | [**UpdateAccountSitelinksRequest**](UpdateAccountSitelinksRequest.md)|  | |

### Return type

[**UpdateAccountCallouts200Response**](UpdateAccountCallouts200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. One of:  - Ads access is required. - Code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix &#x60;ad_account_not_selected&#x60;, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## updateAccountSitelinksWithHttpInfo

> ApiResponse<UpdateAccountCallouts200Response> updateAccountSitelinks updateAccountSitelinksWithHttpInfo(updateAccountSitelinksRequest)

Update account sitelinks

Edits existing Google Ads sitelinks in place; the change applies everywhere that sitelink is used.  Send updates with assetResourceName and the fields to change. An asset is shared: changes affect every attachment using it. Omitted fields stay unchanged. The operation consumes the Google operations budget and invalidates affected cached lists. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        UpdateAccountSitelinksRequest updateAccountSitelinksRequest = new UpdateAccountSitelinksRequest(); // UpdateAccountSitelinksRequest | 
        try {
            ApiResponse<UpdateAccountCallouts200Response> response = apiInstance.updateAccountSitelinksWithHttpInfo(updateAccountSitelinksRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAccountSitelinks");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **updateAccountSitelinksRequest** | [**UpdateAccountSitelinksRequest**](UpdateAccountSitelinksRequest.md)|  | |

### Return type

ApiResponse<[**UpdateAccountCallouts200Response**](UpdateAccountCallouts200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. One of:  - Ads access is required. - Code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix &#x60;ad_account_not_selected&#x60;, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## updateAccountStructuredSnippets

> UpdateAccountCallouts200Response updateAccountStructuredSnippets(updateAccountStructuredSnippetsRequest)

Update account snippets

Edits existing Google Ads structured snippets in place; the change applies everywhere that snippet is used.  Send updates with assetResourceName and the fields to change. An asset is shared: changes affect every attachment using it. Omitted fields stay unchanged. The operation consumes the Google operations budget and invalidates affected cached lists. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        UpdateAccountStructuredSnippetsRequest updateAccountStructuredSnippetsRequest = new UpdateAccountStructuredSnippetsRequest(); // UpdateAccountStructuredSnippetsRequest | 
        try {
            UpdateAccountCallouts200Response result = apiInstance.updateAccountStructuredSnippets(updateAccountStructuredSnippetsRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAccountStructuredSnippets");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **updateAccountStructuredSnippetsRequest** | [**UpdateAccountStructuredSnippetsRequest**](UpdateAccountStructuredSnippetsRequest.md)|  | |

### Return type

[**UpdateAccountCallouts200Response**](UpdateAccountCallouts200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |

## updateAccountStructuredSnippetsWithHttpInfo

> ApiResponse<UpdateAccountCallouts200Response> updateAccountStructuredSnippets updateAccountStructuredSnippetsWithHttpInfo(updateAccountStructuredSnippetsRequest)

Update account snippets

Edits existing Google Ads structured snippets in place; the change applies everywhere that snippet is used.  Send updates with assetResourceName and the fields to change. An asset is shared: changes affect every attachment using it. Omitted fields stay unchanged. The operation consumes the Google operations budget and invalidates affected cached lists. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        UpdateAccountStructuredSnippetsRequest updateAccountStructuredSnippetsRequest = new UpdateAccountStructuredSnippetsRequest(); // UpdateAccountStructuredSnippetsRequest | 
        try {
            ApiResponse<UpdateAccountCallouts200Response> response = apiInstance.updateAccountStructuredSnippetsWithHttpInfo(updateAccountStructuredSnippetsRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAccountStructuredSnippets");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **updateAccountStructuredSnippetsRequest** | [**UpdateAccountStructuredSnippetsRequest**](UpdateAccountStructuredSnippetsRequest.md)|  | |

### Return type

ApiResponse<[**UpdateAccountCallouts200Response**](UpdateAccountCallouts200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Assets returned. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access is required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Only supported on Google Ads. |  -  |


## updateAdAccount

> UpdateAdAccount200Response updateAdAccount(updateAdAccountRequest)

Update ad account settings

Changes a Meta ad account&#39;s name, spend cap or default EU DSA beneficiary and payor.  Pass any combination of fields. On Google Ads, only URL tracking fields apply (see below). Other platforms return 400.  ### Spend cap  &#x60;spendCap&#x60; is the total the account may spend before Meta pauses every campaign in it, in whole units of the account currency.  - &#x60;spendCap: null&#x60; removes the cap. - &#x60;resetAmountSpent: true&#x60; restarts the amount counted against it from zero. - Meta allows 10 spend cap changes per ad account per day (&#x60;spendCap&#x60;, &#x60;resetAmountSpent&#x60; and &#x60;spendCap: null&#x60; all count). Past that the call answers 429 &#x60;spend_cap_change_limit_reached&#x60; at once, and retrying fails until Meta&#39;s window resets.  When &#x60;name&#x60;, &#x60;spendCap&#x60; or &#x60;resetAmountSpent&#x60; is passed, the response carries &#x60;settings&#x60;: the account&#39;s finances re-read after the write (same shape as &#x60;GET /v1/ads/accounts/finance&#x60;). The effective cap can be confirmed in one call.  ### DSA defaults  Sets the default DSA beneficiary and payor on the ad account (EU DSA, Article 26). Set them once and every EU-targeted call to &#x60;/v1/ads/create&#x60;, &#x60;/v1/ads/boost&#x60; and &#x60;/v1/ads/ctwa&#x60; on that ad account can omit &#x60;dsaBeneficiary&#x60;/&#x60;dsaPayor&#x60;: Meta applies the defaults automatically.  The values are written to the ad account on Meta, the same setting Ads Manager edits. Nothing is stored in Zernio, and defaults already set in Ads Manager work identically.  Zernio never guesses these values for you. Beneficiary and payor are legal disclosures shown to EU users, so you must provide the entity names explicitly. Use &#x60;GET /v1/ads/dsa-recommendations&#x60; to offer suggestions in your UI.  If &#x60;defaultDsaPayor&#x60; is omitted, the beneficiary is also set as the payor. That covers the common case where the same entity benefits from and pays for the ads. Read the current values back with &#x60;GET /v1/ads/dsa-defaults&#x60;.  ### Google: account-level URL tracking  On a Google Ads connection, &#x60;adAccountId&#x60; is the customer id and only &#x60;trackingUrlTemplate&#x60; / &#x60;finalUrlSuffix&#x60; are accepted (the Meta fields return 400).  - They write &#x60;customer.tracking_url_template&#x60; and &#x60;customer.final_url_suffix&#x60;, one update mask leaf per field sent. - An empty string clears the field. - The response carries &#x60;urlTracking&#x60; with the values written.  For one campaign, send the same fields to PUT /v1/ads/campaigns/{campaignId}. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        UpdateAdAccountRequest updateAdAccountRequest = new UpdateAdAccountRequest(); // UpdateAdAccountRequest | 
        try {
            UpdateAdAccount200Response result = apiInstance.updateAdAccount(updateAdAccountRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAdAccount");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **updateAdAccountRequest** | [**UpdateAdAccountRequest**](UpdateAdAccountRequest.md)|  | |

### Return type

[**UpdateAdAccount200Response**](UpdateAdAccount200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Settings updated (each block re-read from Meta after the write) |  -  |
| **400** | Unsupported platform (non-Meta account), invalid adAccountId, or Meta rejected the update |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Meta refused: the token cannot manage this ad account.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |

## updateAdAccountWithHttpInfo

> ApiResponse<UpdateAdAccount200Response> updateAdAccount updateAdAccountWithHttpInfo(updateAdAccountRequest)

Update ad account settings

Changes a Meta ad account&#39;s name, spend cap or default EU DSA beneficiary and payor.  Pass any combination of fields. On Google Ads, only URL tracking fields apply (see below). Other platforms return 400.  ### Spend cap  &#x60;spendCap&#x60; is the total the account may spend before Meta pauses every campaign in it, in whole units of the account currency.  - &#x60;spendCap: null&#x60; removes the cap. - &#x60;resetAmountSpent: true&#x60; restarts the amount counted against it from zero. - Meta allows 10 spend cap changes per ad account per day (&#x60;spendCap&#x60;, &#x60;resetAmountSpent&#x60; and &#x60;spendCap: null&#x60; all count). Past that the call answers 429 &#x60;spend_cap_change_limit_reached&#x60; at once, and retrying fails until Meta&#39;s window resets.  When &#x60;name&#x60;, &#x60;spendCap&#x60; or &#x60;resetAmountSpent&#x60; is passed, the response carries &#x60;settings&#x60;: the account&#39;s finances re-read after the write (same shape as &#x60;GET /v1/ads/accounts/finance&#x60;). The effective cap can be confirmed in one call.  ### DSA defaults  Sets the default DSA beneficiary and payor on the ad account (EU DSA, Article 26). Set them once and every EU-targeted call to &#x60;/v1/ads/create&#x60;, &#x60;/v1/ads/boost&#x60; and &#x60;/v1/ads/ctwa&#x60; on that ad account can omit &#x60;dsaBeneficiary&#x60;/&#x60;dsaPayor&#x60;: Meta applies the defaults automatically.  The values are written to the ad account on Meta, the same setting Ads Manager edits. Nothing is stored in Zernio, and defaults already set in Ads Manager work identically.  Zernio never guesses these values for you. Beneficiary and payor are legal disclosures shown to EU users, so you must provide the entity names explicitly. Use &#x60;GET /v1/ads/dsa-recommendations&#x60; to offer suggestions in your UI.  If &#x60;defaultDsaPayor&#x60; is omitted, the beneficiary is also set as the payor. That covers the common case where the same entity benefits from and pays for the ads. Read the current values back with &#x60;GET /v1/ads/dsa-defaults&#x60;.  ### Google: account-level URL tracking  On a Google Ads connection, &#x60;adAccountId&#x60; is the customer id and only &#x60;trackingUrlTemplate&#x60; / &#x60;finalUrlSuffix&#x60; are accepted (the Meta fields return 400).  - They write &#x60;customer.tracking_url_template&#x60; and &#x60;customer.final_url_suffix&#x60;, one update mask leaf per field sent. - An empty string clears the field. - The response carries &#x60;urlTracking&#x60; with the values written.  For one campaign, send the same fields to PUT /v1/ads/campaigns/{campaignId}. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        UpdateAdAccountRequest updateAdAccountRequest = new UpdateAdAccountRequest(); // UpdateAdAccountRequest | 
        try {
            ApiResponse<UpdateAdAccount200Response> response = apiInstance.updateAdAccountWithHttpInfo(updateAdAccountRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAdAccount");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **updateAdAccountRequest** | [**UpdateAdAccountRequest**](UpdateAdAccountRequest.md)|  | |

### Return type

ApiResponse<[**UpdateAdAccount200Response**](UpdateAdAccount200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Settings updated (each block re-read from Meta after the write) |  -  |
| **400** | Unsupported platform (non-Meta account), invalid adAccountId, or Meta rejected the update |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Meta refused: the token cannot manage this ad account.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  |  * Retry-After - Seconds until card payments are tried again. <br>  |


## updateAdAccountManagerLink

> GoogleAdsManagerLink updateAdAccountManagerLink(updateAdAccountManagerLinkRequest)

Accept, decline, cancel or end a manager link

Accepts, declines or cancels a Google Ads manager invitation, or ends an existing manager-client link.  Changes one manager-client link, identified by &#x60;managerCustomerId&#x60;, &#x60;clientCustomerId&#x60; and &#x60;managerLinkId&#x60; (all from GET /v1/ads/accounts/hierarchy).  ### Actions  - &#x60;accept&#x60; and &#x60;decline&#x60;: answer a pending invitation as the client (CustomerManagerLinkService). The connection&#39;s Google user needs direct access to the client account; access through a manager is not enough, because the link does not exist yet. - &#x60;cancel&#x60;: withdraws a pending invitation, as the manager (CustomerClientLinkService). - &#x60;unlink&#x60;: ends an active link, as the manager (CustomerClientLinkService).  Send &#x60;validateOnly: true&#x60; to have Google check the change without applying it. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        UpdateAdAccountManagerLinkRequest updateAdAccountManagerLinkRequest = new UpdateAdAccountManagerLinkRequest(); // UpdateAdAccountManagerLinkRequest | 
        try {
            GoogleAdsManagerLink result = apiInstance.updateAdAccountManagerLink(updateAdAccountManagerLinkRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAdAccountManagerLink");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **updateAdAccountManagerLinkRequest** | [**UpdateAdAccountManagerLinkRequest**](UpdateAdAccountManagerLinkRequest.md)|  | |

### Return type

[**GoogleAdsManagerLink**](GoogleAdsManagerLink.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Link updated, or validated only when validateOnly is true |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## updateAdAccountManagerLinkWithHttpInfo

> ApiResponse<GoogleAdsManagerLink> updateAdAccountManagerLink updateAdAccountManagerLinkWithHttpInfo(updateAdAccountManagerLinkRequest)

Accept, decline, cancel or end a manager link

Accepts, declines or cancels a Google Ads manager invitation, or ends an existing manager-client link.  Changes one manager-client link, identified by &#x60;managerCustomerId&#x60;, &#x60;clientCustomerId&#x60; and &#x60;managerLinkId&#x60; (all from GET /v1/ads/accounts/hierarchy).  ### Actions  - &#x60;accept&#x60; and &#x60;decline&#x60;: answer a pending invitation as the client (CustomerManagerLinkService). The connection&#39;s Google user needs direct access to the client account; access through a manager is not enough, because the link does not exist yet. - &#x60;cancel&#x60;: withdraws a pending invitation, as the manager (CustomerClientLinkService). - &#x60;unlink&#x60;: ends an active link, as the manager (CustomerClientLinkService).  Send &#x60;validateOnly: true&#x60; to have Google check the change without applying it. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        UpdateAdAccountManagerLinkRequest updateAdAccountManagerLinkRequest = new UpdateAdAccountManagerLinkRequest(); // UpdateAdAccountManagerLinkRequest | 
        try {
            ApiResponse<GoogleAdsManagerLink> response = apiInstance.updateAdAccountManagerLinkWithHttpInfo(updateAdAccountManagerLinkRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAdAccountManagerLink");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **updateAdAccountManagerLinkRequest** | [**UpdateAdAccountManagerLinkRequest**](UpdateAdAccountManagerLinkRequest.md)|  | |

### Return type

ApiResponse<[**GoogleAdsManagerLink**](GoogleAdsManagerLink.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Link updated, or validated only when validateOnly is true |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## updateAdLabel

> UpdateAdLabel200Response updateAdLabel(labelId, updateAdLabelRequest)

Update a Google Ads label

Changes a Google Ads label&#39;s name, color or description.  Only the fields sent are written. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String labelId = "labelId_example"; // String | Google label id
        UpdateAdLabelRequest updateAdLabelRequest = new UpdateAdLabelRequest(); // UpdateAdLabelRequest | 
        try {
            UpdateAdLabel200Response result = apiInstance.updateAdLabel(labelId, updateAdLabelRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAdLabel");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **labelId** | **String**| Google label id | |
| **updateAdLabelRequest** | [**UpdateAdLabelRequest**](UpdateAdLabelRequest.md)|  | |

### Return type

[**UpdateAdLabel200Response**](UpdateAdLabel200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Label updated |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | Label not found on this customer, or account unavailable |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## updateAdLabelWithHttpInfo

> ApiResponse<UpdateAdLabel200Response> updateAdLabel updateAdLabelWithHttpInfo(labelId, updateAdLabelRequest)

Update a Google Ads label

Changes a Google Ads label&#39;s name, color or description.  Only the fields sent are written. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String labelId = "labelId_example"; // String | Google label id
        UpdateAdLabelRequest updateAdLabelRequest = new UpdateAdLabelRequest(); // UpdateAdLabelRequest | 
        try {
            ApiResponse<UpdateAdLabel200Response> response = apiInstance.updateAdLabelWithHttpInfo(labelId, updateAdLabelRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAdLabel");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **labelId** | **String**| Google label id | |
| **updateAdLabelRequest** | [**UpdateAdLabelRequest**](UpdateAdLabelRequest.md)|  | |

### Return type

ApiResponse<[**UpdateAdLabel200Response**](UpdateAdLabel200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Label updated |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | Label not found on this customer, or account unavailable |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **501** | Only available on Google Ads accounts |  -  |


## updateAdNegativeKeywordList

> UpdateAdNegativeKeywordList200Response updateAdNegativeKeywordList(listId, updateAdNegativeKeywordListRequest, idempotencyKey)

Rename a negative keyword list

Renames a shared Google Ads negative keyword list without changing its keywords or the campaigns using it.  Keywords and campaign associations are unchanged. Use the keywords endpoint to edit the desired keyword set. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String listId = "listId_example"; // String | 
        UpdateAdNegativeKeywordListRequest updateAdNegativeKeywordListRequest = new UpdateAdNegativeKeywordListRequest(); // UpdateAdNegativeKeywordListRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            UpdateAdNegativeKeywordList200Response result = apiInstance.updateAdNegativeKeywordList(listId, updateAdNegativeKeywordListRequest, idempotencyKey);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAdNegativeKeywordList");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **listId** | **String**|  | |
| **updateAdNegativeKeywordListRequest** | [**UpdateAdNegativeKeywordListRequest**](UpdateAdNegativeKeywordListRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

[**UpdateAdNegativeKeywordList200Response**](UpdateAdNegativeKeywordList200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful response. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access and permission to the selected account are required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | Ambiguous campaign or account selection. Use a profile-scoped key. A list still attached to a campaign may also be rejected by Google. The account may also be inactive or need reconnection (code ads_connection_required). Reconnect it and read GET /v1/accounts for its current ID before retrying. |  -  |
| **422** | Google Ads connection is missing or unavailable. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Available only on Google Ads. |  -  |

## updateAdNegativeKeywordListWithHttpInfo

> ApiResponse<UpdateAdNegativeKeywordList200Response> updateAdNegativeKeywordList updateAdNegativeKeywordListWithHttpInfo(listId, updateAdNegativeKeywordListRequest, idempotencyKey)

Rename a negative keyword list

Renames a shared Google Ads negative keyword list without changing its keywords or the campaigns using it.  Keywords and campaign associations are unchanged. Use the keywords endpoint to edit the desired keyword set. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String listId = "listId_example"; // String | 
        UpdateAdNegativeKeywordListRequest updateAdNegativeKeywordListRequest = new UpdateAdNegativeKeywordListRequest(); // UpdateAdNegativeKeywordListRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            ApiResponse<UpdateAdNegativeKeywordList200Response> response = apiInstance.updateAdNegativeKeywordListWithHttpInfo(listId, updateAdNegativeKeywordListRequest, idempotencyKey);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateAdNegativeKeywordList");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **listId** | **String**|  | |
| **updateAdNegativeKeywordListRequest** | [**UpdateAdNegativeKeywordListRequest**](UpdateAdNegativeKeywordListRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

ApiResponse<[**UpdateAdNegativeKeywordList200Response**](UpdateAdNegativeKeywordList200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful response. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access and permission to the selected account are required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | Ambiguous campaign or account selection. Use a profile-scoped key. A list still attached to a campaign may also be rejected by Google. The account may also be inactive or need reconnection (code ads_connection_required). Reconnect it and read GET /v1/accounts for its current ID before retrying. |  -  |
| **422** | Google Ads connection is missing or unavailable. |  -  |
| **429** | Google Ads operations budget or platform quota exhausted. |  -  |
| **501** | Available only on Google Ads. |  -  |


## updateValueRuleSet

> UpdateValueRuleSet200Response updateValueRuleSet(valueRuleSetId, updateValueRuleSetRequest)

Replace a value rule set

Replaces a Meta value rule set with the rules you send, so any rule left out is deleted.  **THIS IS A FULL REPLACE, NOT A PATCH.** Meta&#39;s update is declarative: the body you send becomes the rule set.  - &#x60;GET /v1/ads/value-rule-sets/{valueRuleSetId}&#x60; FIRST. - Keep a rule or criterion by echoing its &#x60;id&#x60;. - Create one by including the object WITHOUT an &#x60;id&#x60;. - Delete one by OMITTING it from the array. There is no warning and no undo.  &#x60;name&#x60; and &#x60;rules&#x60; are both required for exactly this reason: a partial body would silently destroy every rule left out.  **Rule order is semantic**: the array order you send is the evaluation order, and only the first matching rule adjusts the bid for an overlapping audience.  Existing rule sets created elsewhere may contain &#x60;LOCATION_DMA&#x60; criteria. Those went inert on 2026-06-22 and are rejected here; migrate them to &#x60;LOCATION_COMSCORE_MARKET&#x60;.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String valueRuleSetId = "valueRuleSetId_example"; // String | Platform value rule set id.
        UpdateValueRuleSetRequest updateValueRuleSetRequest = new UpdateValueRuleSetRequest(); // UpdateValueRuleSetRequest | 
        try {
            UpdateValueRuleSet200Response result = apiInstance.updateValueRuleSet(valueRuleSetId, updateValueRuleSetRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateValueRuleSet");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **valueRuleSetId** | **String**| Platform value rule set id. | |
| **updateValueRuleSetRequest** | [**UpdateValueRuleSetRequest**](UpdateValueRuleSetRequest.md)|  | |

### Return type

[**UpdateValueRuleSet200Response**](UpdateValueRuleSet200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Value rule set replaced |  -  |
| **400** | Invalid input, or Meta rejected the update |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |

## updateValueRuleSetWithHttpInfo

> ApiResponse<UpdateValueRuleSet200Response> updateValueRuleSet updateValueRuleSetWithHttpInfo(valueRuleSetId, updateValueRuleSetRequest)

Replace a value rule set

Replaces a Meta value rule set with the rules you send, so any rule left out is deleted.  **THIS IS A FULL REPLACE, NOT A PATCH.** Meta&#39;s update is declarative: the body you send becomes the rule set.  - &#x60;GET /v1/ads/value-rule-sets/{valueRuleSetId}&#x60; FIRST. - Keep a rule or criterion by echoing its &#x60;id&#x60;. - Create one by including the object WITHOUT an &#x60;id&#x60;. - Delete one by OMITTING it from the array. There is no warning and no undo.  &#x60;name&#x60; and &#x60;rules&#x60; are both required for exactly this reason: a partial body would silently destroy every rule left out.  **Rule order is semantic**: the array order you send is the evaluation order, and only the first matching rule adjusts the bid for an overlapping audience.  Existing rule sets created elsewhere may contain &#x60;LOCATION_DMA&#x60; criteria. Those went inert on 2026-06-22 and are rejected here; migrate them to &#x60;LOCATION_COMSCORE_MARKET&#x60;.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String valueRuleSetId = "valueRuleSetId_example"; // String | Platform value rule set id.
        UpdateValueRuleSetRequest updateValueRuleSetRequest = new UpdateValueRuleSetRequest(); // UpdateValueRuleSetRequest | 
        try {
            ApiResponse<UpdateValueRuleSet200Response> response = apiInstance.updateValueRuleSetWithHttpInfo(valueRuleSetId, updateValueRuleSetRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#updateValueRuleSet");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **valueRuleSetId** | **String**| Platform value rule set id. | |
| **updateValueRuleSetRequest** | [**UpdateValueRuleSetRequest**](UpdateValueRuleSetRequest.md)|  | |

### Return type

ApiResponse<[**UpdateValueRuleSet200Response**](UpdateValueRuleSet200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **200** | Value rule set replaced |  -  |
| **400** | Invalid input, or Meta rejected the update |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **501** | Only supported on Meta (facebook/instagram) |  -  |


## withdrawAdAccountUserInvitationApproval

> WithdrawAdAccountUserInvitationApproval200Response withdrawAdAccountUserInvitationApproval(accountId, adAccountId, multiPartyAuthReviewId, stage)

Withdraw an invitation awaiting multi-party approval

Cancels an email invitation that Google is still holding for a second admin&#39;s approval, so the same address can be invited again right away.  It resolves the review &#x60;multiPartyAuthReviewId&#x60; (from POST /v1/ads/accounts/user-invitations or GET on this path) to &#x60;REVOKED&#x60; through Google&#39;s MultiPartyAuthReviewService.  Only the Google user who sent the invitation can withdraw it, and only while no admin has approved or rejected it. Otherwise Google refuses and this returns a 400.  Without a withdrawal, Google refuses a new invitation to the address until the review is resolved or expires. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Google Ads customer id, digits only.
        String multiPartyAuthReviewId = "multiPartyAuthReviewId_example"; // String | Numeric review id from POST /v1/ads/accounts/user-invitations or GET /v1/ads/accounts/user-invitations/pending-approvals.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        try {
            WithdrawAdAccountUserInvitationApproval200Response result = apiInstance.withdrawAdAccountUserInvitationApproval(accountId, adAccountId, multiPartyAuthReviewId, stage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#withdrawAdAccountUserInvitationApproval");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Google Ads customer id, digits only. | |
| **multiPartyAuthReviewId** | **String**| Numeric review id from POST /v1/ads/accounts/user-invitations or GET /v1/ads/accounts/user-invitations/pending-approvals. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |

### Return type

[**WithdrawAdAccountUserInvitationApproval200Response**](WithdrawAdAccountUserInvitationApproval200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Approval request withdrawn |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

## withdrawAdAccountUserInvitationApprovalWithHttpInfo

> ApiResponse<WithdrawAdAccountUserInvitationApproval200Response> withdrawAdAccountUserInvitationApproval withdrawAdAccountUserInvitationApprovalWithHttpInfo(accountId, adAccountId, multiPartyAuthReviewId, stage)

Withdraw an invitation awaiting multi-party approval

Cancels an email invitation that Google is still holding for a second admin&#39;s approval, so the same address can be invited again right away.  It resolves the review &#x60;multiPartyAuthReviewId&#x60; (from POST /v1/ads/accounts/user-invitations or GET on this path) to &#x60;REVOKED&#x60; through Google&#39;s MultiPartyAuthReviewService.  Only the Google user who sent the invitation can withdraw it, and only while no admin has approved or rejected it. Otherwise Google refuses and this returns a 400.  Without a withdrawal, Google refuses a new invitation to the address until the review is resolved or expires. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.AdAccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AdAccountsApi apiInstance = new AdAccountsApi(defaultClient);
        String accountId = "accountId_example"; // String | Google ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Google Ads customer id, digits only.
        String multiPartyAuthReviewId = "multiPartyAuthReviewId_example"; // String | Numeric review id from POST /v1/ads/accounts/user-invitations or GET /v1/ads/accounts/user-invitations/pending-approvals.
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        try {
            ApiResponse<WithdrawAdAccountUserInvitationApproval200Response> response = apiInstance.withdrawAdAccountUserInvitationApprovalWithHttpInfo(accountId, adAccountId, multiPartyAuthReviewId, stage);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AdAccountsApi#withdrawAdAccountUserInvitationApproval");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **accountId** | **String**| Google ads SocialAccount id. | |
| **adAccountId** | **String**| Google Ads customer id, digits only. | |
| **multiPartyAuthReviewId** | **String**| Numeric review id from POST /v1/ads/accounts/user-invitations or GET /v1/ads/accounts/user-invitations/pending-approvals. | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |

### Return type

ApiResponse<[**WithdrawAdAccountUserInvitationApproval200Response**](WithdrawAdAccountUserInvitationApproval200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Approval request withdrawn |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Google Ads operations budget or quota exhausted; retry later. |  -  |
| **501** | Only available on Google Ads accounts |  -  |

