

# UploadedOrDerivedAudienceRetentionDays

Required for website (Meta max 180, TikTok 7/14/30/60/90/180, Reddit max 90, Pinterest and Google max 540), meta_engagement (max 365) and tiktok_engagement (7/14/30/60/90/180; organic and live video and most business-account events only 7/14/30).  Optional on a Microsoft Ads customer_list: days each member stays on the list, 1-390, or -1 for no expiry. Microsoft keeps members 30 days when it is left out. Ignored on every other network's customer_list.

## anyOf schemas
* [Integer](Integer.md)

## Example
```java
// Import classes:
import dev.zernio.model.UploadedOrDerivedAudienceRetentionDays;
import dev.zernio.model.Integer;

public class Example {
    public static void main(String[] args) {
        UploadedOrDerivedAudienceRetentionDays exampleUploadedOrDerivedAudienceRetentionDays = new UploadedOrDerivedAudienceRetentionDays();

        // create a new Integer
        Integer exampleInteger = new Integer();
        // set UploadedOrDerivedAudienceRetentionDays to Integer
        exampleUploadedOrDerivedAudienceRetentionDays.setActualInstance(exampleInteger);
        // to get back the Integer set earlier
        Integer testInteger = (Integer) exampleUploadedOrDerivedAudienceRetentionDays.getActualInstance();
    }
}
```


