

# AdFieldsCreativeDescriptionsInner

## oneOf schemas
* [GoogleRsaDescription](GoogleRsaDescription.md)
* [String](String.md)

## Example
```java
// Import classes:
import dev.zernio.model.AdFieldsCreativeDescriptionsInner;
import dev.zernio.model.GoogleRsaDescription;
import dev.zernio.model.String;

public class Example {
    public static void main(String[] args) {
        AdFieldsCreativeDescriptionsInner exampleAdFieldsCreativeDescriptionsInner = new AdFieldsCreativeDescriptionsInner();

        // create a new GoogleRsaDescription
        GoogleRsaDescription exampleGoogleRsaDescription = new GoogleRsaDescription();
        // set AdFieldsCreativeDescriptionsInner to GoogleRsaDescription
        exampleAdFieldsCreativeDescriptionsInner.setActualInstance(exampleGoogleRsaDescription);
        // to get back the GoogleRsaDescription set earlier
        GoogleRsaDescription testGoogleRsaDescription = (GoogleRsaDescription) exampleAdFieldsCreativeDescriptionsInner.getActualInstance();

        // create a new String
        String exampleString = new String();
        // set AdFieldsCreativeDescriptionsInner to String
        exampleAdFieldsCreativeDescriptionsInner.setActualInstance(exampleString);
        // to get back the String set earlier
        String testString = (String) exampleAdFieldsCreativeDescriptionsInner.getActualInstance();
    }
}
```


