# ConversionsApi

All URIs are relative to *https://zernio.com/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**addAdConversionAssociations**](ConversionsApi.md#addAdConversionAssociations) | **POST** /v1/ads/conversions/destinations/{destinationId}/associations | Associate campaigns |
| [**addAdConversionAssociationsWithHttpInfo**](ConversionsApi.md#addAdConversionAssociationsWithHttpInfo) | **POST** /v1/ads/conversions/destinations/{destinationId}/associations | Associate campaigns |
| [**addConversionAssociations**](ConversionsApi.md#addConversionAssociations) | **POST** /v1/accounts/{accountId}/conversion-destinations/{destinationId}/associations | Associate campaigns |
| [**addConversionAssociationsWithHttpInfo**](ConversionsApi.md#addConversionAssociationsWithHttpInfo) | **POST** /v1/accounts/{accountId}/conversion-destinations/{destinationId}/associations | Associate campaigns |
| [**adjustConversions**](ConversionsApi.md#adjustConversions) | **POST** /v1/ads/conversions/adjustments | Adjust uploaded conversions |
| [**adjustConversionsWithHttpInfo**](ConversionsApi.md#adjustConversionsWithHttpInfo) | **POST** /v1/ads/conversions/adjustments | Adjust uploaded conversions |
| [**checkTrackingSiteHostname**](ConversionsApi.md#checkTrackingSiteHostname) | **POST** /v1/tracking-sites/{siteId}/hostname-check | Check a tracking site&#39;s custom subdomain now |
| [**checkTrackingSiteHostnameWithHttpInfo**](ConversionsApi.md#checkTrackingSiteHostnameWithHttpInfo) | **POST** /v1/tracking-sites/{siteId}/hostname-check | Check a tracking site&#39;s custom subdomain now |
| [**checkTrackingSiteProxy**](ConversionsApi.md#checkTrackingSiteProxy) | **POST** /v1/tracking-sites/{siteId}/proxy-check | Check a tracking site&#39;s own-domain path |
| [**checkTrackingSiteProxyWithHttpInfo**](ConversionsApi.md#checkTrackingSiteProxyWithHttpInfo) | **POST** /v1/tracking-sites/{siteId}/proxy-check | Check a tracking site&#39;s own-domain path |
| [**checkTrackingSiteTag**](ConversionsApi.md#checkTrackingSiteTag) | **POST** /v1/tracking-sites/{siteId}/tag-check | Check the tag on a tracking site&#39;s homepage |
| [**checkTrackingSiteTagWithHttpInfo**](ConversionsApi.md#checkTrackingSiteTagWithHttpInfo) | **POST** /v1/tracking-sites/{siteId}/tag-check | Check the tag on a tracking site&#39;s homepage |
| [**createAdConversionDestination**](ConversionsApi.md#createAdConversionDestination) | **POST** /v1/ads/conversions/destinations | Create a conversion destination |
| [**createAdConversionDestinationWithHttpInfo**](ConversionsApi.md#createAdConversionDestinationWithHttpInfo) | **POST** /v1/ads/conversions/destinations | Create a conversion destination |
| [**createAdCustomConversion**](ConversionsApi.md#createAdCustomConversion) | **POST** /v1/ads/conversions/custom-conversions | Create custom conversion |
| [**createAdCustomConversionWithHttpInfo**](ConversionsApi.md#createAdCustomConversionWithHttpInfo) | **POST** /v1/ads/conversions/custom-conversions | Create custom conversion |
| [**createConversionAction**](ConversionsApi.md#createConversionAction) | **POST** /v1/ads/conversions/actions | Create conversion action |
| [**createConversionActionWithHttpInfo**](ConversionsApi.md#createConversionActionWithHttpInfo) | **POST** /v1/ads/conversions/actions | Create conversion action |
| [**createConversionDestination**](ConversionsApi.md#createConversionDestination) | **POST** /v1/accounts/{accountId}/conversion-destinations | Create a conversion destination |
| [**createConversionDestinationWithHttpInfo**](ConversionsApi.md#createConversionDestinationWithHttpInfo) | **POST** /v1/accounts/{accountId}/conversion-destinations | Create a conversion destination |
| [**createCustomConversionGoal**](ConversionsApi.md#createCustomConversionGoal) | **POST** /v1/ads/conversions/custom-goals | Create a custom conversion goal |
| [**createCustomConversionGoalWithHttpInfo**](ConversionsApi.md#createCustomConversionGoalWithHttpInfo) | **POST** /v1/ads/conversions/custom-goals | Create a custom conversion goal |
| [**createEventDestination**](ConversionsApi.md#createEventDestination) | **POST** /v1/events/destinations | Add an event destination |
| [**createEventDestinationWithHttpInfo**](ConversionsApi.md#createEventDestinationWithHttpInfo) | **POST** /v1/events/destinations | Add an event destination |
| [**createFacebookDataset**](ConversionsApi.md#createFacebookDataset) | **POST** /v1/facebook/dataset | Get the Page dataset for Messenger events |
| [**createFacebookDatasetWithHttpInfo**](ConversionsApi.md#createFacebookDatasetWithHttpInfo) | **POST** /v1/facebook/dataset | Get the Page dataset for Messenger events |
| [**createForwardingRule**](ConversionsApi.md#createForwardingRule) | **POST** /v1/events/forwarding-rules | Add a forwarding rule |
| [**createForwardingRuleWithHttpInfo**](ConversionsApi.md#createForwardingRuleWithHttpInfo) | **POST** /v1/events/forwarding-rules | Add a forwarding rule |
| [**createTrackingSite**](ConversionsApi.md#createTrackingSite) | **POST** /v1/tracking-sites | Turn on server-side tracking for a website |
| [**createTrackingSiteWithHttpInfo**](ConversionsApi.md#createTrackingSiteWithHttpInfo) | **POST** /v1/tracking-sites | Turn on server-side tracking for a website |
| [**deleteAdConversionDestination**](ConversionsApi.md#deleteAdConversionDestination) | **DELETE** /v1/ads/conversions/destinations/{destinationId} | Delete a conversion destination |
| [**deleteAdConversionDestinationWithHttpInfo**](ConversionsApi.md#deleteAdConversionDestinationWithHttpInfo) | **DELETE** /v1/ads/conversions/destinations/{destinationId} | Delete a conversion destination |
| [**deleteConversionDestination**](ConversionsApi.md#deleteConversionDestination) | **DELETE** /v1/accounts/{accountId}/conversion-destinations/{destinationId} | Delete a conversion destination |
| [**deleteConversionDestinationWithHttpInfo**](ConversionsApi.md#deleteConversionDestinationWithHttpInfo) | **DELETE** /v1/accounts/{accountId}/conversion-destinations/{destinationId} | Delete a conversion destination |
| [**deleteEventDestination**](ConversionsApi.md#deleteEventDestination) | **DELETE** /v1/events/destinations/{destinationId} | Remove an event destination |
| [**deleteEventDestinationWithHttpInfo**](ConversionsApi.md#deleteEventDestinationWithHttpInfo) | **DELETE** /v1/events/destinations/{destinationId} | Remove an event destination |
| [**deleteForwardingRule**](ConversionsApi.md#deleteForwardingRule) | **DELETE** /v1/events/forwarding-rules/{ruleId} | Remove a forwarding rule |
| [**deleteForwardingRuleWithHttpInfo**](ConversionsApi.md#deleteForwardingRuleWithHttpInfo) | **DELETE** /v1/events/forwarding-rules/{ruleId} | Remove a forwarding rule |
| [**deleteTrackingSite**](ConversionsApi.md#deleteTrackingSite) | **DELETE** /v1/tracking-sites/{siteId} | Delete a tracking site |
| [**deleteTrackingSiteWithHttpInfo**](ConversionsApi.md#deleteTrackingSiteWithHttpInfo) | **DELETE** /v1/tracking-sites/{siteId} | Delete a tracking site |
| [**getAdConversionDestination**](ConversionsApi.md#getAdConversionDestination) | **GET** /v1/ads/conversions/destinations/{destinationId} | Get a conversion destination |
| [**getAdConversionDestinationWithHttpInfo**](ConversionsApi.md#getAdConversionDestinationWithHttpInfo) | **GET** /v1/ads/conversions/destinations/{destinationId} | Get a conversion destination |
| [**getAdConversionMetrics**](ConversionsApi.md#getAdConversionMetrics) | **GET** /v1/ads/conversions/destinations/{destinationId}/metrics | Get attribution metrics |
| [**getAdConversionMetricsWithHttpInfo**](ConversionsApi.md#getAdConversionMetricsWithHttpInfo) | **GET** /v1/ads/conversions/destinations/{destinationId}/metrics | Get attribution metrics |
| [**getConversionDestination**](ConversionsApi.md#getConversionDestination) | **GET** /v1/accounts/{accountId}/conversion-destinations/{destinationId} | Get a conversion destination |
| [**getConversionDestinationWithHttpInfo**](ConversionsApi.md#getConversionDestinationWithHttpInfo) | **GET** /v1/accounts/{accountId}/conversion-destinations/{destinationId} | Get a conversion destination |
| [**getConversionMetrics**](ConversionsApi.md#getConversionMetrics) | **GET** /v1/accounts/{accountId}/conversion-destinations/{destinationId}/metrics | Get attribution metrics |
| [**getConversionMetricsWithHttpInfo**](ConversionsApi.md#getConversionMetricsWithHttpInfo) | **GET** /v1/accounts/{accountId}/conversion-destinations/{destinationId}/metrics | Get attribution metrics |
| [**getConversionPaths**](ConversionsApi.md#getConversionPaths) | **GET** /v1/events/paths | List the touch paths that lead to conversions |
| [**getConversionPathsWithHttpInfo**](ConversionsApi.md#getConversionPathsWithHttpInfo) | **GET** /v1/events/paths | List the touch paths that lead to conversions |
| [**getConversionsQuality**](ConversionsApi.md#getConversionsQuality) | **GET** /v1/ads/conversions/quality | Get Event Match Quality |
| [**getConversionsQualityWithHttpInfo**](ConversionsApi.md#getConversionsQualityWithHttpInfo) | **GET** /v1/ads/conversions/quality | Get Event Match Quality |
| [**getEvent**](ConversionsApi.md#getEvent) | **GET** /v1/events/{eventId} | Get one stored event and its deliveries |
| [**getEventWithHttpInfo**](ConversionsApi.md#getEventWithHttpInfo) | **GET** /v1/events/{eventId} | Get one stored event and its deliveries |
| [**getEventsAccuracy**](ConversionsApi.md#getEventsAccuracy) | **GET** /v1/events/accuracy | Get delivery accuracy per destination |
| [**getEventsAccuracyWithHttpInfo**](ConversionsApi.md#getEventsAccuracyWithHttpInfo) | **GET** /v1/events/accuracy | Get delivery accuracy per destination |
| [**getEventsOverview**](ConversionsApi.md#getEventsOverview) | **GET** /v1/events/overview | Get today&#39;s tracking overview |
| [**getEventsOverviewWithHttpInfo**](ConversionsApi.md#getEventsOverviewWithHttpInfo) | **GET** /v1/events/overview | Get today&#39;s tracking overview |
| [**getEventsOverviewDaily**](ConversionsApi.md#getEventsOverviewDaily) | **GET** /v1/events/overview/daily | Get daily tracking figures |
| [**getEventsOverviewDailyWithHttpInfo**](ConversionsApi.md#getEventsOverviewDailyWithHttpInfo) | **GET** /v1/events/overview/daily | Get daily tracking figures |
| [**getLtvCohorts**](ConversionsApi.md#getLtvCohorts) | **GET** /v1/events/ltv | Get buyer cohorts by first purchase month and first channel |
| [**getLtvCohortsWithHttpInfo**](ConversionsApi.md#getLtvCohortsWithHttpInfo) | **GET** /v1/events/ltv | Get buyer cohorts by first purchase month and first channel |
| [**getSurveyAnswers**](ConversionsApi.md#getSurveyAnswers) | **GET** /v1/events/survey | Get post-purchase survey answers |
| [**getSurveyAnswersWithHttpInfo**](ConversionsApi.md#getSurveyAnswersWithHttpInfo) | **GET** /v1/events/survey | Get post-purchase survey answers |
| [**getTrackingSite**](ConversionsApi.md#getTrackingSite) | **GET** /v1/tracking-sites/{siteId} | Get a tracking site |
| [**getTrackingSiteWithHttpInfo**](ConversionsApi.md#getTrackingSiteWithHttpInfo) | **GET** /v1/tracking-sites/{siteId} | Get a tracking site |
| [**getTrackingSiteDnsSetup**](ConversionsApi.md#getTrackingSiteDnsSetup) | **GET** /v1/tracking-sites/{siteId}/dns-setup | Get a one-click DNS setup link for a tracking site |
| [**getTrackingSiteDnsSetupWithHttpInfo**](ConversionsApi.md#getTrackingSiteDnsSetupWithHttpInfo) | **GET** /v1/tracking-sites/{siteId}/dns-setup | Get a one-click DNS setup link for a tracking site |
| [**installTrackingSiteWithTagManager**](ConversionsApi.md#installTrackingSiteWithTagManager) | **POST** /v1/tracking-sites/{siteId}/tag-manager | Install a tracking site&#39;s tag through Google Tag Manager |
| [**installTrackingSiteWithTagManagerWithHttpInfo**](ConversionsApi.md#installTrackingSiteWithTagManagerWithHttpInfo) | **POST** /v1/tracking-sites/{siteId}/tag-manager | Install a tracking site&#39;s tag through Google Tag Manager |
| [**linkTrackingSiteAdAccount**](ConversionsApi.md#linkTrackingSiteAdAccount) | **POST** /v1/tracking-sites/ad-accounts/link | Send a profile&#39;s conversions to an ad account |
| [**linkTrackingSiteAdAccountWithHttpInfo**](ConversionsApi.md#linkTrackingSiteAdAccountWithHttpInfo) | **POST** /v1/tracking-sites/ad-accounts/link | Send a profile&#39;s conversions to an ad account |
| [**listAdConversionAssociations**](ConversionsApi.md#listAdConversionAssociations) | **GET** /v1/ads/conversions/destinations/{destinationId}/associations | List associated campaigns |
| [**listAdConversionAssociationsWithHttpInfo**](ConversionsApi.md#listAdConversionAssociationsWithHttpInfo) | **GET** /v1/ads/conversions/destinations/{destinationId}/associations | List associated campaigns |
| [**listAdConversionDestinations**](ConversionsApi.md#listAdConversionDestinations) | **GET** /v1/ads/conversions/destinations | List conversion destinations |
| [**listAdConversionDestinationsWithHttpInfo**](ConversionsApi.md#listAdConversionDestinationsWithHttpInfo) | **GET** /v1/ads/conversions/destinations | List conversion destinations |
| [**listAdConversionGoals**](ConversionsApi.md#listAdConversionGoals) | **GET** /v1/ads/conversions/goals | List account conversion goals |
| [**listAdConversionGoalsWithHttpInfo**](ConversionsApi.md#listAdConversionGoalsWithHttpInfo) | **GET** /v1/ads/conversions/goals | List account conversion goals |
| [**listAdCustomConversions**](ConversionsApi.md#listAdCustomConversions) | **GET** /v1/ads/conversions/custom-conversions | List custom conversions |
| [**listAdCustomConversionsWithHttpInfo**](ConversionsApi.md#listAdCustomConversionsWithHttpInfo) | **GET** /v1/ads/conversions/custom-conversions | List custom conversions |
| [**listConversionActions**](ConversionsApi.md#listConversionActions) | **GET** /v1/ads/conversions/actions | List conversion actions |
| [**listConversionActionsWithHttpInfo**](ConversionsApi.md#listConversionActionsWithHttpInfo) | **GET** /v1/ads/conversions/actions | List conversion actions |
| [**listConversionAssociations**](ConversionsApi.md#listConversionAssociations) | **GET** /v1/accounts/{accountId}/conversion-destinations/{destinationId}/associations | List associated campaigns |
| [**listConversionAssociationsWithHttpInfo**](ConversionsApi.md#listConversionAssociationsWithHttpInfo) | **GET** /v1/accounts/{accountId}/conversion-destinations/{destinationId}/associations | List associated campaigns |
| [**listConversionDestinations**](ConversionsApi.md#listConversionDestinations) | **GET** /v1/accounts/{accountId}/conversion-destinations | List conversion destinations |
| [**listConversionDestinationsWithHttpInfo**](ConversionsApi.md#listConversionDestinationsWithHttpInfo) | **GET** /v1/accounts/{accountId}/conversion-destinations | List conversion destinations |
| [**listCustomConversionGoals**](ConversionsApi.md#listCustomConversionGoals) | **GET** /v1/ads/conversions/custom-goals | List custom conversion goals |
| [**listCustomConversionGoalsWithHttpInfo**](ConversionsApi.md#listCustomConversionGoalsWithHttpInfo) | **GET** /v1/ads/conversions/custom-goals | List custom conversion goals |
| [**listEventDestinations**](ConversionsApi.md#listEventDestinations) | **GET** /v1/events/destinations | List event destinations |
| [**listEventDestinationsWithHttpInfo**](ConversionsApi.md#listEventDestinationsWithHttpInfo) | **GET** /v1/events/destinations | List event destinations |
| [**listEventNames**](ConversionsApi.md#listEventNames) | **GET** /v1/events/names | List stored event names |
| [**listEventNamesWithHttpInfo**](ConversionsApi.md#listEventNamesWithHttpInfo) | **GET** /v1/events/names | List stored event names |
| [**listEvents**](ConversionsApi.md#listEvents) | **GET** /v1/events | List stored events |
| [**listEventsWithHttpInfo**](ConversionsApi.md#listEventsWithHttpInfo) | **GET** /v1/events | List stored events |
| [**listForwardingRules**](ConversionsApi.md#listForwardingRules) | **GET** /v1/events/forwarding-rules | List forwarding rules |
| [**listForwardingRulesWithHttpInfo**](ConversionsApi.md#listForwardingRulesWithHttpInfo) | **GET** /v1/events/forwarding-rules | List forwarding rules |
| [**listTagManagerContainers**](ConversionsApi.md#listTagManagerContainers) | **GET** /v1/tracking-sites/tag-manager-containers | List Google Tag Manager containers |
| [**listTagManagerContainersWithHttpInfo**](ConversionsApi.md#listTagManagerContainersWithHttpInfo) | **GET** /v1/tracking-sites/tag-manager-containers | List Google Tag Manager containers |
| [**listTrackingSiteAdAccounts**](ConversionsApi.md#listTrackingSiteAdAccounts) | **GET** /v1/tracking-sites/ad-accounts | List a profile&#39;s ad accounts that can receive conversions |
| [**listTrackingSiteAdAccountsWithHttpInfo**](ConversionsApi.md#listTrackingSiteAdAccountsWithHttpInfo) | **GET** /v1/tracking-sites/ad-accounts | List a profile&#39;s ad accounts that can receive conversions |
| [**listTrackingSiteAdClicks**](ConversionsApi.md#listTrackingSiteAdClicks) | **GET** /v1/tracking-sites/{siteId}/ad-clicks | List a tracking site&#39;s ad clicks by platform |
| [**listTrackingSiteAdClicksWithHttpInfo**](ConversionsApi.md#listTrackingSiteAdClicksWithHttpInfo) | **GET** /v1/tracking-sites/{siteId}/ad-clicks | List a tracking site&#39;s ad clicks by platform |
| [**listTrackingSiteRecentHits**](ConversionsApi.md#listTrackingSiteRecentHits) | **GET** /v1/tracking-sites/{siteId}/recent-hits | List a tracking site&#39;s latest hits |
| [**listTrackingSiteRecentHitsWithHttpInfo**](ConversionsApi.md#listTrackingSiteRecentHitsWithHttpInfo) | **GET** /v1/tracking-sites/{siteId}/recent-hits | List a tracking site&#39;s latest hits |
| [**listTrackingSiteSeenEvents**](ConversionsApi.md#listTrackingSiteSeenEvents) | **GET** /v1/tracking-sites/{siteId}/seen-events | List unmapped events seen on a tracking site |
| [**listTrackingSiteSeenEventsWithHttpInfo**](ConversionsApi.md#listTrackingSiteSeenEventsWithHttpInfo) | **GET** /v1/tracking-sites/{siteId}/seen-events | List unmapped events seen on a tracking site |
| [**listTrackingSites**](ConversionsApi.md#listTrackingSites) | **GET** /v1/tracking-sites | List tracking sites |
| [**listTrackingSitesWithHttpInfo**](ConversionsApi.md#listTrackingSitesWithHttpInfo) | **GET** /v1/tracking-sites | List tracking sites |
| [**removeAdConversionAssociations**](ConversionsApi.md#removeAdConversionAssociations) | **DELETE** /v1/ads/conversions/destinations/{destinationId}/associations | Remove associated campaigns |
| [**removeAdConversionAssociationsWithHttpInfo**](ConversionsApi.md#removeAdConversionAssociationsWithHttpInfo) | **DELETE** /v1/ads/conversions/destinations/{destinationId}/associations | Remove associated campaigns |
| [**removeConversionAssociations**](ConversionsApi.md#removeConversionAssociations) | **DELETE** /v1/accounts/{accountId}/conversion-destinations/{destinationId}/associations | Remove associated campaigns |
| [**removeConversionAssociationsWithHttpInfo**](ConversionsApi.md#removeConversionAssociationsWithHttpInfo) | **DELETE** /v1/accounts/{accountId}/conversion-destinations/{destinationId}/associations | Remove associated campaigns |
| [**removeCustomConversionGoal**](ConversionsApi.md#removeCustomConversionGoal) | **DELETE** /v1/ads/conversions/custom-goals/{goalId} | Remove a custom conversion goal |
| [**removeCustomConversionGoalWithHttpInfo**](ConversionsApi.md#removeCustomConversionGoalWithHttpInfo) | **DELETE** /v1/ads/conversions/custom-goals/{goalId} | Remove a custom conversion goal |
| [**restateEvent**](ConversionsApi.md#restateEvent) | **PATCH** /v1/events/{eventId} | Change a stored event&#39;s value |
| [**restateEventWithHttpInfo**](ConversionsApi.md#restateEventWithHttpInfo) | **PATCH** /v1/events/{eventId} | Change a stored event&#39;s value |
| [**retractEvent**](ConversionsApi.md#retractEvent) | **DELETE** /v1/events/{eventId} | Retract a stored event |
| [**retractEventWithHttpInfo**](ConversionsApi.md#retractEventWithHttpInfo) | **DELETE** /v1/events/{eventId} | Retract a stored event |
| [**retryTrackingSiteInstall**](ConversionsApi.md#retryTrackingSiteInstall) | **POST** /v1/tracking-sites/{siteId}/retry-install | Retry a tracking site&#39;s tag install |
| [**retryTrackingSiteInstallWithHttpInfo**](ConversionsApi.md#retryTrackingSiteInstallWithHttpInfo) | **POST** /v1/tracking-sites/{siteId}/retry-install | Retry a tracking site&#39;s tag install |
| [**rotateTrackingSiteKey**](ConversionsApi.md#rotateTrackingSiteKey) | **POST** /v1/tracking-sites/{siteId}/rotate-key | Rotate a tracking site&#39;s key |
| [**rotateTrackingSiteKeyWithHttpInfo**](ConversionsApi.md#rotateTrackingSiteKeyWithHttpInfo) | **POST** /v1/tracking-sites/{siteId}/rotate-key | Rotate a tracking site&#39;s key |
| [**sendConversions**](ConversionsApi.md#sendConversions) | **POST** /v1/ads/conversions | Send conversion events to one destination (legacy) |
| [**sendConversionsWithHttpInfo**](ConversionsApi.md#sendConversionsWithHttpInfo) | **POST** /v1/ads/conversions | Send conversion events to one destination (legacy) |
| [**sendEvents**](ConversionsApi.md#sendEvents) | **POST** /v1/events | Send events to every destination |
| [**sendEventsWithHttpInfo**](ConversionsApi.md#sendEventsWithHttpInfo) | **POST** /v1/events | Send events to every destination |
| [**sendTrackingSiteInstallEmail**](ConversionsApi.md#sendTrackingSiteInstallEmail) | **POST** /v1/tracking-sites/{siteId}/install-email | Email a tracking site&#39;s install line |
| [**sendTrackingSiteInstallEmailWithHttpInfo**](ConversionsApi.md#sendTrackingSiteInstallEmailWithHttpInfo) | **POST** /v1/tracking-sites/{siteId}/install-email | Email a tracking site&#39;s install line |
| [**testCustomEndpoint**](ConversionsApi.md#testCustomEndpoint) | **POST** /v1/accounts/{accountId}/custom-endpoint/test | Send a test event to a custom endpoint |
| [**testCustomEndpointWithHttpInfo**](ConversionsApi.md#testCustomEndpointWithHttpInfo) | **POST** /v1/accounts/{accountId}/custom-endpoint/test | Send a test event to a custom endpoint |
| [**updateAdConversionDestination**](ConversionsApi.md#updateAdConversionDestination) | **PATCH** /v1/ads/conversions/destinations/{destinationId} | Update a conversion destination |
| [**updateAdConversionDestinationWithHttpInfo**](ConversionsApi.md#updateAdConversionDestinationWithHttpInfo) | **PATCH** /v1/ads/conversions/destinations/{destinationId} | Update a conversion destination |
| [**updateAdConversionGoals**](ConversionsApi.md#updateAdConversionGoals) | **PATCH** /v1/ads/conversions/goals | Update account conversion goals |
| [**updateAdConversionGoalsWithHttpInfo**](ConversionsApi.md#updateAdConversionGoalsWithHttpInfo) | **PATCH** /v1/ads/conversions/goals | Update account conversion goals |
| [**updateConversionAction**](ConversionsApi.md#updateConversionAction) | **PATCH** /v1/ads/conversions/actions/{actionId} | Update a conversion action&#39;s settings |
| [**updateConversionActionWithHttpInfo**](ConversionsApi.md#updateConversionActionWithHttpInfo) | **PATCH** /v1/ads/conversions/actions/{actionId} | Update a conversion action&#39;s settings |
| [**updateConversionDestination**](ConversionsApi.md#updateConversionDestination) | **PATCH** /v1/accounts/{accountId}/conversion-destinations/{destinationId} | Update a conversion destination |
| [**updateConversionDestinationWithHttpInfo**](ConversionsApi.md#updateConversionDestinationWithHttpInfo) | **PATCH** /v1/accounts/{accountId}/conversion-destinations/{destinationId} | Update a conversion destination |
| [**updateCustomConversionGoal**](ConversionsApi.md#updateCustomConversionGoal) | **PATCH** /v1/ads/conversions/custom-goals/{goalId} | Update a custom conversion goal |
| [**updateCustomConversionGoalWithHttpInfo**](ConversionsApi.md#updateCustomConversionGoalWithHttpInfo) | **PATCH** /v1/ads/conversions/custom-goals/{goalId} | Update a custom conversion goal |
| [**updateForwardingRule**](ConversionsApi.md#updateForwardingRule) | **PATCH** /v1/events/forwarding-rules/{ruleId} | Update a forwarding rule |
| [**updateForwardingRuleWithHttpInfo**](ConversionsApi.md#updateForwardingRuleWithHttpInfo) | **PATCH** /v1/events/forwarding-rules/{ruleId} | Update a forwarding rule |
| [**updateTrackingSite**](ConversionsApi.md#updateTrackingSite) | **PATCH** /v1/tracking-sites/{siteId} | Update a tracking site |
| [**updateTrackingSiteWithHttpInfo**](ConversionsApi.md#updateTrackingSiteWithHttpInfo) | **PATCH** /v1/tracking-sites/{siteId} | Update a tracking site |



## addAdConversionAssociations

> AddAdConversionAssociations200Response addAdConversionAssociations(destinationId, addAdConversionAssociationsRequest)

Associate campaigns

Links campaigns to a LinkedIn conversion rule so they track it, reporting which links succeeded or failed.  Returns a per-campaign success/failure result so callers can retry only the rows that failed (e.g. wrong campaign type for the rule&#39;s objective). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String destinationId = "destinationId_example"; // String | 
        AddAdConversionAssociationsRequest addAdConversionAssociationsRequest = new AddAdConversionAssociationsRequest(); // AddAdConversionAssociationsRequest | 
        try {
            AddAdConversionAssociations200Response result = apiInstance.addAdConversionAssociations(destinationId, addAdConversionAssociationsRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#addAdConversionAssociations");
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
| **destinationId** | **String**|  | |
| **addAdConversionAssociationsRequest** | [**AddAdConversionAssociationsRequest**](AddAdConversionAssociationsRequest.md)|  | |

### Return type

[**AddAdConversionAssociations200Response**](AddAdConversionAssociations200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Per-campaign batch result. Status is 200 even when some rows failed. Inspect &#x60;failed[]&#x60; for details. Inputs that fail local URN validation are bucketed into &#x60;failed&#x60; without ever hitting LinkedIn.  |  -  |
| **400** | Invalid body. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support associations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## addAdConversionAssociationsWithHttpInfo

> ApiResponse<AddAdConversionAssociations200Response> addAdConversionAssociations addAdConversionAssociationsWithHttpInfo(destinationId, addAdConversionAssociationsRequest)

Associate campaigns

Links campaigns to a LinkedIn conversion rule so they track it, reporting which links succeeded or failed.  Returns a per-campaign success/failure result so callers can retry only the rows that failed (e.g. wrong campaign type for the rule&#39;s objective). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String destinationId = "destinationId_example"; // String | 
        AddAdConversionAssociationsRequest addAdConversionAssociationsRequest = new AddAdConversionAssociationsRequest(); // AddAdConversionAssociationsRequest | 
        try {
            ApiResponse<AddAdConversionAssociations200Response> response = apiInstance.addAdConversionAssociationsWithHttpInfo(destinationId, addAdConversionAssociationsRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#addAdConversionAssociations");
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
| **destinationId** | **String**|  | |
| **addAdConversionAssociationsRequest** | [**AddAdConversionAssociationsRequest**](AddAdConversionAssociationsRequest.md)|  | |

### Return type

ApiResponse<[**AddAdConversionAssociations200Response**](AddAdConversionAssociations200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Per-campaign batch result. Status is 200 even when some rows failed. Inspect &#x60;failed[]&#x60; for details. Inputs that fail local URN validation are bucketed into &#x60;failed&#x60; without ever hitting LinkedIn.  |  -  |
| **400** | Invalid body. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support associations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## addConversionAssociations

> AddAdConversionAssociations200Response addConversionAssociations(accountId, destinationId, addConversionAssociationsRequest)

Associate campaigns

The first path of &#x60;POST /v1/ads/conversions/destinations/{destinationId}/associations&#x60; (&#x60;addAdConversionAssociations&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String destinationId = "destinationId_example"; // String | 
        AddConversionAssociationsRequest addConversionAssociationsRequest = new AddConversionAssociationsRequest(); // AddConversionAssociationsRequest | 
        try {
            AddAdConversionAssociations200Response result = apiInstance.addConversionAssociations(accountId, destinationId, addConversionAssociationsRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#addConversionAssociations");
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
| **destinationId** | **String**|  | |
| **addConversionAssociationsRequest** | [**AddConversionAssociationsRequest**](AddConversionAssociationsRequest.md)|  | |

### Return type

[**AddAdConversionAssociations200Response**](AddAdConversionAssociations200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Per-campaign batch result. Status is 200 even when some rows failed. Inspect &#x60;failed[]&#x60; for details. Inputs that fail local URN validation are bucketed into &#x60;failed&#x60; without ever hitting LinkedIn.  |  -  |
| **400** | Invalid body. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support associations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## addConversionAssociationsWithHttpInfo

> ApiResponse<AddAdConversionAssociations200Response> addConversionAssociations addConversionAssociationsWithHttpInfo(accountId, destinationId, addConversionAssociationsRequest)

Associate campaigns

The first path of &#x60;POST /v1/ads/conversions/destinations/{destinationId}/associations&#x60; (&#x60;addAdConversionAssociations&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String destinationId = "destinationId_example"; // String | 
        AddConversionAssociationsRequest addConversionAssociationsRequest = new AddConversionAssociationsRequest(); // AddConversionAssociationsRequest | 
        try {
            ApiResponse<AddAdConversionAssociations200Response> response = apiInstance.addConversionAssociationsWithHttpInfo(accountId, destinationId, addConversionAssociationsRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#addConversionAssociations");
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
| **destinationId** | **String**|  | |
| **addConversionAssociationsRequest** | [**AddConversionAssociationsRequest**](AddConversionAssociationsRequest.md)|  | |

### Return type

ApiResponse<[**AddAdConversionAssociations200Response**](AddAdConversionAssociations200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Per-campaign batch result. Status is 200 even when some rows failed. Inspect &#x60;failed[]&#x60; for details. Inputs that fail local URN validation are bucketed into &#x60;failed&#x60; without ever hitting LinkedIn.  |  -  |
| **400** | Invalid body. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support associations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## adjustConversions

> AdjustConversions200Response adjustConversions(adjustConversionsRequest)

Adjust uploaded conversions

Retracts, restates the value of, or enhances conversions you already sent to Google Ads, Impact or a Microsoft Ads offline conversion goal, for refunds or late customer data. To change Zernio&#39;s stored event too, and every platform at once, use &#x60;PATCH&#x60; or &#x60;DELETE /v1/events/{eventId}&#x60;.  It adjusts conversions previously uploaded via &#x60;POST /v1/ads/conversions&#x60;: retract them, restate their value, or enhance them with first-party data.  Ads access is included on usage-based plans; legacy plans need the Ads add-on.  ### Google Ads, Impact and Microsoft Ads only  Google handles adjustments through the classic Google Ads API (&#x60;ConversionAdjustmentUploadService&#x60;). The Data Manager &#x60;ingestEvents&#x60; path used for sending conversions is ingest-only.  On Impact, the partner&#39;s commission follows the refund:  - &#x60;RETRACTION&#x60; reverses the action and &#x60;RESTATEMENT&#x60; sets its sale amount. Impact has no &#x60;ENHANCEMENT&#x60;. - The action is found by the &#x60;destinationId&#x60; event type and &#x60;orderId&#x60;: the &#x60;platformData.order_id&#x60; the conversion was sent with, or its &#x60;eventId&#x60; when it had none. - Impact applies changes asynchronously and refuses them on its side past the action&#39;s locking date.  On Microsoft Ads (&#x60;ApplyOfflineConversionAdjustments&#x60;), only offline conversion goals take changes; a UET tag refuses them:  - &#x60;RETRACTION&#x60; retracts the conversion and &#x60;RESTATEMENT&#x60; sets its new value. Microsoft has no &#x60;ENHANCEMENT&#x60;. - Microsoft has no order id: send &#x60;msclkid&#x60; and &#x60;conversionTime&#x60;, the click id and time the conversion was sent with.  Other platforms have no equivalent, so this endpoint returns &#x60;405&#x60; for them.  ### Adjustment types  - &#x60;RETRACTION&#x60;: remove the conversion entirely (refund, chargeback, cancelled order, churn). - &#x60;RESTATEMENT&#x60;: change the conversion&#39;s value (upgrade / downgrade / partial refund). Send the corrected **total** value in &#x60;restatementValue&#x60; (not a delta). - &#x60;ENHANCEMENT&#x60;: attach first-party identifiers (hashed email / phone) to an existing conversion (enhanced conversions applied after the fact).  ### Identifying the original conversion  Per adjustment, send one of:  - &#x60;orderId&#x60;: the transaction ID you sent as &#x60;eventId&#x60; on the original conversion. Recommended, and **required** for &#x60;ENHANCEMENT&#x60;. - &#x60;gclid&#x60; + &#x60;conversionTime&#x60;: the click ID and the original conversion&#39;s time (unix seconds). Not available for &#x60;ENHANCEMENT&#x60;. - &#x60;msclkid&#x60; + &#x60;conversionTime&#x60;: the only key on Microsoft Ads.  ### Other fields  - &#x60;destinationId&#x60; is the same value you send to &#x60;POST /v1/ads/conversions&#x60;: the conversion action resource name on Google, e.g. &#x60;customers/1234567890/conversionActions/987654321&#x60;, &#x60;&lt;program id&gt;:&lt;event type id&gt;&#x60; on Impact, and &#x60;accounts/{adAccountId}/conversionGoals/{goalId}&#x60; on Microsoft Ads. - PII in &#x60;user&#x60; is hashed with SHA-256 server-side (Gmail-specific normalization included). Send plaintext. - Times are unix seconds; we convert to Google&#39;s required &#x60;yyyy-MM-dd HH:mm:ss+00:00&#x60; format.  ### Limits  Up to 2000 adjustments per request. Partial failure is supported (inspect &#x60;adjustmentsFailed&#x60; / &#x60;failures[]&#x60;). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        AdjustConversionsRequest adjustConversionsRequest = new AdjustConversionsRequest(); // AdjustConversionsRequest | 
        try {
            AdjustConversions200Response result = apiInstance.adjustConversions(adjustConversionsRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#adjustConversions");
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
| **adjustConversionsRequest** | [**AdjustConversionsRequest**](AdjustConversionsRequest.md)|  | |

### Return type

[**AdjustConversions200Response**](AdjustConversions200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Adjustments processed. Inspect &#x60;adjustmentsFailed&#x60; and &#x60;failures[]&#x60; for partial failure (Google reports per-row errors via partial failure).  |  -  |
| **400** | Invalid body, or a malformed adjustment (missing key, missing restatementValue for RESTATEMENT, missing identifiers for ENHANCEMENT), or (param &#x60;destinationId&#x60;) the customer named in &#x60;destinationId&#x60; is not one of this connection&#39;s Google Ads accounts. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans).  Or, for Google Ads, code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the Google Ads customer named in &#x60;destinationId&#x60; is not among them (param &#x60;destinationId&#x60;; &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;).  Fix: add the customer to the selection (GET /v1/connect/googleads/ads with adAccountIds, which replaces the selection), or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | Google Ads errors:  - &#x60;ads_connection_required&#x60;: no Google Ads customer account is left on this connection after its ad-account selection. Reconnect via GET /v1/connect/googleads/ads with a Google user that can reach the ad account, or select one of its ad accounts. - &#x60;invalid_resource_state&#x60;: the connection reaches only a Google Ads manager account with no client accounts yet. Create one with POST /v1/ads/accounts or under the manager in Google Ads, then retry.  |  -  |
| **405** | Conversion adjustments are only available for Google Ads (the account&#39;s platform is not &#x60;googleads&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## adjustConversionsWithHttpInfo

> ApiResponse<AdjustConversions200Response> adjustConversions adjustConversionsWithHttpInfo(adjustConversionsRequest)

Adjust uploaded conversions

Retracts, restates the value of, or enhances conversions you already sent to Google Ads, Impact or a Microsoft Ads offline conversion goal, for refunds or late customer data. To change Zernio&#39;s stored event too, and every platform at once, use &#x60;PATCH&#x60; or &#x60;DELETE /v1/events/{eventId}&#x60;.  It adjusts conversions previously uploaded via &#x60;POST /v1/ads/conversions&#x60;: retract them, restate their value, or enhance them with first-party data.  Ads access is included on usage-based plans; legacy plans need the Ads add-on.  ### Google Ads, Impact and Microsoft Ads only  Google handles adjustments through the classic Google Ads API (&#x60;ConversionAdjustmentUploadService&#x60;). The Data Manager &#x60;ingestEvents&#x60; path used for sending conversions is ingest-only.  On Impact, the partner&#39;s commission follows the refund:  - &#x60;RETRACTION&#x60; reverses the action and &#x60;RESTATEMENT&#x60; sets its sale amount. Impact has no &#x60;ENHANCEMENT&#x60;. - The action is found by the &#x60;destinationId&#x60; event type and &#x60;orderId&#x60;: the &#x60;platformData.order_id&#x60; the conversion was sent with, or its &#x60;eventId&#x60; when it had none. - Impact applies changes asynchronously and refuses them on its side past the action&#39;s locking date.  On Microsoft Ads (&#x60;ApplyOfflineConversionAdjustments&#x60;), only offline conversion goals take changes; a UET tag refuses them:  - &#x60;RETRACTION&#x60; retracts the conversion and &#x60;RESTATEMENT&#x60; sets its new value. Microsoft has no &#x60;ENHANCEMENT&#x60;. - Microsoft has no order id: send &#x60;msclkid&#x60; and &#x60;conversionTime&#x60;, the click id and time the conversion was sent with.  Other platforms have no equivalent, so this endpoint returns &#x60;405&#x60; for them.  ### Adjustment types  - &#x60;RETRACTION&#x60;: remove the conversion entirely (refund, chargeback, cancelled order, churn). - &#x60;RESTATEMENT&#x60;: change the conversion&#39;s value (upgrade / downgrade / partial refund). Send the corrected **total** value in &#x60;restatementValue&#x60; (not a delta). - &#x60;ENHANCEMENT&#x60;: attach first-party identifiers (hashed email / phone) to an existing conversion (enhanced conversions applied after the fact).  ### Identifying the original conversion  Per adjustment, send one of:  - &#x60;orderId&#x60;: the transaction ID you sent as &#x60;eventId&#x60; on the original conversion. Recommended, and **required** for &#x60;ENHANCEMENT&#x60;. - &#x60;gclid&#x60; + &#x60;conversionTime&#x60;: the click ID and the original conversion&#39;s time (unix seconds). Not available for &#x60;ENHANCEMENT&#x60;. - &#x60;msclkid&#x60; + &#x60;conversionTime&#x60;: the only key on Microsoft Ads.  ### Other fields  - &#x60;destinationId&#x60; is the same value you send to &#x60;POST /v1/ads/conversions&#x60;: the conversion action resource name on Google, e.g. &#x60;customers/1234567890/conversionActions/987654321&#x60;, &#x60;&lt;program id&gt;:&lt;event type id&gt;&#x60; on Impact, and &#x60;accounts/{adAccountId}/conversionGoals/{goalId}&#x60; on Microsoft Ads. - PII in &#x60;user&#x60; is hashed with SHA-256 server-side (Gmail-specific normalization included). Send plaintext. - Times are unix seconds; we convert to Google&#39;s required &#x60;yyyy-MM-dd HH:mm:ss+00:00&#x60; format.  ### Limits  Up to 2000 adjustments per request. Partial failure is supported (inspect &#x60;adjustmentsFailed&#x60; / &#x60;failures[]&#x60;). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        AdjustConversionsRequest adjustConversionsRequest = new AdjustConversionsRequest(); // AdjustConversionsRequest | 
        try {
            ApiResponse<AdjustConversions200Response> response = apiInstance.adjustConversionsWithHttpInfo(adjustConversionsRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#adjustConversions");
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
| **adjustConversionsRequest** | [**AdjustConversionsRequest**](AdjustConversionsRequest.md)|  | |

### Return type

ApiResponse<[**AdjustConversions200Response**](AdjustConversions200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Adjustments processed. Inspect &#x60;adjustmentsFailed&#x60; and &#x60;failures[]&#x60; for partial failure (Google reports per-row errors via partial failure).  |  -  |
| **400** | Invalid body, or a malformed adjustment (missing key, missing restatementValue for RESTATEMENT, missing identifiers for ENHANCEMENT), or (param &#x60;destinationId&#x60;) the customer named in &#x60;destinationId&#x60; is not one of this connection&#39;s Google Ads accounts. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans).  Or, for Google Ads, code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the Google Ads customer named in &#x60;destinationId&#x60; is not among them (param &#x60;destinationId&#x60;; &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;).  Fix: add the customer to the selection (GET /v1/connect/googleads/ads with adAccountIds, which replaces the selection), or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | Google Ads errors:  - &#x60;ads_connection_required&#x60;: no Google Ads customer account is left on this connection after its ad-account selection. Reconnect via GET /v1/connect/googleads/ads with a Google user that can reach the ad account, or select one of its ad accounts. - &#x60;invalid_resource_state&#x60;: the connection reaches only a Google Ads manager account with no client accounts yet. Create one with POST /v1/ads/accounts or under the manager in Google Ads, then retry.  |  -  |
| **405** | Conversion adjustments are only available for Google Ads (the account&#39;s platform is not &#x60;googleads&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## checkTrackingSiteHostname

> CreateTrackingSite201Response checkTrackingSiteHostname(siteId)

Check a tracking site&#39;s custom subdomain now

Runs the hourly check of the site&#39;s &#x60;customHostname&#x60; at once, so a DNS record just added shows without the wait. When the hostname is pending and its record is now in place, it becomes &#x60;active&#x60;. Otherwise the site is returned as it is.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            CreateTrackingSite201Response result = apiInstance.checkTrackingSiteHostname(siteId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#checkTrackingSiteHostname");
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
| **siteId** | **String**|  | |

### Return type

[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The site with its hostname status and checks. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## checkTrackingSiteHostnameWithHttpInfo

> ApiResponse<CreateTrackingSite201Response> checkTrackingSiteHostname checkTrackingSiteHostnameWithHttpInfo(siteId)

Check a tracking site&#39;s custom subdomain now

Runs the hourly check of the site&#39;s &#x60;customHostname&#x60; at once, so a DNS record just added shows without the wait. When the hostname is pending and its record is now in place, it becomes &#x60;active&#x60;. Otherwise the site is returned as it is.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            ApiResponse<CreateTrackingSite201Response> response = apiInstance.checkTrackingSiteHostnameWithHttpInfo(siteId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#checkTrackingSiteHostname");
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
| **siteId** | **String**|  | |

### Return type

ApiResponse<[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The site with its hostname status and checks. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## checkTrackingSiteProxy

> CreateTrackingSite201Response checkTrackingSiteProxy(siteId)

Check a tracking site&#39;s own-domain path

Loads &#x60;https://&lt;first domain&gt;&lt;proxyPath&gt;/z.js&#x60; from Zernio&#39;s servers and records whether your proxy serves the tag, signed, in &#x60;proxy.status&#x60;. Once &#x60;verified&#x60;, cookies come from your own domain and Safari keeps them; a connected Tag Manager container moves to the path. Also runs after &#x60;proxyPath&#x60; changes.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            CreateTrackingSite201Response result = apiInstance.checkTrackingSiteProxy(siteId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#checkTrackingSiteProxy");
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
| **siteId** | **String**|  | |

### Return type

[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The site with &#x60;proxy.status&#x60; updated. &#x60;proxy&#x60; is null when the site has no &#x60;proxyPath&#x60;. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## checkTrackingSiteProxyWithHttpInfo

> ApiResponse<CreateTrackingSite201Response> checkTrackingSiteProxy checkTrackingSiteProxyWithHttpInfo(siteId)

Check a tracking site&#39;s own-domain path

Loads &#x60;https://&lt;first domain&gt;&lt;proxyPath&gt;/z.js&#x60; from Zernio&#39;s servers and records whether your proxy serves the tag, signed, in &#x60;proxy.status&#x60;. Once &#x60;verified&#x60;, cookies come from your own domain and Safari keeps them; a connected Tag Manager container moves to the path. Also runs after &#x60;proxyPath&#x60; changes.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            ApiResponse<CreateTrackingSite201Response> response = apiInstance.checkTrackingSiteProxyWithHttpInfo(siteId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#checkTrackingSiteProxy");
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
| **siteId** | **String**|  | |

### Return type

ApiResponse<[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The site with &#x60;proxy.status&#x60; updated. &#x60;proxy&#x60; is null when the site has no &#x60;proxyPath&#x60;. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## checkTrackingSiteTag

> CheckTrackingSiteTag200Response checkTrackingSiteTag(siteId)

Check the tag on a tracking site&#39;s homepage

Loads &#x60;https://&lt;first domain&gt;/&#x60; from Zernio&#39;s servers and says whether the site&#39;s tag is on it, before any visit arrives.  The load stops after 8 seconds and reads the first 2 MB. Redirects are followed only within the site&#39;s domains. A site is loaded at most once every 10 seconds: a call within that window gets the last answer. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            CheckTrackingSiteTag200Response result = apiInstance.checkTrackingSiteTag(siteId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#checkTrackingSiteTag");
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
| **siteId** | **String**|  | |

### Return type

[**CheckTrackingSiteTag200Response**](CheckTrackingSiteTag200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | What the homepage shows. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## checkTrackingSiteTagWithHttpInfo

> ApiResponse<CheckTrackingSiteTag200Response> checkTrackingSiteTag checkTrackingSiteTagWithHttpInfo(siteId)

Check the tag on a tracking site&#39;s homepage

Loads &#x60;https://&lt;first domain&gt;/&#x60; from Zernio&#39;s servers and says whether the site&#39;s tag is on it, before any visit arrives.  The load stops after 8 seconds and reads the first 2 MB. Redirects are followed only within the site&#39;s domains. A site is loaded at most once every 10 seconds: a call within that window gets the last answer. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            ApiResponse<CheckTrackingSiteTag200Response> response = apiInstance.checkTrackingSiteTagWithHttpInfo(siteId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#checkTrackingSiteTag");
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
| **siteId** | **String**|  | |

### Return type

ApiResponse<[**CheckTrackingSiteTag200Response**](CheckTrackingSiteTag200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | What the homepage shows. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## createAdConversionDestination

> CreateAdConversionDestination201Response createAdConversionDestination(createAdConversionDestinationRequest)

Create a conversion destination

Creates a new place to send conversion events: a Google Ads conversion action or a LinkedIn conversion rule.  Supported for LinkedIn (conversion rule) and Google Ads (conversion action). It returns 405 for:  - Meta and OpenAI Ads: their pixels are created via their own tracking-tags flow instead (&#x60;POST /v1/accounts/{accountId}/tracking-tags&#x60;) - Reddit: create Reddit pixels in Reddit Ads Manager  ### LinkedIn  Creation is NOT idempotent. A retry creates a second destination. Deduplicate before retrying.  The rule is created with &#x60;conversionMethod&#x3D;CONVERSIONS_API&#x60; and (by default) auto-associated with all of the ad account&#39;s campaigns via &#x60;autoAssociationType&#x3D;ALL_CAMPAIGNS&#x60;. Pass &#x60;autoAssociationType: NONE&#x60; to opt out and manage associations explicitly via the associations endpoints below.  365-day attribution windows are only valid for these rule types; the API rejects other combinations locally:  - &#x60;SUBMIT_APPLICATION&#x60; - &#x60;PURCHASE&#x60; - &#x60;ADD_TO_CART&#x60; - &#x60;QUALIFIED_LEAD&#x60; - &#x60;LEAD&#x60;  ### Google Ads  Calling with a name that already exists reuses the existing conversion action transparently (the response is identical to a fresh create).  Calling with the same name but a different category, or a name already used by a website (&#x60;WEBPAGE&#x60;) action, returns a typed &#x60;IDEMPOTENCY_CONFLICT&#x60; (409) rather than silently returning the mismatched action.  The conversion action is created with &#x60;type&#x3D;UPLOAD_CLICKS&#x60; (required for API-uploaded offline conversions, immutable after creation).  The &#x60;type&#x60; field carries the Google &#x60;ConversionActionCategory&#x60; enum value, e.g. &#x60;PURCHASE&#x60;, &#x60;SUBSCRIBE_PAID&#x60;, &#x60;SIGNUP&#x60;, &#x60;IMPORTED_LEAD&#x60;, &#x60;BOOK_APPOINTMENT&#x60;. Unified standard event names (e.g. &#x60;Purchase&#x60;, &#x60;Subscribe&#x60;, &#x60;CompleteRegistration&#x60;, &#x60;Lead&#x60;, &#x60;Schedule&#x60;) are resolved to their Google category equivalents automatically.  The action defaults to secondary (non-primary) to avoid immediately steering Smart Bidding; pass &#x60;primaryForGoal: true&#x60; to opt in. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        CreateAdConversionDestinationRequest createAdConversionDestinationRequest = new CreateAdConversionDestinationRequest(); // CreateAdConversionDestinationRequest | 
        try {
            CreateAdConversionDestination201Response result = apiInstance.createAdConversionDestination(createAdConversionDestinationRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createAdConversionDestination");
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
| **createAdConversionDestinationRequest** | [**CreateAdConversionDestinationRequest**](CreateAdConversionDestinationRequest.md)|  | |

### Return type

[**CreateAdConversionDestination201Response**](CreateAdConversionDestination201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Destination created |  -  |
| **400** | Invalid body or platform validation failure. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans), or the connected LinkedIn account lacks the &#x60;rw_conversions&#x60; scope (reconnect required).  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support destination creation. |  -  |
| **409** | Conflict. One of:  - &#x60;IDEMPOTENCY_CONFLICT&#x60; (Google Ads only): a conversion action with the given name already exists but has a different category. Use a different name or the existing destination. - ads_connection_required: the account is inactive or needs reconnection. Reconnect it and read GET /v1/accounts for its current ID before retrying.  |  -  |
| **422** | Google Ads connection not usable.  - Code &#x60;ads_connection_required&#x60;: no Google Ads customer account is left on this connection after its ad-account selection. Reconnect via GET /v1/connect/googleads/ads with a Google user that can reach the ad account, or select one of its ad accounts. - Code &#x60;invalid_resource_state&#x60;: the connection reaches only a Google Ads manager account with no client accounts yet. Create one with POST /v1/ads/accounts or under the manager in Google Ads, then retry.  |  -  |
| **429** | Rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## createAdConversionDestinationWithHttpInfo

> ApiResponse<CreateAdConversionDestination201Response> createAdConversionDestination createAdConversionDestinationWithHttpInfo(createAdConversionDestinationRequest)

Create a conversion destination

Creates a new place to send conversion events: a Google Ads conversion action or a LinkedIn conversion rule.  Supported for LinkedIn (conversion rule) and Google Ads (conversion action). It returns 405 for:  - Meta and OpenAI Ads: their pixels are created via their own tracking-tags flow instead (&#x60;POST /v1/accounts/{accountId}/tracking-tags&#x60;) - Reddit: create Reddit pixels in Reddit Ads Manager  ### LinkedIn  Creation is NOT idempotent. A retry creates a second destination. Deduplicate before retrying.  The rule is created with &#x60;conversionMethod&#x3D;CONVERSIONS_API&#x60; and (by default) auto-associated with all of the ad account&#39;s campaigns via &#x60;autoAssociationType&#x3D;ALL_CAMPAIGNS&#x60;. Pass &#x60;autoAssociationType: NONE&#x60; to opt out and manage associations explicitly via the associations endpoints below.  365-day attribution windows are only valid for these rule types; the API rejects other combinations locally:  - &#x60;SUBMIT_APPLICATION&#x60; - &#x60;PURCHASE&#x60; - &#x60;ADD_TO_CART&#x60; - &#x60;QUALIFIED_LEAD&#x60; - &#x60;LEAD&#x60;  ### Google Ads  Calling with a name that already exists reuses the existing conversion action transparently (the response is identical to a fresh create).  Calling with the same name but a different category, or a name already used by a website (&#x60;WEBPAGE&#x60;) action, returns a typed &#x60;IDEMPOTENCY_CONFLICT&#x60; (409) rather than silently returning the mismatched action.  The conversion action is created with &#x60;type&#x3D;UPLOAD_CLICKS&#x60; (required for API-uploaded offline conversions, immutable after creation).  The &#x60;type&#x60; field carries the Google &#x60;ConversionActionCategory&#x60; enum value, e.g. &#x60;PURCHASE&#x60;, &#x60;SUBSCRIBE_PAID&#x60;, &#x60;SIGNUP&#x60;, &#x60;IMPORTED_LEAD&#x60;, &#x60;BOOK_APPOINTMENT&#x60;. Unified standard event names (e.g. &#x60;Purchase&#x60;, &#x60;Subscribe&#x60;, &#x60;CompleteRegistration&#x60;, &#x60;Lead&#x60;, &#x60;Schedule&#x60;) are resolved to their Google category equivalents automatically.  The action defaults to secondary (non-primary) to avoid immediately steering Smart Bidding; pass &#x60;primaryForGoal: true&#x60; to opt in. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        CreateAdConversionDestinationRequest createAdConversionDestinationRequest = new CreateAdConversionDestinationRequest(); // CreateAdConversionDestinationRequest | 
        try {
            ApiResponse<CreateAdConversionDestination201Response> response = apiInstance.createAdConversionDestinationWithHttpInfo(createAdConversionDestinationRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createAdConversionDestination");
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
| **createAdConversionDestinationRequest** | [**CreateAdConversionDestinationRequest**](CreateAdConversionDestinationRequest.md)|  | |

### Return type

ApiResponse<[**CreateAdConversionDestination201Response**](CreateAdConversionDestination201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Destination created |  -  |
| **400** | Invalid body or platform validation failure. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans), or the connected LinkedIn account lacks the &#x60;rw_conversions&#x60; scope (reconnect required).  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support destination creation. |  -  |
| **409** | Conflict. One of:  - &#x60;IDEMPOTENCY_CONFLICT&#x60; (Google Ads only): a conversion action with the given name already exists but has a different category. Use a different name or the existing destination. - ads_connection_required: the account is inactive or needs reconnection. Reconnect it and read GET /v1/accounts for its current ID before retrying.  |  -  |
| **422** | Google Ads connection not usable.  - Code &#x60;ads_connection_required&#x60;: no Google Ads customer account is left on this connection after its ad-account selection. Reconnect via GET /v1/connect/googleads/ads with a Google user that can reach the ad account, or select one of its ad accounts. - Code &#x60;invalid_resource_state&#x60;: the connection reaches only a Google Ads manager account with no client accounts yet. Create one with POST /v1/ads/accounts or under the manager in Google Ads, then retry.  |  -  |
| **429** | Rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## createAdCustomConversion

> CustomConversionResult createAdCustomConversion(createAdCustomConversionRequest)

Create custom conversion

Creates a Meta custom conversion for ads to optimise toward, reusing an existing one with the same name and pixel.  It provisions the Meta custom conversion an ads flow optimises toward, and hands back the &#x60;customConversionId&#x60; for &#x60;promotedObject.customConversionId&#x60; on POST /v1/ads/create. This removes the manual \&quot;create it in Ads Manager first\&quot; step.  ### Reuse is ours, not Meta&#39;s  Meta&#39;s create is not idempotent, so a retried request would otherwise mint a duplicate carrying none of the original&#39;s optimisation history.  A non-archived conversion with the same &#x60;name&#x60; on the same &#x60;pixelId&#x60; is returned instead of created, with &#x60;reused: true&#x60; and a 200 rather than a 201.  ### Rule  &#x60;rule&#x60; is forwarded verbatim in Meta&#39;s own grammar (e.g. &#x60;{\&quot;url\&quot;: {\&quot;i_contains\&quot;: \&quot;thank-you\&quot;}}&#x60;). Meta validates it and rejects a malformed one with \&quot;A conversion rule is required at creation time\&quot;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        CreateAdCustomConversionRequest createAdCustomConversionRequest = new CreateAdCustomConversionRequest(); // CreateAdCustomConversionRequest | 
        try {
            CustomConversionResult result = apiInstance.createAdCustomConversion(createAdCustomConversionRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createAdCustomConversion");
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
| **createAdCustomConversionRequest** | [**CreateAdCustomConversionRequest**](CreateAdCustomConversionRequest.md)|  | |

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
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## createAdCustomConversionWithHttpInfo

> ApiResponse<CustomConversionResult> createAdCustomConversion createAdCustomConversionWithHttpInfo(createAdCustomConversionRequest)

Create custom conversion

Creates a Meta custom conversion for ads to optimise toward, reusing an existing one with the same name and pixel.  It provisions the Meta custom conversion an ads flow optimises toward, and hands back the &#x60;customConversionId&#x60; for &#x60;promotedObject.customConversionId&#x60; on POST /v1/ads/create. This removes the manual \&quot;create it in Ads Manager first\&quot; step.  ### Reuse is ours, not Meta&#39;s  Meta&#39;s create is not idempotent, so a retried request would otherwise mint a duplicate carrying none of the original&#39;s optimisation history.  A non-archived conversion with the same &#x60;name&#x60; on the same &#x60;pixelId&#x60; is returned instead of created, with &#x60;reused: true&#x60; and a 200 rather than a 201.  ### Rule  &#x60;rule&#x60; is forwarded verbatim in Meta&#39;s own grammar (e.g. &#x60;{\&quot;url\&quot;: {\&quot;i_contains\&quot;: \&quot;thank-you\&quot;}}&#x60;). Meta validates it and rejects a malformed one with \&quot;A conversion rule is required at creation time\&quot;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        CreateAdCustomConversionRequest createAdCustomConversionRequest = new CreateAdCustomConversionRequest(); // CreateAdCustomConversionRequest | 
        try {
            ApiResponse<CustomConversionResult> response = apiInstance.createAdCustomConversionWithHttpInfo(createAdCustomConversionRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createAdCustomConversion");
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
| **createAdCustomConversionRequest** | [**CreateAdCustomConversionRequest**](CreateAdCustomConversionRequest.md)|  | |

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
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## createConversionAction

> CreateConversionAction201Response createConversionAction(createConversionActionRequest)

Create conversion action

Creates a Google Ads conversion action: a website one counted by a tag on your site, or one counted from the conversions you send to Zernio.  - &#x60;type: WEBPAGE&#x60; creates a website action and returns it with the tag snippets to install, read back after creation since Google never returns them on the create response itself. - &#x60;type: UPLOAD_CLICKS&#x60; creates an action for the conversions sent with &#x60;POST /v1/events&#x60;, the same action &#x60;POST /v1/ads/conversions/destinations&#x60; creates. It is secondary unless &#x60;primaryForGoal: true&#x60;.  The category defaults to &#x60;DEFAULT&#x60;. A name already used by another action returns Google&#39;s error.  Clears the cached list that &#x60;GET&#x60; on this resource would otherwise keep serving. Google-only; other platforms return &#x60;501&#x60;.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        CreateConversionActionRequest createConversionActionRequest = new CreateConversionActionRequest(); // CreateConversionActionRequest | 
        try {
            CreateConversionAction201Response result = apiInstance.createConversionAction(createConversionActionRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createConversionAction");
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
| **createConversionActionRequest** | [**CreateConversionActionRequest**](CreateConversionActionRequest.md)|  | |

### Return type

[**CreateConversionAction201Response**](CreateConversionAction201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **201** | The created conversion action, with its tag snippets. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans).  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | Google Ads.  - &#x60;ads_connection_required&#x60;: no Google Ads customer account is left on this connection after its ad-account selection. Reconnect via GET /v1/connect/googleads/ads with a Google user that can reach the ad account, or select one of its ad accounts. - &#x60;invalid_resource_state&#x60;: the connection reaches only a Google Ads manager account with no client accounts yet. Create one with POST /v1/ads/accounts or under the manager in Google Ads, then retry.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Conversion actions are only available for Google Ads (the account&#39;s platform is not &#x60;googleads&#x60;). |  -  |

## createConversionActionWithHttpInfo

> ApiResponse<CreateConversionAction201Response> createConversionAction createConversionActionWithHttpInfo(createConversionActionRequest)

Create conversion action

Creates a Google Ads conversion action: a website one counted by a tag on your site, or one counted from the conversions you send to Zernio.  - &#x60;type: WEBPAGE&#x60; creates a website action and returns it with the tag snippets to install, read back after creation since Google never returns them on the create response itself. - &#x60;type: UPLOAD_CLICKS&#x60; creates an action for the conversions sent with &#x60;POST /v1/events&#x60;, the same action &#x60;POST /v1/ads/conversions/destinations&#x60; creates. It is secondary unless &#x60;primaryForGoal: true&#x60;.  The category defaults to &#x60;DEFAULT&#x60;. A name already used by another action returns Google&#39;s error.  Clears the cached list that &#x60;GET&#x60; on this resource would otherwise keep serving. Google-only; other platforms return &#x60;501&#x60;.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        CreateConversionActionRequest createConversionActionRequest = new CreateConversionActionRequest(); // CreateConversionActionRequest | 
        try {
            ApiResponse<CreateConversionAction201Response> response = apiInstance.createConversionActionWithHttpInfo(createConversionActionRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createConversionAction");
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
| **createConversionActionRequest** | [**CreateConversionActionRequest**](CreateConversionActionRequest.md)|  | |

### Return type

ApiResponse<[**CreateConversionAction201Response**](CreateConversionAction201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **201** | The created conversion action, with its tag snippets. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans).  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | Google Ads.  - &#x60;ads_connection_required&#x60;: no Google Ads customer account is left on this connection after its ad-account selection. Reconnect via GET /v1/connect/googleads/ads with a Google user that can reach the ad account, or select one of its ad accounts. - &#x60;invalid_resource_state&#x60;: the connection reaches only a Google Ads manager account with no client accounts yet. Create one with POST /v1/ads/accounts or under the manager in Google Ads, then retry.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Conversion actions are only available for Google Ads (the account&#39;s platform is not &#x60;googleads&#x60;). |  -  |


## createConversionDestination

> CreateAdConversionDestination201Response createConversionDestination(accountId, createConversionDestinationRequest)

Create a conversion destination

The first path of &#x60;POST /v1/ads/conversions/destinations&#x60; (&#x60;createAdConversionDestination&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | SocialAccount ID (linkedinads or googleads).
        CreateConversionDestinationRequest createConversionDestinationRequest = new CreateConversionDestinationRequest(); // CreateConversionDestinationRequest | 
        try {
            CreateAdConversionDestination201Response result = apiInstance.createConversionDestination(accountId, createConversionDestinationRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createConversionDestination");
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
| **accountId** | **String**| SocialAccount ID (linkedinads or googleads). | |
| **createConversionDestinationRequest** | [**CreateConversionDestinationRequest**](CreateConversionDestinationRequest.md)|  | |

### Return type

[**CreateAdConversionDestination201Response**](CreateAdConversionDestination201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Destination created |  -  |
| **400** | Invalid body or platform validation failure. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans), or the connected LinkedIn account lacks the &#x60;rw_conversions&#x60; scope (reconnect required).  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support destination creation. |  -  |
| **409** | Conflict. One of:  - &#x60;IDEMPOTENCY_CONFLICT&#x60; (Google Ads only): a conversion action with the given name already exists but has a different category. Use a different name or the existing destination. - ads_connection_required: the account is inactive or needs reconnection. Reconnect it and read GET /v1/accounts for its current ID before retrying.  |  -  |
| **422** | Google Ads connection not usable.  - Code &#x60;ads_connection_required&#x60;: no Google Ads customer account is left on this connection after its ad-account selection. Reconnect via GET /v1/connect/googleads/ads with a Google user that can reach the ad account, or select one of its ad accounts. - Code &#x60;invalid_resource_state&#x60;: the connection reaches only a Google Ads manager account with no client accounts yet. Create one with POST /v1/ads/accounts or under the manager in Google Ads, then retry.  |  -  |
| **429** | Rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## createConversionDestinationWithHttpInfo

> ApiResponse<CreateAdConversionDestination201Response> createConversionDestination createConversionDestinationWithHttpInfo(accountId, createConversionDestinationRequest)

Create a conversion destination

The first path of &#x60;POST /v1/ads/conversions/destinations&#x60; (&#x60;createAdConversionDestination&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | SocialAccount ID (linkedinads or googleads).
        CreateConversionDestinationRequest createConversionDestinationRequest = new CreateConversionDestinationRequest(); // CreateConversionDestinationRequest | 
        try {
            ApiResponse<CreateAdConversionDestination201Response> response = apiInstance.createConversionDestinationWithHttpInfo(accountId, createConversionDestinationRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createConversionDestination");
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
| **accountId** | **String**| SocialAccount ID (linkedinads or googleads). | |
| **createConversionDestinationRequest** | [**CreateConversionDestinationRequest**](CreateConversionDestinationRequest.md)|  | |

### Return type

ApiResponse<[**CreateAdConversionDestination201Response**](CreateAdConversionDestination201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Destination created |  -  |
| **400** | Invalid body or platform validation failure. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans), or the connected LinkedIn account lacks the &#x60;rw_conversions&#x60; scope (reconnect required).  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support destination creation. |  -  |
| **409** | Conflict. One of:  - &#x60;IDEMPOTENCY_CONFLICT&#x60; (Google Ads only): a conversion action with the given name already exists but has a different category. Use a different name or the existing destination. - ads_connection_required: the account is inactive or needs reconnection. Reconnect it and read GET /v1/accounts for its current ID before retrying.  |  -  |
| **422** | Google Ads connection not usable.  - Code &#x60;ads_connection_required&#x60;: no Google Ads customer account is left on this connection after its ad-account selection. Reconnect via GET /v1/connect/googleads/ads with a Google user that can reach the ad account, or select one of its ad accounts. - Code &#x60;invalid_resource_state&#x60;: the connection reaches only a Google Ads manager account with no client accounts yet. Create one with POST /v1/ads/accounts or under the manager in Google Ads, then retry.  |  -  |
| **429** | Rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## createCustomConversionGoal

> CreateSharedBudget201ResponseBudget createCustomConversionGoal(createCustomConversionGoalRequest)

Create a custom conversion goal

Creates a Google Ads custom conversion goal from a set of conversion actions, so a campaign can bid on just those.  Creates a custom conversion goal from conversion action ids. Point a campaign at it with &#x60;PATCH /v1/ads/campaigns/{campaignId}/conversion-goals&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        CreateCustomConversionGoalRequest createCustomConversionGoalRequest = new CreateCustomConversionGoalRequest(); // CreateCustomConversionGoalRequest | 
        try {
            CreateSharedBudget201ResponseBudget result = apiInstance.createCustomConversionGoal(createCustomConversionGoalRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createCustomConversionGoal");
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
| **createCustomConversionGoalRequest** | [**CreateCustomConversionGoalRequest**](CreateCustomConversionGoalRequest.md)|  | |

### Return type

[**CreateSharedBudget201ResponseBudget**](CreateSharedBudget201ResponseBudget.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **201** | Custom goal created |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only available on Google Ads accounts |  -  |

## createCustomConversionGoalWithHttpInfo

> ApiResponse<CreateSharedBudget201ResponseBudget> createCustomConversionGoal createCustomConversionGoalWithHttpInfo(createCustomConversionGoalRequest)

Create a custom conversion goal

Creates a Google Ads custom conversion goal from a set of conversion actions, so a campaign can bid on just those.  Creates a custom conversion goal from conversion action ids. Point a campaign at it with &#x60;PATCH /v1/ads/campaigns/{campaignId}/conversion-goals&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        CreateCustomConversionGoalRequest createCustomConversionGoalRequest = new CreateCustomConversionGoalRequest(); // CreateCustomConversionGoalRequest | 
        try {
            ApiResponse<CreateSharedBudget201ResponseBudget> response = apiInstance.createCustomConversionGoalWithHttpInfo(createCustomConversionGoalRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createCustomConversionGoal");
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
| **createCustomConversionGoalRequest** | [**CreateCustomConversionGoalRequest**](CreateCustomConversionGoalRequest.md)|  | |

### Return type

ApiResponse<[**CreateSharedBudget201ResponseBudget**](CreateSharedBudget201ResponseBudget.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **201** | Custom goal created |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only available on Google Ads accounts |  -  |


## createEventDestination

> CreateEventDestination201Response createEventDestination(createEventDestinationRequest)

Add an event destination

The first name of &#x60;POST /v1/events/forwarding-rules&#x60;, which saves the same rule. It keeps working and answers under &#x60;destination&#x60;.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        CreateEventDestinationRequest createEventDestinationRequest = new CreateEventDestinationRequest(); // CreateEventDestinationRequest | 
        try {
            CreateEventDestination201Response result = apiInstance.createEventDestination(createEventDestinationRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createEventDestination");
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
| **createEventDestinationRequest** | [**CreateEventDestinationRequest**](CreateEventDestinationRequest.md)|  | |

### Return type

[**CreateEventDestination201Response**](CreateEventDestination201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Destination saved. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **409** | The profile already sends events to this destination (code &#x60;invalid_resource_state&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## createEventDestinationWithHttpInfo

> ApiResponse<CreateEventDestination201Response> createEventDestination createEventDestinationWithHttpInfo(createEventDestinationRequest)

Add an event destination

The first name of &#x60;POST /v1/events/forwarding-rules&#x60;, which saves the same rule. It keeps working and answers under &#x60;destination&#x60;.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        CreateEventDestinationRequest createEventDestinationRequest = new CreateEventDestinationRequest(); // CreateEventDestinationRequest | 
        try {
            ApiResponse<CreateEventDestination201Response> response = apiInstance.createEventDestinationWithHttpInfo(createEventDestinationRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createEventDestination");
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
| **createEventDestinationRequest** | [**CreateEventDestinationRequest**](CreateEventDestinationRequest.md)|  | |

### Return type

ApiResponse<[**CreateEventDestination201Response**](CreateEventDestination201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Destination saved. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **409** | The profile already sends events to this destination (code &#x60;invalid_resource_state&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## createFacebookDataset

> CreateFacebookDataset200Response createFacebookDataset(createFacebookDatasetRequest)

Get the Page dataset for Messenger events

Returns the dataset of a connected Facebook Page (Meta creates it the first time, a Page has one). Messenger conversion events count only on this dataset: send them with &#x60;POST /v1/ads/conversions&#x60; using the Facebook Page &#x60;accountId&#x60;, this &#x60;datasetId&#x60; as &#x60;destinationId&#x60;, &#x60;actionSource&#x60; &#x60;business_messaging&#x60; and &#x60;messaging.channel&#x60; &#x60;messenger&#x60;.  Ads access is included on usage-based plans; legacy plans need the Ads add-on.  The Page must be connected, or reconnected, so it grants the &#x60;page_events&#x60; permission. Without it the endpoint returns 422 asking the user to reconnect the Page. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        CreateFacebookDatasetRequest createFacebookDatasetRequest = new CreateFacebookDatasetRequest(); // CreateFacebookDatasetRequest | 
        try {
            CreateFacebookDataset200Response result = apiInstance.createFacebookDataset(createFacebookDatasetRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createFacebookDataset");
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
| **createFacebookDatasetRequest** | [**CreateFacebookDatasetRequest**](CreateFacebookDatasetRequest.md)|  | |

### Return type

[**CreateFacebookDataset200Response**](CreateFacebookDataset200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The Page dataset |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | Facebook account not found |  -  |
| **422** | The Page connection is missing &#x60;page_events&#x60;. Reconnect required |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **502** | Upstream Meta failure |  -  |

## createFacebookDatasetWithHttpInfo

> ApiResponse<CreateFacebookDataset200Response> createFacebookDataset createFacebookDatasetWithHttpInfo(createFacebookDatasetRequest)

Get the Page dataset for Messenger events

Returns the dataset of a connected Facebook Page (Meta creates it the first time, a Page has one). Messenger conversion events count only on this dataset: send them with &#x60;POST /v1/ads/conversions&#x60; using the Facebook Page &#x60;accountId&#x60;, this &#x60;datasetId&#x60; as &#x60;destinationId&#x60;, &#x60;actionSource&#x60; &#x60;business_messaging&#x60; and &#x60;messaging.channel&#x60; &#x60;messenger&#x60;.  Ads access is included on usage-based plans; legacy plans need the Ads add-on.  The Page must be connected, or reconnected, so it grants the &#x60;page_events&#x60; permission. Without it the endpoint returns 422 asking the user to reconnect the Page. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        CreateFacebookDatasetRequest createFacebookDatasetRequest = new CreateFacebookDatasetRequest(); // CreateFacebookDatasetRequest | 
        try {
            ApiResponse<CreateFacebookDataset200Response> response = apiInstance.createFacebookDatasetWithHttpInfo(createFacebookDatasetRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createFacebookDataset");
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
| **createFacebookDatasetRequest** | [**CreateFacebookDatasetRequest**](CreateFacebookDatasetRequest.md)|  | |

### Return type

ApiResponse<[**CreateFacebookDataset200Response**](CreateFacebookDataset200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The Page dataset |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | Facebook account not found |  -  |
| **422** | The Page connection is missing &#x60;page_events&#x60;. Reconnect required |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **502** | Upstream Meta failure |  -  |


## createForwardingRule

> CreateForwardingRule201Response createForwardingRule(createForwardingRuleRequest)

Add a forwarding rule

Saves where a profile&#39;s events go: every event sent to &#x60;POST /v1/events&#x60; for that profile is then forwarded to this destination.  Pick &#x60;destinationId&#x60; from &#x60;GET /v1/ads/conversions/destinations&#x60;. Set &#x60;eventNames&#x60; to forward only those events, such as only &#x60;Purchase&#x60;; leave it out to forward every event.  - &#x60;eventNameMap&#x60; renames events for this destination (send your &#x60;Lead&#x60; as its &#x60;Purchase&#x60;). - &#x60;valueOverride&#x60; changes the value it gets (a fixed amount or a percent of the event&#39;s value). - &#x60;valueCondition&#x60; forwards only events above, below or equal to a value. - &#x60;eventValues&#x60; sets the value of each event name (a &#x60;Lead&#x60; worth 20 EUR, a &#x60;QualifiedLead&#x60; worth 150 EUR) and wins over &#x60;valueOverride&#x60; for the names it lists. - &#x60;agentPolicy&#x60; decides what happens to conversions an AI agent made itself: sent as usual, renamed, sent alone, or left out.  Each applies to this rule only: the event is stored, and sent to other rules, as received. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        CreateForwardingRuleRequest createForwardingRuleRequest = new CreateForwardingRuleRequest(); // CreateForwardingRuleRequest | 
        try {
            CreateForwardingRule201Response result = apiInstance.createForwardingRule(createForwardingRuleRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createForwardingRule");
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
| **createForwardingRuleRequest** | [**CreateForwardingRuleRequest**](CreateForwardingRuleRequest.md)|  | |

### Return type

[**CreateForwardingRule201Response**](CreateForwardingRule201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Rule saved. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **409** | The profile already forwards events to this destination (code &#x60;invalid_resource_state&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## createForwardingRuleWithHttpInfo

> ApiResponse<CreateForwardingRule201Response> createForwardingRule createForwardingRuleWithHttpInfo(createForwardingRuleRequest)

Add a forwarding rule

Saves where a profile&#39;s events go: every event sent to &#x60;POST /v1/events&#x60; for that profile is then forwarded to this destination.  Pick &#x60;destinationId&#x60; from &#x60;GET /v1/ads/conversions/destinations&#x60;. Set &#x60;eventNames&#x60; to forward only those events, such as only &#x60;Purchase&#x60;; leave it out to forward every event.  - &#x60;eventNameMap&#x60; renames events for this destination (send your &#x60;Lead&#x60; as its &#x60;Purchase&#x60;). - &#x60;valueOverride&#x60; changes the value it gets (a fixed amount or a percent of the event&#39;s value). - &#x60;valueCondition&#x60; forwards only events above, below or equal to a value. - &#x60;eventValues&#x60; sets the value of each event name (a &#x60;Lead&#x60; worth 20 EUR, a &#x60;QualifiedLead&#x60; worth 150 EUR) and wins over &#x60;valueOverride&#x60; for the names it lists. - &#x60;agentPolicy&#x60; decides what happens to conversions an AI agent made itself: sent as usual, renamed, sent alone, or left out.  Each applies to this rule only: the event is stored, and sent to other rules, as received. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        CreateForwardingRuleRequest createForwardingRuleRequest = new CreateForwardingRuleRequest(); // CreateForwardingRuleRequest | 
        try {
            ApiResponse<CreateForwardingRule201Response> response = apiInstance.createForwardingRuleWithHttpInfo(createForwardingRuleRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createForwardingRule");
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
| **createForwardingRuleRequest** | [**CreateForwardingRuleRequest**](CreateForwardingRuleRequest.md)|  | |

### Return type

ApiResponse<[**CreateForwardingRule201Response**](CreateForwardingRule201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Rule saved. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **409** | The profile already forwards events to this destination (code &#x60;invalid_resource_state&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## createTrackingSite

> CreateTrackingSite201Response createTrackingSite(idempotencyKey, createTrackingSiteRequest)

Turn on server-side tracking for a website

Creates a tracking site. With &#x60;storeAccountId&#x60;, Zernio installs its tag on the connected Shopify, WordPress (WooCommerce), Wix or Webflow store. With only &#x60;url&#x60;, paste the returned &#x60;install.snippet&#x60; into the site. Adding a &#x60;url&#x60; the profile already tracks returns that site and its snippet instead of creating a second one.  The ad accounts you picked for each connection get a forwarding rule, so website conversions reach them at once. &#x60;checks&#x60; shows each step; &#x60;setup.status&#x60; turns &#x60;ready&#x60; when all have passed. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String idempotencyKey = "idempotencyKey_example"; // String | A unique key per site you create, such as a UUID. A retry with the same key and body returns the same site.
        CreateTrackingSiteRequest createTrackingSiteRequest = new CreateTrackingSiteRequest(); // CreateTrackingSiteRequest | 
        try {
            CreateTrackingSite201Response result = apiInstance.createTrackingSite(idempotencyKey, createTrackingSiteRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createTrackingSite");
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
| **idempotencyKey** | **String**| A unique key per site you create, such as a UUID. A retry with the same key and body returns the same site. | |
| **createTrackingSiteRequest** | [**CreateTrackingSiteRequest**](CreateTrackingSiteRequest.md)|  | |

### Return type

[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Site created. |  -  |
| **400** | Invalid body, an unsupported store (code &#x60;store_not_supported&#x60;), a store with no known address (code &#x60;store_url_unknown&#x60;), or a &#x60;url&#x60; no tag can run on (code &#x60;invalid_field_value&#x60;): a shared platform page (google.com, claude.ai), an example domain, an IP or nip.io host, or a domain with no DNS record. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | Resource not found |  -  |
| **409** | The store already has a site (code &#x60;store_already_tracked&#x60;, with &#x60;details.siteId&#x60;), the workspace already tracks the &#x60;url&#x60; with another site, profile or install method (code &#x60;site_already_tracked&#x60;, with &#x60;details.siteId&#x60; when the caller can see it), or the store is disconnected (code &#x60;reconnect_required&#x60;). |  -  |
| **422** | Idempotency-Key reused with a different request |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## createTrackingSiteWithHttpInfo

> ApiResponse<CreateTrackingSite201Response> createTrackingSite createTrackingSiteWithHttpInfo(idempotencyKey, createTrackingSiteRequest)

Turn on server-side tracking for a website

Creates a tracking site. With &#x60;storeAccountId&#x60;, Zernio installs its tag on the connected Shopify, WordPress (WooCommerce), Wix or Webflow store. With only &#x60;url&#x60;, paste the returned &#x60;install.snippet&#x60; into the site. Adding a &#x60;url&#x60; the profile already tracks returns that site and its snippet instead of creating a second one.  The ad accounts you picked for each connection get a forwarding rule, so website conversions reach them at once. &#x60;checks&#x60; shows each step; &#x60;setup.status&#x60; turns &#x60;ready&#x60; when all have passed. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String idempotencyKey = "idempotencyKey_example"; // String | A unique key per site you create, such as a UUID. A retry with the same key and body returns the same site.
        CreateTrackingSiteRequest createTrackingSiteRequest = new CreateTrackingSiteRequest(); // CreateTrackingSiteRequest | 
        try {
            ApiResponse<CreateTrackingSite201Response> response = apiInstance.createTrackingSiteWithHttpInfo(idempotencyKey, createTrackingSiteRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#createTrackingSite");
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
| **idempotencyKey** | **String**| A unique key per site you create, such as a UUID. A retry with the same key and body returns the same site. | |
| **createTrackingSiteRequest** | [**CreateTrackingSiteRequest**](CreateTrackingSiteRequest.md)|  | |

### Return type

ApiResponse<[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Site created. |  -  |
| **400** | Invalid body, an unsupported store (code &#x60;store_not_supported&#x60;), a store with no known address (code &#x60;store_url_unknown&#x60;), or a &#x60;url&#x60; no tag can run on (code &#x60;invalid_field_value&#x60;): a shared platform page (google.com, claude.ai), an example domain, an IP or nip.io host, or a domain with no DNS record. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | Resource not found |  -  |
| **409** | The store already has a site (code &#x60;store_already_tracked&#x60;, with &#x60;details.siteId&#x60;), the workspace already tracks the &#x60;url&#x60; with another site, profile or install method (code &#x60;site_already_tracked&#x60;, with &#x60;details.siteId&#x60; when the caller can see it), or the store is disconnected (code &#x60;reconnect_required&#x60;). |  -  |
| **422** | Idempotency-Key reused with a different request |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## deleteAdConversionDestination

> void deleteAdConversionDestination(accountId, destinationId, adAccountId)

Delete a conversion destination

Disables a LinkedIn conversion rule, which is how LinkedIn deletes it; the rule can still be read afterwards.  LinkedIn-only today. LinkedIn does not expose hard-delete on conversion rules; what their UI calls \&quot;delete\&quot; is the same &#x60;enabled: false&#x60; flip we apply here. The rule remains fetchable via GET with &#x60;status: &#39;inactive&#39;&#x60;; the unified discovery endpoint hides it by default.  &#x60;adAccountId&#x60; may be passed as a query parameter (recommended) or as a JSON body field for clients that can send DELETE bodies. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | The connected ads account (SocialAccount ID).
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | Required as query OR in JSON body.
        try {
            apiInstance.deleteAdConversionDestination(accountId, destinationId, adAccountId);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#deleteAdConversionDestination");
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
| **accountId** | **String**| The connected ads account (SocialAccount ID). | |
| **destinationId** | **String**|  | |
| **adAccountId** | **String**| Required as query OR in JSON body. | [optional] |

### Return type


null (empty response body)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **204** | Soft-deleted. |  -  |
| **400** | adAccountId missing, or accountId is not a valid id. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support deleting destinations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## deleteAdConversionDestinationWithHttpInfo

> ApiResponse<Void> deleteAdConversionDestination deleteAdConversionDestinationWithHttpInfo(accountId, destinationId, adAccountId)

Delete a conversion destination

Disables a LinkedIn conversion rule, which is how LinkedIn deletes it; the rule can still be read afterwards.  LinkedIn-only today. LinkedIn does not expose hard-delete on conversion rules; what their UI calls \&quot;delete\&quot; is the same &#x60;enabled: false&#x60; flip we apply here. The rule remains fetchable via GET with &#x60;status: &#39;inactive&#39;&#x60;; the unified discovery endpoint hides it by default.  &#x60;adAccountId&#x60; may be passed as a query parameter (recommended) or as a JSON body field for clients that can send DELETE bodies. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | The connected ads account (SocialAccount ID).
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | Required as query OR in JSON body.
        try {
            ApiResponse<Void> response = apiInstance.deleteAdConversionDestinationWithHttpInfo(accountId, destinationId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#deleteAdConversionDestination");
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
| **accountId** | **String**| The connected ads account (SocialAccount ID). | |
| **destinationId** | **String**|  | |
| **adAccountId** | **String**| Required as query OR in JSON body. | [optional] |

### Return type


ApiResponse<Void>

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **204** | Soft-deleted. |  -  |
| **400** | adAccountId missing, or accountId is not a valid id. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support deleting destinations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## deleteConversionDestination

> void deleteConversionDestination(accountId, destinationId, adAccountId)

Delete a conversion destination

The first path of &#x60;DELETE /v1/ads/conversions/destinations/{destinationId}&#x60; (&#x60;deleteAdConversionDestination&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | Required as query OR in JSON body.
        try {
            apiInstance.deleteConversionDestination(accountId, destinationId, adAccountId);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#deleteConversionDestination");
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
| **destinationId** | **String**|  | |
| **adAccountId** | **String**| Required as query OR in JSON body. | [optional] |

### Return type


null (empty response body)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **204** | Soft-deleted. |  -  |
| **400** | adAccountId missing, or accountId is not a valid id. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support deleting destinations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## deleteConversionDestinationWithHttpInfo

> ApiResponse<Void> deleteConversionDestination deleteConversionDestinationWithHttpInfo(accountId, destinationId, adAccountId)

Delete a conversion destination

The first path of &#x60;DELETE /v1/ads/conversions/destinations/{destinationId}&#x60; (&#x60;deleteAdConversionDestination&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | Required as query OR in JSON body.
        try {
            ApiResponse<Void> response = apiInstance.deleteConversionDestinationWithHttpInfo(accountId, destinationId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#deleteConversionDestination");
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
| **destinationId** | **String**|  | |
| **adAccountId** | **String**| Required as query OR in JSON body. | [optional] |

### Return type


ApiResponse<Void>

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **204** | Soft-deleted. |  -  |
| **400** | adAccountId missing, or accountId is not a valid id. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix it, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support deleting destinations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## deleteEventDestination

> DeleteSmsSenderId200Response deleteEventDestination(destinationId)

Remove an event destination

The first name of &#x60;DELETE /v1/events/forwarding-rules/{ruleId}&#x60;. &#x60;destinationId&#x60; here is the rule &#x60;id&#x60;, not the platform destination.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String destinationId = "destinationId_example"; // String | 
        try {
            DeleteSmsSenderId200Response result = apiInstance.deleteEventDestination(destinationId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#deleteEventDestination");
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
| **destinationId** | **String**|  | |

### Return type

[**DeleteSmsSenderId200Response**](DeleteSmsSenderId200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Destination removed. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## deleteEventDestinationWithHttpInfo

> ApiResponse<DeleteSmsSenderId200Response> deleteEventDestination deleteEventDestinationWithHttpInfo(destinationId)

Remove an event destination

The first name of &#x60;DELETE /v1/events/forwarding-rules/{ruleId}&#x60;. &#x60;destinationId&#x60; here is the rule &#x60;id&#x60;, not the platform destination.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String destinationId = "destinationId_example"; // String | 
        try {
            ApiResponse<DeleteSmsSenderId200Response> response = apiInstance.deleteEventDestinationWithHttpInfo(destinationId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#deleteEventDestination");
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
| **destinationId** | **String**|  | |

### Return type

ApiResponse<[**DeleteSmsSenderId200Response**](DeleteSmsSenderId200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Destination removed. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## deleteForwardingRule

> DeleteSmsSenderId200Response deleteForwardingRule(ruleId)

Remove a forwarding rule

Stops forwarding events to this rule&#39;s destination. Events already sent are not affected.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String ruleId = "ruleId_example"; // String | The rule `id`.
        try {
            DeleteSmsSenderId200Response result = apiInstance.deleteForwardingRule(ruleId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#deleteForwardingRule");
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
| **ruleId** | **String**| The rule &#x60;id&#x60;. | |

### Return type

[**DeleteSmsSenderId200Response**](DeleteSmsSenderId200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Rule removed. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## deleteForwardingRuleWithHttpInfo

> ApiResponse<DeleteSmsSenderId200Response> deleteForwardingRule deleteForwardingRuleWithHttpInfo(ruleId)

Remove a forwarding rule

Stops forwarding events to this rule&#39;s destination. Events already sent are not affected.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String ruleId = "ruleId_example"; // String | The rule `id`.
        try {
            ApiResponse<DeleteSmsSenderId200Response> response = apiInstance.deleteForwardingRuleWithHttpInfo(ruleId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#deleteForwardingRule");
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
| **ruleId** | **String**| The rule &#x60;id&#x60;. | |

### Return type

ApiResponse<[**DeleteSmsSenderId200Response**](DeleteSmsSenderId200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Rule removed. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## deleteTrackingSite

> void deleteTrackingSite(siteId)

Delete a tracking site

Stops collecting at once, removes the tag from the connected store and releases the custom subdomain. Events already stored are kept.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            apiInstance.deleteTrackingSite(siteId);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#deleteTrackingSite");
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
| **siteId** | **String**|  | |

### Return type


null (empty response body)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Site deleted. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## deleteTrackingSiteWithHttpInfo

> ApiResponse<Void> deleteTrackingSite deleteTrackingSiteWithHttpInfo(siteId)

Delete a tracking site

Stops collecting at once, removes the tag from the connected store and releases the custom subdomain. Events already stored are kept.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            ApiResponse<Void> response = apiInstance.deleteTrackingSiteWithHttpInfo(siteId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#deleteTrackingSite");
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
| **siteId** | **String**|  | |

### Return type


ApiResponse<Void>

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Site deleted. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getAdConversionDestination

> GetAdConversionDestination200Response getAdConversionDestination(accountId, destinationId, adAccountId)

Get a conversion destination

Shows one LinkedIn conversion rule with its full settings.  LinkedIn-only today. Returns the full destination record for one conversion rule. The &#x60;adAccountId&#x60; query parameter is required because LinkedIn rules are scoped to a sponsored ad account. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | The connected ads account (SocialAccount ID).
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | Numeric ID or full `urn:li:sponsoredAccount:{id}` URN.
        try {
            GetAdConversionDestination200Response result = apiInstance.getAdConversionDestination(accountId, destinationId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getAdConversionDestination");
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
| **accountId** | **String**| The connected ads account (SocialAccount ID). | |
| **destinationId** | **String**|  | |
| **adAccountId** | **String**| Numeric ID or full &#x60;urn:li:sponsoredAccount:{id}&#x60; URN. | |

### Return type

[**GetAdConversionDestination200Response**](GetAdConversionDestination200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Destination fetched |  -  |
| **400** | Validation error. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support fetching a single destination. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## getAdConversionDestinationWithHttpInfo

> ApiResponse<GetAdConversionDestination200Response> getAdConversionDestination getAdConversionDestinationWithHttpInfo(accountId, destinationId, adAccountId)

Get a conversion destination

Shows one LinkedIn conversion rule with its full settings.  LinkedIn-only today. Returns the full destination record for one conversion rule. The &#x60;adAccountId&#x60; query parameter is required because LinkedIn rules are scoped to a sponsored ad account. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | The connected ads account (SocialAccount ID).
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | Numeric ID or full `urn:li:sponsoredAccount:{id}` URN.
        try {
            ApiResponse<GetAdConversionDestination200Response> response = apiInstance.getAdConversionDestinationWithHttpInfo(accountId, destinationId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getAdConversionDestination");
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
| **accountId** | **String**| The connected ads account (SocialAccount ID). | |
| **destinationId** | **String**|  | |
| **adAccountId** | **String**| Numeric ID or full &#x60;urn:li:sponsoredAccount:{id}&#x60; URN. | |

### Return type

ApiResponse<[**GetAdConversionDestination200Response**](GetAdConversionDestination200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Destination fetched |  -  |
| **400** | Validation error. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support fetching a single destination. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## getAdConversionMetrics

> GetAdConversionMetrics200Response getAdConversionMetrics(accountId, destinationId, adAccountId, startDate, endDate, granularity)

Get attribution metrics

Shows the conversions an ad network credited to a destination over time, bucketed by date.  **LinkedIn** (a conversion rule): &#x60;externalWebsiteConversions&#x60;, &#x60;externalWebsitePostClickConversions&#x60;, &#x60;externalWebsitePostViewConversions&#x60;, &#x60;conversionValueInLocalCurrency&#x60;, &#x60;qualifiedLeads&#x60;, &#x60;costInLocalCurrency&#x60;.  **Google Ads** (a conversion action, &#x60;destinationId&#x60; as &#x60;customers/{customerId}/conversionActions/{id}&#x60; or the bare id; &#x60;adAccountId&#x60; is the customer id): &#x60;conversions&#x60;, &#x60;conversionsValue&#x60;, &#x60;allConversions&#x60;, &#x60;allConversionsValue&#x60;. Dates are in the Google Ads account&#39;s time zone, days with no conversions have no row, and month and year buckets are cut to the asked range.  Other platforms answer 405.  Date-range constraints on LinkedIn: - &#x60;granularity&#x3D;DAILY&#x60; is retained for ~6 months only - &#x60;granularity&#x3D;ALL&#x60; with a range &gt; 6 months auto-rounds to month boundaries - &#x60;granularity&#x3D;MONTHLY&#x60;/&#x60;YEARLY&#x60; retains 24 months  Throttle: LinkedIn caps adAnalytics at 45M metric values per 5-minute window across the calling token. Single-rule queries are well within that limit; surfaces as 429 if hit. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | The connected ads account (SocialAccount ID).
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String startDate = "startDate_example"; // String | 
        String endDate = "endDate_example"; // String | 
        String granularity = "ALL"; // String | 
        try {
            GetAdConversionMetrics200Response result = apiInstance.getAdConversionMetrics(accountId, destinationId, adAccountId, startDate, endDate, granularity);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getAdConversionMetrics");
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
| **accountId** | **String**| The connected ads account (SocialAccount ID). | |
| **destinationId** | **String**|  | |
| **adAccountId** | **String**|  | |
| **startDate** | **String**|  | |
| **endDate** | **String**|  | [optional] |
| **granularity** | **String**|  | [optional] [default to DAILY] [enum: ALL, DAILY, MONTHLY, YEARLY] |

### Return type

[**GetAdConversionMetrics200Response**](GetAdConversionMetrics200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Metrics rows |  -  |
| **400** | Validation error or invalid date range. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or reconnect required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support metrics readback. |  -  |
| **429** | Platform analytics rate limit hit.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## getAdConversionMetricsWithHttpInfo

> ApiResponse<GetAdConversionMetrics200Response> getAdConversionMetrics getAdConversionMetricsWithHttpInfo(accountId, destinationId, adAccountId, startDate, endDate, granularity)

Get attribution metrics

Shows the conversions an ad network credited to a destination over time, bucketed by date.  **LinkedIn** (a conversion rule): &#x60;externalWebsiteConversions&#x60;, &#x60;externalWebsitePostClickConversions&#x60;, &#x60;externalWebsitePostViewConversions&#x60;, &#x60;conversionValueInLocalCurrency&#x60;, &#x60;qualifiedLeads&#x60;, &#x60;costInLocalCurrency&#x60;.  **Google Ads** (a conversion action, &#x60;destinationId&#x60; as &#x60;customers/{customerId}/conversionActions/{id}&#x60; or the bare id; &#x60;adAccountId&#x60; is the customer id): &#x60;conversions&#x60;, &#x60;conversionsValue&#x60;, &#x60;allConversions&#x60;, &#x60;allConversionsValue&#x60;. Dates are in the Google Ads account&#39;s time zone, days with no conversions have no row, and month and year buckets are cut to the asked range.  Other platforms answer 405.  Date-range constraints on LinkedIn: - &#x60;granularity&#x3D;DAILY&#x60; is retained for ~6 months only - &#x60;granularity&#x3D;ALL&#x60; with a range &gt; 6 months auto-rounds to month boundaries - &#x60;granularity&#x3D;MONTHLY&#x60;/&#x60;YEARLY&#x60; retains 24 months  Throttle: LinkedIn caps adAnalytics at 45M metric values per 5-minute window across the calling token. Single-rule queries are well within that limit; surfaces as 429 if hit. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | The connected ads account (SocialAccount ID).
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String startDate = "startDate_example"; // String | 
        String endDate = "endDate_example"; // String | 
        String granularity = "ALL"; // String | 
        try {
            ApiResponse<GetAdConversionMetrics200Response> response = apiInstance.getAdConversionMetricsWithHttpInfo(accountId, destinationId, adAccountId, startDate, endDate, granularity);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getAdConversionMetrics");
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
| **accountId** | **String**| The connected ads account (SocialAccount ID). | |
| **destinationId** | **String**|  | |
| **adAccountId** | **String**|  | |
| **startDate** | **String**|  | |
| **endDate** | **String**|  | [optional] |
| **granularity** | **String**|  | [optional] [default to DAILY] [enum: ALL, DAILY, MONTHLY, YEARLY] |

### Return type

ApiResponse<[**GetAdConversionMetrics200Response**](GetAdConversionMetrics200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Metrics rows |  -  |
| **400** | Validation error or invalid date range. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or reconnect required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support metrics readback. |  -  |
| **429** | Platform analytics rate limit hit.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## getConversionDestination

> GetAdConversionDestination200Response getConversionDestination(accountId, destinationId, adAccountId)

Get a conversion destination

The first path of &#x60;GET /v1/ads/conversions/destinations/{destinationId}&#x60; (&#x60;getAdConversionDestination&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | Numeric ID or full `urn:li:sponsoredAccount:{id}` URN.
        try {
            GetAdConversionDestination200Response result = apiInstance.getConversionDestination(accountId, destinationId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getConversionDestination");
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
| **destinationId** | **String**|  | |
| **adAccountId** | **String**| Numeric ID or full &#x60;urn:li:sponsoredAccount:{id}&#x60; URN. | |

### Return type

[**GetAdConversionDestination200Response**](GetAdConversionDestination200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Destination fetched |  -  |
| **400** | Validation error. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support fetching a single destination. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## getConversionDestinationWithHttpInfo

> ApiResponse<GetAdConversionDestination200Response> getConversionDestination getConversionDestinationWithHttpInfo(accountId, destinationId, adAccountId)

Get a conversion destination

The first path of &#x60;GET /v1/ads/conversions/destinations/{destinationId}&#x60; (&#x60;getAdConversionDestination&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | Numeric ID or full `urn:li:sponsoredAccount:{id}` URN.
        try {
            ApiResponse<GetAdConversionDestination200Response> response = apiInstance.getConversionDestinationWithHttpInfo(accountId, destinationId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getConversionDestination");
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
| **destinationId** | **String**|  | |
| **adAccountId** | **String**| Numeric ID or full &#x60;urn:li:sponsoredAccount:{id}&#x60; URN. | |

### Return type

ApiResponse<[**GetAdConversionDestination200Response**](GetAdConversionDestination200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Destination fetched |  -  |
| **400** | Validation error. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support fetching a single destination. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## getConversionMetrics

> GetAdConversionMetrics200Response getConversionMetrics(accountId, destinationId, adAccountId, startDate, endDate, granularity)

Get attribution metrics

The first path of &#x60;GET /v1/ads/conversions/destinations/{destinationId}/metrics&#x60; (&#x60;getAdConversionMetrics&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String startDate = "startDate_example"; // String | 
        String endDate = "endDate_example"; // String | 
        String granularity = "ALL"; // String | 
        try {
            GetAdConversionMetrics200Response result = apiInstance.getConversionMetrics(accountId, destinationId, adAccountId, startDate, endDate, granularity);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getConversionMetrics");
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
| **destinationId** | **String**|  | |
| **adAccountId** | **String**|  | |
| **startDate** | **String**|  | |
| **endDate** | **String**|  | [optional] |
| **granularity** | **String**|  | [optional] [default to DAILY] [enum: ALL, DAILY, MONTHLY, YEARLY] |

### Return type

[**GetAdConversionMetrics200Response**](GetAdConversionMetrics200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Metrics rows |  -  |
| **400** | Validation error or invalid date range. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or reconnect required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support metrics readback. |  -  |
| **429** | Platform analytics rate limit hit.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## getConversionMetricsWithHttpInfo

> ApiResponse<GetAdConversionMetrics200Response> getConversionMetrics getConversionMetricsWithHttpInfo(accountId, destinationId, adAccountId, startDate, endDate, granularity)

Get attribution metrics

The first path of &#x60;GET /v1/ads/conversions/destinations/{destinationId}/metrics&#x60; (&#x60;getAdConversionMetrics&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String startDate = "startDate_example"; // String | 
        String endDate = "endDate_example"; // String | 
        String granularity = "ALL"; // String | 
        try {
            ApiResponse<GetAdConversionMetrics200Response> response = apiInstance.getConversionMetricsWithHttpInfo(accountId, destinationId, adAccountId, startDate, endDate, granularity);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getConversionMetrics");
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
| **destinationId** | **String**|  | |
| **adAccountId** | **String**|  | |
| **startDate** | **String**|  | |
| **endDate** | **String**|  | [optional] |
| **granularity** | **String**|  | [optional] [default to DAILY] [enum: ALL, DAILY, MONTHLY, YEARLY] |

### Return type

ApiResponse<[**GetAdConversionMetrics200Response**](GetAdConversionMetrics200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Metrics rows |  -  |
| **400** | Validation error or invalid date range. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or reconnect required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support metrics readback. |  -  |
| **429** | Platform analytics rate limit hit.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## getConversionPaths

> GetConversionPaths200Response getConversionPaths(fromDate, toDate, profileId, limit)

List the touch paths that lead to conversions

The most frequent sequences of touches people made before a conversion (sale, lead or another counted event) whose time falls in the range: ad clicks, tagged visits, search, referrals and earlier lead forms, oldest first.  Only conversions with more than one touch have a path. Without &#x60;profileId&#x60; it covers every profile you can access.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        LocalDate fromDate = LocalDate.now(); // LocalDate | 
        LocalDate toDate = LocalDate.now(); // LocalDate | Inclusive. At most 400 days after `fromDate`.
        String profileId = "profileId_example"; // String | The profile to read. Omit for every profile you can access.
        Integer limit = 10; // Integer | 
        try {
            GetConversionPaths200Response result = apiInstance.getConversionPaths(fromDate, toDate, profileId, limit);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getConversionPaths");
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
| **fromDate** | **LocalDate**|  | |
| **toDate** | **LocalDate**| Inclusive. At most 400 days after &#x60;fromDate&#x60;. | |
| **profileId** | **String**| The profile to read. Omit for every profile you can access. | [optional] |
| **limit** | **Integer**|  | [optional] [default to 10] |

### Return type

[**GetConversionPaths200Response**](GetConversionPaths200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The paths, most frequent first. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getConversionPathsWithHttpInfo

> ApiResponse<GetConversionPaths200Response> getConversionPaths getConversionPathsWithHttpInfo(fromDate, toDate, profileId, limit)

List the touch paths that lead to conversions

The most frequent sequences of touches people made before a conversion (sale, lead or another counted event) whose time falls in the range: ad clicks, tagged visits, search, referrals and earlier lead forms, oldest first.  Only conversions with more than one touch have a path. Without &#x60;profileId&#x60; it covers every profile you can access.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        LocalDate fromDate = LocalDate.now(); // LocalDate | 
        LocalDate toDate = LocalDate.now(); // LocalDate | Inclusive. At most 400 days after `fromDate`.
        String profileId = "profileId_example"; // String | The profile to read. Omit for every profile you can access.
        Integer limit = 10; // Integer | 
        try {
            ApiResponse<GetConversionPaths200Response> response = apiInstance.getConversionPathsWithHttpInfo(fromDate, toDate, profileId, limit);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getConversionPaths");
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
| **fromDate** | **LocalDate**|  | |
| **toDate** | **LocalDate**| Inclusive. At most 400 days after &#x60;fromDate&#x60;. | |
| **profileId** | **String**| The profile to read. Omit for every profile you can access. | [optional] |
| **limit** | **Integer**|  | [optional] [default to 10] |

### Return type

ApiResponse<[**GetConversionPaths200Response**](GetConversionPaths200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The paths, most frequent first. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getConversionsQuality

> GetConversionsQuality200Response getConversionsQuality(accountId, destinationId)

Get Event Match Quality

Shows how well your server-side conversion events match users, with event match quality and coverage for Meta or Pinterest.  Reads Meta Event Match Quality (EMQ) and pixel↔CAPI event coverage for a pixel/dataset, live from Meta&#39;s Dataset Quality API. Web events only (a Meta limitation). Other platforms return 405, except Pinterest.  Ads access is included on usage-based plans; legacy plans need the Ads add-on.  Pinterest (&#x60;pinterestads&#x60;): &#x60;destinationId&#x60; is the numeric ad account id. Rows come from Pinterest&#39;s Event Quality Score for Conversions API web events over the last 14 days, one per event name, with each identifier&#39;s coverage in &#x60;matchKeys&#x60; and &#x60;eventCoveragePercentage&#x60; set to the tag/API &#x60;event_id&#x60; overlap. No &#x60;compositeScore&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | SocialAccount _id (a metaads or pinterestads account).
        String destinationId = "destinationId_example"; // String | Meta pixel/dataset ID, or the numeric Pinterest ad account id.
        try {
            GetConversionsQuality200Response result = apiInstance.getConversionsQuality(accountId, destinationId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getConversionsQuality");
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
| **accountId** | **String**| SocialAccount _id (a metaads or pinterestads account). | |
| **destinationId** | **String**| Meta pixel/dataset ID, or the numeric Pinterest ad account id. | |

### Return type

[**GetConversionsQuality200Response**](GetConversionsQuality200Response.md)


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
| **200** | Match-quality rows, one per event name. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **405** | Platform does not expose Event Match Quality (neither Meta nor Pinterest). |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getConversionsQualityWithHttpInfo

> ApiResponse<GetConversionsQuality200Response> getConversionsQuality getConversionsQualityWithHttpInfo(accountId, destinationId)

Get Event Match Quality

Shows how well your server-side conversion events match users, with event match quality and coverage for Meta or Pinterest.  Reads Meta Event Match Quality (EMQ) and pixel↔CAPI event coverage for a pixel/dataset, live from Meta&#39;s Dataset Quality API. Web events only (a Meta limitation). Other platforms return 405, except Pinterest.  Ads access is included on usage-based plans; legacy plans need the Ads add-on.  Pinterest (&#x60;pinterestads&#x60;): &#x60;destinationId&#x60; is the numeric ad account id. Rows come from Pinterest&#39;s Event Quality Score for Conversions API web events over the last 14 days, one per event name, with each identifier&#39;s coverage in &#x60;matchKeys&#x60; and &#x60;eventCoveragePercentage&#x60; set to the tag/API &#x60;event_id&#x60; overlap. No &#x60;compositeScore&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | SocialAccount _id (a metaads or pinterestads account).
        String destinationId = "destinationId_example"; // String | Meta pixel/dataset ID, or the numeric Pinterest ad account id.
        try {
            ApiResponse<GetConversionsQuality200Response> response = apiInstance.getConversionsQualityWithHttpInfo(accountId, destinationId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getConversionsQuality");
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
| **accountId** | **String**| SocialAccount _id (a metaads or pinterestads account). | |
| **destinationId** | **String**| Meta pixel/dataset ID, or the numeric Pinterest ad account id. | |

### Return type

ApiResponse<[**GetConversionsQuality200Response**](GetConversionsQuality200Response.md)>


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
| **200** | Match-quality rows, one per event name. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **405** | Platform does not expose Event Match Quality (neither Meta nor Pinterest). |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getEvent

> GetEvent200Response getEvent(eventId, profileId)

Get one stored event and its deliveries

Returns one stored event of a profile (the latest copy of it) and, for each destination it was forwarded to, the newest send: &#x60;sent&#x60;, &#x60;retrying&#x60; (failed for now and queued again), &#x60;failed&#x60; (final) or &#x60;dropped&#x60; (left out on purpose, &#x60;errorCode&#x60; says why).  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String eventId = "eventId_example"; // String | The `eventId` the event was sent with.
        String profileId = "profileId_example"; // String | Profile the event belongs to.
        try {
            GetEvent200Response result = apiInstance.getEvent(eventId, profileId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getEvent");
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
| **eventId** | **String**| The &#x60;eventId&#x60; the event was sent with. | |
| **profileId** | **String**| Profile the event belongs to. | |

### Return type

[**GetEvent200Response**](GetEvent200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The event and its deliveries. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getEventWithHttpInfo

> ApiResponse<GetEvent200Response> getEvent getEventWithHttpInfo(eventId, profileId)

Get one stored event and its deliveries

Returns one stored event of a profile (the latest copy of it) and, for each destination it was forwarded to, the newest send: &#x60;sent&#x60;, &#x60;retrying&#x60; (failed for now and queued again), &#x60;failed&#x60; (final) or &#x60;dropped&#x60; (left out on purpose, &#x60;errorCode&#x60; says why).  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String eventId = "eventId_example"; // String | The `eventId` the event was sent with.
        String profileId = "profileId_example"; // String | Profile the event belongs to.
        try {
            ApiResponse<GetEvent200Response> response = apiInstance.getEventWithHttpInfo(eventId, profileId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getEvent");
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
| **eventId** | **String**| The &#x60;eventId&#x60; the event was sent with. | |
| **profileId** | **String**| Profile the event belongs to. | |

### Return type

ApiResponse<[**GetEvent200Response**](GetEvent200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The event and its deliveries. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getEventsAccuracy

> GetEventsAccuracy200Response getEventsAccuracy(profileId, period)

Get delivery accuracy per destination

For each forwarding rule of a profile: what its destination received over a period, and how many of the profile&#39;s real sales reached it.  &#x60;deliveries&#x60; counts every event sent to the destination in the period, whatever its source, by the latest outcome of each. &#x60;accuracy&#x60; compares only sales: Shopify and WooCommerce orders and Stripe payments, as Elevar&#39;s Channel Accuracy does. Sales a rule leaves out by choice do not count against it.  Without &#x60;profileId&#x60; it covers every profile you can access.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | The profile to read. Omit to cover every profile you can access.
        String period = "today"; // String | The window, ending now: `today` (since 00:00 UTC), or the last 7, 30 or 90 days.
        try {
            GetEventsAccuracy200Response result = apiInstance.getEventsAccuracy(profileId, period);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getEventsAccuracy");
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
| **profileId** | **String**| The profile to read. Omit to cover every profile you can access. | [optional] |
| **period** | **String**| The window, ending now: &#x60;today&#x60; (since 00:00 UTC), or the last 7, 30 or 90 days. | [optional] [default to 7d] [enum: today, 7d, 30d, 90d] |

### Return type

[**GetEventsAccuracy200Response**](GetEventsAccuracy200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | One entry per forwarding rule. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getEventsAccuracyWithHttpInfo

> ApiResponse<GetEventsAccuracy200Response> getEventsAccuracy getEventsAccuracyWithHttpInfo(profileId, period)

Get delivery accuracy per destination

For each forwarding rule of a profile: what its destination received over a period, and how many of the profile&#39;s real sales reached it.  &#x60;deliveries&#x60; counts every event sent to the destination in the period, whatever its source, by the latest outcome of each. &#x60;accuracy&#x60; compares only sales: Shopify and WooCommerce orders and Stripe payments, as Elevar&#39;s Channel Accuracy does. Sales a rule leaves out by choice do not count against it.  Without &#x60;profileId&#x60; it covers every profile you can access.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | The profile to read. Omit to cover every profile you can access.
        String period = "today"; // String | The window, ending now: `today` (since 00:00 UTC), or the last 7, 30 or 90 days.
        try {
            ApiResponse<GetEventsAccuracy200Response> response = apiInstance.getEventsAccuracyWithHttpInfo(profileId, period);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getEventsAccuracy");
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
| **profileId** | **String**| The profile to read. Omit to cover every profile you can access. | [optional] |
| **period** | **String**| The window, ending now: &#x60;today&#x60; (since 00:00 UTC), or the last 7, 30 or 90 days. | [optional] [default to 7d] [enum: today, 7d, 30d, 90d] |

### Return type

ApiResponse<[**GetEventsAccuracy200Response**](GetEventsAccuracy200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | One entry per forwarding rule. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getEventsOverview

> GetEventsOverview200Response getEventsOverview(profileId)

Get today&#39;s tracking overview

How a profile&#39;s conversion tracking is doing today (UTC day): events stored, how many reached the ad platforms, each forwarding rule&#39;s destination, each event source and, when the profile has a tracking site, the site&#39;s funnel.  Without &#x60;profileId&#x60; it covers every profile you can access, summed across them.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | The profile to read. Omit to cover every profile you can access, summed across them.
        try {
            GetEventsOverview200Response result = apiInstance.getEventsOverview(profileId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getEventsOverview");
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
| **profileId** | **String**| The profile to read. Omit to cover every profile you can access, summed across them. | [optional] |

### Return type

[**GetEventsOverview200Response**](GetEventsOverview200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The profile&#39;s tracking overview. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getEventsOverviewWithHttpInfo

> ApiResponse<GetEventsOverview200Response> getEventsOverview getEventsOverviewWithHttpInfo(profileId)

Get today&#39;s tracking overview

How a profile&#39;s conversion tracking is doing today (UTC day): events stored, how many reached the ad platforms, each forwarding rule&#39;s destination, each event source and, when the profile has a tracking site, the site&#39;s funnel.  Without &#x60;profileId&#x60; it covers every profile you can access, summed across them.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | The profile to read. Omit to cover every profile you can access, summed across them.
        try {
            ApiResponse<GetEventsOverview200Response> response = apiInstance.getEventsOverviewWithHttpInfo(profileId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getEventsOverview");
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
| **profileId** | **String**| The profile to read. Omit to cover every profile you can access, summed across them. | [optional] |

### Return type

ApiResponse<[**GetEventsOverview200Response**](GetEventsOverview200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The profile&#39;s tracking overview. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getEventsOverviewDaily

> GetEventsOverviewDaily200Response getEventsOverviewDaily(profileId, period, eventName, sources, platform)

Get daily tracking figures

The tracking figures of a period, day by day (UTC): events stored per event name, events sent to each ad platform and how many it accepted, the period&#39;s totals in the same shape as the overview&#39;s &#x60;today&#x60;, and how many website conversions each platform&#39;s browser pixel missed.  An event sent to a destination counts once, on the day of its first send, by its latest outcome. Without &#x60;profileId&#x60; it covers every profile you can access. &#x60;eventName&#x60;, &#x60;sources&#x60; and &#x60;platform&#x60; narrow every figure.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | The profile to read. Omit to cover every profile you can access, summed across them.
        String period = "today"; // String | The days to cover, each ending today (UTC): `today`, the last 7, 30 or 90 days.
        String eventName = "eventName_example"; // String | Only events of this name, such as `Purchase`.
        String sources = "sources_example"; // String | Comma-separated sources (`web`, `shopify`, `stripe`, `api`...). Only events from them.
        String platform = "platform_example"; // String | Only sends to this platform (`metaads`, `googleads`...), and only the events sent to it.
        try {
            GetEventsOverviewDaily200Response result = apiInstance.getEventsOverviewDaily(profileId, period, eventName, sources, platform);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getEventsOverviewDaily");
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
| **profileId** | **String**| The profile to read. Omit to cover every profile you can access, summed across them. | [optional] |
| **period** | **String**| The days to cover, each ending today (UTC): &#x60;today&#x60;, the last 7, 30 or 90 days. | [optional] [default to 7d] [enum: today, 7d, 30d, 90d] |
| **eventName** | **String**| Only events of this name, such as &#x60;Purchase&#x60;. | [optional] |
| **sources** | **String**| Comma-separated sources (&#x60;web&#x60;, &#x60;shopify&#x60;, &#x60;stripe&#x60;, &#x60;api&#x60;...). Only events from them. | [optional] |
| **platform** | **String**| Only sends to this platform (&#x60;metaads&#x60;, &#x60;googleads&#x60;...), and only the events sent to it. | [optional] |

### Return type

[**GetEventsOverviewDaily200Response**](GetEventsOverviewDaily200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The period&#39;s daily figures. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getEventsOverviewDailyWithHttpInfo

> ApiResponse<GetEventsOverviewDaily200Response> getEventsOverviewDaily getEventsOverviewDailyWithHttpInfo(profileId, period, eventName, sources, platform)

Get daily tracking figures

The tracking figures of a period, day by day (UTC): events stored per event name, events sent to each ad platform and how many it accepted, the period&#39;s totals in the same shape as the overview&#39;s &#x60;today&#x60;, and how many website conversions each platform&#39;s browser pixel missed.  An event sent to a destination counts once, on the day of its first send, by its latest outcome. Without &#x60;profileId&#x60; it covers every profile you can access. &#x60;eventName&#x60;, &#x60;sources&#x60; and &#x60;platform&#x60; narrow every figure.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | The profile to read. Omit to cover every profile you can access, summed across them.
        String period = "today"; // String | The days to cover, each ending today (UTC): `today`, the last 7, 30 or 90 days.
        String eventName = "eventName_example"; // String | Only events of this name, such as `Purchase`.
        String sources = "sources_example"; // String | Comma-separated sources (`web`, `shopify`, `stripe`, `api`...). Only events from them.
        String platform = "platform_example"; // String | Only sends to this platform (`metaads`, `googleads`...), and only the events sent to it.
        try {
            ApiResponse<GetEventsOverviewDaily200Response> response = apiInstance.getEventsOverviewDailyWithHttpInfo(profileId, period, eventName, sources, platform);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getEventsOverviewDaily");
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
| **profileId** | **String**| The profile to read. Omit to cover every profile you can access, summed across them. | [optional] |
| **period** | **String**| The days to cover, each ending today (UTC): &#x60;today&#x60;, the last 7, 30 or 90 days. | [optional] [default to 7d] [enum: today, 7d, 30d, 90d] |
| **eventName** | **String**| Only events of this name, such as &#x60;Purchase&#x60;. | [optional] |
| **sources** | **String**| Comma-separated sources (&#x60;web&#x60;, &#x60;shopify&#x60;, &#x60;stripe&#x60;, &#x60;api&#x60;...). Only events from them. | [optional] |
| **platform** | **String**| Only sends to this platform (&#x60;metaads&#x60;, &#x60;googleads&#x60;...), and only the events sent to it. | [optional] |

### Return type

ApiResponse<[**GetEventsOverviewDaily200Response**](GetEventsOverviewDaily200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The period&#39;s daily figures. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getLtvCohorts

> GetLtvCohorts200Response getLtvCohorts(fromMonth, toMonth, profileId)

Get buyer cohorts by first purchase month and first channel

Buyers grouped by the month of their first purchase and the platform that first brought them, with their purchases added up over the year after (months 0, 1, 3, 6 and 12).  A buyer is a hashed email, else external id, else phone. The first channel is the first touch&#39;s platform, else the first purchase&#39;s own campaign, else &#x60;none&#x60;. Values stay in each purchase&#39;s currency, one row per currency.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String fromMonth = "2026-01"; // String | 
        String toMonth = "2026-11"; // String | 
        String profileId = "profileId_example"; // String | The profile to read. Omit for every profile you can access.
        try {
            GetLtvCohorts200Response result = apiInstance.getLtvCohorts(fromMonth, toMonth, profileId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getLtvCohorts");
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
| **fromMonth** | **String**|  | |
| **toMonth** | **String**|  | |
| **profileId** | **String**| The profile to read. Omit for every profile you can access. | [optional] |

### Return type

[**GetLtvCohorts200Response**](GetLtvCohorts200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The cohorts, newest first. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getLtvCohortsWithHttpInfo

> ApiResponse<GetLtvCohorts200Response> getLtvCohorts getLtvCohortsWithHttpInfo(fromMonth, toMonth, profileId)

Get buyer cohorts by first purchase month and first channel

Buyers grouped by the month of their first purchase and the platform that first brought them, with their purchases added up over the year after (months 0, 1, 3, 6 and 12).  A buyer is a hashed email, else external id, else phone. The first channel is the first touch&#39;s platform, else the first purchase&#39;s own campaign, else &#x60;none&#x60;. Values stay in each purchase&#39;s currency, one row per currency.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String fromMonth = "2026-01"; // String | 
        String toMonth = "2026-11"; // String | 
        String profileId = "profileId_example"; // String | The profile to read. Omit for every profile you can access.
        try {
            ApiResponse<GetLtvCohorts200Response> response = apiInstance.getLtvCohortsWithHttpInfo(fromMonth, toMonth, profileId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getLtvCohorts");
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
| **fromMonth** | **String**|  | |
| **toMonth** | **String**|  | |
| **profileId** | **String**| The profile to read. Omit for every profile you can access. | [optional] |

### Return type

ApiResponse<[**GetLtvCohorts200Response**](GetLtvCohorts200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The cohorts, newest first. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getSurveyAnswers

> GetSurveyAnswers200Response getSurveyAnswers(fromDate, toDate, profileId, limit)

Get post-purchase survey answers

How buyers said they heard about the store, from the \&quot;How did you hear about us?\&quot; block on the Shopify thank-you page. Each answer comes with its orders and their revenue.  Every answer comes back by default. With &#x60;limit&#x60;, the most given answers up to &#x60;limit&#x60; come one by one in &#x60;answers&#x60; and any past them are added up in &#x60;other&#x60;.  Revenue is what the orders are worth now (refunds taken off), summed across currencies as sent. Without &#x60;profileId&#x60; it covers every profile you can access.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        LocalDate fromDate = LocalDate.now(); // LocalDate | First day an answer was given.
        LocalDate toDate = LocalDate.now(); // LocalDate | Inclusive. At most 400 days after `fromDate`.
        String profileId = "profileId_example"; // String | The profile to read. Omit for every profile you can access.
        Integer limit = 56; // Integer | Name at most this many answers, most given first, and add up the rest in `other`. Omit for every answer.
        try {
            GetSurveyAnswers200Response result = apiInstance.getSurveyAnswers(fromDate, toDate, profileId, limit);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getSurveyAnswers");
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
| **fromDate** | **LocalDate**| First day an answer was given. | |
| **toDate** | **LocalDate**| Inclusive. At most 400 days after &#x60;fromDate&#x60;. | |
| **profileId** | **String**| The profile to read. Omit for every profile you can access. | [optional] |
| **limit** | **Integer**| Name at most this many answers, most given first, and add up the rest in &#x60;other&#x60;. Omit for every answer. | [optional] |

### Return type

[**GetSurveyAnswers200Response**](GetSurveyAnswers200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The answers, most given first. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getSurveyAnswersWithHttpInfo

> ApiResponse<GetSurveyAnswers200Response> getSurveyAnswers getSurveyAnswersWithHttpInfo(fromDate, toDate, profileId, limit)

Get post-purchase survey answers

How buyers said they heard about the store, from the \&quot;How did you hear about us?\&quot; block on the Shopify thank-you page. Each answer comes with its orders and their revenue.  Every answer comes back by default. With &#x60;limit&#x60;, the most given answers up to &#x60;limit&#x60; come one by one in &#x60;answers&#x60; and any past them are added up in &#x60;other&#x60;.  Revenue is what the orders are worth now (refunds taken off), summed across currencies as sent. Without &#x60;profileId&#x60; it covers every profile you can access.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        LocalDate fromDate = LocalDate.now(); // LocalDate | First day an answer was given.
        LocalDate toDate = LocalDate.now(); // LocalDate | Inclusive. At most 400 days after `fromDate`.
        String profileId = "profileId_example"; // String | The profile to read. Omit for every profile you can access.
        Integer limit = 56; // Integer | Name at most this many answers, most given first, and add up the rest in `other`. Omit for every answer.
        try {
            ApiResponse<GetSurveyAnswers200Response> response = apiInstance.getSurveyAnswersWithHttpInfo(fromDate, toDate, profileId, limit);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getSurveyAnswers");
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
| **fromDate** | **LocalDate**| First day an answer was given. | |
| **toDate** | **LocalDate**| Inclusive. At most 400 days after &#x60;fromDate&#x60;. | |
| **profileId** | **String**| The profile to read. Omit for every profile you can access. | [optional] |
| **limit** | **Integer**| Name at most this many answers, most given first, and add up the rest in &#x60;other&#x60;. Omit for every answer. | [optional] |

### Return type

ApiResponse<[**GetSurveyAnswers200Response**](GetSurveyAnswers200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The answers, most given first. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getTrackingSite

> CreateTrackingSite201Response getTrackingSite(siteId)

Get a tracking site

One site, with its snippet, its custom subdomain and the latest result of each setup check.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            CreateTrackingSite201Response result = apiInstance.getTrackingSite(siteId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getTrackingSite");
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
| **siteId** | **String**|  | |

### Return type

[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The site. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getTrackingSiteWithHttpInfo

> ApiResponse<CreateTrackingSite201Response> getTrackingSite getTrackingSiteWithHttpInfo(siteId)

Get a tracking site

One site, with its snippet, its custom subdomain and the latest result of each setup check.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            ApiResponse<CreateTrackingSite201Response> response = apiInstance.getTrackingSiteWithHttpInfo(siteId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getTrackingSite");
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
| **siteId** | **String**|  | |

### Return type

ApiResponse<[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The site. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## getTrackingSiteDnsSetup

> GetTrackingSiteDnsSetup200Response getTrackingSiteDnsSetup(siteId)

Get a one-click DNS setup link for a tracking site

Where the site&#39;s owner approves the &#x60;customHostname&#x60; DNS record at their DNS provider in one click (Domain Connect), instead of adding it by hand.  &#x60;supported&#x60; is false when the site has no &#x60;customHostname&#x60;, the hostname is already &#x60;active&#x60;, or the DNS provider does not offer Domain Connect for Zernio&#39;s record. Then add the record shown on the site by hand. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            GetTrackingSiteDnsSetup200Response result = apiInstance.getTrackingSiteDnsSetup(siteId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getTrackingSiteDnsSetup");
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
| **siteId** | **String**|  | |

### Return type

[**GetTrackingSiteDnsSetup200Response**](GetTrackingSiteDnsSetup200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The link, or &#x60;supported&#x60; false. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## getTrackingSiteDnsSetupWithHttpInfo

> ApiResponse<GetTrackingSiteDnsSetup200Response> getTrackingSiteDnsSetup getTrackingSiteDnsSetupWithHttpInfo(siteId)

Get a one-click DNS setup link for a tracking site

Where the site&#39;s owner approves the &#x60;customHostname&#x60; DNS record at their DNS provider in one click (Domain Connect), instead of adding it by hand.  &#x60;supported&#x60; is false when the site has no &#x60;customHostname&#x60;, the hostname is already &#x60;active&#x60;, or the DNS provider does not offer Domain Connect for Zernio&#39;s record. Then add the record shown on the site by hand. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            ApiResponse<GetTrackingSiteDnsSetup200Response> response = apiInstance.getTrackingSiteDnsSetupWithHttpInfo(siteId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getTrackingSiteDnsSetup");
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
| **siteId** | **String**|  | |

### Return type

ApiResponse<[**GetTrackingSiteDnsSetup200Response**](GetTrackingSiteDnsSetup200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The link, or &#x60;supported&#x60; false. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## installTrackingSiteWithTagManager

> CreateTrackingSite201Response installTrackingSiteWithTagManager(siteId, installTrackingSiteWithTagManagerRequest)

Install a tracking site&#39;s tag through Google Tag Manager

Moves a site whose line is pasted by hand onto a Google Tag Manager container, which then publishes the site&#39;s tag. The site keeps its &#x60;siteKey&#x60;, its forwarding rules and its settings.  &#x60;storeAccountId&#x60; is a Google Tag Manager connection on the site&#39;s profile. List the containers it can edit with &#x60;GET /v1/tracking-sites/tag-manager-containers&#x60;. The install runs in the background: read the site&#39;s &#x60;checks&#x60; for its result, and call &#x60;POST /v1/tracking-sites/{siteId}/retry-install&#x60; if it failed. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        InstallTrackingSiteWithTagManagerRequest installTrackingSiteWithTagManagerRequest = new InstallTrackingSiteWithTagManagerRequest(); // InstallTrackingSiteWithTagManagerRequest | 
        try {
            CreateTrackingSite201Response result = apiInstance.installTrackingSiteWithTagManager(siteId, installTrackingSiteWithTagManagerRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#installTrackingSiteWithTagManager");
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
| **siteId** | **String**|  | |
| **installTrackingSiteWithTagManagerRequest** | [**InstallTrackingSiteWithTagManagerRequest**](InstallTrackingSiteWithTagManagerRequest.md)|  | |

### Return type

[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The site, now installed through the container. |  -  |
| **400** | Invalid body, or &#x60;storeAccountId&#x60; is not a Google Tag Manager connection. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;), or no such connection on the site&#39;s profile (code &#x60;account_not_found&#x60;). |  -  |
| **409** | The site is not pasted by hand (a store or Tag Manager site is installed by its app), the container already holds another Zernio site (&#x60;details.siteId&#x60; when it is yours), the connection already has a site (code &#x60;store_already_tracked&#x60;), or it needs reconnecting (code &#x60;reconnect_required&#x60;). |  -  |
| **422** | The connection cannot edit that container. List the ones it can with &#x60;GET /v1/tracking-sites/tag-manager-containers&#x60;. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## installTrackingSiteWithTagManagerWithHttpInfo

> ApiResponse<CreateTrackingSite201Response> installTrackingSiteWithTagManager installTrackingSiteWithTagManagerWithHttpInfo(siteId, installTrackingSiteWithTagManagerRequest)

Install a tracking site&#39;s tag through Google Tag Manager

Moves a site whose line is pasted by hand onto a Google Tag Manager container, which then publishes the site&#39;s tag. The site keeps its &#x60;siteKey&#x60;, its forwarding rules and its settings.  &#x60;storeAccountId&#x60; is a Google Tag Manager connection on the site&#39;s profile. List the containers it can edit with &#x60;GET /v1/tracking-sites/tag-manager-containers&#x60;. The install runs in the background: read the site&#39;s &#x60;checks&#x60; for its result, and call &#x60;POST /v1/tracking-sites/{siteId}/retry-install&#x60; if it failed. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        InstallTrackingSiteWithTagManagerRequest installTrackingSiteWithTagManagerRequest = new InstallTrackingSiteWithTagManagerRequest(); // InstallTrackingSiteWithTagManagerRequest | 
        try {
            ApiResponse<CreateTrackingSite201Response> response = apiInstance.installTrackingSiteWithTagManagerWithHttpInfo(siteId, installTrackingSiteWithTagManagerRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#installTrackingSiteWithTagManager");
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
| **siteId** | **String**|  | |
| **installTrackingSiteWithTagManagerRequest** | [**InstallTrackingSiteWithTagManagerRequest**](InstallTrackingSiteWithTagManagerRequest.md)|  | |

### Return type

ApiResponse<[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The site, now installed through the container. |  -  |
| **400** | Invalid body, or &#x60;storeAccountId&#x60; is not a Google Tag Manager connection. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;), or no such connection on the site&#39;s profile (code &#x60;account_not_found&#x60;). |  -  |
| **409** | The site is not pasted by hand (a store or Tag Manager site is installed by its app), the container already holds another Zernio site (&#x60;details.siteId&#x60; when it is yours), the connection already has a site (code &#x60;store_already_tracked&#x60;), or it needs reconnecting (code &#x60;reconnect_required&#x60;). |  -  |
| **422** | The connection cannot edit that container. List the ones it can with &#x60;GET /v1/tracking-sites/tag-manager-containers&#x60;. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## linkTrackingSiteAdAccount

> LinkTrackingSiteAdAccount201Response linkTrackingSiteAdAccount(linkTrackingSiteAdAccountRequest)

Send a profile&#39;s conversions to an ad account

Creates a forwarding rule that sends the profile&#39;s conversions to one ad account: to &#x60;destinationId&#x60; when given, else its purchase destination, else a purchase destination Zernio creates for it (always created with &#x60;newDestination: true&#x60;).  Linking a destination already linked returns its rule with its filters set to the ones given. With &#x60;replaceRuleId&#x60; the new rule is written before that one is removed, so an account moving to another destination never stops receiving.  A new Meta rule that forwards the website also forwards its &#x60;PageView&#x60;s unless &#x60;webEventNames&#x60; says otherwise. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        LinkTrackingSiteAdAccountRequest linkTrackingSiteAdAccountRequest = new LinkTrackingSiteAdAccountRequest(); // LinkTrackingSiteAdAccountRequest | 
        try {
            LinkTrackingSiteAdAccount201Response result = apiInstance.linkTrackingSiteAdAccount(linkTrackingSiteAdAccountRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#linkTrackingSiteAdAccount");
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
| **linkTrackingSiteAdAccountRequest** | [**LinkTrackingSiteAdAccountRequest**](LinkTrackingSiteAdAccountRequest.md)|  | |

### Return type

[**LinkTrackingSiteAdAccount201Response**](LinkTrackingSiteAdAccount201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | The rule. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No such profile (code &#x60;profile_not_found&#x60;), ad account on the connection (code &#x60;account_not_found&#x60;), destination on the ad account, or a site in &#x60;siteIds&#x60; not on the profile. |  -  |
| **409** | Zernio could not read the ad account (code &#x60;reconnect_required&#x60;), or the ad account has no destination and Zernio cannot create one on its platform (code &#x60;invalid_resource_state&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## linkTrackingSiteAdAccountWithHttpInfo

> ApiResponse<LinkTrackingSiteAdAccount201Response> linkTrackingSiteAdAccount linkTrackingSiteAdAccountWithHttpInfo(linkTrackingSiteAdAccountRequest)

Send a profile&#39;s conversions to an ad account

Creates a forwarding rule that sends the profile&#39;s conversions to one ad account: to &#x60;destinationId&#x60; when given, else its purchase destination, else a purchase destination Zernio creates for it (always created with &#x60;newDestination: true&#x60;).  Linking a destination already linked returns its rule with its filters set to the ones given. With &#x60;replaceRuleId&#x60; the new rule is written before that one is removed, so an account moving to another destination never stops receiving.  A new Meta rule that forwards the website also forwards its &#x60;PageView&#x60;s unless &#x60;webEventNames&#x60; says otherwise. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        LinkTrackingSiteAdAccountRequest linkTrackingSiteAdAccountRequest = new LinkTrackingSiteAdAccountRequest(); // LinkTrackingSiteAdAccountRequest | 
        try {
            ApiResponse<LinkTrackingSiteAdAccount201Response> response = apiInstance.linkTrackingSiteAdAccountWithHttpInfo(linkTrackingSiteAdAccountRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#linkTrackingSiteAdAccount");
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
| **linkTrackingSiteAdAccountRequest** | [**LinkTrackingSiteAdAccountRequest**](LinkTrackingSiteAdAccountRequest.md)|  | |

### Return type

ApiResponse<[**LinkTrackingSiteAdAccount201Response**](LinkTrackingSiteAdAccount201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | The rule. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No such profile (code &#x60;profile_not_found&#x60;), ad account on the connection (code &#x60;account_not_found&#x60;), destination on the ad account, or a site in &#x60;siteIds&#x60; not on the profile. |  -  |
| **409** | Zernio could not read the ad account (code &#x60;reconnect_required&#x60;), or the ad account has no destination and Zernio cannot create one on its platform (code &#x60;invalid_resource_state&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## listAdConversionAssociations

> ListAdConversionAssociations200Response listAdConversionAssociations(accountId, destinationId, adAccountId)

List associated campaigns

Lists the LinkedIn campaigns that track a conversion rule, so you can spot newer campaigns that still need linking.  LinkedIn-only today. Returns the campaigns currently associated with this conversion rule. Auto-association on rule creation runs once at create time; campaigns created after the rule still need explicit association. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | The connected ads account (SocialAccount ID).
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        try {
            ListAdConversionAssociations200Response result = apiInstance.listAdConversionAssociations(accountId, destinationId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listAdConversionAssociations");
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
| **accountId** | **String**| The connected ads account (SocialAccount ID). | |
| **destinationId** | **String**|  | |
| **adAccountId** | **String**|  | |

### Return type

[**ListAdConversionAssociations200Response**](ListAdConversionAssociations200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Associations listed |  -  |
| **400** | Validation error. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support associations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## listAdConversionAssociationsWithHttpInfo

> ApiResponse<ListAdConversionAssociations200Response> listAdConversionAssociations listAdConversionAssociationsWithHttpInfo(accountId, destinationId, adAccountId)

List associated campaigns

Lists the LinkedIn campaigns that track a conversion rule, so you can spot newer campaigns that still need linking.  LinkedIn-only today. Returns the campaigns currently associated with this conversion rule. Auto-association on rule creation runs once at create time; campaigns created after the rule still need explicit association. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | The connected ads account (SocialAccount ID).
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        try {
            ApiResponse<ListAdConversionAssociations200Response> response = apiInstance.listAdConversionAssociationsWithHttpInfo(accountId, destinationId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listAdConversionAssociations");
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
| **accountId** | **String**| The connected ads account (SocialAccount ID). | |
| **destinationId** | **String**|  | |
| **adAccountId** | **String**|  | |

### Return type

ApiResponse<[**ListAdConversionAssociations200Response**](ListAdConversionAssociations200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Associations listed |  -  |
| **400** | Validation error. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support associations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## listAdConversionDestinations

> ListAdConversionDestinations200Response listAdConversionDestinations(accountId)

List conversion destinations

Lists where an ad account can receive conversion events (pixels, conversion actions or rules), so you know where to send them.  Returns the list of pixels (Meta), conversion actions (Google), conversion rules (LinkedIn), pixels (OpenAI Ads, Reddit) or ad accounts (Pinterest) accessible to the connected ads account. Save the returned &#x60;id&#x60; as a destination with &#x60;POST /v1/events/forwarding-rules&#x60; (or pass it in &#x60;destinations&#x60; on &#x60;POST /v1/events&#x60;).  For Google and LinkedIn, each destination&#39;s &#x60;type&#x60; reflects the conversion type (PURCHASE, LEAD, SIGN_UP, etc.), and the event type is locked to the destination. For Meta, OpenAI Ads and Reddit, &#x60;type&#x60; is absent: pixels accept any event name per request.  For Reddit, the pixels of every ad account the connection reaches (only the scoped ones when the connection has an ad-account scope), each with the &#x60;adAccountId&#x60; that owns it. Reddit pixels are created in Reddit Ads Manager, not through Zernio.  For LinkedIn, destinations are returned across every sponsored ad account the connected token can access; the &#x60;adAccountId&#x60; field on each destination identifies the parent ad account and is required for subsequent CRUD calls (update, delete, associations, metrics). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | SocialAccount ID (metaads, googleads, linkedinads, tiktokads, openaiads, pinterestads, or redditads).
        try {
            ListAdConversionDestinations200Response result = apiInstance.listAdConversionDestinations(accountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listAdConversionDestinations");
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
| **accountId** | **String**| SocialAccount ID (metaads, googleads, linkedinads, tiktokads, openaiads, pinterestads, or redditads). | |

### Return type

[**ListAdConversionDestinations200Response**](ListAdConversionDestinations200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Destinations listed |  -  |
| **400** | Account&#39;s platform is not supported by the Conversions API. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans), OR (for LinkedIn) the connected account lacks the &#x60;rw_conversions&#x60; scope and must be reconnected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## listAdConversionDestinationsWithHttpInfo

> ApiResponse<ListAdConversionDestinations200Response> listAdConversionDestinations listAdConversionDestinationsWithHttpInfo(accountId)

List conversion destinations

Lists where an ad account can receive conversion events (pixels, conversion actions or rules), so you know where to send them.  Returns the list of pixels (Meta), conversion actions (Google), conversion rules (LinkedIn), pixels (OpenAI Ads, Reddit) or ad accounts (Pinterest) accessible to the connected ads account. Save the returned &#x60;id&#x60; as a destination with &#x60;POST /v1/events/forwarding-rules&#x60; (or pass it in &#x60;destinations&#x60; on &#x60;POST /v1/events&#x60;).  For Google and LinkedIn, each destination&#39;s &#x60;type&#x60; reflects the conversion type (PURCHASE, LEAD, SIGN_UP, etc.), and the event type is locked to the destination. For Meta, OpenAI Ads and Reddit, &#x60;type&#x60; is absent: pixels accept any event name per request.  For Reddit, the pixels of every ad account the connection reaches (only the scoped ones when the connection has an ad-account scope), each with the &#x60;adAccountId&#x60; that owns it. Reddit pixels are created in Reddit Ads Manager, not through Zernio.  For LinkedIn, destinations are returned across every sponsored ad account the connected token can access; the &#x60;adAccountId&#x60; field on each destination identifies the parent ad account and is required for subsequent CRUD calls (update, delete, associations, metrics). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | SocialAccount ID (metaads, googleads, linkedinads, tiktokads, openaiads, pinterestads, or redditads).
        try {
            ApiResponse<ListAdConversionDestinations200Response> response = apiInstance.listAdConversionDestinationsWithHttpInfo(accountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listAdConversionDestinations");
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
| **accountId** | **String**| SocialAccount ID (metaads, googleads, linkedinads, tiktokads, openaiads, pinterestads, or redditads). | |

### Return type

ApiResponse<[**ListAdConversionDestinations200Response**](ListAdConversionDestinations200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Destinations listed |  -  |
| **400** | Account&#39;s platform is not supported by the Conversions API. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans), OR (for LinkedIn) the connected account lacks the &#x60;rw_conversions&#x60; scope and must be reconnected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## listAdConversionGoals

> ListAdConversionGoals200Response listAdConversionGoals(accountId, adAccountId, customerId)

List account conversion goals

Lists a Google Ads account&#39;s default conversion goals, which ones are used for bidding, and the conversion actions in each.  These are Google Ads account-default conversion goals (CustomerConversionGoal), one per category and origin. Each goal carries:  - &#x60;biddable&#x60;: whether the goal is used for bidding and reported in the Conversions column. - The conversion actions that belong to it, each flagged &#x60;primaryForGoal&#x60; (primary) or not (secondary).  ### Caching  Reads are cached for 10 minutes. When the shared Google quota is exhausted, the last successful result is served with &#x60;stale: true&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (Google Ads)
        String adAccountId = "adAccountId_example"; // String | Google customer id. Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId
        try {
            ListAdConversionGoals200Response result = apiInstance.listAdConversionGoals(accountId, adAccountId, customerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listAdConversionGoals");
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
| **accountId** | **String**| Zernio SocialAccount id (Google Ads) | |
| **adAccountId** | **String**| Google customer id. Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId | [optional] |

### Return type

[**ListAdConversionGoals200Response**](ListAdConversionGoals200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Account conversion goals |  -  |
| **400** | Invalid request |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only available on Google Ads accounts |  -  |

## listAdConversionGoalsWithHttpInfo

> ApiResponse<ListAdConversionGoals200Response> listAdConversionGoals listAdConversionGoalsWithHttpInfo(accountId, adAccountId, customerId)

List account conversion goals

Lists a Google Ads account&#39;s default conversion goals, which ones are used for bidding, and the conversion actions in each.  These are Google Ads account-default conversion goals (CustomerConversionGoal), one per category and origin. Each goal carries:  - &#x60;biddable&#x60;: whether the goal is used for bidding and reported in the Conversions column. - The conversion actions that belong to it, each flagged &#x60;primaryForGoal&#x60; (primary) or not (secondary).  ### Caching  Reads are cached for 10 minutes. When the shared Google quota is exhausted, the last successful result is served with &#x60;stale: true&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (Google Ads)
        String adAccountId = "adAccountId_example"; // String | Google customer id. Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId
        try {
            ApiResponse<ListAdConversionGoals200Response> response = apiInstance.listAdConversionGoalsWithHttpInfo(accountId, adAccountId, customerId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listAdConversionGoals");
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
| **accountId** | **String**| Zernio SocialAccount id (Google Ads) | |
| **adAccountId** | **String**| Google customer id. Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId | [optional] |

### Return type

ApiResponse<[**ListAdConversionGoals200Response**](ListAdConversionGoals200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Account conversion goals |  -  |
| **400** | Invalid request |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only available on Google Ads accounts |  -  |


## listAdCustomConversions

> ListAdCustomConversions200Response listAdCustomConversions(accountId, adAccountId)

List custom conversions

Lists a Meta ad account&#39;s custom conversions, including archived ones.  The ad account&#39;s Meta custom conversions, including archived ones (&#x60;isArchived&#x60;). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | Meta ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        try {
            ListAdCustomConversions200Response result = apiInstance.listAdCustomConversions(accountId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listAdCustomConversions");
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
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listAdCustomConversionsWithHttpInfo

> ApiResponse<ListAdCustomConversions200Response> listAdCustomConversions listAdCustomConversionsWithHttpInfo(accountId, adAccountId)

List custom conversions

Lists a Meta ad account&#39;s custom conversions, including archived ones.  The ad account&#39;s Meta custom conversions, including archived ones (&#x60;isArchived&#x60;). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | Meta ads SocialAccount id.
        String adAccountId = "adAccountId_example"; // String | Meta ad account id (act_<n>).
        try {
            ApiResponse<ListAdCustomConversions200Response> response = apiInstance.listAdCustomConversionsWithHttpInfo(accountId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listAdCustomConversions");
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
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## listConversionActions

> ListConversionActions200Response listConversionActions(accountId, adAccountId, customerId, type)

List conversion actions

Lists the conversion actions in a Google Ads account, with the website tag snippets to install where available.  Lists Google Ads conversion actions on the resolved customer, all types by default. Each action&#39;s &#x60;tagSnippets&#x60; (global site tag + event snippet) is included when Google has them for that action&#39;s type, e.g. &#x60;WEBPAGE&#x60;. Google-only; other platforms return &#x60;501&#x60;.  Ads access is included on usage-based plans; legacy plans need the Ads add-on.  &#x60;adAccountId&#x60; (alias &#x60;customerId&#x60;) is optional: when omitted, it is resolved from the connection&#39;s accessible Google Ads customers, and the call fails with &#x60;400&#x60; when more than one is accessible (pass &#x60;adAccountId&#x60; to disambiguate).  The list itself is cached for the quota window (1 hour fresh, up to 7 days last-good; the cache key does not vary on &#x60;type&#x60;). The response carries &#x60;cachedAt&#x60; and &#x60;stale&#x60;, set when a quota-exhausted call falls back to the last-good copy instead of a live read. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | SocialAccount _id (must be a googleads account).
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Resolved automatically when the connection has exactly one accessible customer.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        String type = "type_example"; // String | Filter by Google's ConversionActionType enum (e.g. WEBPAGE, UPLOAD_CLICKS).
        try {
            ListConversionActions200Response result = apiInstance.listConversionActions(accountId, adAccountId, customerId, type);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listConversionActions");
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
| **accountId** | **String**| SocialAccount _id (must be a googleads account). | |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Resolved automatically when the connection has exactly one accessible customer. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |
| **type** | **String**| Filter by Google&#39;s ConversionActionType enum (e.g. WEBPAGE, UPLOAD_CLICKS). | [optional] |

### Return type

[**ListConversionActions200Response**](ListConversionActions200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | The resolved customer and its conversion actions. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans).  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted Google Ads customer is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add it to the selection (GET /v1/connect/googleads/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | Google Ads only. Two cases:  - &#x60;ads_connection_required&#x60;: no Google Ads customer account is left on this connection after its ad-account selection. Reconnect via GET /v1/connect/googleads/ads with a Google user that can reach the ad account, or select one of its ad accounts. - &#x60;invalid_resource_state&#x60;: the connection reaches only a Google Ads manager account with no client accounts yet. Create one with POST /v1/ads/accounts or under the manager in Google Ads, then retry.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Conversion actions are only available for Google Ads (the account&#39;s platform is not &#x60;googleads&#x60;). |  -  |

## listConversionActionsWithHttpInfo

> ApiResponse<ListConversionActions200Response> listConversionActions listConversionActionsWithHttpInfo(accountId, adAccountId, customerId, type)

List conversion actions

Lists the conversion actions in a Google Ads account, with the website tag snippets to install where available.  Lists Google Ads conversion actions on the resolved customer, all types by default. Each action&#39;s &#x60;tagSnippets&#x60; (global site tag + event snippet) is included when Google has them for that action&#39;s type, e.g. &#x60;WEBPAGE&#x60;. Google-only; other platforms return &#x60;501&#x60;.  Ads access is included on usage-based plans; legacy plans need the Ads add-on.  &#x60;adAccountId&#x60; (alias &#x60;customerId&#x60;) is optional: when omitted, it is resolved from the connection&#39;s accessible Google Ads customers, and the call fails with &#x60;400&#x60; when more than one is accessible (pass &#x60;adAccountId&#x60; to disambiguate).  The list itself is cached for the quota window (1 hour fresh, up to 7 days last-good; the cache key does not vary on &#x60;type&#x60;). The response carries &#x60;cachedAt&#x60; and &#x60;stale&#x60;, set when a quota-exhausted call falls back to the last-good copy instead of a live read. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | SocialAccount _id (must be a googleads account).
        String adAccountId = "adAccountId_example"; // String | Platform ad account ID (Google customer ID, digits only). Resolved automatically when the connection has exactly one accessible customer.
        String customerId = "customerId_example"; // String | Alias of adAccountId, kept for existing callers
        String type = "type_example"; // String | Filter by Google's ConversionActionType enum (e.g. WEBPAGE, UPLOAD_CLICKS).
        try {
            ApiResponse<ListConversionActions200Response> response = apiInstance.listConversionActionsWithHttpInfo(accountId, adAccountId, customerId, type);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listConversionActions");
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
| **accountId** | **String**| SocialAccount _id (must be a googleads account). | |
| **adAccountId** | **String**| Platform ad account ID (Google customer ID, digits only). Resolved automatically when the connection has exactly one accessible customer. | [optional] |
| **customerId** | **String**| Alias of adAccountId, kept for existing callers | [optional] |
| **type** | **String**| Filter by Google&#39;s ConversionActionType enum (e.g. WEBPAGE, UPLOAD_CLICKS). | [optional] |

### Return type

ApiResponse<[**ListConversionActions200Response**](ListConversionActions200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | The resolved customer and its conversion actions. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans).  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted Google Ads customer is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add it to the selection (GET /v1/connect/googleads/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | Google Ads only. Two cases:  - &#x60;ads_connection_required&#x60;: no Google Ads customer account is left on this connection after its ad-account selection. Reconnect via GET /v1/connect/googleads/ads with a Google user that can reach the ad account, or select one of its ad accounts. - &#x60;invalid_resource_state&#x60;: the connection reaches only a Google Ads manager account with no client accounts yet. Create one with POST /v1/ads/accounts or under the manager in Google Ads, then retry.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Conversion actions are only available for Google Ads (the account&#39;s platform is not &#x60;googleads&#x60;). |  -  |


## listConversionAssociations

> ListAdConversionAssociations200Response listConversionAssociations(accountId, destinationId, adAccountId)

List associated campaigns

The first path of &#x60;GET /v1/ads/conversions/destinations/{destinationId}/associations&#x60; (&#x60;listAdConversionAssociations&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        try {
            ListAdConversionAssociations200Response result = apiInstance.listConversionAssociations(accountId, destinationId, adAccountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listConversionAssociations");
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
| **destinationId** | **String**|  | |
| **adAccountId** | **String**|  | |

### Return type

[**ListAdConversionAssociations200Response**](ListAdConversionAssociations200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Associations listed |  -  |
| **400** | Validation error. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support associations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## listConversionAssociationsWithHttpInfo

> ApiResponse<ListAdConversionAssociations200Response> listConversionAssociations listConversionAssociationsWithHttpInfo(accountId, destinationId, adAccountId)

List associated campaigns

The first path of &#x60;GET /v1/ads/conversions/destinations/{destinationId}/associations&#x60; (&#x60;listAdConversionAssociations&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        try {
            ApiResponse<ListAdConversionAssociations200Response> response = apiInstance.listConversionAssociationsWithHttpInfo(accountId, destinationId, adAccountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listConversionAssociations");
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
| **destinationId** | **String**|  | |
| **adAccountId** | **String**|  | |

### Return type

ApiResponse<[**ListAdConversionAssociations200Response**](ListAdConversionAssociations200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Associations listed |  -  |
| **400** | Validation error. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support associations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## listConversionDestinations

> ListAdConversionDestinations200Response listConversionDestinations(accountId)

List conversion destinations

The first path of &#x60;GET /v1/ads/conversions/destinations&#x60; (&#x60;listAdConversionDestinations&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | SocialAccount ID (metaads, googleads, linkedinads, tiktokads, openaiads, pinterestads, or redditads).
        try {
            ListAdConversionDestinations200Response result = apiInstance.listConversionDestinations(accountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listConversionDestinations");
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
| **accountId** | **String**| SocialAccount ID (metaads, googleads, linkedinads, tiktokads, openaiads, pinterestads, or redditads). | |

### Return type

[**ListAdConversionDestinations200Response**](ListAdConversionDestinations200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Destinations listed |  -  |
| **400** | Account&#39;s platform is not supported by the Conversions API. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans), OR (for LinkedIn) the connected account lacks the &#x60;rw_conversions&#x60; scope and must be reconnected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## listConversionDestinationsWithHttpInfo

> ApiResponse<ListAdConversionDestinations200Response> listConversionDestinations listConversionDestinationsWithHttpInfo(accountId)

List conversion destinations

The first path of &#x60;GET /v1/ads/conversions/destinations&#x60; (&#x60;listAdConversionDestinations&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | SocialAccount ID (metaads, googleads, linkedinads, tiktokads, openaiads, pinterestads, or redditads).
        try {
            ApiResponse<ListAdConversionDestinations200Response> response = apiInstance.listConversionDestinationsWithHttpInfo(accountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listConversionDestinations");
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
| **accountId** | **String**| SocialAccount ID (metaads, googleads, linkedinads, tiktokads, openaiads, pinterestads, or redditads). | |

### Return type

ApiResponse<[**ListAdConversionDestinations200Response**](ListAdConversionDestinations200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Destinations listed |  -  |
| **400** | Account&#39;s platform is not supported by the Conversions API. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (Ads add-on on legacy plans, included on usage-based plans), OR (for LinkedIn) the connected account lacks the &#x60;rw_conversions&#x60; scope and must be reconnected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## listCustomConversionGoals

> ListCustomConversionGoals200Response listCustomConversionGoals(accountId, adAccountId, customerId)

List custom conversion goals

Lists the custom conversion goals in a Google Ads account, each a named set of conversion actions a campaign can bid on.  Google Ads custom conversion goals (a named set of conversion actions a campaign can bid on). Removed goals are excluded. Cached like the other Google reads. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (Google Ads)
        String adAccountId = "adAccountId_example"; // String | Google customer id. Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId
        try {
            ListCustomConversionGoals200Response result = apiInstance.listCustomConversionGoals(accountId, adAccountId, customerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listCustomConversionGoals");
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
| **accountId** | **String**| Zernio SocialAccount id (Google Ads) | |
| **adAccountId** | **String**| Google customer id. Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId | [optional] |

### Return type

[**ListCustomConversionGoals200Response**](ListCustomConversionGoals200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Custom conversion goals |  -  |
| **400** | Invalid request |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only available on Google Ads accounts |  -  |

## listCustomConversionGoalsWithHttpInfo

> ApiResponse<ListCustomConversionGoals200Response> listCustomConversionGoals listCustomConversionGoalsWithHttpInfo(accountId, adAccountId, customerId)

List custom conversion goals

Lists the custom conversion goals in a Google Ads account, each a named set of conversion actions a campaign can bid on.  Google Ads custom conversion goals (a named set of conversion actions a campaign can bid on). Removed goals are excluded. Cached like the other Google reads. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (Google Ads)
        String adAccountId = "adAccountId_example"; // String | Google customer id. Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId
        try {
            ApiResponse<ListCustomConversionGoals200Response> response = apiInstance.listCustomConversionGoalsWithHttpInfo(accountId, adAccountId, customerId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listCustomConversionGoals");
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
| **accountId** | **String**| Zernio SocialAccount id (Google Ads) | |
| **adAccountId** | **String**| Google customer id. Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId | [optional] |

### Return type

ApiResponse<[**ListCustomConversionGoals200Response**](ListCustomConversionGoals200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Custom conversion goals |  -  |
| **400** | Invalid request |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only available on Google Ads accounts |  -  |


## listEventDestinations

> ListEventDestinations200Response listEventDestinations(profileId)

List event destinations

The first name of &#x60;GET /v1/events/forwarding-rules&#x60;, which lists the same rules. It keeps working and answers under &#x60;destinations&#x60;.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | 
        try {
            ListEventDestinations200Response result = apiInstance.listEventDestinations(profileId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listEventDestinations");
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
| **profileId** | **String**|  | [optional] |

### Return type

[**ListEventDestinations200Response**](ListEventDestinations200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Event destinations. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listEventDestinationsWithHttpInfo

> ApiResponse<ListEventDestinations200Response> listEventDestinations listEventDestinationsWithHttpInfo(profileId)

List event destinations

The first name of &#x60;GET /v1/events/forwarding-rules&#x60;, which lists the same rules. It keeps working and answers under &#x60;destinations&#x60;.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | 
        try {
            ApiResponse<ListEventDestinations200Response> response = apiInstance.listEventDestinationsWithHttpInfo(profileId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listEventDestinations");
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
| **profileId** | **String**|  | [optional] |

### Return type

ApiResponse<[**ListEventDestinations200Response**](ListEventDestinations200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Event destinations. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## listEventNames

> ListEventNames200Response listEventNames(profileId)

List stored event names

The event names stored for a profile in the last 30 days, with how many events carry each, most used first. It includes custom names, such as a site&#39;s own events, so you can filter &#x60;GET /v1/events&#x60; by &#x60;eventName&#x60;.  Without &#x60;profileId&#x60; it covers every profile you can access. Retracted events are left out.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | The profile to read. Omit to cover every profile you can access.
        try {
            ListEventNames200Response result = apiInstance.listEventNames(profileId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listEventNames");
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
| **profileId** | **String**| The profile to read. Omit to cover every profile you can access. | [optional] |

### Return type

[**ListEventNames200Response**](ListEventNames200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The event names, up to 200. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listEventNamesWithHttpInfo

> ApiResponse<ListEventNames200Response> listEventNames listEventNamesWithHttpInfo(profileId)

List stored event names

The event names stored for a profile in the last 30 days, with how many events carry each, most used first. It includes custom names, such as a site&#39;s own events, so you can filter &#x60;GET /v1/events&#x60; by &#x60;eventName&#x60;.  Without &#x60;profileId&#x60; it covers every profile you can access. Retracted events are left out.  Ads access is included on usage-based plans; legacy plans need the Ads add-on. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | The profile to read. Omit to cover every profile you can access.
        try {
            ApiResponse<ListEventNames200Response> response = apiInstance.listEventNamesWithHttpInfo(profileId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listEventNames");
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
| **profileId** | **String**| The profile to read. Omit to cover every profile you can access. | [optional] |

### Return type

ApiResponse<[**ListEventNames200Response**](ListEventNames200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The event names, up to 200. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## listEvents

> ListEvents200Response listEvents(profileId, limit, from, to, eventName, source, platform, deliveryStatus, fromAd, campaignId, cursor)

List stored events

Lists the conversion events stored by &#x60;POST /v1/events&#x60;, newest first: for one profile, or for every profile you can access when &#x60;profileId&#x60; is omitted.  Personal data is never returned: &#x60;hasEmail&#x60;, &#x60;hasPhone&#x60; and &#x60;hasExternalId&#x60; only say whether the event carried that identifier. Events sent with &#x60;testCode&#x60; are not stored, so they never appear here.  Paginate with &#x60;cursor&#x60;: pass the &#x60;nextCursor&#x60; of the previous page until it comes back &#x60;null&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | The profile to list. Omit to cover every profile you can access.
        Integer limit = 50; // Integer | 
        OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Only events at or after this time (ISO 8601, on the event time).
        OffsetDateTime to = OffsetDateTime.now(); // OffsetDateTime | Only events before this time (ISO 8601, on the event time).
        String eventName = "eventName_example"; // String | Only events with this name, such as `Purchase`.
        String source = "api"; // String | Only events from this source, such as `stripe` for the payments of a connected Stripe account.
        String platform = "platform_example"; // String | Only events sent to this ad platform, such as `metaads` or `googleads`.
        String deliveryStatus = "sent"; // String | Only events whose latest send to a destination (of `platform`, when given) was accepted (`sent`) or was not (`failed`: failed or still retrying).
        Boolean fromAd = true; // Boolean | `true`: only events carrying an ad click or a campaign (a gclid, gbraid or wbraid, a `zrn`, or a matched campaign). `false`: only the others.
        String campaignId = "campaignId_example"; // String | Only events of this ad platform campaign id: matched to it, or behind a Google click of it.
        String cursor = "cursor_example"; // String | `nextCursor` from the previous page.
        try {
            ListEvents200Response result = apiInstance.listEvents(profileId, limit, from, to, eventName, source, platform, deliveryStatus, fromAd, campaignId, cursor);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listEvents");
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
| **profileId** | **String**| The profile to list. Omit to cover every profile you can access. | [optional] |
| **limit** | **Integer**|  | [optional] [default to 50] |
| **from** | **OffsetDateTime**| Only events at or after this time (ISO 8601, on the event time). | [optional] |
| **to** | **OffsetDateTime**| Only events before this time (ISO 8601, on the event time). | [optional] |
| **eventName** | **String**| Only events with this name, such as &#x60;Purchase&#x60;. | [optional] |
| **source** | **String**| Only events from this source, such as &#x60;stripe&#x60; for the payments of a connected Stripe account. | [optional] [enum: api, relay, hubspot, meta_leads, google_leads, linkedin_leads, tiktok_leads, shopify, woocommerce, stripe, paddle, whop, chargebee, web, salesforce, gohighlevel, postback, form_leads, agentic_order, agent_conversation] |
| **platform** | **String**| Only events sent to this ad platform, such as &#x60;metaads&#x60; or &#x60;googleads&#x60;. | [optional] |
| **deliveryStatus** | **String**| Only events whose latest send to a destination (of &#x60;platform&#x60;, when given) was accepted (&#x60;sent&#x60;) or was not (&#x60;failed&#x60;: failed or still retrying). | [optional] [enum: sent, failed] |
| **fromAd** | **Boolean**| &#x60;true&#x60;: only events carrying an ad click or a campaign (a gclid, gbraid or wbraid, a &#x60;zrn&#x60;, or a matched campaign). &#x60;false&#x60;: only the others. | [optional] |
| **campaignId** | **String**| Only events of this ad platform campaign id: matched to it, or behind a Google click of it. | [optional] |
| **cursor** | **String**| &#x60;nextCursor&#x60; from the previous page. | [optional] |

### Return type

[**ListEvents200Response**](ListEvents200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A page of stored events. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listEventsWithHttpInfo

> ApiResponse<ListEvents200Response> listEvents listEventsWithHttpInfo(profileId, limit, from, to, eventName, source, platform, deliveryStatus, fromAd, campaignId, cursor)

List stored events

Lists the conversion events stored by &#x60;POST /v1/events&#x60;, newest first: for one profile, or for every profile you can access when &#x60;profileId&#x60; is omitted.  Personal data is never returned: &#x60;hasEmail&#x60;, &#x60;hasPhone&#x60; and &#x60;hasExternalId&#x60; only say whether the event carried that identifier. Events sent with &#x60;testCode&#x60; are not stored, so they never appear here.  Paginate with &#x60;cursor&#x60;: pass the &#x60;nextCursor&#x60; of the previous page until it comes back &#x60;null&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | The profile to list. Omit to cover every profile you can access.
        Integer limit = 50; // Integer | 
        OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Only events at or after this time (ISO 8601, on the event time).
        OffsetDateTime to = OffsetDateTime.now(); // OffsetDateTime | Only events before this time (ISO 8601, on the event time).
        String eventName = "eventName_example"; // String | Only events with this name, such as `Purchase`.
        String source = "api"; // String | Only events from this source, such as `stripe` for the payments of a connected Stripe account.
        String platform = "platform_example"; // String | Only events sent to this ad platform, such as `metaads` or `googleads`.
        String deliveryStatus = "sent"; // String | Only events whose latest send to a destination (of `platform`, when given) was accepted (`sent`) or was not (`failed`: failed or still retrying).
        Boolean fromAd = true; // Boolean | `true`: only events carrying an ad click or a campaign (a gclid, gbraid or wbraid, a `zrn`, or a matched campaign). `false`: only the others.
        String campaignId = "campaignId_example"; // String | Only events of this ad platform campaign id: matched to it, or behind a Google click of it.
        String cursor = "cursor_example"; // String | `nextCursor` from the previous page.
        try {
            ApiResponse<ListEvents200Response> response = apiInstance.listEventsWithHttpInfo(profileId, limit, from, to, eventName, source, platform, deliveryStatus, fromAd, campaignId, cursor);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listEvents");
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
| **profileId** | **String**| The profile to list. Omit to cover every profile you can access. | [optional] |
| **limit** | **Integer**|  | [optional] [default to 50] |
| **from** | **OffsetDateTime**| Only events at or after this time (ISO 8601, on the event time). | [optional] |
| **to** | **OffsetDateTime**| Only events before this time (ISO 8601, on the event time). | [optional] |
| **eventName** | **String**| Only events with this name, such as &#x60;Purchase&#x60;. | [optional] |
| **source** | **String**| Only events from this source, such as &#x60;stripe&#x60; for the payments of a connected Stripe account. | [optional] [enum: api, relay, hubspot, meta_leads, google_leads, linkedin_leads, tiktok_leads, shopify, woocommerce, stripe, paddle, whop, chargebee, web, salesforce, gohighlevel, postback, form_leads, agentic_order, agent_conversation] |
| **platform** | **String**| Only events sent to this ad platform, such as &#x60;metaads&#x60; or &#x60;googleads&#x60;. | [optional] |
| **deliveryStatus** | **String**| Only events whose latest send to a destination (of &#x60;platform&#x60;, when given) was accepted (&#x60;sent&#x60;) or was not (&#x60;failed&#x60;: failed or still retrying). | [optional] [enum: sent, failed] |
| **fromAd** | **Boolean**| &#x60;true&#x60;: only events carrying an ad click or a campaign (a gclid, gbraid or wbraid, a &#x60;zrn&#x60;, or a matched campaign). &#x60;false&#x60;: only the others. | [optional] |
| **campaignId** | **String**| Only events of this ad platform campaign id: matched to it, or behind a Google click of it. | [optional] |
| **cursor** | **String**| &#x60;nextCursor&#x60; from the previous page. | [optional] |

### Return type

ApiResponse<[**ListEvents200Response**](ListEvents200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A page of stored events. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## listForwardingRules

> ListForwardingRules200Response listForwardingRules(profileId)

List forwarding rules

Lists the forwarding rules of one profile, or of every profile you can access. A rule sends a profile&#39;s events to one ad platform destination.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | 
        try {
            ListForwardingRules200Response result = apiInstance.listForwardingRules(profileId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listForwardingRules");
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
| **profileId** | **String**|  | [optional] |

### Return type

[**ListForwardingRules200Response**](ListForwardingRules200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Forwarding rules. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listForwardingRulesWithHttpInfo

> ApiResponse<ListForwardingRules200Response> listForwardingRules listForwardingRulesWithHttpInfo(profileId)

List forwarding rules

Lists the forwarding rules of one profile, or of every profile you can access. A rule sends a profile&#39;s events to one ad platform destination.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | 
        try {
            ApiResponse<ListForwardingRules200Response> response = apiInstance.listForwardingRulesWithHttpInfo(profileId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listForwardingRules");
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
| **profileId** | **String**|  | [optional] |

### Return type

ApiResponse<[**ListForwardingRules200Response**](ListForwardingRules200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Forwarding rules. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## listTagManagerContainers

> ListTagManagerContainers200Response listTagManagerContainers(profileId, accountId)

List Google Tag Manager containers

The web containers a Google Tag Manager connection on the profile can edit, to choose where a site&#39;s tag goes (&#x60;tagManagerContainer&#x60; on &#x60;POST /v1/tracking-sites&#x60; or &#x60;POST /v1/tracking-sites/{siteId}/tag-manager&#x60;).

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | 
        String accountId = "accountId_example"; // String | A Google Tag Manager account connected to the profile.
        try {
            ListTagManagerContainers200Response result = apiInstance.listTagManagerContainers(profileId, accountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listTagManagerContainers");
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
| **profileId** | **String**|  | |
| **accountId** | **String**| A Google Tag Manager account connected to the profile. | |

### Return type

[**ListTagManagerContainers200Response**](ListTagManagerContainers200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The containers. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No such profile in your workspace (code &#x60;profile_not_found&#x60;), or no Google Tag Manager connection with this id on it (code &#x60;account_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listTagManagerContainersWithHttpInfo

> ApiResponse<ListTagManagerContainers200Response> listTagManagerContainers listTagManagerContainersWithHttpInfo(profileId, accountId)

List Google Tag Manager containers

The web containers a Google Tag Manager connection on the profile can edit, to choose where a site&#39;s tag goes (&#x60;tagManagerContainer&#x60; on &#x60;POST /v1/tracking-sites&#x60; or &#x60;POST /v1/tracking-sites/{siteId}/tag-manager&#x60;).

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | 
        String accountId = "accountId_example"; // String | A Google Tag Manager account connected to the profile.
        try {
            ApiResponse<ListTagManagerContainers200Response> response = apiInstance.listTagManagerContainersWithHttpInfo(profileId, accountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listTagManagerContainers");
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
| **profileId** | **String**|  | |
| **accountId** | **String**| A Google Tag Manager account connected to the profile. | |

### Return type

ApiResponse<[**ListTagManagerContainers200Response**](ListTagManagerContainers200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The containers. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No such profile in your workspace (code &#x60;profile_not_found&#x60;), or no Google Tag Manager connection with this id on it (code &#x60;account_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## listTrackingSiteAdAccounts

> ListTrackingSiteAdAccounts200Response listTrackingSiteAdAccounts(profileId)

List a profile&#39;s ad accounts that can receive conversions

Every ad account on the profile&#39;s connected ad platforms that can receive conversions, with the destinations (pixels, conversion actions, event sets) it can send to and the forwarding rules that already link it.  Link one with &#x60;POST /v1/tracking-sites/ad-accounts/link&#x60;. An account whose destinations could not be read carries &#x60;error&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | 
        try {
            ListTrackingSiteAdAccounts200Response result = apiInstance.listTrackingSiteAdAccounts(profileId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listTrackingSiteAdAccounts");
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
| **profileId** | **String**|  | |

### Return type

[**ListTrackingSiteAdAccounts200Response**](ListTrackingSiteAdAccounts200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The ad accounts. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No profile with this id in your workspace (code &#x60;profile_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listTrackingSiteAdAccountsWithHttpInfo

> ApiResponse<ListTrackingSiteAdAccounts200Response> listTrackingSiteAdAccounts listTrackingSiteAdAccountsWithHttpInfo(profileId)

List a profile&#39;s ad accounts that can receive conversions

Every ad account on the profile&#39;s connected ad platforms that can receive conversions, with the destinations (pixels, conversion actions, event sets) it can send to and the forwarding rules that already link it.  Link one with &#x60;POST /v1/tracking-sites/ad-accounts/link&#x60;. An account whose destinations could not be read carries &#x60;error&#x60;. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | 
        try {
            ApiResponse<ListTrackingSiteAdAccounts200Response> response = apiInstance.listTrackingSiteAdAccountsWithHttpInfo(profileId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listTrackingSiteAdAccounts");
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
| **profileId** | **String**|  | |

### Return type

ApiResponse<[**ListTrackingSiteAdAccounts200Response**](ListTrackingSiteAdAccounts200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The ad accounts. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No profile with this id in your workspace (code &#x60;profile_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## listTrackingSiteAdClicks

> ListTrackingSiteAdClicks200Response listTrackingSiteAdClicks(siteId)

List a tracking site&#39;s ad clicks by platform

Landings on the site from ad clicks in the last 7 days, by the platform the click id names (an ad platform such as &#x60;google&#x60; or &#x60;meta&#x60;, or an affiliate network such as &#x60;impact&#x60;), most first.  A landing whose URL carries click ids of two platforms counts for both. The call scans the week&#39;s page views: read it when you show a site, not in a poll. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            ListTrackingSiteAdClicks200Response result = apiInstance.listTrackingSiteAdClicks(siteId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listTrackingSiteAdClicks");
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
| **siteId** | **String**|  | |

### Return type

[**ListTrackingSiteAdClicks200Response**](ListTrackingSiteAdClicks200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Landings by platform. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listTrackingSiteAdClicksWithHttpInfo

> ApiResponse<ListTrackingSiteAdClicks200Response> listTrackingSiteAdClicks listTrackingSiteAdClicksWithHttpInfo(siteId)

List a tracking site&#39;s ad clicks by platform

Landings on the site from ad clicks in the last 7 days, by the platform the click id names (an ad platform such as &#x60;google&#x60; or &#x60;meta&#x60;, or an affiliate network such as &#x60;impact&#x60;), most first.  A landing whose URL carries click ids of two platforms counts for both. The call scans the week&#39;s page views: read it when you show a site, not in a poll. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            ApiResponse<ListTrackingSiteAdClicks200Response> response = apiInstance.listTrackingSiteAdClicksWithHttpInfo(siteId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listTrackingSiteAdClicks");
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
| **siteId** | **String**|  | |

### Return type

ApiResponse<[**ListTrackingSiteAdClicks200Response**](ListTrackingSiteAdClicks200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Landings by platform. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## listTrackingSiteRecentHits

> ListTrackingSiteRecentHits200Response listTrackingSiteRecentHits(siteId)

List a tracking site&#39;s latest hits

The latest 50 hits the site sent in the last 30 minutes, newest first: a live view to confirm the tag works and which events and pixels fire.  It never returns the visitor, the URL&#39;s query, the IP address or the user agent. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            ListTrackingSiteRecentHits200Response result = apiInstance.listTrackingSiteRecentHits(siteId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listTrackingSiteRecentHits");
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
| **siteId** | **String**|  | |

### Return type

[**ListTrackingSiteRecentHits200Response**](ListTrackingSiteRecentHits200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The hits. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listTrackingSiteRecentHitsWithHttpInfo

> ApiResponse<ListTrackingSiteRecentHits200Response> listTrackingSiteRecentHits listTrackingSiteRecentHitsWithHttpInfo(siteId)

List a tracking site&#39;s latest hits

The latest 50 hits the site sent in the last 30 minutes, newest first: a live view to confirm the tag works and which events and pixels fire.  It never returns the visitor, the URL&#39;s query, the IP address or the user agent. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            ApiResponse<ListTrackingSiteRecentHits200Response> response = apiInstance.listTrackingSiteRecentHitsWithHttpInfo(siteId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listTrackingSiteRecentHits");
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
| **siteId** | **String**|  | |

### Return type

ApiResponse<[**ListTrackingSiteRecentHits200Response**](ListTrackingSiteRecentHits200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The hits. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## listTrackingSiteSeenEvents

> ListTrackingSiteSeenEvents200Response listTrackingSiteSeenEvents(siteId)

List unmapped events seen on a tracking site

Event names the site sent in the last 7 days that are not mapped to a conversion, such as dataLayer events a Tag Manager setup pushes: up to 100, most hits first, bots left out. Names already in the site&#39;s &#x60;customEvents&#x60; are left out.  Add one to &#x60;customEvents&#x60; with &#x60;PATCH /v1/tracking-sites/{siteId}&#x60; to record it, and with &#x60;conversion: true&#x60; to forward it. Only hits after that change count. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            ListTrackingSiteSeenEvents200Response result = apiInstance.listTrackingSiteSeenEvents(siteId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listTrackingSiteSeenEvents");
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
| **siteId** | **String**|  | |

### Return type

[**ListTrackingSiteSeenEvents200Response**](ListTrackingSiteSeenEvents200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The event names. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listTrackingSiteSeenEventsWithHttpInfo

> ApiResponse<ListTrackingSiteSeenEvents200Response> listTrackingSiteSeenEvents listTrackingSiteSeenEventsWithHttpInfo(siteId)

List unmapped events seen on a tracking site

Event names the site sent in the last 7 days that are not mapped to a conversion, such as dataLayer events a Tag Manager setup pushes: up to 100, most hits first, bots left out. Names already in the site&#39;s &#x60;customEvents&#x60; are left out.  Add one to &#x60;customEvents&#x60; with &#x60;PATCH /v1/tracking-sites/{siteId}&#x60; to record it, and with &#x60;conversion: true&#x60; to forward it. Only hits after that change count. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            ApiResponse<ListTrackingSiteSeenEvents200Response> response = apiInstance.listTrackingSiteSeenEventsWithHttpInfo(siteId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listTrackingSiteSeenEvents");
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
| **siteId** | **String**|  | |

### Return type

ApiResponse<[**ListTrackingSiteSeenEvents200Response**](ListTrackingSiteSeenEvents200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The event names. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## listTrackingSites

> ListTrackingSites200Response listTrackingSites(profileId, limit, cursor)

List tracking sites

The websites whose visits and conversions Zernio collects, newest first. Pass &#x60;profileId&#x60; to list one profile&#39;s sites.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | 
        Integer limit = 50; // Integer | 
        String cursor = "cursor_example"; // String | `pagination.nextCursor` from the previous page.
        try {
            ListTrackingSites200Response result = apiInstance.listTrackingSites(profileId, limit, cursor);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listTrackingSites");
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
| **profileId** | **String**|  | [optional] |
| **limit** | **Integer**|  | [optional] [default to 50] |
| **cursor** | **String**| &#x60;pagination.nextCursor&#x60; from the previous page. | [optional] |

### Return type

[**ListTrackingSites200Response**](ListTrackingSites200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | One page of sites. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## listTrackingSitesWithHttpInfo

> ApiResponse<ListTrackingSites200Response> listTrackingSites listTrackingSitesWithHttpInfo(profileId, limit, cursor)

List tracking sites

The websites whose visits and conversions Zernio collects, newest first. Pass &#x60;profileId&#x60; to list one profile&#39;s sites.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String profileId = "profileId_example"; // String | 
        Integer limit = 50; // Integer | 
        String cursor = "cursor_example"; // String | `pagination.nextCursor` from the previous page.
        try {
            ApiResponse<ListTrackingSites200Response> response = apiInstance.listTrackingSitesWithHttpInfo(profileId, limit, cursor);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#listTrackingSites");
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
| **profileId** | **String**|  | [optional] |
| **limit** | **Integer**|  | [optional] [default to 50] |
| **cursor** | **String**| &#x60;pagination.nextCursor&#x60; from the previous page. | [optional] |

### Return type

ApiResponse<[**ListTrackingSites200Response**](ListTrackingSites200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | One page of sites. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## removeAdConversionAssociations

> RemoveAdConversionAssociations200Response removeAdConversionAssociations(accountId, destinationId, adAccountId, campaignIds)

Remove associated campaigns

Unlinks campaigns from a LinkedIn conversion rule so they stop tracking it.  Pass &#x60;adAccountId&#x60; and &#x60;campaignIds&#x60; as query parameters (&#x60;campaignIds&#x60; is comma-separated).  The route also accepts a JSON body with the same fields, for clients that prefer DELETE-with-body. The documented surface is query-only because some SDK code generators (e.g. Python) collapse query + body parameters with the same name into a single kwarg. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | The connected ads account (SocialAccount ID).
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String campaignIds = "campaignIds_example"; // String | Comma-separated list of campaign IDs.
        try {
            RemoveAdConversionAssociations200Response result = apiInstance.removeAdConversionAssociations(accountId, destinationId, adAccountId, campaignIds);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#removeAdConversionAssociations");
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
| **accountId** | **String**| The connected ads account (SocialAccount ID). | |
| **destinationId** | **String**|  | |
| **adAccountId** | **String**|  | |
| **campaignIds** | **String**| Comma-separated list of campaign IDs. | |

### Return type

[**RemoveAdConversionAssociations200Response**](RemoveAdConversionAssociations200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Per-campaign batch result. Status is 200 even when some rows failed. Inspect &#x60;failed[]&#x60; for details.  |  -  |
| **400** | Validation error: missing &#x60;adAccountId&#x60; or &#x60;campaignIds&#x60;, campaignIds exceeds 100 entries per request, or &#x60;accountId&#x60; is not a valid id.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. One of:  - Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required. - Code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix &#x60;ad_account_not_selected&#x60;, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support associations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## removeAdConversionAssociationsWithHttpInfo

> ApiResponse<RemoveAdConversionAssociations200Response> removeAdConversionAssociations removeAdConversionAssociationsWithHttpInfo(accountId, destinationId, adAccountId, campaignIds)

Remove associated campaigns

Unlinks campaigns from a LinkedIn conversion rule so they stop tracking it.  Pass &#x60;adAccountId&#x60; and &#x60;campaignIds&#x60; as query parameters (&#x60;campaignIds&#x60; is comma-separated).  The route also accepts a JSON body with the same fields, for clients that prefer DELETE-with-body. The documented surface is query-only because some SDK code generators (e.g. Python) collapse query + body parameters with the same name into a single kwarg. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | The connected ads account (SocialAccount ID).
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String campaignIds = "campaignIds_example"; // String | Comma-separated list of campaign IDs.
        try {
            ApiResponse<RemoveAdConversionAssociations200Response> response = apiInstance.removeAdConversionAssociationsWithHttpInfo(accountId, destinationId, adAccountId, campaignIds);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#removeAdConversionAssociations");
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
| **accountId** | **String**| The connected ads account (SocialAccount ID). | |
| **destinationId** | **String**|  | |
| **adAccountId** | **String**|  | |
| **campaignIds** | **String**| Comma-separated list of campaign IDs. | |

### Return type

ApiResponse<[**RemoveAdConversionAssociations200Response**](RemoveAdConversionAssociations200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Per-campaign batch result. Status is 200 even when some rows failed. Inspect &#x60;failed[]&#x60; for details.  |  -  |
| **400** | Validation error: missing &#x60;adAccountId&#x60; or &#x60;campaignIds&#x60;, campaignIds exceeds 100 entries per request, or &#x60;accountId&#x60; is not a valid id.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. One of:  - Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required. - Code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix &#x60;ad_account_not_selected&#x60;, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support associations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## removeConversionAssociations

> RemoveAdConversionAssociations200Response removeConversionAssociations(accountId, destinationId, adAccountId, campaignIds)

Remove associated campaigns

The first path of &#x60;DELETE /v1/ads/conversions/destinations/{destinationId}/associations&#x60; (&#x60;removeAdConversionAssociations&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String campaignIds = "campaignIds_example"; // String | Comma-separated list of campaign IDs.
        try {
            RemoveAdConversionAssociations200Response result = apiInstance.removeConversionAssociations(accountId, destinationId, adAccountId, campaignIds);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#removeConversionAssociations");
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
| **destinationId** | **String**|  | |
| **adAccountId** | **String**|  | |
| **campaignIds** | **String**| Comma-separated list of campaign IDs. | |

### Return type

[**RemoveAdConversionAssociations200Response**](RemoveAdConversionAssociations200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Per-campaign batch result. Status is 200 even when some rows failed. Inspect &#x60;failed[]&#x60; for details.  |  -  |
| **400** | Validation error: missing &#x60;adAccountId&#x60; or &#x60;campaignIds&#x60;, campaignIds exceeds 100 entries per request, or &#x60;accountId&#x60; is not a valid id.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. One of:  - Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required. - Code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix &#x60;ad_account_not_selected&#x60;, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support associations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## removeConversionAssociationsWithHttpInfo

> ApiResponse<RemoveAdConversionAssociations200Response> removeConversionAssociations removeConversionAssociationsWithHttpInfo(accountId, destinationId, adAccountId, campaignIds)

Remove associated campaigns

The first path of &#x60;DELETE /v1/ads/conversions/destinations/{destinationId}/associations&#x60; (&#x60;removeAdConversionAssociations&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String destinationId = "destinationId_example"; // String | 
        String adAccountId = "adAccountId_example"; // String | 
        String campaignIds = "campaignIds_example"; // String | Comma-separated list of campaign IDs.
        try {
            ApiResponse<RemoveAdConversionAssociations200Response> response = apiInstance.removeConversionAssociationsWithHttpInfo(accountId, destinationId, adAccountId, campaignIds);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#removeConversionAssociations");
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
| **destinationId** | **String**|  | |
| **adAccountId** | **String**|  | |
| **campaignIds** | **String**| Comma-separated list of campaign IDs. | |

### Return type

ApiResponse<[**RemoveAdConversionAssociations200Response**](RemoveAdConversionAssociations200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Per-campaign batch result. Status is 200 even when some rows failed. Inspect &#x60;failed[]&#x60; for details.  |  -  |
| **400** | Validation error: missing &#x60;adAccountId&#x60; or &#x60;campaignIds&#x60;, campaignIds exceeds 100 entries per request, or &#x60;accountId&#x60; is not a valid id.  |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. One of:  - Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required. - Code &#x60;ad_account_not_selected&#x60;: the connection has selected ad accounts and the ad account this request targets is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  To fix &#x60;ad_account_not_selected&#x60;, add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection) or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support associations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## removeCustomConversionGoal

> RemoveCustomConversionGoal200Response removeCustomConversionGoal(goalId, accountId, stage, adAccountId, customerId)

Remove a custom conversion goal

Deletes a Google Ads custom conversion goal; switch any campaigns using it to another goal first.  Google refuses (400) while any campaign still uses it: switch those campaigns to another goal first. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String goalId = "goalId_example"; // String | Google custom conversion goal id
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (Google Ads)
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String adAccountId = "adAccountId_example"; // String | Google customer id. Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId
        try {
            RemoveCustomConversionGoal200Response result = apiInstance.removeCustomConversionGoal(goalId, accountId, stage, adAccountId, customerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#removeCustomConversionGoal");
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
| **goalId** | **String**| Google custom conversion goal id | |
| **accountId** | **String**| Zernio SocialAccount id (Google Ads) | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **adAccountId** | **String**| Google customer id. Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId | [optional] |

### Return type

[**RemoveCustomConversionGoal200Response**](RemoveCustomConversionGoal200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **200** | Custom goal removed |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | Goal not found on this customer, or account unavailable |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only available on Google Ads accounts |  -  |

## removeCustomConversionGoalWithHttpInfo

> ApiResponse<RemoveCustomConversionGoal200Response> removeCustomConversionGoal removeCustomConversionGoalWithHttpInfo(goalId, accountId, stage, adAccountId, customerId)

Remove a custom conversion goal

Deletes a Google Ads custom conversion goal; switch any campaigns using it to another goal first.  Google refuses (400) while any campaign still uses it: switch those campaigns to another goal first. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String goalId = "goalId_example"; // String | Google custom conversion goal id
        String accountId = "accountId_example"; // String | Zernio SocialAccount id (Google Ads)
        Boolean stage = true; // Boolean | Send true to store this write as a staged change instead of applying it. The response is `202` with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later.
        String adAccountId = "adAccountId_example"; // String | Google customer id. Required when the connection has multiple customers.
        String customerId = "customerId_example"; // String | Alias of adAccountId
        try {
            ApiResponse<RemoveCustomConversionGoal200Response> response = apiInstance.removeCustomConversionGoalWithHttpInfo(goalId, accountId, stage, adAccountId, customerId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#removeCustomConversionGoal");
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
| **goalId** | **String**| Google custom conversion goal id | |
| **accountId** | **String**| Zernio SocialAccount id (Google Ads) | |
| **stage** | **Boolean**| Send true to store this write as a staged change instead of applying it. The response is &#x60;202&#x60; with the change, and POST /v1/ads/changes/{changeId}/confirm applies it later. | [optional] |
| **adAccountId** | **String**| Google customer id. Required when the connection has multiple customers. | [optional] |
| **customerId** | **String**| Alias of adAccountId | [optional] |

### Return type

ApiResponse<[**RemoveCustomConversionGoal200Response**](RemoveCustomConversionGoal200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **200** | Custom goal removed |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | Goal not found on this customer, or account unavailable |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only available on Google Ads accounts |  -  |


## restateEvent

> RestateEvent200Response restateEvent(eventId, restateEventRequest)

Change a stored event&#39;s value

Changes the value of an event you already sent, for a partial refund or an upgrade. Send the corrected total, not a difference.  Zernio stores a new version of the event, so campaign results count the new value at once. It then passes the change to each destination the event reached: Google Ads restates the conversion, and platforms without a correction API report &#x60;not_supported&#x60; and keep their count. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String eventId = "eventId_example"; // String | The `eventId` the event was sent with.
        RestateEventRequest restateEventRequest = new RestateEventRequest(); // RestateEventRequest | 
        try {
            RestateEvent200Response result = apiInstance.restateEvent(eventId, restateEventRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#restateEvent");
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
| **eventId** | **String**| The &#x60;eventId&#x60; the event was sent with. | |
| **restateEventRequest** | [**RestateEventRequest**](RestateEventRequest.md)|  | |

### Return type

[**RestateEvent200Response**](RestateEvent200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The event was restated. Check each destination. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## restateEventWithHttpInfo

> ApiResponse<RestateEvent200Response> restateEvent restateEventWithHttpInfo(eventId, restateEventRequest)

Change a stored event&#39;s value

Changes the value of an event you already sent, for a partial refund or an upgrade. Send the corrected total, not a difference.  Zernio stores a new version of the event, so campaign results count the new value at once. It then passes the change to each destination the event reached: Google Ads restates the conversion, and platforms without a correction API report &#x60;not_supported&#x60; and keep their count. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String eventId = "eventId_example"; // String | The `eventId` the event was sent with.
        RestateEventRequest restateEventRequest = new RestateEventRequest(); // RestateEventRequest | 
        try {
            ApiResponse<RestateEvent200Response> response = apiInstance.restateEventWithHttpInfo(eventId, restateEventRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#restateEvent");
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
| **eventId** | **String**| The &#x60;eventId&#x60; the event was sent with. | |
| **restateEventRequest** | [**RestateEventRequest**](RestateEventRequest.md)|  | |

### Return type

ApiResponse<[**RestateEvent200Response**](RestateEvent200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The event was restated. Check each destination. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## retractEvent

> RetractEvent200Response retractEvent(eventId, profileId)

Retract a stored event

Retracts an event you already sent, for a refund, a cancelled order or a lost deal. It stops counting in campaign results and ad rules.  Each destination the event reached is told where the platform allows it: Google Ads retracts the conversion, and the other platforms report &#x60;not_supported&#x60; and keep their count. Sending the same &#x60;eventId&#x60; again stores it anew. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String eventId = "eventId_example"; // String | The `eventId` the event was sent with.
        String profileId = "profileId_example"; // String | Profile the event belongs to.
        try {
            RetractEvent200Response result = apiInstance.retractEvent(eventId, profileId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#retractEvent");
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
| **eventId** | **String**| The &#x60;eventId&#x60; the event was sent with. | |
| **profileId** | **String**| Profile the event belongs to. | |

### Return type

[**RetractEvent200Response**](RetractEvent200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The event was retracted. Check each destination. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## retractEventWithHttpInfo

> ApiResponse<RetractEvent200Response> retractEvent retractEventWithHttpInfo(eventId, profileId)

Retract a stored event

Retracts an event you already sent, for a refund, a cancelled order or a lost deal. It stops counting in campaign results and ad rules.  Each destination the event reached is told where the platform allows it: Google Ads retracts the conversion, and the other platforms report &#x60;not_supported&#x60; and keep their count. Sending the same &#x60;eventId&#x60; again stores it anew. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String eventId = "eventId_example"; // String | The `eventId` the event was sent with.
        String profileId = "profileId_example"; // String | Profile the event belongs to.
        try {
            ApiResponse<RetractEvent200Response> response = apiInstance.retractEventWithHttpInfo(eventId, profileId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#retractEvent");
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
| **eventId** | **String**| The &#x60;eventId&#x60; the event was sent with. | |
| **profileId** | **String**| Profile the event belongs to. | |

### Return type

ApiResponse<[**RetractEvent200Response**](RetractEvent200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The event was retracted. Check each destination. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## retryTrackingSiteInstall

> CreateTrackingSite201Response retryTrackingSiteInstall(siteId)

Retry a tracking site&#39;s tag install

Runs again the install of a store&#39;s or a Google Tag Manager container&#39;s tag when it failed, or when it has been pending for over 10 minutes without a result. A site whose install is fine or still running is returned as it is, so a repeated call is safe.  Sites whose line is pasted by hand have no install to retry (409). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            CreateTrackingSite201Response result = apiInstance.retryTrackingSiteInstall(siteId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#retryTrackingSiteInstall");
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
| **siteId** | **String**|  | |

### Return type

[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The site with its checks. The install runs in the background; read the site again for its result. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;), or its store connection is gone (code &#x60;account_not_found&#x60;). |  -  |
| **409** | The site&#39;s line is pasted by hand (code &#x60;invalid_resource_state&#x60;), or its store needs reconnecting (code &#x60;reconnect_required&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## retryTrackingSiteInstallWithHttpInfo

> ApiResponse<CreateTrackingSite201Response> retryTrackingSiteInstall retryTrackingSiteInstallWithHttpInfo(siteId)

Retry a tracking site&#39;s tag install

Runs again the install of a store&#39;s or a Google Tag Manager container&#39;s tag when it failed, or when it has been pending for over 10 minutes without a result. A site whose install is fine or still running is returned as it is, so a repeated call is safe.  Sites whose line is pasted by hand have no install to retry (409). 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        try {
            ApiResponse<CreateTrackingSite201Response> response = apiInstance.retryTrackingSiteInstallWithHttpInfo(siteId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#retryTrackingSiteInstall");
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
| **siteId** | **String**|  | |

### Return type

ApiResponse<[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The site with its checks. The install runs in the background; read the site again for its result. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;), or its store connection is gone (code &#x60;account_not_found&#x60;). |  -  |
| **409** | The site&#39;s line is pasted by hand (code &#x60;invalid_resource_state&#x60;), or its store needs reconnecting (code &#x60;reconnect_required&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## rotateTrackingSiteKey

> CreateTrackingSite201Response rotateTrackingSiteKey(siteId, idempotencyKey)

Rotate a tracking site&#39;s key

Issues a new &#x60;siteKey&#x60;. The old key keeps working for 7 days, so update the snippet on your site within that time.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        String idempotencyKey = "idempotencyKey_example"; // String | A unique key per rotation, such as a UUID.
        try {
            CreateTrackingSite201Response result = apiInstance.rotateTrackingSiteKey(siteId, idempotencyKey);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#rotateTrackingSiteKey");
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
| **siteId** | **String**|  | |
| **idempotencyKey** | **String**| A unique key per rotation, such as a UUID. | |

### Return type

[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The site with its new key and snippet. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | Resource not found |  -  |
| **422** | Idempotency-Key reused with a different request |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## rotateTrackingSiteKeyWithHttpInfo

> ApiResponse<CreateTrackingSite201Response> rotateTrackingSiteKey rotateTrackingSiteKeyWithHttpInfo(siteId, idempotencyKey)

Rotate a tracking site&#39;s key

Issues a new &#x60;siteKey&#x60;. The old key keeps working for 7 days, so update the snippet on your site within that time.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        String idempotencyKey = "idempotencyKey_example"; // String | A unique key per rotation, such as a UUID.
        try {
            ApiResponse<CreateTrackingSite201Response> response = apiInstance.rotateTrackingSiteKeyWithHttpInfo(siteId, idempotencyKey);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#rotateTrackingSiteKey");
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
| **siteId** | **String**|  | |
| **idempotencyKey** | **String**| A unique key per rotation, such as a UUID. | |

### Return type

ApiResponse<[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The site with its new key and snippet. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | Resource not found |  -  |
| **422** | Idempotency-Key reused with a different request |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## sendConversions

> SendConversions200Response sendConversions(sendConversionsRequest)

Send conversion events to one destination (legacy)

Legacy: use [&#x60;POST /v1/events&#x60;](/conversions/send-events) instead. It sends each event once to every saved destination, retries failures, stores the event and reports what each platform answered. This endpoint keeps working and is not being removed.  Sends conversion events, such as purchases or leads, from your server to one ad platform destination so it can attribute and optimize ads.  Relays one or more events to the target ad platform&#39;s native Conversions API. The platform is inferred from the provided &#x60;accountId&#x60;.  Ads access is included on usage-based plans; legacy plans need the Ads add-on.  ### Supported platforms  - Meta (&#x60;metaads&#x60;) via Graph API - Google Ads (&#x60;googleads&#x60;) via Data Manager API &#x60;ingestEvents&#x60; - LinkedIn (&#x60;linkedinads&#x60;) via &#x60;/rest/conversionEvents&#x60; - TikTok (&#x60;tiktokads&#x60;) via the Offline Events API &#x60;/offline/batch/&#x60; (OFFLINE conversions only) - OpenAI Ads (&#x60;openaiads&#x60;) via its Conversions API (a separate host, &#x60;bzr.openai.com&#x60;) - Pinterest (&#x60;pinterestads&#x60;) via &#x60;POST /v5/ad_accounts/{id}/events&#x60; - Reddit (&#x60;redditads&#x60;) via the Reddit Conversions API (&#x60;POST /api/v3/pixels/{pixelId}/conversion_events&#x60;) - Microsoft Advertising (&#x60;microsoftads&#x60;) via offline conversion uploads (&#x60;ApplyOfflineConversions&#x60;) or the UET Conversions API (&#x60;POST https://capi.uet.microsoft.com/v1/{tagId}/events&#x60;) - X Ads (&#x60;xads&#x60;) via the X Conversion API (&#x60;POST /12/measurement/conversions/{pixelId}&#x60;) - Snapchat (&#x60;snapchatads&#x60;) via the Snapchat Conversions API (&#x60;POST https://tr.snapchat.com/v3/{pixelId}/events&#x60;) - Taboola (&#x60;taboolaads&#x60;) via its S2S postback (&#x60;GET https://trc.taboola.com/actions-handler/log/3/s2s-action&#x60;), one request per event - Outbrain (&#x60;outbrainads&#x60;) via its S2S pixel (&#x60;GET https://tr.outbrain.com/unifiedPixel&#x60;), one request per event - Criteo (&#x60;criteoads&#x60;) via its S2S website events endpoint (&#x60;POST https://widget.criteo.com/m/event&#x60;), one request per event - Spotify Ads (&#x60;spotifyads&#x60;) via the Spotify Conversions API (&#x60;POST https://capi.spotify.com/capi-direct/events/&#x60;), one request per event - Quora Ads (&#x60;quoraads&#x60;) via the Quora Conversion API (&#x60;POST https://api.quora.com/ads/v0/conversion&#x60;), one request per event - Nextdoor Ads (&#x60;nextdoorads&#x60;) via the Nextdoor Conversions API (&#x60;POST https://ads.nextdoor.com/v2/api/conversions/track&#x60;), one request per event - AdRoll (&#x60;adrollads&#x60;) via the AdRoll Conversions and Events API (&#x60;POST https://srv.adroll.com/api&#x60;), one request per event - Klaviyo (&#x60;klaviyo&#x60;) via the Events API (&#x60;POST https://a.klaviyo.com/api/events&#x60;) - Attentive (&#x60;attentive&#x60;) via the eCommerce and Custom Events APIs - Impact (&#x60;impact&#x60;) via the Conversions API (&#x60;POST /Advertisers/{AccountSID}/Conversions&#x60;) - Awin (&#x60;awin&#x60;) via the Conversion API (&#x60;POST /s2s/advertiser/{advertiserId}/orders&#x60;) - Campaign Manager 360 (&#x60;campaignmanager360&#x60;) via the Data Manager API &#x60;ingestEvents&#x60;, to a Floodlight activity - The Trade Desk (&#x60;tradedeskads&#x60;) via the Real-Time Conversions API (&#x60;POST https://insight.adsrvr.org/track/realtimeconversion&#x60;) - Amazon Ads (&#x60;amazonads&#x60;) via the Amazon Ads Conversions API (&#x60;POST /adsApi/v1/create/events&#x60;) - HubSpot (&#x60;hubspot&#x60;): the contact is found by email (created when new) and the conversion is logged as a note on it - Salesforce (&#x60;salesforce&#x60;): the Lead or Contact is found by email (a Lead is created when new) and the conversion is logged as a completed Task on it - Mailchimp (&#x60;mailchimp&#x60;): the email is added to the audience as a transactional contact (an existing member keeps its status), tagged with the event name, and the conversion is recorded as a contact event - Custom endpoint (&#x60;customendpoint&#x60;): your own https URL gets a signed JSON batch (Standard Webhooks signature) with identifiers SHA-256 hashed, connected with &#x60;POST /v1/connect/custom-endpoint/credentials&#x60;  ### &#x60;destinationId&#x60; per platform  - Meta: pixel (dataset) ID, e.g. &#x60;123456789012345&#x60; - Google: conversion action resource name, e.g. &#x60;customers/1234567890/conversionActions/987654321&#x60; - LinkedIn: conversion rule ID or URN, e.g. &#x60;104012&#x60; or &#x60;urn:lla:llaPartnerConversion:104012&#x60; - TikTok: Offline Event Set ID, e.g. &#x60;7057103914977558530&#x60;. An Offline Event Set has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - OpenAI Ads: pixel wire id (numeric &#x60;pixel_id&#x60;, distinct from the internal pixel id), as returned by &#x60;GET /v1/ads/conversions/destinations&#x60; - Pinterest: numeric ad account id, e.g. &#x60;549755885175&#x60; (Pinterest attributes to the ad account, not to a tag) - Reddit: pixel id, e.g. &#x60;a2_abc123&#x60;, as returned by &#x60;GET /v1/ads/conversions/destinations&#x60; (any other shape returns 400) - Microsoft Advertising offline conversion goal, e.g. &#x60;accounts/123456789/conversionGoals/987654&#x60;. Each event needs &#x60;clickIds.msclkid&#x60;, an &#x60;email&#x60; or a &#x60;phone&#x60;; the goal decides the event type. - Microsoft Advertising UET tag, e.g. &#x60;accounts/123456789/uetTags/26012345&#x60;. Each event needs &#x60;clickIds.msclkid&#x60;, an &#x60;email&#x60; or a &#x60;phone&#x60;. &#x60;eventName&#x60; is the event action its goals match (a &#x60;PageView&#x60; with &#x60;sourceUrl&#x60; is a page load) and &#x60;eventId&#x60; dedups with the browser tag. - Microsoft has no test mode: with &#x60;testCode&#x60;, UET events are sent with ad storage denied, which Microsoft excludes from conversion attribution and retargeting. - X Ads: X Pixel event id, e.g. &#x60;tw-rbhhj-rcfms&#x60;. Each event needs &#x60;clickIds.twclid&#x60;, an &#x60;email&#x60;, a &#x60;phone&#x60;, or &#x60;ipAddress&#x60; plus &#x60;userAgent&#x60;; the event decides the type and &#x60;eventId&#x60; is sent as &#x60;conversion_id&#x60;. - Snapchat: the connection&#39;s Snap Pixel ID, e.g. &#x60;1a2b3c4d-5e6f-4a8b-9c0d-1e2f3a4b5c6d&#x60;. Each event needs an &#x60;email&#x60;, a &#x60;phone&#x60;, or &#x60;ipAddress&#x60; plus &#x60;userAgent&#x60;; website events also need &#x60;sourceUrl&#x60;. With &#x60;testCode&#x60;, events go to Snap&#39;s validate endpoint and are not recorded. - Taboola: the connection&#39;s numeric Taboola Account ID, e.g. &#x60;1234567&#x60;. Each event needs &#x60;clickIds.tblci&#x60;. &#x60;eventName&#x60; is sent as is and must equal the Event Name of a conversion rule in Realize (case-sensitive). Taboola has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Outbrain: the connection&#39;s Outbrain marketer id, e.g. &#x60;00f4b02153ee75f3c9dc4fc128ab0419ab&#x60;. Each event needs &#x60;clickIds.ob_click_id&#x60;. &#x60;eventName&#x60; is sent as is and must equal the name of an Event-Based Conversion in Amplify (case-sensitive). Outbrain has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Criteo: the connection&#39;s numeric Criteo partner ID, e.g. &#x60;12345&#x60;. Each event needs an &#x60;email&#x60; (sent SHA-256 hashed), &#x60;ipAddress&#x60; and &#x60;sourceUrl&#x60;. Criteo has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Criteo events: &#x60;Purchase&#x60; is &#x60;trackTransaction&#x60;, &#x60;AddToCart&#x60; &#x60;addToCart&#x60;, &#x60;InitiateCheckout&#x60; &#x60;beginCheckout&#x60;, &#x60;AddPaymentInfo&#x60; &#x60;addPaymentInfo&#x60;, &#x60;ViewContent&#x60; &#x60;viewItem&#x60;, &#x60;PageView&#x60; &#x60;viewPage&#x60;; any other name is refused. &#x60;Purchase&#x60;, &#x60;AddToCart&#x60; and &#x60;InitiateCheckout&#x60; need &#x60;items&#x60; with &#x60;id&#x60; and &#x60;price&#x60;. - Spotify Ads: the connection&#39;s Spotify connection ID, a UUID. Each event needs &#x60;ipAddress&#x60;, an &#x60;email&#x60; or a &#x60;phone&#x60; (sent SHA-256 hashed). Events older than 30 days are refused. - Spotify Ads dedup and tests: &#x60;eventId&#x60; is Spotify&#39;s &#x60;event_id&#x60;, so a server event and the same Spotify Pixel event count once. Spotify has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Spotify Ads events: &#x60;PageView&#x60; is &#x60;VIEW&#x60;, &#x60;ViewContent&#x60; &#x60;PRODUCT&#x60;, &#x60;AddToCart&#x60; &#x60;ADD_TO_CART&#x60;, &#x60;InitiateCheckout&#x60; &#x60;CHECK_OUT&#x60;, &#x60;Purchase&#x60; &#x60;PURCHASE&#x60;, &#x60;Lead&#x60; &#x60;LEAD&#x60;, &#x60;CompleteRegistration&#x60; &#x60;SIGN_UP&#x60;; Spotify&#39;s own names (&#x60;CUSTOM_EVENT_1&#x60; to &#x60;CUSTOM_EVENT_5&#x60;) pass through; any other name is refused. &#x60;Purchase&#x60; needs &#x60;value&#x60; other than 0 and &#x60;currency&#x60;. - Quora Ads: the connection&#39;s numeric Quora Ads Account ID, e.g. &#x60;1234567890&#x60;. Each event needs &#x60;clickIds.qclid&#x60;, the Quora click id. The email, phone and IP address are sent unhashed, as Quora takes them; &#x60;value&#x60; goes in the account&#39;s currency, with no currency. - Quora Ads dedup and tests: &#x60;eventId&#x60; is Quora&#39;s &#x60;event_id&#x60;, so a server event and the same Quora pixel event count once. Quora has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Quora Ads events: &#x60;Lead&#x60; is &#x60;GenerateLead&#x60;; &#x60;Purchase&#x60;, &#x60;CompleteRegistration&#x60;, &#x60;ViewContent&#x60;, &#x60;Search&#x60;, &#x60;AddToCart&#x60;, &#x60;AddToWishlist&#x60;, &#x60;InitiateCheckout&#x60; and &#x60;AddPaymentInfo&#x60; keep their names; Quora&#39;s own &#x60;Generic&#x60; and &#x60;AppInstall&#x60; pass through; any other name is refused. - Nextdoor Ads: the connection&#39;s Nextdoor pixel ID. Each event needs &#x60;clickIds.ndclid&#x60; (the Nextdoor click id), an &#x60;email&#x60; or a US &#x60;phone&#x60;. - Nextdoor Ads matching: the email, phone, name, birth date and address are sent SHA-256 hashed; the click id, IP address and user agent as they are. A website event without &#x60;sourceUrl&#x60; and &#x60;userAgent&#x60; goes as &#x60;other&#x60;. - Nextdoor Ads dedup and tests: &#x60;eventId&#x60; is Nextdoor&#39;s &#x60;event_id&#x60; and the pixel ID its &#x60;data_source_id&#x60;, so a server event and the same Nextdoor pixel event count once. An event with &#x60;testCode&#x60; is sent as a Nextdoor test event (&#x60;test_event&#x60;). - Nextdoor Ads events: &#x60;Purchase&#x60; is &#x60;purchase&#x60;, &#x60;Lead&#x60; &#x60;lead&#x60;, &#x60;CompleteRegistration&#x60; &#x60;sign_up&#x60;, &#x60;AddToCart&#x60; &#x60;add_to_cart&#x60;, &#x60;InitiateCheckout&#x60; &#x60;initiate_checkout&#x60;, &#x60;PageView&#x60; &#x60;page_view&#x60;, &#x60;Search&#x60; &#x60;search&#x60;, &#x60;ViewContent&#x60; &#x60;view_content&#x60;, &#x60;AddToWishlist&#x60; &#x60;add_to_wishlist&#x60;, &#x60;Subscribe&#x60; &#x60;subscribe&#x60;; Nextdoor&#39;s own names (&#x60;custom_conversion_1&#x60; to &#x60;custom_conversion_10&#x60;) pass through; any other name is refused. &#x60;Purchase&#x60; needs &#x60;value&#x60; and &#x60;currency&#x60;. - AdRoll: the connection&#39;s Advertisable EID, e.g. &#x60;JNMPRDBQL5CVBAIXDLO6JA&#x60;. Each event needs &#x60;clickIds.adct&#x60; (the AdRoll click id) or &#x60;clickIds.adroll_fpc&#x60; (the &#x60;__adroll_fpc&#x60; cookie), &#x60;ipAddress&#x60; and &#x60;sourceUrl&#x60;; the email is sent SHA-256 hashed. AdRoll has no dedup: send each event once, from the server or the AdRoll Pixel. - AdRoll events: &#x60;PageView&#x60; is &#x60;pageView&#x60;, &#x60;Search&#x60; &#x60;productSearch&#x60;, &#x60;AddToCart&#x60; &#x60;addToCart&#x60; (needs &#x60;items&#x60; with &#x60;id&#x60;), &#x60;Purchase&#x60; &#x60;purchase&#x60;; AdRoll&#39;s own names (&#x60;homeView&#x60;, &#x60;formFill&#x60;, &#x60;signupTrial&#x60; and the rest) pass through; any other name is refused. With &#x60;testCode&#x60;, events are sent as a dry run, validated and not recorded. - Klaviyo: the connection&#39;s Klaviyo account id. Each event needs an unhashed &#x60;email&#x60;, a &#x60;phone&#x60; with its country code, or an &#x60;externalId&#x60;; &#x60;eventId&#x60; is the &#x60;unique_id&#x60;. Klaviyo has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Klaviyo metrics: &#x60;Purchase&#x60; is &#x60;Placed Order&#x60;, &#x60;InitiateCheckout&#x60; &#x60;Started Checkout&#x60;, &#x60;ViewContent&#x60; &#x60;Viewed Product&#x60;, &#x60;AddToCart&#x60; &#x60;Added to Cart&#x60;; any other name is a metric of that name. - Attentive: the connection&#39;s Attentive company id. &#x60;Purchase&#x60;, &#x60;AddToCart&#x60; and &#x60;ViewContent&#x60; with priced &#x60;items&#x60; go to the eCommerce endpoints; every other event goes out as a custom event named &#x60;eventName&#x60;. Each event needs an unhashed &#x60;email&#x60;, a &#x60;phone&#x60; with its country code, or an &#x60;externalId&#x60;. A &#x60;testCode&#x60; is refused. - Impact: &#x60;&lt;program id&gt;:&lt;event type id&gt;&#x60;, e.g. &#x60;12345:67890&#x60;. Each event needs &#x60;clickIds.irclickid&#x60;, an &#x60;externalId&#x60; (sent as &#x60;CustomerId&#x60;) or &#x60;platformData.promo_code&#x60;; the email is sent SHA-256 hashed. Priced &#x60;items&#x60; are sent as item lines, otherwise &#x60;value&#x60; as the order subtotal. A &#x60;testCode&#x60; is refused: credit a test partner instead. - Awin: the connection&#39;s advertiser id. Each event needs &#x60;clickIds.awc&#x60; (or &#x60;platformData.voucher&#x60;), &#x60;value&#x60; and &#x60;currency&#x60;; &#x60;value&#x60; is the order amount on the &#x60;DEFAULT&#x60; commission group (&#x60;platformData.commission_group&#x60; overrides it). With &#x60;testCode&#x60;, orders are sent with &#x60;isTest&#x60; and not tracked. - Attentive and Impact have no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Impact and Awin refuse browsing and funnel steps (&#x60;ViewContent&#x60;, &#x60;AddToCart&#x60;, &#x60;InitiateCheckout&#x60; and the like): they pay a partner for every conversion they get. - Campaign Manager 360: &#x60;&lt;floodlightConfigurationId&gt;:&lt;floodlightActivityId&gt;&#x60;, e.g. &#x60;1234567:7654321&#x60;. Each event needs &#x60;clickIds.gclid&#x60; or &#x60;clickIds.dclid&#x60; (a hashed email or phone only enhances it); &#x60;eventId&#x60; is the transaction id Google dedups on. With &#x60;testCode&#x60;, events are only validated (&#x60;validateOnly&#x60;) and not recorded. - The Trade Desk: the connection&#39;s tracking tag id, e.g. &#x60;abc1234&#x60;. Each event needs &#x60;clickIds.tdid&#x60;, &#x60;clickIds.uid2&#x60; or &#x60;clickIds.uid2Token&#x60;; &#x60;eventId&#x60; is sent as &#x60;order_id&#x60;. TTD has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Amazon Ads: &#x60;&lt;region&gt;:&lt;profileId&gt;:&lt;accountId&gt;:&lt;country&gt;&#x60;, e.g. &#x60;EU:42:ENTITY1ABC:DE&#x60;. Each event needs an &#x60;email&#x60; or a &#x60;phone&#x60; (sent hashed); &#x60;eventId&#x60; is Amazon&#39;s dedup key; standard event names keep their name and custom ones are sent as &#x60;Custom&#x60; (Amazon caps conversion definitions at 100). No test mode: an event with &#x60;testCode&#x60; is not sent. - HubSpot: the connection&#39;s portal id (hub id). Each event needs an unhashed &#x60;email&#x60;; a new contact also takes &#x60;firstName&#x60;, &#x60;lastName&#x60; and &#x60;phone&#x60;, an existing one is left as it is. - Salesforce: the connection&#39;s org id. Each event needs an unhashed &#x60;email&#x60;, searched among Contacts and unconverted Leads; a new person is created the way the connection creates people (a Lead by default). - HubSpot and Salesforce never get back events whose source they are, and have no test mode: an event with &#x60;testCode&#x60; is not sent. - Mailchimp: an audience id (&#x60;GET /v1/ads/conversions/destinations&#x60; lists the key&#39;s audiences). Each event needs an unhashed &#x60;email&#x60;. No test mode: an event with &#x60;testCode&#x60; is not sent. - Custom endpoint: the connection&#39;s endpoint id (&#x60;ep_...&#x60;). Any event is sent, with or without identifiers. With &#x60;testCode&#x60;, the batch is sent with &#x60;test: true&#x60; and &#x60;testCode&#x60; in its envelope. - Mailchimp event names keep letters, digits, &#x60;-&#x60; and &#x60;_&#x60; (anything else becomes &#x60;_&#x60;), cut to 30 characters, with &#x60;value&#x60;, &#x60;currency&#x60;, &#x60;source&#x60; and &#x60;event_id&#x60; as properties.  Callers can list valid destinations via &#x60;GET /v1/ads/conversions/destinations&#x60;.  ### Pinterest notes  - Each event needs an &#x60;email&#x60;, or &#x60;ipAddress&#x60; plus &#x60;userAgent&#x60;. Others are listed in &#x60;failures&#x60; with code &#x60;INVALID_EVENT&#x60; and the rest are still sent. - &#x60;clickIds.epik&#x60; (the &#x60;_epik&#x60; cookie) is sent as &#x60;click_id&#x60;. - &#x60;actionSource&#x60; &#x60;web&#x60; stays &#x60;web&#x60;, offline sources become &#x60;offline&#x60;, and app events need &#x60;platformData.action_source&#x60; &#x60;app_android&#x60; or &#x60;app_ios&#x60;. - Pinterest answers per event, so one bad event does not fail its chunk (failures carry code &#x60;PINTEREST_EVENT_FAILED&#x60;). - &#x60;consent.adUserData: DENIED&#x60; sets &#x60;opt_out&#x60;. - The connected user needs a Business Access role on the ad account (403 otherwise).  ### Reddit notes  - Each event needs a match key: &#x60;clickIds.rdt_cid&#x60;, &#x60;clickIds.rdt_uuid&#x60;, &#x60;email&#x60;, &#x60;phone&#x60;, &#x60;externalId&#x60;, or &#x60;ipAddress&#x60; plus &#x60;userAgent&#x60;. - Reddit accepts events up to 7 days old. &#x60;eventTime&#x60; is unix SECONDS (a value more than an hour in the future is refused as milliseconds). - Events failing these checks are listed in &#x60;failures&#x60; with code &#x60;INVALID_EVENT&#x60; and the rest are still sent. - Email (lowercased, dots and &#x60;+tags&#x60; stripped from the local part), phone (E.164 with the leading &#x60;+&#x60;) and &#x60;externalId&#x60; are SHA-256 hashed. IP and user agent go plaintext. - &#x60;consent.adUserData: DENIED&#x60; sends no user fields. - &#x60;actionSource&#x60; maps to WEBSITE (&#x60;web&#x60;), APP (&#x60;app&#x60;) or OTHER, overridable with &#x60;platformData.action_source&#x60;. &#x60;platformData.order_id&#x60; is forwarded. - &#x60;testCode&#x60; is sent as Reddit&#39;s &#x60;test_id&#x60;.  Reddit errors:  - 403 &#x60;reconnect_required&#x60;: the connection was authorized without the &#x60;adsconversions&#x60; permission (reconnect via GET /v1/connect/redditads/ads). - 403 &#x60;insufficient_permissions&#x60;: the Reddit user has no role on the ad account that owns the pixel. - &#x60;REDDIT_REJECTED&#x60;: Reddit throttling and other rejections, reported per chunk in &#x60;failures&#x60;.  ### TikTok notes  Two kinds of destination. A TikTok pixel (&#x60;destinationId&#x60; &#x60;pixel:&lt;pixelCode&gt;&#x60;, as listed by the destinations endpoint) takes website events through the Events API and honours &#x60;testCode&#x60;. An offline event set (its numeric id) takes in-store, CRM and call-center conversions; each of those events must carry an email or phone.  The connected TikTok ads account must have granted the Offline Events permission; older grants must reconnect.  ### OpenAI Ads notes  Requires a tracking tag (pixel) to already exist on the account. Returns 422 with code &#x60;TRACKING_TAG_REQUIRED&#x60; if &#x60;POST /v1/accounts/{accountId}/tracking-tags&#x60; hasn&#39;t been called yet.  ### Hashing  All PII (email, phone, names, external IDs) is hashed with SHA-256 server-side per each platform&#39;s normalization spec, including Google&#39;s Gmail-specific dot/plus-suffix stripping. Send plaintext.  LinkedIn &#x60;externalIds&#x60; are passed through as plaintext per LinkedIn&#39;s spec; only emails and phones are hashed.  For LinkedIn, the connected account must have been authorized after the Conversions API rollout (the OAuth grant must include &#x60;rw_conversions&#x60;). Older accounts must reconnect.  ### Batching  Batching is handled automatically. Per-platform caps:  - Meta: 1000 events per request; rejects the entire batch if any event is malformed. - Google: 2000. - LinkedIn: 5000, all-or-nothing per chunk. - OpenAI Ads: 1000 per request. Larger submissions are split into 1000-event chunks, each all-or-nothing (a malformed event fails every event in that chunk, not the whole request). - Reddit: works the same way as OpenAI Ads, in chunks of 1000. - TikTok: 1000. Microsoft: its offline conversion cap per request. X: 500. Other destinations are sent in their platform&#39;s own batch size or one event at a time. - An event a platform would refuse (too old, no usable identifier) is listed in &#x60;failures&#x60; and the rest of its chunk is still sent, except on Google Ads and OpenAI Ads.  ### Limits  - The request body is limited to 4 MB (413 &#x60;payload_too_large&#x60;), one event to 32 KB of JSON, 16 levels of nesting and 8,192 characters in any text field; &#x60;eventName&#x60; and &#x60;eventId&#x60; to 256 characters (400 with the event&#39;s index in &#x60;param&#x60;). - A 503 means Zernio could not take the events right now: send the same request again after &#x60;Retry-After&#x60;. Destinations skip an event id they already took, so a retry does not double count.  ### Dedup  Pass a stable &#x60;eventId&#x60; on every event:  - Meta and LinkedIn use it to dedupe against browser-side pixel/Insight Tag events. - Google maps it to &#x60;transactionId&#x60;. - Reddit receives it as &#x60;conversion_id&#x60;, its dedup key against Reddit Pixel events.  ### &#x60;eventName&#x60; per platform  - Meta: free-form. Standard names (Purchase, Lead, ...) match Meta&#39;s built-in events; custom strings are accepted. - Google: ignored. The conversion action&#39;s category determines the event type. Send the standard name closest to your action for documentation, but the platform will not branch on it. - LinkedIn: ignored. The conversion rule&#39;s &#x60;type&#x60; (LEAD, PURCHASE, etc.) is locked to the destination at rule-creation time. Send the standard name for documentation; LinkedIn does not branch on it. - OpenAI Ads: a fixed subset of standard names maps 1:1 onto OpenAI&#39;s own event-type enum: Purchase, Lead, AddToCart, ViewContent, InitiateCheckout, CompleteRegistration, Subscribe, StartTrial, Schedule. Any other standard name or custom string is sent as &#x60;type: custom&#x60; with the name preserved. - Pinterest: standard names map onto Pinterest&#39;s (see below). Any other string is sent as is, so it matches an advertiser defined event of that name.  Pinterest name mapping:  - Purchase &#x3D; &#x60;checkout&#x60; - AddToCart &#x3D; &#x60;add_to_cart&#x60; - InitiateCheckout &#x3D; &#x60;initiate_checkout&#x60; - AddPaymentInfo &#x3D; &#x60;add_payment_info&#x60; - Lead &#x3D; &#x60;lead&#x60; - CompleteRegistration &#x3D; &#x60;signup&#x60; - Subscribe &#x3D; &#x60;subscribe&#x60; - ViewContent &#x3D; &#x60;view_content&#x60; - Search &#x3D; &#x60;search&#x60; - PageView &#x3D; &#x60;page_visit&#x60; 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        SendConversionsRequest sendConversionsRequest = new SendConversionsRequest(); // SendConversionsRequest | 
        try {
            SendConversions200Response result = apiInstance.sendConversions(sendConversionsRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#sendConversions");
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
| **sendConversionsRequest** | [**SendConversionsRequest**](SendConversionsRequest.md)|  | |

### Return type

[**SendConversions200Response**](SendConversions200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Events processed. Inspect &#x60;eventsFailed&#x60; and &#x60;failures[]&#x60; to detect partial failure.  - Meta: a batch is all-or-nothing (either every event in a chunk succeeds, or every event in the chunk is listed in failures). - Google: success/failure is reported at the request level only. - OpenAI Ads and Reddit: each 1000-event chunk is all-or-nothing, same as Meta.  |  -  |
| **400** | Invalid body (missing accountId/destinationId/events, malformed event shape, a &#x60;test_event_code&#x60; that is not a non-empty string, &#x60;testCode&#x60; and &#x60;test_event_code&#x60; with different values), or (Google Ads, param &#x60;destinationId&#x60;) the customer named in &#x60;destinationId&#x60; is not one of this connection&#39;s Google Ads accounts. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. One of:  - Ads access required (Ads add-on on legacy plans, included on usage-based plans). - LinkedIn: the connected account lacks the &#x60;rw_conversions&#x60; scope and must be reconnected. - Reddit: the connection lacks the &#x60;adsconversions&#x60; permission (code &#x60;reconnect_required&#x60;, reconnect Reddit Ads), or the Reddit user has no role on the ad account that owns the pixel (code &#x60;insufficient_permissions&#x60;). - Google Ads: code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts and the Google Ads customer named in &#x60;destinationId&#x60; is not among them (param &#x60;destinationId&#x60;; &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;).  For &#x60;ad_account_not_selected&#x60;, add the customer to the selection (GET /v1/connect/googleads/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | The account is not ready to receive conversions.  - OpenAI Ads, code &#x60;TRACKING_TAG_REQUIRED&#x60;: no tracking tag (pixel) exists yet for this account. Create one via &#x60;POST /v1/accounts/{accountId}/tracking-tags&#x60; first. - Google Ads, code &#x60;ads_connection_required&#x60;: no Google Ads customer account is left on this connection after its ad-account selection. Reconnect via GET /v1/connect/googleads/ads with a Google user that can reach the ad account, or select one of its ad accounts. - Google Ads, code &#x60;invalid_resource_state&#x60;: the connection reaches only a Google Ads manager account with no client accounts yet. Create one with POST /v1/ads/accounts or under the manager in Google Ads, then retry.  |  -  |
| **413** | The request body is over 4 MB. Nothing was taken: split the events into smaller requests. |  -  |
| **503** | Zernio or the destination platform could not take the events right now, for example LinkedIn&#39;s token-level rate limit (600 requests a minute, 300k a day per token) with nothing left to queue. Send the same request again after &#x60;Retry-After&#x60;; the platform dedupes on &#x60;eventId&#x60;.  |  * Retry-After - Minimum delay in seconds before retrying. <br>  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |

## sendConversionsWithHttpInfo

> ApiResponse<SendConversions200Response> sendConversions sendConversionsWithHttpInfo(sendConversionsRequest)

Send conversion events to one destination (legacy)

Legacy: use [&#x60;POST /v1/events&#x60;](/conversions/send-events) instead. It sends each event once to every saved destination, retries failures, stores the event and reports what each platform answered. This endpoint keeps working and is not being removed.  Sends conversion events, such as purchases or leads, from your server to one ad platform destination so it can attribute and optimize ads.  Relays one or more events to the target ad platform&#39;s native Conversions API. The platform is inferred from the provided &#x60;accountId&#x60;.  Ads access is included on usage-based plans; legacy plans need the Ads add-on.  ### Supported platforms  - Meta (&#x60;metaads&#x60;) via Graph API - Google Ads (&#x60;googleads&#x60;) via Data Manager API &#x60;ingestEvents&#x60; - LinkedIn (&#x60;linkedinads&#x60;) via &#x60;/rest/conversionEvents&#x60; - TikTok (&#x60;tiktokads&#x60;) via the Offline Events API &#x60;/offline/batch/&#x60; (OFFLINE conversions only) - OpenAI Ads (&#x60;openaiads&#x60;) via its Conversions API (a separate host, &#x60;bzr.openai.com&#x60;) - Pinterest (&#x60;pinterestads&#x60;) via &#x60;POST /v5/ad_accounts/{id}/events&#x60; - Reddit (&#x60;redditads&#x60;) via the Reddit Conversions API (&#x60;POST /api/v3/pixels/{pixelId}/conversion_events&#x60;) - Microsoft Advertising (&#x60;microsoftads&#x60;) via offline conversion uploads (&#x60;ApplyOfflineConversions&#x60;) or the UET Conversions API (&#x60;POST https://capi.uet.microsoft.com/v1/{tagId}/events&#x60;) - X Ads (&#x60;xads&#x60;) via the X Conversion API (&#x60;POST /12/measurement/conversions/{pixelId}&#x60;) - Snapchat (&#x60;snapchatads&#x60;) via the Snapchat Conversions API (&#x60;POST https://tr.snapchat.com/v3/{pixelId}/events&#x60;) - Taboola (&#x60;taboolaads&#x60;) via its S2S postback (&#x60;GET https://trc.taboola.com/actions-handler/log/3/s2s-action&#x60;), one request per event - Outbrain (&#x60;outbrainads&#x60;) via its S2S pixel (&#x60;GET https://tr.outbrain.com/unifiedPixel&#x60;), one request per event - Criteo (&#x60;criteoads&#x60;) via its S2S website events endpoint (&#x60;POST https://widget.criteo.com/m/event&#x60;), one request per event - Spotify Ads (&#x60;spotifyads&#x60;) via the Spotify Conversions API (&#x60;POST https://capi.spotify.com/capi-direct/events/&#x60;), one request per event - Quora Ads (&#x60;quoraads&#x60;) via the Quora Conversion API (&#x60;POST https://api.quora.com/ads/v0/conversion&#x60;), one request per event - Nextdoor Ads (&#x60;nextdoorads&#x60;) via the Nextdoor Conversions API (&#x60;POST https://ads.nextdoor.com/v2/api/conversions/track&#x60;), one request per event - AdRoll (&#x60;adrollads&#x60;) via the AdRoll Conversions and Events API (&#x60;POST https://srv.adroll.com/api&#x60;), one request per event - Klaviyo (&#x60;klaviyo&#x60;) via the Events API (&#x60;POST https://a.klaviyo.com/api/events&#x60;) - Attentive (&#x60;attentive&#x60;) via the eCommerce and Custom Events APIs - Impact (&#x60;impact&#x60;) via the Conversions API (&#x60;POST /Advertisers/{AccountSID}/Conversions&#x60;) - Awin (&#x60;awin&#x60;) via the Conversion API (&#x60;POST /s2s/advertiser/{advertiserId}/orders&#x60;) - Campaign Manager 360 (&#x60;campaignmanager360&#x60;) via the Data Manager API &#x60;ingestEvents&#x60;, to a Floodlight activity - The Trade Desk (&#x60;tradedeskads&#x60;) via the Real-Time Conversions API (&#x60;POST https://insight.adsrvr.org/track/realtimeconversion&#x60;) - Amazon Ads (&#x60;amazonads&#x60;) via the Amazon Ads Conversions API (&#x60;POST /adsApi/v1/create/events&#x60;) - HubSpot (&#x60;hubspot&#x60;): the contact is found by email (created when new) and the conversion is logged as a note on it - Salesforce (&#x60;salesforce&#x60;): the Lead or Contact is found by email (a Lead is created when new) and the conversion is logged as a completed Task on it - Mailchimp (&#x60;mailchimp&#x60;): the email is added to the audience as a transactional contact (an existing member keeps its status), tagged with the event name, and the conversion is recorded as a contact event - Custom endpoint (&#x60;customendpoint&#x60;): your own https URL gets a signed JSON batch (Standard Webhooks signature) with identifiers SHA-256 hashed, connected with &#x60;POST /v1/connect/custom-endpoint/credentials&#x60;  ### &#x60;destinationId&#x60; per platform  - Meta: pixel (dataset) ID, e.g. &#x60;123456789012345&#x60; - Google: conversion action resource name, e.g. &#x60;customers/1234567890/conversionActions/987654321&#x60; - LinkedIn: conversion rule ID or URN, e.g. &#x60;104012&#x60; or &#x60;urn:lla:llaPartnerConversion:104012&#x60; - TikTok: Offline Event Set ID, e.g. &#x60;7057103914977558530&#x60;. An Offline Event Set has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - OpenAI Ads: pixel wire id (numeric &#x60;pixel_id&#x60;, distinct from the internal pixel id), as returned by &#x60;GET /v1/ads/conversions/destinations&#x60; - Pinterest: numeric ad account id, e.g. &#x60;549755885175&#x60; (Pinterest attributes to the ad account, not to a tag) - Reddit: pixel id, e.g. &#x60;a2_abc123&#x60;, as returned by &#x60;GET /v1/ads/conversions/destinations&#x60; (any other shape returns 400) - Microsoft Advertising offline conversion goal, e.g. &#x60;accounts/123456789/conversionGoals/987654&#x60;. Each event needs &#x60;clickIds.msclkid&#x60;, an &#x60;email&#x60; or a &#x60;phone&#x60;; the goal decides the event type. - Microsoft Advertising UET tag, e.g. &#x60;accounts/123456789/uetTags/26012345&#x60;. Each event needs &#x60;clickIds.msclkid&#x60;, an &#x60;email&#x60; or a &#x60;phone&#x60;. &#x60;eventName&#x60; is the event action its goals match (a &#x60;PageView&#x60; with &#x60;sourceUrl&#x60; is a page load) and &#x60;eventId&#x60; dedups with the browser tag. - Microsoft has no test mode: with &#x60;testCode&#x60;, UET events are sent with ad storage denied, which Microsoft excludes from conversion attribution and retargeting. - X Ads: X Pixel event id, e.g. &#x60;tw-rbhhj-rcfms&#x60;. Each event needs &#x60;clickIds.twclid&#x60;, an &#x60;email&#x60;, a &#x60;phone&#x60;, or &#x60;ipAddress&#x60; plus &#x60;userAgent&#x60;; the event decides the type and &#x60;eventId&#x60; is sent as &#x60;conversion_id&#x60;. - Snapchat: the connection&#39;s Snap Pixel ID, e.g. &#x60;1a2b3c4d-5e6f-4a8b-9c0d-1e2f3a4b5c6d&#x60;. Each event needs an &#x60;email&#x60;, a &#x60;phone&#x60;, or &#x60;ipAddress&#x60; plus &#x60;userAgent&#x60;; website events also need &#x60;sourceUrl&#x60;. With &#x60;testCode&#x60;, events go to Snap&#39;s validate endpoint and are not recorded. - Taboola: the connection&#39;s numeric Taboola Account ID, e.g. &#x60;1234567&#x60;. Each event needs &#x60;clickIds.tblci&#x60;. &#x60;eventName&#x60; is sent as is and must equal the Event Name of a conversion rule in Realize (case-sensitive). Taboola has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Outbrain: the connection&#39;s Outbrain marketer id, e.g. &#x60;00f4b02153ee75f3c9dc4fc128ab0419ab&#x60;. Each event needs &#x60;clickIds.ob_click_id&#x60;. &#x60;eventName&#x60; is sent as is and must equal the name of an Event-Based Conversion in Amplify (case-sensitive). Outbrain has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Criteo: the connection&#39;s numeric Criteo partner ID, e.g. &#x60;12345&#x60;. Each event needs an &#x60;email&#x60; (sent SHA-256 hashed), &#x60;ipAddress&#x60; and &#x60;sourceUrl&#x60;. Criteo has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Criteo events: &#x60;Purchase&#x60; is &#x60;trackTransaction&#x60;, &#x60;AddToCart&#x60; &#x60;addToCart&#x60;, &#x60;InitiateCheckout&#x60; &#x60;beginCheckout&#x60;, &#x60;AddPaymentInfo&#x60; &#x60;addPaymentInfo&#x60;, &#x60;ViewContent&#x60; &#x60;viewItem&#x60;, &#x60;PageView&#x60; &#x60;viewPage&#x60;; any other name is refused. &#x60;Purchase&#x60;, &#x60;AddToCart&#x60; and &#x60;InitiateCheckout&#x60; need &#x60;items&#x60; with &#x60;id&#x60; and &#x60;price&#x60;. - Spotify Ads: the connection&#39;s Spotify connection ID, a UUID. Each event needs &#x60;ipAddress&#x60;, an &#x60;email&#x60; or a &#x60;phone&#x60; (sent SHA-256 hashed). Events older than 30 days are refused. - Spotify Ads dedup and tests: &#x60;eventId&#x60; is Spotify&#39;s &#x60;event_id&#x60;, so a server event and the same Spotify Pixel event count once. Spotify has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Spotify Ads events: &#x60;PageView&#x60; is &#x60;VIEW&#x60;, &#x60;ViewContent&#x60; &#x60;PRODUCT&#x60;, &#x60;AddToCart&#x60; &#x60;ADD_TO_CART&#x60;, &#x60;InitiateCheckout&#x60; &#x60;CHECK_OUT&#x60;, &#x60;Purchase&#x60; &#x60;PURCHASE&#x60;, &#x60;Lead&#x60; &#x60;LEAD&#x60;, &#x60;CompleteRegistration&#x60; &#x60;SIGN_UP&#x60;; Spotify&#39;s own names (&#x60;CUSTOM_EVENT_1&#x60; to &#x60;CUSTOM_EVENT_5&#x60;) pass through; any other name is refused. &#x60;Purchase&#x60; needs &#x60;value&#x60; other than 0 and &#x60;currency&#x60;. - Quora Ads: the connection&#39;s numeric Quora Ads Account ID, e.g. &#x60;1234567890&#x60;. Each event needs &#x60;clickIds.qclid&#x60;, the Quora click id. The email, phone and IP address are sent unhashed, as Quora takes them; &#x60;value&#x60; goes in the account&#39;s currency, with no currency. - Quora Ads dedup and tests: &#x60;eventId&#x60; is Quora&#39;s &#x60;event_id&#x60;, so a server event and the same Quora pixel event count once. Quora has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Quora Ads events: &#x60;Lead&#x60; is &#x60;GenerateLead&#x60;; &#x60;Purchase&#x60;, &#x60;CompleteRegistration&#x60;, &#x60;ViewContent&#x60;, &#x60;Search&#x60;, &#x60;AddToCart&#x60;, &#x60;AddToWishlist&#x60;, &#x60;InitiateCheckout&#x60; and &#x60;AddPaymentInfo&#x60; keep their names; Quora&#39;s own &#x60;Generic&#x60; and &#x60;AppInstall&#x60; pass through; any other name is refused. - Nextdoor Ads: the connection&#39;s Nextdoor pixel ID. Each event needs &#x60;clickIds.ndclid&#x60; (the Nextdoor click id), an &#x60;email&#x60; or a US &#x60;phone&#x60;. - Nextdoor Ads matching: the email, phone, name, birth date and address are sent SHA-256 hashed; the click id, IP address and user agent as they are. A website event without &#x60;sourceUrl&#x60; and &#x60;userAgent&#x60; goes as &#x60;other&#x60;. - Nextdoor Ads dedup and tests: &#x60;eventId&#x60; is Nextdoor&#39;s &#x60;event_id&#x60; and the pixel ID its &#x60;data_source_id&#x60;, so a server event and the same Nextdoor pixel event count once. An event with &#x60;testCode&#x60; is sent as a Nextdoor test event (&#x60;test_event&#x60;). - Nextdoor Ads events: &#x60;Purchase&#x60; is &#x60;purchase&#x60;, &#x60;Lead&#x60; &#x60;lead&#x60;, &#x60;CompleteRegistration&#x60; &#x60;sign_up&#x60;, &#x60;AddToCart&#x60; &#x60;add_to_cart&#x60;, &#x60;InitiateCheckout&#x60; &#x60;initiate_checkout&#x60;, &#x60;PageView&#x60; &#x60;page_view&#x60;, &#x60;Search&#x60; &#x60;search&#x60;, &#x60;ViewContent&#x60; &#x60;view_content&#x60;, &#x60;AddToWishlist&#x60; &#x60;add_to_wishlist&#x60;, &#x60;Subscribe&#x60; &#x60;subscribe&#x60;; Nextdoor&#39;s own names (&#x60;custom_conversion_1&#x60; to &#x60;custom_conversion_10&#x60;) pass through; any other name is refused. &#x60;Purchase&#x60; needs &#x60;value&#x60; and &#x60;currency&#x60;. - AdRoll: the connection&#39;s Advertisable EID, e.g. &#x60;JNMPRDBQL5CVBAIXDLO6JA&#x60;. Each event needs &#x60;clickIds.adct&#x60; (the AdRoll click id) or &#x60;clickIds.adroll_fpc&#x60; (the &#x60;__adroll_fpc&#x60; cookie), &#x60;ipAddress&#x60; and &#x60;sourceUrl&#x60;; the email is sent SHA-256 hashed. AdRoll has no dedup: send each event once, from the server or the AdRoll Pixel. - AdRoll events: &#x60;PageView&#x60; is &#x60;pageView&#x60;, &#x60;Search&#x60; &#x60;productSearch&#x60;, &#x60;AddToCart&#x60; &#x60;addToCart&#x60; (needs &#x60;items&#x60; with &#x60;id&#x60;), &#x60;Purchase&#x60; &#x60;purchase&#x60;; AdRoll&#39;s own names (&#x60;homeView&#x60;, &#x60;formFill&#x60;, &#x60;signupTrial&#x60; and the rest) pass through; any other name is refused. With &#x60;testCode&#x60;, events are sent as a dry run, validated and not recorded. - Klaviyo: the connection&#39;s Klaviyo account id. Each event needs an unhashed &#x60;email&#x60;, a &#x60;phone&#x60; with its country code, or an &#x60;externalId&#x60;; &#x60;eventId&#x60; is the &#x60;unique_id&#x60;. Klaviyo has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Klaviyo metrics: &#x60;Purchase&#x60; is &#x60;Placed Order&#x60;, &#x60;InitiateCheckout&#x60; &#x60;Started Checkout&#x60;, &#x60;ViewContent&#x60; &#x60;Viewed Product&#x60;, &#x60;AddToCart&#x60; &#x60;Added to Cart&#x60;; any other name is a metric of that name. - Attentive: the connection&#39;s Attentive company id. &#x60;Purchase&#x60;, &#x60;AddToCart&#x60; and &#x60;ViewContent&#x60; with priced &#x60;items&#x60; go to the eCommerce endpoints; every other event goes out as a custom event named &#x60;eventName&#x60;. Each event needs an unhashed &#x60;email&#x60;, a &#x60;phone&#x60; with its country code, or an &#x60;externalId&#x60;. A &#x60;testCode&#x60; is refused. - Impact: &#x60;&lt;program id&gt;:&lt;event type id&gt;&#x60;, e.g. &#x60;12345:67890&#x60;. Each event needs &#x60;clickIds.irclickid&#x60;, an &#x60;externalId&#x60; (sent as &#x60;CustomerId&#x60;) or &#x60;platformData.promo_code&#x60;; the email is sent SHA-256 hashed. Priced &#x60;items&#x60; are sent as item lines, otherwise &#x60;value&#x60; as the order subtotal. A &#x60;testCode&#x60; is refused: credit a test partner instead. - Awin: the connection&#39;s advertiser id. Each event needs &#x60;clickIds.awc&#x60; (or &#x60;platformData.voucher&#x60;), &#x60;value&#x60; and &#x60;currency&#x60;; &#x60;value&#x60; is the order amount on the &#x60;DEFAULT&#x60; commission group (&#x60;platformData.commission_group&#x60; overrides it). With &#x60;testCode&#x60;, orders are sent with &#x60;isTest&#x60; and not tracked. - Attentive and Impact have no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Impact and Awin refuse browsing and funnel steps (&#x60;ViewContent&#x60;, &#x60;AddToCart&#x60;, &#x60;InitiateCheckout&#x60; and the like): they pay a partner for every conversion they get. - Campaign Manager 360: &#x60;&lt;floodlightConfigurationId&gt;:&lt;floodlightActivityId&gt;&#x60;, e.g. &#x60;1234567:7654321&#x60;. Each event needs &#x60;clickIds.gclid&#x60; or &#x60;clickIds.dclid&#x60; (a hashed email or phone only enhances it); &#x60;eventId&#x60; is the transaction id Google dedups on. With &#x60;testCode&#x60;, events are only validated (&#x60;validateOnly&#x60;) and not recorded. - The Trade Desk: the connection&#39;s tracking tag id, e.g. &#x60;abc1234&#x60;. Each event needs &#x60;clickIds.tdid&#x60;, &#x60;clickIds.uid2&#x60; or &#x60;clickIds.uid2Token&#x60;; &#x60;eventId&#x60; is sent as &#x60;order_id&#x60;. TTD has no test mode, so an event with &#x60;testCode&#x60; is not sent (code &#x60;TEST_MODE_UNSUPPORTED&#x60;). - Amazon Ads: &#x60;&lt;region&gt;:&lt;profileId&gt;:&lt;accountId&gt;:&lt;country&gt;&#x60;, e.g. &#x60;EU:42:ENTITY1ABC:DE&#x60;. Each event needs an &#x60;email&#x60; or a &#x60;phone&#x60; (sent hashed); &#x60;eventId&#x60; is Amazon&#39;s dedup key; standard event names keep their name and custom ones are sent as &#x60;Custom&#x60; (Amazon caps conversion definitions at 100). No test mode: an event with &#x60;testCode&#x60; is not sent. - HubSpot: the connection&#39;s portal id (hub id). Each event needs an unhashed &#x60;email&#x60;; a new contact also takes &#x60;firstName&#x60;, &#x60;lastName&#x60; and &#x60;phone&#x60;, an existing one is left as it is. - Salesforce: the connection&#39;s org id. Each event needs an unhashed &#x60;email&#x60;, searched among Contacts and unconverted Leads; a new person is created the way the connection creates people (a Lead by default). - HubSpot and Salesforce never get back events whose source they are, and have no test mode: an event with &#x60;testCode&#x60; is not sent. - Mailchimp: an audience id (&#x60;GET /v1/ads/conversions/destinations&#x60; lists the key&#39;s audiences). Each event needs an unhashed &#x60;email&#x60;. No test mode: an event with &#x60;testCode&#x60; is not sent. - Custom endpoint: the connection&#39;s endpoint id (&#x60;ep_...&#x60;). Any event is sent, with or without identifiers. With &#x60;testCode&#x60;, the batch is sent with &#x60;test: true&#x60; and &#x60;testCode&#x60; in its envelope. - Mailchimp event names keep letters, digits, &#x60;-&#x60; and &#x60;_&#x60; (anything else becomes &#x60;_&#x60;), cut to 30 characters, with &#x60;value&#x60;, &#x60;currency&#x60;, &#x60;source&#x60; and &#x60;event_id&#x60; as properties.  Callers can list valid destinations via &#x60;GET /v1/ads/conversions/destinations&#x60;.  ### Pinterest notes  - Each event needs an &#x60;email&#x60;, or &#x60;ipAddress&#x60; plus &#x60;userAgent&#x60;. Others are listed in &#x60;failures&#x60; with code &#x60;INVALID_EVENT&#x60; and the rest are still sent. - &#x60;clickIds.epik&#x60; (the &#x60;_epik&#x60; cookie) is sent as &#x60;click_id&#x60;. - &#x60;actionSource&#x60; &#x60;web&#x60; stays &#x60;web&#x60;, offline sources become &#x60;offline&#x60;, and app events need &#x60;platformData.action_source&#x60; &#x60;app_android&#x60; or &#x60;app_ios&#x60;. - Pinterest answers per event, so one bad event does not fail its chunk (failures carry code &#x60;PINTEREST_EVENT_FAILED&#x60;). - &#x60;consent.adUserData: DENIED&#x60; sets &#x60;opt_out&#x60;. - The connected user needs a Business Access role on the ad account (403 otherwise).  ### Reddit notes  - Each event needs a match key: &#x60;clickIds.rdt_cid&#x60;, &#x60;clickIds.rdt_uuid&#x60;, &#x60;email&#x60;, &#x60;phone&#x60;, &#x60;externalId&#x60;, or &#x60;ipAddress&#x60; plus &#x60;userAgent&#x60;. - Reddit accepts events up to 7 days old. &#x60;eventTime&#x60; is unix SECONDS (a value more than an hour in the future is refused as milliseconds). - Events failing these checks are listed in &#x60;failures&#x60; with code &#x60;INVALID_EVENT&#x60; and the rest are still sent. - Email (lowercased, dots and &#x60;+tags&#x60; stripped from the local part), phone (E.164 with the leading &#x60;+&#x60;) and &#x60;externalId&#x60; are SHA-256 hashed. IP and user agent go plaintext. - &#x60;consent.adUserData: DENIED&#x60; sends no user fields. - &#x60;actionSource&#x60; maps to WEBSITE (&#x60;web&#x60;), APP (&#x60;app&#x60;) or OTHER, overridable with &#x60;platformData.action_source&#x60;. &#x60;platformData.order_id&#x60; is forwarded. - &#x60;testCode&#x60; is sent as Reddit&#39;s &#x60;test_id&#x60;.  Reddit errors:  - 403 &#x60;reconnect_required&#x60;: the connection was authorized without the &#x60;adsconversions&#x60; permission (reconnect via GET /v1/connect/redditads/ads). - 403 &#x60;insufficient_permissions&#x60;: the Reddit user has no role on the ad account that owns the pixel. - &#x60;REDDIT_REJECTED&#x60;: Reddit throttling and other rejections, reported per chunk in &#x60;failures&#x60;.  ### TikTok notes  Two kinds of destination. A TikTok pixel (&#x60;destinationId&#x60; &#x60;pixel:&lt;pixelCode&gt;&#x60;, as listed by the destinations endpoint) takes website events through the Events API and honours &#x60;testCode&#x60;. An offline event set (its numeric id) takes in-store, CRM and call-center conversions; each of those events must carry an email or phone.  The connected TikTok ads account must have granted the Offline Events permission; older grants must reconnect.  ### OpenAI Ads notes  Requires a tracking tag (pixel) to already exist on the account. Returns 422 with code &#x60;TRACKING_TAG_REQUIRED&#x60; if &#x60;POST /v1/accounts/{accountId}/tracking-tags&#x60; hasn&#39;t been called yet.  ### Hashing  All PII (email, phone, names, external IDs) is hashed with SHA-256 server-side per each platform&#39;s normalization spec, including Google&#39;s Gmail-specific dot/plus-suffix stripping. Send plaintext.  LinkedIn &#x60;externalIds&#x60; are passed through as plaintext per LinkedIn&#39;s spec; only emails and phones are hashed.  For LinkedIn, the connected account must have been authorized after the Conversions API rollout (the OAuth grant must include &#x60;rw_conversions&#x60;). Older accounts must reconnect.  ### Batching  Batching is handled automatically. Per-platform caps:  - Meta: 1000 events per request; rejects the entire batch if any event is malformed. - Google: 2000. - LinkedIn: 5000, all-or-nothing per chunk. - OpenAI Ads: 1000 per request. Larger submissions are split into 1000-event chunks, each all-or-nothing (a malformed event fails every event in that chunk, not the whole request). - Reddit: works the same way as OpenAI Ads, in chunks of 1000. - TikTok: 1000. Microsoft: its offline conversion cap per request. X: 500. Other destinations are sent in their platform&#39;s own batch size or one event at a time. - An event a platform would refuse (too old, no usable identifier) is listed in &#x60;failures&#x60; and the rest of its chunk is still sent, except on Google Ads and OpenAI Ads.  ### Limits  - The request body is limited to 4 MB (413 &#x60;payload_too_large&#x60;), one event to 32 KB of JSON, 16 levels of nesting and 8,192 characters in any text field; &#x60;eventName&#x60; and &#x60;eventId&#x60; to 256 characters (400 with the event&#39;s index in &#x60;param&#x60;). - A 503 means Zernio could not take the events right now: send the same request again after &#x60;Retry-After&#x60;. Destinations skip an event id they already took, so a retry does not double count.  ### Dedup  Pass a stable &#x60;eventId&#x60; on every event:  - Meta and LinkedIn use it to dedupe against browser-side pixel/Insight Tag events. - Google maps it to &#x60;transactionId&#x60;. - Reddit receives it as &#x60;conversion_id&#x60;, its dedup key against Reddit Pixel events.  ### &#x60;eventName&#x60; per platform  - Meta: free-form. Standard names (Purchase, Lead, ...) match Meta&#39;s built-in events; custom strings are accepted. - Google: ignored. The conversion action&#39;s category determines the event type. Send the standard name closest to your action for documentation, but the platform will not branch on it. - LinkedIn: ignored. The conversion rule&#39;s &#x60;type&#x60; (LEAD, PURCHASE, etc.) is locked to the destination at rule-creation time. Send the standard name for documentation; LinkedIn does not branch on it. - OpenAI Ads: a fixed subset of standard names maps 1:1 onto OpenAI&#39;s own event-type enum: Purchase, Lead, AddToCart, ViewContent, InitiateCheckout, CompleteRegistration, Subscribe, StartTrial, Schedule. Any other standard name or custom string is sent as &#x60;type: custom&#x60; with the name preserved. - Pinterest: standard names map onto Pinterest&#39;s (see below). Any other string is sent as is, so it matches an advertiser defined event of that name.  Pinterest name mapping:  - Purchase &#x3D; &#x60;checkout&#x60; - AddToCart &#x3D; &#x60;add_to_cart&#x60; - InitiateCheckout &#x3D; &#x60;initiate_checkout&#x60; - AddPaymentInfo &#x3D; &#x60;add_payment_info&#x60; - Lead &#x3D; &#x60;lead&#x60; - CompleteRegistration &#x3D; &#x60;signup&#x60; - Subscribe &#x3D; &#x60;subscribe&#x60; - ViewContent &#x3D; &#x60;view_content&#x60; - Search &#x3D; &#x60;search&#x60; - PageView &#x3D; &#x60;page_visit&#x60; 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        SendConversionsRequest sendConversionsRequest = new SendConversionsRequest(); // SendConversionsRequest | 
        try {
            ApiResponse<SendConversions200Response> response = apiInstance.sendConversionsWithHttpInfo(sendConversionsRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#sendConversions");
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
| **sendConversionsRequest** | [**SendConversionsRequest**](SendConversionsRequest.md)|  | |

### Return type

ApiResponse<[**SendConversions200Response**](SendConversions200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Events processed. Inspect &#x60;eventsFailed&#x60; and &#x60;failures[]&#x60; to detect partial failure.  - Meta: a batch is all-or-nothing (either every event in a chunk succeeds, or every event in the chunk is listed in failures). - Google: success/failure is reported at the request level only. - OpenAI Ads and Reddit: each 1000-event chunk is all-or-nothing, same as Meta.  |  -  |
| **400** | Invalid body (missing accountId/destinationId/events, malformed event shape, a &#x60;test_event_code&#x60; that is not a non-empty string, &#x60;testCode&#x60; and &#x60;test_event_code&#x60; with different values), or (Google Ads, param &#x60;destinationId&#x60;) the customer named in &#x60;destinationId&#x60; is not one of this connection&#39;s Google Ads accounts. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Forbidden. One of:  - Ads access required (Ads add-on on legacy plans, included on usage-based plans). - LinkedIn: the connected account lacks the &#x60;rw_conversions&#x60; scope and must be reconnected. - Reddit: the connection lacks the &#x60;adsconversions&#x60; permission (code &#x60;reconnect_required&#x60;, reconnect Reddit Ads), or the Reddit user has no role on the ad account that owns the pixel (code &#x60;insufficient_permissions&#x60;). - Google Ads: code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts and the Google Ads customer named in &#x60;destinationId&#x60; is not among them (param &#x60;destinationId&#x60;; &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;).  For &#x60;ad_account_not_selected&#x60;, add the customer to the selection (GET /v1/connect/googleads/ads with adAccountIds, which replaces the selection) or use a connection that has it selected.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **422** | The account is not ready to receive conversions.  - OpenAI Ads, code &#x60;TRACKING_TAG_REQUIRED&#x60;: no tracking tag (pixel) exists yet for this account. Create one via &#x60;POST /v1/accounts/{accountId}/tracking-tags&#x60; first. - Google Ads, code &#x60;ads_connection_required&#x60;: no Google Ads customer account is left on this connection after its ad-account selection. Reconnect via GET /v1/connect/googleads/ads with a Google user that can reach the ad account, or select one of its ad accounts. - Google Ads, code &#x60;invalid_resource_state&#x60;: the connection reaches only a Google Ads manager account with no client accounts yet. Create one with POST /v1/ads/accounts or under the manager in Google Ads, then retry.  |  -  |
| **413** | The request body is over 4 MB. Nothing was taken: split the events into smaller requests. |  -  |
| **503** | Zernio or the destination platform could not take the events right now, for example LinkedIn&#39;s token-level rate limit (600 requests a minute, 300k a day per token) with nothing left to queue. Send the same request again after &#x60;Retry-After&#x60;; the platform dedupes on &#x60;eventId&#x60;.  |  * Retry-After - Minimum delay in seconds before retrying. <br>  |
| **429** | The connected account&#39;s upstream platform quota is exhausted. Behavior per platform:  - **Reddit:** rate-limits per connected Reddit user (1000 requests per 10-minute window), shared by every operation on that account. Retry after the window resets; repeated calls while exhausted do not succeed and keep the budget spent. - **Google Ads:** writes and reports run on one developer token shared by every Google Ads account on Zernio. It holds Standard access (no daily operations cap), so this only happens when Google throttles the token or your ad account. - **Google Ads envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60; (&#x60;ACCOUNT&#x60; when it is your own ad account&#39;s quota), &#x60;details.resetsAt&#x60; (ISO instant when Google accepts requests again) and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **YouTube Analytics:** reads (channel-insights, demographics, daily-views, video-retention) use the \&quot;Queries per day\&quot; quota of the Google Cloud project the account is connected through, shared with other Zernio customers, so a 429 is not your own volume. Resets at midnight Pacific Time. - **YouTube Analytics envelope:** &#x60;code: rate_limited&#x60;, &#x60;platform: google&#x60;, &#x60;details.quotaExhausted: true&#x60;, &#x60;details.quotaScope: DEVELOPER&#x60;, &#x60;details.resetsAt&#x60; and &#x60;Retry-After&#x60; counting down to it. Retrying earlier cannot succeed. - **Meta ads:** every Meta throttle (codes 4, 17, 32, 613 and business-use-case codes 80000-80014) returns 429 &#x60;rate_limited&#x60;, even when Meta answers HTTP 400. &#x60;Retry-After&#x60; comes from Meta&#39;s &#x60;x-business-use-case-usage&#x60; estimate when sent, else Meta&#39;s 60-second minimum (30 seconds for the one-write-per-30-seconds limit on one object). - **Pinterest ads:** limits per user and app, per category (ads_read, ads_write, ads_analytics). &#x60;Retry-After&#x60; comes from Pinterest&#39;s &#x60;x-ratelimit-reset&#x60; when sent, otherwise 60 seconds. - **TikTok ads:** limits per app and per endpoint (per second, minute and day), answering overage with code 40100 or code 40002 &#x60;OVER_QPS_LIMIT&#x60;. Both return 429 &#x60;rate_limited&#x60; with &#x60;platform: tiktok&#x60; and &#x60;Retry-After: 10&#x60;. Space out bulk reads (e.g. one ad at a time per advertiser) instead of retrying at once.  **TikTok Smart+ review read** (&#x60;GET /v1/ads/{adId}/tiktok-smart-plus-review&#x60;) has its own stricter TikTok quota. After an overage, Zernio answers 429 for that advertiser and connection without calling TikTok for about 60 seconds, then 120, up to 240 while TikTok keeps refusing, each with up to 10% random jitter.  A successful call holds nothing back; the next overage pauses about 60 seconds again. &#x60;Retry-After&#x60; is the time left. The advertiser-wide read (&#x60;GET /v1/ads/tiktok-smart-plus-reviews&#x60;) answers 200 with &#x60;retryAfterSeconds&#x60; and &#x60;refreshState&#x60; instead. Keep one request in flight per advertiser there.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  |


## sendEvents

> SendEvents200Response sendEvents(sendEventsRequest, idempotencyKey)

Send events to every destination

The recommended way to send conversions. Sends conversion events once and forwards them to every destination saved for the profile, ad platforms, CRMs and email, affiliate or custom endpoints alike (see &#x60;POST /v1/events/forwarding-rules&#x60;), or to the &#x60;destinations&#x60; given in the request.  Ads access is included on usage-based plans; legacy plans need the Ads add-on.  ### Forwarding  - Each destination receives the events exactly as &#x60;POST /v1/ads/conversions&#x60; would send them, so the per-platform notes there (hashing, batching, &#x60;eventName&#x60; semantics, dedup on &#x60;eventId&#x60;) apply here too. - A destination saved with &#x60;eventNames&#x60; only receives events with those names. - One destination failing never blocks the others: each one reports its own result.  ### Consent  Send each visitor&#39;s consent on the event (&#x60;events[].consent&#x60;) or for the whole request (&#x60;consent&#x60;), as Google Consent Mode&#39;s four signals. Zernio applies it per destination for visitors in the EEA, the UK and Switzerland, read from &#x60;user.country&#x60; (website events use the visitor&#39;s country):  - A signal left out counts as &#x60;DENIED&#x60;. Zernio has no setting to change this. - Every destination other than Google Ads and Google Analytics (Meta, LinkedIn, TikTok, Pinterest, Reddit, X, Snapchat, Microsoft, OpenAI, AppLovin, and the CRM, email, affiliate and custom-endpoint destinations such as HubSpot, Salesforce, Klaviyo and Mailchimp) gets the event only with &#x60;adUserData: GRANTED&#x60; and neither &#x60;adStorage&#x60; nor &#x60;adPersonalization&#x60; &#x60;DENIED&#x60;. - Google Ads gets every event with &#x60;adUserData&#x60; and &#x60;adPersonalization&#x60; set, a missing one as &#x60;DENIED&#x60;. Google decides what it can use. - Google Analytics gets the event only with &#x60;analyticsStorage: GRANTED&#x60;, with the same ad signals. - An event left out is reported on its destination as &#x60;drops&#x60; (with &#x60;consent_denied&#x60; or &#x60;consent_missing&#x60;), as &#x60;dropped&#x60; on &#x60;GET /v1/events/{eventId}&#x60;, and counted in &#x60;GET /v1/events/overview&#x60;. It is still stored and counted in your results. - Visitors elsewhere, or with no &#x60;user.country&#x60;, are sent as before with the consent they carry.  Zernio applies the consent you send; it does not collect it or give legal advice. Profiles created before this rule started (Nov 2026) keep sending as before until they are switched over.  ### Storage  Zernio also stores each event for the profile&#39;s reporting.  - Email, phone and &#x60;externalId&#x60; are stored only as SHA-256 hashes. - &#x60;sourceUrl&#x60; keeps only its origin, path and attribution parameters (&#x60;utm_*&#x60;, &#x60;zrn&#x60;, &#x60;zcid&#x60;, &#x60;gclid&#x60;, &#x60;gbraid&#x60;, &#x60;wbraid&#x60;, &#x60;fbclid&#x60;, &#x60;ttclid&#x60;, &#x60;twclid&#x60;, &#x60;msclkid&#x60;, &#x60;li_fat_id&#x60;, &#x60;epik&#x60;, &#x60;rdt_cid&#x60;, &#x60;oppref&#x60;, &#x60;aleid&#x60;, &#x60;alart&#x60;), each also under a &#x60;z&#x60;-prefixed copy such as &#x60;zgclid&#x60;. - Events sent with &#x60;testCode&#x60; are forwarded but not stored. - Sending an event again with the same &#x60;eventId&#x60; replaces the stored one. - Keep &#x60;eventId&#x60; the same on every retry of an event, never a new random value per attempt: Zernio and the platforms dedupe on it, while &#x60;Idempotency-Key&#x60; only covers resending the same request. The source record&#39;s id (order, lead or payment id) is the simplest choice. - A stored &#x60;Purchase&#x60;, &#x60;Lead&#x60; or &#x60;QualifiedLead&#x60; tied to one of your campaigns (see &#x60;campaign&#x60; on each event) counts in &#x60;GET /v1/ads/campaign-results&#x60; and in ad rules as &#x60;sales&#x60; and &#x60;revenue&#x60;, &#x60;leads&#x60; or &#x60;qualified_leads&#x60;.  ### Limits  - The request body is limited to 4 MB (413 &#x60;payload_too_large&#x60;), one event to 32 KB of JSON, 16 levels of nesting and 8,192 characters in any text field; &#x60;eventName&#x60; and &#x60;eventId&#x60; to 256 characters (400 with the event&#39;s index in &#x60;param&#x60;). - A 503 means Zernio could not take the events right now: send the same request again after &#x60;Retry-After&#x60;. Destinations skip an event id they already took, so a retry does not double count. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        SendEventsRequest sendEventsRequest = new SendEventsRequest(); // SendEventsRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            SendEvents200Response result = apiInstance.sendEvents(sendEventsRequest, idempotencyKey);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#sendEvents");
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
| **sendEventsRequest** | [**SendEventsRequest**](SendEventsRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

[**SendEvents200Response**](SendEvents200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Events processed. Check each destination for partial failure. |  -  |
| **202** | Stored and queued (&#x60;mode: async&#x60;). &#x60;destinations&#x60; is empty; follow each event on GET /v1/events/{eventId}. |  -  |
| **400** | Invalid body, including a &#x60;test_event_code&#x60; that is not a non-empty string, or &#x60;testCode&#x60; and &#x60;test_event_code&#x60; with different values (&#x60;param: test_event_code&#x60;). |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **409** | Same Idempotency-Key still processing; retry after a short backoff |  -  |
| **413** | The request body is over 4 MB. Nothing was taken: split the events into smaller requests. |  -  |
| **422** | Idempotency-Key reused with a different request |  -  |
| **429** | The request&#39;s events would go over the account&#39;s events-per-minute quota, shared by every API key of the billing account. Nothing was taken: send the same request again after &#x60;Retry-After&#x60;.  The error carries &#x60;code: rate_limited&#x60; and &#x60;details&#x60; with &#x60;scope: events_per_minute&#x60;, &#x60;limit&#x60;, &#x60;requested&#x60; and &#x60;retryAfterSeconds&#x60;.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * RateLimit-Policy - The quota, in events per 60 seconds (&#x60;\&quot;events\&quot;;q&#x3D;&lt;limit&gt;;w&#x3D;60&#x60;). <br>  * RateLimit - Events left and seconds to reset (&#x60;\&quot;events\&quot;;r&#x3D;&lt;remaining&gt;;t&#x3D;&lt;seconds&gt;&#x60;). <br>  |
| **503** | An upstream service or database is temporarily unavailable. Retry after the indicated delay. A timed-out write may have completed upstream; check its outcome before resubmitting. |  * Retry-After - Minimum delay in seconds before retrying. <br>  |

## sendEventsWithHttpInfo

> ApiResponse<SendEvents200Response> sendEvents sendEventsWithHttpInfo(sendEventsRequest, idempotencyKey)

Send events to every destination

The recommended way to send conversions. Sends conversion events once and forwards them to every destination saved for the profile, ad platforms, CRMs and email, affiliate or custom endpoints alike (see &#x60;POST /v1/events/forwarding-rules&#x60;), or to the &#x60;destinations&#x60; given in the request.  Ads access is included on usage-based plans; legacy plans need the Ads add-on.  ### Forwarding  - Each destination receives the events exactly as &#x60;POST /v1/ads/conversions&#x60; would send them, so the per-platform notes there (hashing, batching, &#x60;eventName&#x60; semantics, dedup on &#x60;eventId&#x60;) apply here too. - A destination saved with &#x60;eventNames&#x60; only receives events with those names. - One destination failing never blocks the others: each one reports its own result.  ### Consent  Send each visitor&#39;s consent on the event (&#x60;events[].consent&#x60;) or for the whole request (&#x60;consent&#x60;), as Google Consent Mode&#39;s four signals. Zernio applies it per destination for visitors in the EEA, the UK and Switzerland, read from &#x60;user.country&#x60; (website events use the visitor&#39;s country):  - A signal left out counts as &#x60;DENIED&#x60;. Zernio has no setting to change this. - Every destination other than Google Ads and Google Analytics (Meta, LinkedIn, TikTok, Pinterest, Reddit, X, Snapchat, Microsoft, OpenAI, AppLovin, and the CRM, email, affiliate and custom-endpoint destinations such as HubSpot, Salesforce, Klaviyo and Mailchimp) gets the event only with &#x60;adUserData: GRANTED&#x60; and neither &#x60;adStorage&#x60; nor &#x60;adPersonalization&#x60; &#x60;DENIED&#x60;. - Google Ads gets every event with &#x60;adUserData&#x60; and &#x60;adPersonalization&#x60; set, a missing one as &#x60;DENIED&#x60;. Google decides what it can use. - Google Analytics gets the event only with &#x60;analyticsStorage: GRANTED&#x60;, with the same ad signals. - An event left out is reported on its destination as &#x60;drops&#x60; (with &#x60;consent_denied&#x60; or &#x60;consent_missing&#x60;), as &#x60;dropped&#x60; on &#x60;GET /v1/events/{eventId}&#x60;, and counted in &#x60;GET /v1/events/overview&#x60;. It is still stored and counted in your results. - Visitors elsewhere, or with no &#x60;user.country&#x60;, are sent as before with the consent they carry.  Zernio applies the consent you send; it does not collect it or give legal advice. Profiles created before this rule started (Nov 2026) keep sending as before until they are switched over.  ### Storage  Zernio also stores each event for the profile&#39;s reporting.  - Email, phone and &#x60;externalId&#x60; are stored only as SHA-256 hashes. - &#x60;sourceUrl&#x60; keeps only its origin, path and attribution parameters (&#x60;utm_*&#x60;, &#x60;zrn&#x60;, &#x60;zcid&#x60;, &#x60;gclid&#x60;, &#x60;gbraid&#x60;, &#x60;wbraid&#x60;, &#x60;fbclid&#x60;, &#x60;ttclid&#x60;, &#x60;twclid&#x60;, &#x60;msclkid&#x60;, &#x60;li_fat_id&#x60;, &#x60;epik&#x60;, &#x60;rdt_cid&#x60;, &#x60;oppref&#x60;, &#x60;aleid&#x60;, &#x60;alart&#x60;), each also under a &#x60;z&#x60;-prefixed copy such as &#x60;zgclid&#x60;. - Events sent with &#x60;testCode&#x60; are forwarded but not stored. - Sending an event again with the same &#x60;eventId&#x60; replaces the stored one. - Keep &#x60;eventId&#x60; the same on every retry of an event, never a new random value per attempt: Zernio and the platforms dedupe on it, while &#x60;Idempotency-Key&#x60; only covers resending the same request. The source record&#39;s id (order, lead or payment id) is the simplest choice. - A stored &#x60;Purchase&#x60;, &#x60;Lead&#x60; or &#x60;QualifiedLead&#x60; tied to one of your campaigns (see &#x60;campaign&#x60; on each event) counts in &#x60;GET /v1/ads/campaign-results&#x60; and in ad rules as &#x60;sales&#x60; and &#x60;revenue&#x60;, &#x60;leads&#x60; or &#x60;qualified_leads&#x60;.  ### Limits  - The request body is limited to 4 MB (413 &#x60;payload_too_large&#x60;), one event to 32 KB of JSON, 16 levels of nesting and 8,192 characters in any text field; &#x60;eventName&#x60; and &#x60;eventId&#x60; to 256 characters (400 with the event&#39;s index in &#x60;param&#x60;). - A 503 means Zernio could not take the events right now: send the same request again after &#x60;Retry-After&#x60;. Destinations skip an event id they already took, so a retry does not double count. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        SendEventsRequest sendEventsRequest = new SendEventsRequest(); // SendEventsRequest | 
        String idempotencyKey = "idempotencyKey_example"; // String | Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago. 
        try {
            ApiResponse<SendEvents200Response> response = apiInstance.sendEventsWithHttpInfo(sendEventsRequest, idempotencyKey);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#sendEvents");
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
| **sendEventsRequest** | [**SendEventsRequest**](SendEventsRequest.md)|  | |
| **idempotencyKey** | **String**| Optional client-generated unique key (e.g. a UUID) that makes retries safe.  - Same key + same body: replays the original response. - Same key + different body: 422. - Key still processing: 409.  A request cut off mid-handler (e.g. by a function timeout) can leave its key in progress, answering 409 until the key expires after 24 hours.  On the Ads create, boost and duplicate endpoints, a same-body retry runs again once the cut-off request started more than 15 minutes ago.  | [optional] |

### Return type

ApiResponse<[**SendEvents200Response**](SendEvents200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Events processed. Check each destination for partial failure. |  -  |
| **202** | Stored and queued (&#x60;mode: async&#x60;). &#x60;destinations&#x60; is empty; follow each event on GET /v1/events/{eventId}. |  -  |
| **400** | Invalid body, including a &#x60;test_event_code&#x60; that is not a non-empty string, or &#x60;testCode&#x60; and &#x60;test_event_code&#x60; with different values (&#x60;param: test_event_code&#x60;). |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **409** | Same Idempotency-Key still processing; retry after a short backoff |  -  |
| **413** | The request body is over 4 MB. Nothing was taken: split the events into smaller requests. |  -  |
| **422** | Idempotency-Key reused with a different request |  -  |
| **429** | The request&#39;s events would go over the account&#39;s events-per-minute quota, shared by every API key of the billing account. Nothing was taken: send the same request again after &#x60;Retry-After&#x60;.  The error carries &#x60;code: rate_limited&#x60; and &#x60;details&#x60; with &#x60;scope: events_per_minute&#x60;, &#x60;limit&#x60;, &#x60;requested&#x60; and &#x60;retryAfterSeconds&#x60;.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * RateLimit-Policy - The quota, in events per 60 seconds (&#x60;\&quot;events\&quot;;q&#x3D;&lt;limit&gt;;w&#x3D;60&#x60;). <br>  * RateLimit - Events left and seconds to reset (&#x60;\&quot;events\&quot;;r&#x3D;&lt;remaining&gt;;t&#x3D;&lt;seconds&gt;&#x60;). <br>  |
| **503** | An upstream service or database is temporarily unavailable. Retry after the indicated delay. A timed-out write may have completed upstream; check its outcome before resubmitting. |  * Retry-After - Minimum delay in seconds before retrying. <br>  |


## sendTrackingSiteInstallEmail

> SendTrackingSiteInstallEmail200Response sendTrackingSiteInstallEmail(siteId, sendTrackingSiteInstallEmailRequest)

Email a tracking site&#39;s install line

Emails the site&#39;s snippet, the domain it goes on and a link to the install guide to whoever edits the website, such as a developer or agency.  At most 5 emails per site per hour and 20 per team per day. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        SendTrackingSiteInstallEmailRequest sendTrackingSiteInstallEmailRequest = new SendTrackingSiteInstallEmailRequest(); // SendTrackingSiteInstallEmailRequest | 
        try {
            SendTrackingSiteInstallEmail200Response result = apiInstance.sendTrackingSiteInstallEmail(siteId, sendTrackingSiteInstallEmailRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#sendTrackingSiteInstallEmail");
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
| **siteId** | **String**|  | |
| **sendTrackingSiteInstallEmailRequest** | [**SendTrackingSiteInstallEmailRequest**](SendTrackingSiteInstallEmailRequest.md)|  | |

### Return type

[**SendTrackingSiteInstallEmail200Response**](SendTrackingSiteInstallEmail200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Email sent. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;). |  -  |
| **429** | Too many install emails for this site or team (code &#x60;rate_limited&#x60;), or this API key&#39;s request limit is spent. |  -  |

## sendTrackingSiteInstallEmailWithHttpInfo

> ApiResponse<SendTrackingSiteInstallEmail200Response> sendTrackingSiteInstallEmail sendTrackingSiteInstallEmailWithHttpInfo(siteId, sendTrackingSiteInstallEmailRequest)

Email a tracking site&#39;s install line

Emails the site&#39;s snippet, the domain it goes on and a link to the install guide to whoever edits the website, such as a developer or agency.  At most 5 emails per site per hour and 20 per team per day. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        SendTrackingSiteInstallEmailRequest sendTrackingSiteInstallEmailRequest = new SendTrackingSiteInstallEmailRequest(); // SendTrackingSiteInstallEmailRequest | 
        try {
            ApiResponse<SendTrackingSiteInstallEmail200Response> response = apiInstance.sendTrackingSiteInstallEmailWithHttpInfo(siteId, sendTrackingSiteInstallEmailRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#sendTrackingSiteInstallEmail");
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
| **siteId** | **String**|  | |
| **sendTrackingSiteInstallEmailRequest** | [**SendTrackingSiteInstallEmailRequest**](SendTrackingSiteInstallEmailRequest.md)|  | |

### Return type

ApiResponse<[**SendTrackingSiteInstallEmail200Response**](SendTrackingSiteInstallEmail200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Email sent. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | No site with this id in your workspace (code &#x60;tracking_site_not_found&#x60;). |  -  |
| **429** | Too many install emails for this site or team (code &#x60;rate_limited&#x60;), or this API key&#39;s request limit is spent. |  -  |


## testCustomEndpoint

> TestCustomEndpoint200Response testCustomEndpoint(accountId)

Send a test event to a custom endpoint

Posts one test event (&#x60;test: true&#x60;, &#x60;testCode: ZERNIO_TEST&#x60;) to a custom endpoint connection, signed like every delivery, and returns what the endpoint answered. Nothing is stored. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | The custom endpoint connection's account ID.
        try {
            TestCustomEndpoint200Response result = apiInstance.testCustomEndpoint(accountId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#testCustomEndpoint");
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
| **accountId** | **String**| The custom endpoint connection&#39;s account ID. | |

### Return type

[**TestCustomEndpoint200Response**](TestCustomEndpoint200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | What the endpoint answered |  -  |
| **400** | Invalid request |  -  |
| **401** | Unauthorized, or the connection has no URL or signing secret (code reconnect_required). |  -  |
| **403** | Ads access required (included on usage-based plans; legacy plans need the Ads add-on). |  -  |
| **404** | Account not found. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## testCustomEndpointWithHttpInfo

> ApiResponse<TestCustomEndpoint200Response> testCustomEndpoint testCustomEndpointWithHttpInfo(accountId)

Send a test event to a custom endpoint

Posts one test event (&#x60;test: true&#x60;, &#x60;testCode: ZERNIO_TEST&#x60;) to a custom endpoint connection, signed like every delivery, and returns what the endpoint answered. Nothing is stored. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | The custom endpoint connection's account ID.
        try {
            ApiResponse<TestCustomEndpoint200Response> response = apiInstance.testCustomEndpointWithHttpInfo(accountId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#testCustomEndpoint");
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
| **accountId** | **String**| The custom endpoint connection&#39;s account ID. | |

### Return type

ApiResponse<[**TestCustomEndpoint200Response**](TestCustomEndpoint200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | What the endpoint answered |  -  |
| **400** | Invalid request |  -  |
| **401** | Unauthorized, or the connection has no URL or signing secret (code reconnect_required). |  -  |
| **403** | Ads access required (included on usage-based plans; legacy plans need the Ads add-on). |  -  |
| **404** | Account not found. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## updateAdConversionDestination

> GetAdConversionDestination200Response updateAdConversionDestination(destinationId, updateAdConversionDestinationRequest)

Update a conversion destination

Changes a LinkedIn conversion rule&#39;s name, value, attribution windows, or turns it on or off.  Partial-update a conversion rule. LinkedIn-only today. Whitelisted fields: &#x60;name&#x60;, &#x60;enabled&#x60;, attribution windows, &#x60;valueType&#x60;, &#x60;value&#x60;, &#x60;attributionType&#x60;. The rule&#39;s &#x60;type&#x60; and parent ad account are intentionally not exposed for update. Recreate the rule if those need to change. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String destinationId = "destinationId_example"; // String | 
        UpdateAdConversionDestinationRequest updateAdConversionDestinationRequest = new UpdateAdConversionDestinationRequest(); // UpdateAdConversionDestinationRequest | 
        try {
            GetAdConversionDestination200Response result = apiInstance.updateAdConversionDestination(destinationId, updateAdConversionDestinationRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#updateAdConversionDestination");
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
| **destinationId** | **String**|  | |
| **updateAdConversionDestinationRequest** | [**UpdateAdConversionDestinationRequest**](UpdateAdConversionDestinationRequest.md)|  | |

### Return type

[**GetAdConversionDestination200Response**](GetAdConversionDestination200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Destination updated (re-fetched canonical state) |  -  |
| **400** | Invalid body or LinkedIn validation failure. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support updating destinations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## updateAdConversionDestinationWithHttpInfo

> ApiResponse<GetAdConversionDestination200Response> updateAdConversionDestination updateAdConversionDestinationWithHttpInfo(destinationId, updateAdConversionDestinationRequest)

Update a conversion destination

Changes a LinkedIn conversion rule&#39;s name, value, attribution windows, or turns it on or off.  Partial-update a conversion rule. LinkedIn-only today. Whitelisted fields: &#x60;name&#x60;, &#x60;enabled&#x60;, attribution windows, &#x60;valueType&#x60;, &#x60;value&#x60;, &#x60;attributionType&#x60;. The rule&#39;s &#x60;type&#x60; and parent ad account are intentionally not exposed for update. Recreate the rule if those need to change. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String destinationId = "destinationId_example"; // String | 
        UpdateAdConversionDestinationRequest updateAdConversionDestinationRequest = new UpdateAdConversionDestinationRequest(); // UpdateAdConversionDestinationRequest | 
        try {
            ApiResponse<GetAdConversionDestination200Response> response = apiInstance.updateAdConversionDestinationWithHttpInfo(destinationId, updateAdConversionDestinationRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#updateAdConversionDestination");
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
| **destinationId** | **String**|  | |
| **updateAdConversionDestinationRequest** | [**UpdateAdConversionDestinationRequest**](UpdateAdConversionDestinationRequest.md)|  | |

### Return type

ApiResponse<[**GetAdConversionDestination200Response**](GetAdConversionDestination200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Destination updated (re-fetched canonical state) |  -  |
| **400** | Invalid body or LinkedIn validation failure. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support updating destinations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## updateAdConversionGoals

> UpdateAdConversionGoals200Response updateAdConversionGoals(updateAdConversionGoalsRequest)

Update account conversion goals

Turns bidding on or off for a Google Ads account&#39;s default conversion goals, which campaigns using account goals follow.  Sets &#x60;biddable&#x60; on one or more account-default goals, addressed by category and origin, in one mutate. Campaigns that use account-level goals (&#x60;goalConfigLevel: CUSTOMER&#x60;) follow the change.  Google reports a goal &#x60;category&#x60; or &#x60;origin&#x60; newer than the Google Ads API version Zernio uses as &#x60;UNKNOWN&#x60;. Such a goal cannot be changed through the API.  Sending it in &#x60;goals&#x60; (or sending &#x60;UNSPECIFIED&#x60;) is a 400 naming that goal, before Google is called. Leave it out and change it in Google Ads.  Returns the re-read goal list.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        UpdateAdConversionGoalsRequest updateAdConversionGoalsRequest = new UpdateAdConversionGoalsRequest(); // UpdateAdConversionGoalsRequest | 
        try {
            UpdateAdConversionGoals200Response result = apiInstance.updateAdConversionGoals(updateAdConversionGoalsRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#updateAdConversionGoals");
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
| **updateAdConversionGoalsRequest** | [**UpdateAdConversionGoalsRequest**](UpdateAdConversionGoalsRequest.md)|  | |

### Return type

[**UpdateAdConversionGoals200Response**](UpdateAdConversionGoals200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **200** | Goals updated |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only available on Google Ads accounts |  -  |

## updateAdConversionGoalsWithHttpInfo

> ApiResponse<UpdateAdConversionGoals200Response> updateAdConversionGoals updateAdConversionGoalsWithHttpInfo(updateAdConversionGoalsRequest)

Update account conversion goals

Turns bidding on or off for a Google Ads account&#39;s default conversion goals, which campaigns using account goals follow.  Sets &#x60;biddable&#x60; on one or more account-default goals, addressed by category and origin, in one mutate. Campaigns that use account-level goals (&#x60;goalConfigLevel: CUSTOMER&#x60;) follow the change.  Google reports a goal &#x60;category&#x60; or &#x60;origin&#x60; newer than the Google Ads API version Zernio uses as &#x60;UNKNOWN&#x60;. Such a goal cannot be changed through the API.  Sending it in &#x60;goals&#x60; (or sending &#x60;UNSPECIFIED&#x60;) is a 400 naming that goal, before Google is called. Leave it out and change it in Google Ads.  Returns the re-read goal list.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        UpdateAdConversionGoalsRequest updateAdConversionGoalsRequest = new UpdateAdConversionGoalsRequest(); // UpdateAdConversionGoalsRequest | 
        try {
            ApiResponse<UpdateAdConversionGoals200Response> response = apiInstance.updateAdConversionGoalsWithHttpInfo(updateAdConversionGoalsRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#updateAdConversionGoals");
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
| **updateAdConversionGoalsRequest** | [**UpdateAdConversionGoalsRequest**](UpdateAdConversionGoalsRequest.md)|  | |

### Return type

ApiResponse<[**UpdateAdConversionGoals200Response**](UpdateAdConversionGoals200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **200** | Goals updated |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only available on Google Ads accounts |  -  |


## updateConversionAction

> UpdateConversionAction200Response updateConversionAction(actionId, updateConversionActionRequest)

Update a conversion action&#39;s settings

Changes a Google Ads conversion action&#39;s settings, such as primary or secondary, counting, value and lookback windows, or removes or restores it.  Updates a Google Ads conversion action in one mutate, each field sent written on its own update mask leaf so omitted fields keep their value. Send at least one field.  &#x60;primaryForGoal&#x60; sets &#x60;primary_for_goal&#x60;: a primary action counts toward its goal&#39;s bidding and the Conversions column; a secondary one is observation-only (All conversions). &#x60;countingType&#x60;, &#x60;category&#x60;, the value settings (&#x60;defaultValue&#x60;, &#x60;defaultCurrency&#x60;, &#x60;alwaysUseDefaultValue&#x60;) and the click-through / view-through lookback windows map to the same-named conversion_action fields.  &#x60;status: REMOVED&#x60; removes the action (Google keeps it, with its history, as REMOVED) and must be sent alone; &#x60;status: ENABLED&#x60; restores a removed action. Google refuses HIDDEN on website actions, so it is not offered.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String actionId = "actionId_example"; // String | Google conversion action id
        UpdateConversionActionRequest updateConversionActionRequest = new UpdateConversionActionRequest(); // UpdateConversionActionRequest | 
        try {
            UpdateConversionAction200Response result = apiInstance.updateConversionAction(actionId, updateConversionActionRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#updateConversionAction");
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
| **actionId** | **String**| Google conversion action id | |
| **updateConversionActionRequest** | [**UpdateConversionActionRequest**](UpdateConversionActionRequest.md)|  | |

### Return type

[**UpdateConversionAction200Response**](UpdateConversionAction200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **200** | Action updated |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only available on Google Ads accounts |  -  |

## updateConversionActionWithHttpInfo

> ApiResponse<UpdateConversionAction200Response> updateConversionAction updateConversionActionWithHttpInfo(actionId, updateConversionActionRequest)

Update a conversion action&#39;s settings

Changes a Google Ads conversion action&#39;s settings, such as primary or secondary, counting, value and lookback windows, or removes or restores it.  Updates a Google Ads conversion action in one mutate, each field sent written on its own update mask leaf so omitted fields keep their value. Send at least one field.  &#x60;primaryForGoal&#x60; sets &#x60;primary_for_goal&#x60;: a primary action counts toward its goal&#39;s bidding and the Conversions column; a secondary one is observation-only (All conversions). &#x60;countingType&#x60;, &#x60;category&#x60;, the value settings (&#x60;defaultValue&#x60;, &#x60;defaultCurrency&#x60;, &#x60;alwaysUseDefaultValue&#x60;) and the click-through / view-through lookback windows map to the same-named conversion_action fields.  &#x60;status: REMOVED&#x60; removes the action (Google keeps it, with its history, as REMOVED) and must be sent alone; &#x60;status: ENABLED&#x60; restores a removed action. Google refuses HIDDEN on website actions, so it is not offered.

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String actionId = "actionId_example"; // String | Google conversion action id
        UpdateConversionActionRequest updateConversionActionRequest = new UpdateConversionActionRequest(); // UpdateConversionActionRequest | 
        try {
            ApiResponse<UpdateConversionAction200Response> response = apiInstance.updateConversionActionWithHttpInfo(actionId, updateConversionActionRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#updateConversionAction");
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
| **actionId** | **String**| Google conversion action id | |
| **updateConversionActionRequest** | [**UpdateConversionActionRequest**](UpdateConversionActionRequest.md)|  | |

### Return type

ApiResponse<[**UpdateConversionAction200Response**](UpdateConversionAction200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **200** | Action updated |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only available on Google Ads accounts |  -  |


## updateConversionDestination

> GetAdConversionDestination200Response updateConversionDestination(accountId, destinationId, updateConversionDestinationRequest)

Update a conversion destination

The first path of &#x60;PATCH /v1/ads/conversions/destinations/{destinationId}&#x60; (&#x60;updateAdConversionDestination&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String destinationId = "destinationId_example"; // String | 
        UpdateConversionDestinationRequest updateConversionDestinationRequest = new UpdateConversionDestinationRequest(); // UpdateConversionDestinationRequest | 
        try {
            GetAdConversionDestination200Response result = apiInstance.updateConversionDestination(accountId, destinationId, updateConversionDestinationRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#updateConversionDestination");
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
| **destinationId** | **String**|  | |
| **updateConversionDestinationRequest** | [**UpdateConversionDestinationRequest**](UpdateConversionDestinationRequest.md)|  | |

### Return type

[**GetAdConversionDestination200Response**](GetAdConversionDestination200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Destination updated (re-fetched canonical state) |  -  |
| **400** | Invalid body or LinkedIn validation failure. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support updating destinations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |

## updateConversionDestinationWithHttpInfo

> ApiResponse<GetAdConversionDestination200Response> updateConversionDestination updateConversionDestinationWithHttpInfo(accountId, destinationId, updateConversionDestinationRequest)

Update a conversion destination

The first path of &#x60;PATCH /v1/ads/conversions/destinations/{destinationId}&#x60; (&#x60;updateAdConversionDestination&#x60;), which does the same with &#x60;accountId&#x60; as a parameter. It keeps working. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String accountId = "accountId_example"; // String | 
        String destinationId = "destinationId_example"; // String | 
        UpdateConversionDestinationRequest updateConversionDestinationRequest = new UpdateConversionDestinationRequest(); // UpdateConversionDestinationRequest | 
        try {
            ApiResponse<GetAdConversionDestination200Response> response = apiInstance.updateConversionDestinationWithHttpInfo(accountId, destinationId, updateConversionDestinationRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#updateConversionDestination");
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
| **destinationId** | **String**|  | |
| **updateConversionDestinationRequest** | [**UpdateConversionDestinationRequest**](UpdateConversionDestinationRequest.md)|  | |

### Return type

ApiResponse<[**GetAdConversionDestination200Response**](GetAdConversionDestination200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **200** | Destination updated (re-fetched canonical state) |  -  |
| **400** | Invalid body or LinkedIn validation failure. |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access (legacy plans need the Ads add-on) or LinkedIn reconnect required.  Also returned with code &#x60;ad_account_not_selected&#x60; when the connection has selected ad accounts and the targeted ad account is not among them. &#x60;details&#x60; carries &#x60;accountId&#x60;, &#x60;adAccountId&#x60; and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (GET /v1/connect/{platform}/ads with adAccountIds, which replaces the selection), or use a connection that has it selected. |  -  |
| **404** | The account or requested resource was not found or is not accessible. An account ID may have been disconnected and removed. Read GET /v1/accounts for current account IDs. |  -  |
| **405** | Platform does not support updating destinations. |  -  |
| **429** | LinkedIn rate limit hit. Retry with backoff.  Also sent when the request is over this API key&#39;s own request limit (see &#x60;ApiKeyRateLimited&#x60;): the body is then &#x60;ApiKeyRateLimitError&#x60;, with &#x60;Retry-After&#x60; and &#x60;X-RateLimit-*&#x60; headers. |  -  |


## updateCustomConversionGoal

> UpdateCustomConversionGoal200Response updateCustomConversionGoal(goalId, updateCustomConversionGoalRequest)

Update a custom conversion goal

Renames a Google Ads custom conversion goal or replaces the conversion actions in it.  Returns the re-read goal. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String goalId = "goalId_example"; // String | Google custom conversion goal id
        UpdateCustomConversionGoalRequest updateCustomConversionGoalRequest = new UpdateCustomConversionGoalRequest(); // UpdateCustomConversionGoalRequest | 
        try {
            UpdateCustomConversionGoal200Response result = apiInstance.updateCustomConversionGoal(goalId, updateCustomConversionGoalRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#updateCustomConversionGoal");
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
| **goalId** | **String**| Google custom conversion goal id | |
| **updateCustomConversionGoalRequest** | [**UpdateCustomConversionGoalRequest**](UpdateCustomConversionGoalRequest.md)|  | |

### Return type

[**UpdateCustomConversionGoal200Response**](UpdateCustomConversionGoal200Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **200** | Custom goal updated |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | Goal not found on this customer, or account unavailable |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only available on Google Ads accounts |  -  |

## updateCustomConversionGoalWithHttpInfo

> ApiResponse<UpdateCustomConversionGoal200Response> updateCustomConversionGoal updateCustomConversionGoalWithHttpInfo(goalId, updateCustomConversionGoalRequest)

Update a custom conversion goal

Renames a Google Ads custom conversion goal or replaces the conversion actions in it.  Returns the re-read goal. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String goalId = "goalId_example"; // String | Google custom conversion goal id
        UpdateCustomConversionGoalRequest updateCustomConversionGoalRequest = new UpdateCustomConversionGoalRequest(); // UpdateCustomConversionGoalRequest | 
        try {
            ApiResponse<UpdateCustomConversionGoal200Response> response = apiInstance.updateCustomConversionGoalWithHttpInfo(goalId, updateCustomConversionGoalRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#updateCustomConversionGoal");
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
| **goalId** | **String**| Google custom conversion goal id | |
| **updateCustomConversionGoalRequest** | [**UpdateCustomConversionGoalRequest**](UpdateCustomConversionGoalRequest.md)|  | |

### Return type

ApiResponse<[**UpdateCustomConversionGoal200Response**](UpdateCustomConversionGoal200Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Sent with &#x60;stage: true&#x60;. The change was validated and stored, and nothing was written to the ad network. |  -  |
| **200** | Custom goal updated |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Code &#x60;ad_account_not_selected&#x60;. The connection has selected ad accounts (its ad-account scope, set with the dashboard picker or GET /v1/connect/{platform}/ads with adAccountIds) and the targeted ad account is not among them. The connection may not act on it, even though its token can reach it.  &#x60;details&#x60; carries &#x60;accountId&#x60; (the connection), &#x60;adAccountId&#x60; (the refused ad account) and &#x60;selectedAdAccountIds&#x60;.  Fix: add the ad account to the selection (adAccountIds replaces the whole selection, so pass the ids already selected plus this one) or use a connection that has it selected. Connections without a selection keep reaching every ad account their token can manage.  |  -  |
| **404** | Goal not found on this customer, or account unavailable |  -  |
| **409** | The account exists but is inactive or needs reconnection. Reconnect it, then read GET /v1/accounts for its current account ID before retrying. Code: ads_connection_required. |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **501** | Only available on Google Ads accounts |  -  |


## updateForwardingRule

> CreateForwardingRule201Response updateForwardingRule(ruleId, updateForwardingRuleRequest)

Update a forwarding rule

Changes the fields you send and keeps the others. Send &#x60;eventNameMap: null&#x60; to stop renaming, &#x60;valueOverride: { \&quot;mode\&quot;: \&quot;original\&quot; }&#x60; to send the event&#39;s own value again, and &#x60;valueCondition: null&#x60; to forward whatever the value. &#x60;eventValues&#x60; replaces the whole map; &#x60;null&#x60; or &#x60;{}&#x60; clears it.  &#x60;apiSecret&#x60; replaces the secret of a rule whose destination needs one, such as a Google Analytics data stream&#39;s Measurement Protocol API secret. Events that name the stream in &#x60;destinations&#x60; on &#x60;POST /v1/events&#x60; use it too.  Before saving, Zernio sends one hit to Google&#39;s validation server; Google does not confirm the secret itself, so check GA4 Realtime after the next events. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String ruleId = "ruleId_example"; // String | The rule `id`.
        UpdateForwardingRuleRequest updateForwardingRuleRequest = new UpdateForwardingRuleRequest(); // UpdateForwardingRuleRequest | 
        try {
            CreateForwardingRule201Response result = apiInstance.updateForwardingRule(ruleId, updateForwardingRuleRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#updateForwardingRule");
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
| **ruleId** | **String**| The rule &#x60;id&#x60;. | |
| **updateForwardingRuleRequest** | [**UpdateForwardingRuleRequest**](UpdateForwardingRuleRequest.md)|  | |

### Return type

[**CreateForwardingRule201Response**](CreateForwardingRule201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Rule saved. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |

## updateForwardingRuleWithHttpInfo

> ApiResponse<CreateForwardingRule201Response> updateForwardingRule updateForwardingRuleWithHttpInfo(ruleId, updateForwardingRuleRequest)

Update a forwarding rule

Changes the fields you send and keeps the others. Send &#x60;eventNameMap: null&#x60; to stop renaming, &#x60;valueOverride: { \&quot;mode\&quot;: \&quot;original\&quot; }&#x60; to send the event&#39;s own value again, and &#x60;valueCondition: null&#x60; to forward whatever the value. &#x60;eventValues&#x60; replaces the whole map; &#x60;null&#x60; or &#x60;{}&#x60; clears it.  &#x60;apiSecret&#x60; replaces the secret of a rule whose destination needs one, such as a Google Analytics data stream&#39;s Measurement Protocol API secret. Events that name the stream in &#x60;destinations&#x60; on &#x60;POST /v1/events&#x60; use it too.  Before saving, Zernio sends one hit to Google&#39;s validation server; Google does not confirm the secret itself, so check GA4 Realtime after the next events. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String ruleId = "ruleId_example"; // String | The rule `id`.
        UpdateForwardingRuleRequest updateForwardingRuleRequest = new UpdateForwardingRuleRequest(); // UpdateForwardingRuleRequest | 
        try {
            ApiResponse<CreateForwardingRule201Response> response = apiInstance.updateForwardingRuleWithHttpInfo(ruleId, updateForwardingRuleRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#updateForwardingRule");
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
| **ruleId** | **String**| The rule &#x60;id&#x60;. | |
| **updateForwardingRuleRequest** | [**UpdateForwardingRuleRequest**](UpdateForwardingRuleRequest.md)|  | |

### Return type

ApiResponse<[**CreateForwardingRule201Response**](CreateForwardingRule201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Rule saved. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | Ads access required (code &#x60;ads_addon_required&#x60;). Legacy plans need the Ads add-on; included by default on usage-based plans. |  -  |
| **404** | Resource not found |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |


## updateTrackingSite

> CreateTrackingSite201Response updateTrackingSite(siteId, updateTrackingSiteRequest)

Update a tracking site

Changes the site&#39;s name, domains, consent mode, custom subdomain or own-domain path. Send at least one field.  &#x60;customHostname&#x60; sets a subdomain of the site, such as &#x60;t.brand.com&#x60;; create the CNAME in &#x60;customHostname.dnsRecord&#x60;. The snippet switches to it once its status is &#x60;active&#x60;. &#x60;null&#x60; removes it.  &#x60;proxyPath&#x60; serves the tag from a path of the site itself, such as &#x60;brand.com/zt&#x60;, through a proxy on your server. The response&#39;s &#x60;proxy.secret&#x60; signs what the proxy forwards. &#x60;null&#x60; removes it.  &#x60;googleTagIds&#x60; lists the site&#39;s own Google tags that the same proxy relays to Google&#39;s tag gateway. Load each from its &#x60;proxy.googleTags[].src&#x60; instead of googletagmanager.com. &#x60;null&#x60; or an empty list removes them.  &#x60;pixels&#x60; lists the ad pixels the tag loads for you. In the EEA, UK and Switzerland none loads until the visitor accepts on the site&#39;s consent banner. Elsewhere &#x60;consentMode&#x60; decides. Remove your own copy of each pixel, or it fires twice. &#x60;null&#x60; or an empty list removes them.  &#x60;consentModeBridge&#x60; writes the banner&#39;s answer into Google Consent Mode v2. The tag reads OneTrust, Cookiebot, Usercentrics, Didomi, Shopify&#39;s privacy banner and any IAB TCF v2 banner. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        UpdateTrackingSiteRequest updateTrackingSiteRequest = new UpdateTrackingSiteRequest(); // UpdateTrackingSiteRequest | 
        try {
            CreateTrackingSite201Response result = apiInstance.updateTrackingSite(siteId, updateTrackingSiteRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#updateTrackingSite");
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
| **siteId** | **String**|  | |
| **updateTrackingSiteRequest** | [**UpdateTrackingSiteRequest**](UpdateTrackingSiteRequest.md)|  | |

### Return type

[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The updated site. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | Resource not found |  -  |
| **409** | Another site already uses this subdomain (code &#x60;custom_hostname_taken&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **502** | The subdomain could not be registered for now (code &#x60;provider_unavailable&#x60;). Try again. |  -  |

## updateTrackingSiteWithHttpInfo

> ApiResponse<CreateTrackingSite201Response> updateTrackingSite updateTrackingSiteWithHttpInfo(siteId, updateTrackingSiteRequest)

Update a tracking site

Changes the site&#39;s name, domains, consent mode, custom subdomain or own-domain path. Send at least one field.  &#x60;customHostname&#x60; sets a subdomain of the site, such as &#x60;t.brand.com&#x60;; create the CNAME in &#x60;customHostname.dnsRecord&#x60;. The snippet switches to it once its status is &#x60;active&#x60;. &#x60;null&#x60; removes it.  &#x60;proxyPath&#x60; serves the tag from a path of the site itself, such as &#x60;brand.com/zt&#x60;, through a proxy on your server. The response&#39;s &#x60;proxy.secret&#x60; signs what the proxy forwards. &#x60;null&#x60; removes it.  &#x60;googleTagIds&#x60; lists the site&#39;s own Google tags that the same proxy relays to Google&#39;s tag gateway. Load each from its &#x60;proxy.googleTags[].src&#x60; instead of googletagmanager.com. &#x60;null&#x60; or an empty list removes them.  &#x60;pixels&#x60; lists the ad pixels the tag loads for you. In the EEA, UK and Switzerland none loads until the visitor accepts on the site&#39;s consent banner. Elsewhere &#x60;consentMode&#x60; decides. Remove your own copy of each pixel, or it fires twice. &#x60;null&#x60; or an empty list removes them.  &#x60;consentModeBridge&#x60; writes the banner&#39;s answer into Google Consent Mode v2. The tag reads OneTrust, Cookiebot, Usercentrics, Didomi, Shopify&#39;s privacy banner and any IAB TCF v2 banner. 

### Example

```java
// Import classes:
import dev.zernio.ApiClient;
import dev.zernio.ApiException;
import dev.zernio.ApiResponse;
import dev.zernio.Configuration;
import dev.zernio.auth.*;
import dev.zernio.models.*;
import dev.zernio.api.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://zernio.com/api");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String siteId = "siteId_example"; // String | 
        UpdateTrackingSiteRequest updateTrackingSiteRequest = new UpdateTrackingSiteRequest(); // UpdateTrackingSiteRequest | 
        try {
            ApiResponse<CreateTrackingSite201Response> response = apiInstance.updateTrackingSiteWithHttpInfo(siteId, updateTrackingSiteRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#updateTrackingSite");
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
| **siteId** | **String**|  | |
| **updateTrackingSiteRequest** | [**UpdateTrackingSiteRequest**](UpdateTrackingSiteRequest.md)|  | |

### Return type

ApiResponse<[**CreateTrackingSite201Response**](CreateTrackingSite201Response.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The updated site. |  -  |
| **400** | Invalid request |  -  |
| **401** | Missing or invalid API key. &#x60;code&#x60; is &#x60;missing_credentials&#x60; when no Authorization header was sent and &#x60;invalid_credentials&#x60; when the key is unknown, revoked or expired. |  -  |
| **403** | The API key is a restricted key (zrk_ prefix) and may not perform this operation. Five cases:  1. The operation&#39;s resource group (see the operation&#39;s x-resource-group) is disabled on the key. Fix: create a key with the group enabled in the dashboard API keys tab and revoke the old one. 2. The operation is admin-plane (x-resource-group admin-plane: API keys, invites, connected apps, member identity), never grantable to restricted keys. The error reads \&quot;Restricted API keys cannot manage API keys, invites, or member identity.\&quot; Fix: a full-access key or the dashboard, never a new restricted key. 3. On webhook subscription writes, delivery-log reads and replays, a named event maps to a resource group the key does not hold. A restricted key can never create or edit a subscription broader than itself (a no-messages key cannot subscribe to, test-fire, redeliver or read logs for message.* events). 4. The key, or a connected app&#39;s grant, can only read the operation&#39;s resource group and the operation writes (POST, PATCH, PUT or DELETE). The error reads \&quot;... can only read the &#39;&lt;group&gt;&#39; resource group\&quot;. Fix: a read-write key with the group enabled, or reconnect the app and grant it write access. 5. The key was handed over (shared with an integration): it reads, publishes and sends, and every other write is refused. The error reads \&quot;A handed-over API key can only read and publish.\&quot; Fix: a current key from the dashboard.  |  -  |
| **404** | Resource not found |  -  |
| **409** | Another site already uses this subdomain (code &#x60;custom_hostname_taken&#x60;). |  -  |
| **429** | Every request authenticated with an API key or OAuth token counts against its per-minute limit (shared by the team, or by the workspace for a workspace key). Over it, the request is refused before anything runs and can be sent again unchanged.  A few analytics reads count per second instead.  &#x60;Retry-After&#x60; gives the seconds to wait. Responses that went through the limiter carry &#x60;X-RateLimit-Limit&#x60;, &#x60;X-RateLimit-Remaining&#x60; and &#x60;X-RateLimit-Reset&#x60; (Unix seconds) when it reported its counters, so a client can slow down before reaching the limit.  Some routes have a tighter limit of their own (polling and analytics reads): &#x60;details.scope&#x60; and &#x60;details.window&#x60; then name it. A route with its own limit for callers without a key (or for one action) answers with the standard error body instead.  |  * Retry-After - Seconds to wait before sending the request again. <br>  * X-RateLimit-Limit - Requests allowed in the window. <br>  * X-RateLimit-Remaining - Requests left in the window. <br>  * X-RateLimit-Reset - When the window resets, in Unix seconds. <br>  |
| **502** | The subdomain could not be registered for now (code &#x60;provider_unavailable&#x60;). Try again. |  -  |

