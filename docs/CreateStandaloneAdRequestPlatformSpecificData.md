

# CreateStandaloneAdRequestPlatformSpecificData

Platform-specific options. The platform is derived from `accountId`; options for a different platform return a 400.  LinkedIn (campaign bidding and delivery controls), Meta (the bid trio), Amazon Ads (required: the ad product, products, creative and targeting), AppLovin (the campaign and creative set), Apple Ads (the app and the ad group's max CPT, Search Match and devices) and TikTok (`placements`, see `TikTokAdsPlatformData`) have options today.  **Amazon Ads**: see `AmazonAdsPlatformData`. Amazon has no dry run, so `validateOnly` returns a 501.  **Apple Ads**: see `AppleAdsPlatformData`. `defaultBid` is required, and `appId` too on a new campaign.  **AppLovin**  - Not available yet: AppLovin has not given Zernio access to its Campaign Management API, so an AppLovin create or change answers 403 `platform_not_available_yet`. - A new campaign needs `campaignType` (`APP` or `WEB`), the goal and, for an app, `os`, `packageName` and `tracking`. With `existingCampaignId`, only the creative set fields (`assets`, `languages`, `brandInfo`) apply. - Zernio checks every documented AppLovin rule (goal value limits, ROAS day targets, US-only regions and metros, the asset combination, brand info lengths) before calling AppLovin, because 100 refused calls in five minutes lock the AppLovin account for a day. `validateOnly` runs those checks and calls nothing.  **Meta**  - `bidStrategy`, `bidAmount` and `roasAverageFloor` may be sent here instead of at the root (the preferred home going forward). Sending them in BOTH places returns a 400 (`mutually_exclusive_fields`). - Sending any bid field in `adSetId` attach mode is a 400 (the ad set already has its bid). - `dailyMinSpendTarget` / `lifetimeMinSpendTarget` set the new ad set's minimum spend and live here only; also rejected in `adSetId` attach mode. 

## oneOf schemas
* [AmazonAdsPlatformData](AmazonAdsPlatformData.md)
* [AppLovinAdsPlatformData](AppLovinAdsPlatformData.md)
* [AppleAdsPlatformData](AppleAdsPlatformData.md)
* [LinkedInAdsPlatformData](LinkedInAdsPlatformData.md)
* [MetaAdsPlatformData](MetaAdsPlatformData.md)
* [TikTokAdsPlatformData](TikTokAdsPlatformData.md)

## Example
```java
// Import classes:
import dev.zernio.model.CreateStandaloneAdRequestPlatformSpecificData;
import dev.zernio.model.AmazonAdsPlatformData;
import dev.zernio.model.AppLovinAdsPlatformData;
import dev.zernio.model.AppleAdsPlatformData;
import dev.zernio.model.LinkedInAdsPlatformData;
import dev.zernio.model.MetaAdsPlatformData;
import dev.zernio.model.TikTokAdsPlatformData;

public class Example {
    public static void main(String[] args) {
        CreateStandaloneAdRequestPlatformSpecificData exampleCreateStandaloneAdRequestPlatformSpecificData = new CreateStandaloneAdRequestPlatformSpecificData();

        // create a new AmazonAdsPlatformData
        AmazonAdsPlatformData exampleAmazonAdsPlatformData = new AmazonAdsPlatformData();
        // set CreateStandaloneAdRequestPlatformSpecificData to AmazonAdsPlatformData
        exampleCreateStandaloneAdRequestPlatformSpecificData.setActualInstance(exampleAmazonAdsPlatformData);
        // to get back the AmazonAdsPlatformData set earlier
        AmazonAdsPlatformData testAmazonAdsPlatformData = (AmazonAdsPlatformData) exampleCreateStandaloneAdRequestPlatformSpecificData.getActualInstance();

        // create a new AppLovinAdsPlatformData
        AppLovinAdsPlatformData exampleAppLovinAdsPlatformData = new AppLovinAdsPlatformData();
        // set CreateStandaloneAdRequestPlatformSpecificData to AppLovinAdsPlatformData
        exampleCreateStandaloneAdRequestPlatformSpecificData.setActualInstance(exampleAppLovinAdsPlatformData);
        // to get back the AppLovinAdsPlatformData set earlier
        AppLovinAdsPlatformData testAppLovinAdsPlatformData = (AppLovinAdsPlatformData) exampleCreateStandaloneAdRequestPlatformSpecificData.getActualInstance();

        // create a new AppleAdsPlatformData
        AppleAdsPlatformData exampleAppleAdsPlatformData = new AppleAdsPlatformData();
        // set CreateStandaloneAdRequestPlatformSpecificData to AppleAdsPlatformData
        exampleCreateStandaloneAdRequestPlatformSpecificData.setActualInstance(exampleAppleAdsPlatformData);
        // to get back the AppleAdsPlatformData set earlier
        AppleAdsPlatformData testAppleAdsPlatformData = (AppleAdsPlatformData) exampleCreateStandaloneAdRequestPlatformSpecificData.getActualInstance();

        // create a new LinkedInAdsPlatformData
        LinkedInAdsPlatformData exampleLinkedInAdsPlatformData = new LinkedInAdsPlatformData();
        // set CreateStandaloneAdRequestPlatformSpecificData to LinkedInAdsPlatformData
        exampleCreateStandaloneAdRequestPlatformSpecificData.setActualInstance(exampleLinkedInAdsPlatformData);
        // to get back the LinkedInAdsPlatformData set earlier
        LinkedInAdsPlatformData testLinkedInAdsPlatformData = (LinkedInAdsPlatformData) exampleCreateStandaloneAdRequestPlatformSpecificData.getActualInstance();

        // create a new MetaAdsPlatformData
        MetaAdsPlatformData exampleMetaAdsPlatformData = new MetaAdsPlatformData();
        // set CreateStandaloneAdRequestPlatformSpecificData to MetaAdsPlatformData
        exampleCreateStandaloneAdRequestPlatformSpecificData.setActualInstance(exampleMetaAdsPlatformData);
        // to get back the MetaAdsPlatformData set earlier
        MetaAdsPlatformData testMetaAdsPlatformData = (MetaAdsPlatformData) exampleCreateStandaloneAdRequestPlatformSpecificData.getActualInstance();

        // create a new TikTokAdsPlatformData
        TikTokAdsPlatformData exampleTikTokAdsPlatformData = new TikTokAdsPlatformData();
        // set CreateStandaloneAdRequestPlatformSpecificData to TikTokAdsPlatformData
        exampleCreateStandaloneAdRequestPlatformSpecificData.setActualInstance(exampleTikTokAdsPlatformData);
        // to get back the TikTokAdsPlatformData set earlier
        TikTokAdsPlatformData testTikTokAdsPlatformData = (TikTokAdsPlatformData) exampleCreateStandaloneAdRequestPlatformSpecificData.getActualInstance();
    }
}
```


