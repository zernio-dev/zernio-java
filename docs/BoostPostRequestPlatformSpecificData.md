

# BoostPostRequestPlatformSpecificData

Platform-specific options. The platform is derived from `accountId`; sending options for a different platform returns a 400. LinkedIn (campaign bidding and delivery controls), Meta (the bid trio) and TikTok (`placements`) have options today.  **Meta**: `bidStrategy`, `bidAmount` and `roasAverageFloor` may be sent here instead of at the root, which is the preferred home going forward. Sending the bid fields in BOTH places returns a 400 (`mutually_exclusive_fields`). 

## oneOf schemas
* [LinkedInAdsPlatformData](LinkedInAdsPlatformData.md)
* [MetaAdsPlatformData](MetaAdsPlatformData.md)
* [TikTokAdsPlatformData](TikTokAdsPlatformData.md)

## Example
```java
// Import classes:
import dev.zernio.model.BoostPostRequestPlatformSpecificData;
import dev.zernio.model.LinkedInAdsPlatformData;
import dev.zernio.model.MetaAdsPlatformData;
import dev.zernio.model.TikTokAdsPlatformData;

public class Example {
    public static void main(String[] args) {
        BoostPostRequestPlatformSpecificData exampleBoostPostRequestPlatformSpecificData = new BoostPostRequestPlatformSpecificData();

        // create a new LinkedInAdsPlatformData
        LinkedInAdsPlatformData exampleLinkedInAdsPlatformData = new LinkedInAdsPlatformData();
        // set BoostPostRequestPlatformSpecificData to LinkedInAdsPlatformData
        exampleBoostPostRequestPlatformSpecificData.setActualInstance(exampleLinkedInAdsPlatformData);
        // to get back the LinkedInAdsPlatformData set earlier
        LinkedInAdsPlatformData testLinkedInAdsPlatformData = (LinkedInAdsPlatformData) exampleBoostPostRequestPlatformSpecificData.getActualInstance();

        // create a new MetaAdsPlatformData
        MetaAdsPlatformData exampleMetaAdsPlatformData = new MetaAdsPlatformData();
        // set BoostPostRequestPlatformSpecificData to MetaAdsPlatformData
        exampleBoostPostRequestPlatformSpecificData.setActualInstance(exampleMetaAdsPlatformData);
        // to get back the MetaAdsPlatformData set earlier
        MetaAdsPlatformData testMetaAdsPlatformData = (MetaAdsPlatformData) exampleBoostPostRequestPlatformSpecificData.getActualInstance();

        // create a new TikTokAdsPlatformData
        TikTokAdsPlatformData exampleTikTokAdsPlatformData = new TikTokAdsPlatformData();
        // set BoostPostRequestPlatformSpecificData to TikTokAdsPlatformData
        exampleBoostPostRequestPlatformSpecificData.setActualInstance(exampleTikTokAdsPlatformData);
        // to get back the TikTokAdsPlatformData set earlier
        TikTokAdsPlatformData testTikTokAdsPlatformData = (TikTokAdsPlatformData) exampleBoostPostRequestPlatformSpecificData.getActualInstance();
    }
}
```


