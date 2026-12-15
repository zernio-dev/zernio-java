

# CreateAdCampaignRequestPlatformSpecificData

Amazon Ads, AppLovin and Apple Ads only, 400 elsewhere.  - Amazon Ads (required): the ad product and its campaign settings. - AppLovin: the campaign type, app or website, goal, bidding and tracking; its creative set fields do not apply here. - Apple Ads (required): `appId`, the App Store id of the app, plus the optional Sapin Law answer `frenchBusiness` and invoice contacts `invoiceDetail` (`AppleAdsCampaignPlatformData`); the ad group fields do not apply here.

## oneOf schemas
* [AmazonAdsCampaignPlatformData](AmazonAdsCampaignPlatformData.md)
* [AppLovinAdsPlatformData](AppLovinAdsPlatformData.md)
* [AppleAdsCampaignPlatformData](AppleAdsCampaignPlatformData.md)

## Example
```java
// Import classes:
import dev.zernio.model.CreateAdCampaignRequestPlatformSpecificData;
import dev.zernio.model.AmazonAdsCampaignPlatformData;
import dev.zernio.model.AppLovinAdsPlatformData;
import dev.zernio.model.AppleAdsCampaignPlatformData;

public class Example {
    public static void main(String[] args) {
        CreateAdCampaignRequestPlatformSpecificData exampleCreateAdCampaignRequestPlatformSpecificData = new CreateAdCampaignRequestPlatformSpecificData();

        // create a new AmazonAdsCampaignPlatformData
        AmazonAdsCampaignPlatformData exampleAmazonAdsCampaignPlatformData = new AmazonAdsCampaignPlatformData();
        // set CreateAdCampaignRequestPlatformSpecificData to AmazonAdsCampaignPlatformData
        exampleCreateAdCampaignRequestPlatformSpecificData.setActualInstance(exampleAmazonAdsCampaignPlatformData);
        // to get back the AmazonAdsCampaignPlatformData set earlier
        AmazonAdsCampaignPlatformData testAmazonAdsCampaignPlatformData = (AmazonAdsCampaignPlatformData) exampleCreateAdCampaignRequestPlatformSpecificData.getActualInstance();

        // create a new AppLovinAdsPlatformData
        AppLovinAdsPlatformData exampleAppLovinAdsPlatformData = new AppLovinAdsPlatformData();
        // set CreateAdCampaignRequestPlatformSpecificData to AppLovinAdsPlatformData
        exampleCreateAdCampaignRequestPlatformSpecificData.setActualInstance(exampleAppLovinAdsPlatformData);
        // to get back the AppLovinAdsPlatformData set earlier
        AppLovinAdsPlatformData testAppLovinAdsPlatformData = (AppLovinAdsPlatformData) exampleCreateAdCampaignRequestPlatformSpecificData.getActualInstance();

        // create a new AppleAdsCampaignPlatformData
        AppleAdsCampaignPlatformData exampleAppleAdsCampaignPlatformData = new AppleAdsCampaignPlatformData();
        // set CreateAdCampaignRequestPlatformSpecificData to AppleAdsCampaignPlatformData
        exampleCreateAdCampaignRequestPlatformSpecificData.setActualInstance(exampleAppleAdsCampaignPlatformData);
        // to get back the AppleAdsCampaignPlatformData set earlier
        AppleAdsCampaignPlatformData testAppleAdsCampaignPlatformData = (AppleAdsCampaignPlatformData) exampleCreateAdCampaignRequestPlatformSpecificData.getActualInstance();
    }
}
```


