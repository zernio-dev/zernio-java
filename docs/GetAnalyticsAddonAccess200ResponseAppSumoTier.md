

# GetAnalyticsAddonAccess200ResponseAppSumoTier

## anyOf schemas
* [Integer](Integer.md)
* [String](String.md)

NOTE: this class is nullable.

## Example
```java
// Import classes:
import dev.zernio.model.GetAnalyticsAddonAccess200ResponseAppSumoTier;
import dev.zernio.model.Integer;
import dev.zernio.model.String;

public class Example {
    public static void main(String[] args) {
        GetAnalyticsAddonAccess200ResponseAppSumoTier exampleGetAnalyticsAddonAccess200ResponseAppSumoTier = new GetAnalyticsAddonAccess200ResponseAppSumoTier();

        // create a new Integer
        Integer exampleInteger = new Integer();
        // set GetAnalyticsAddonAccess200ResponseAppSumoTier to Integer
        exampleGetAnalyticsAddonAccess200ResponseAppSumoTier.setActualInstance(exampleInteger);
        // to get back the Integer set earlier
        Integer testInteger = (Integer) exampleGetAnalyticsAddonAccess200ResponseAppSumoTier.getActualInstance();

        // create a new String
        String exampleString = new String();
        // set GetAnalyticsAddonAccess200ResponseAppSumoTier to String
        exampleGetAnalyticsAddonAccess200ResponseAppSumoTier.setActualInstance(exampleString);
        // to get back the String set earlier
        String testString = (String) exampleGetAnalyticsAddonAccess200ResponseAppSumoTier.getActualInstance();
    }
}
```


