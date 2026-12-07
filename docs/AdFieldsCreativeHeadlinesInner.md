

# AdFieldsCreativeHeadlinesInner

## oneOf schemas
* [GoogleRsaHeadline](GoogleRsaHeadline.md)
* [String](String.md)

## Example
```java
// Import classes:
import dev.zernio.model.AdFieldsCreativeHeadlinesInner;
import dev.zernio.model.GoogleRsaHeadline;
import dev.zernio.model.String;

public class Example {
    public static void main(String[] args) {
        AdFieldsCreativeHeadlinesInner exampleAdFieldsCreativeHeadlinesInner = new AdFieldsCreativeHeadlinesInner();

        // create a new GoogleRsaHeadline
        GoogleRsaHeadline exampleGoogleRsaHeadline = new GoogleRsaHeadline();
        // set AdFieldsCreativeHeadlinesInner to GoogleRsaHeadline
        exampleAdFieldsCreativeHeadlinesInner.setActualInstance(exampleGoogleRsaHeadline);
        // to get back the GoogleRsaHeadline set earlier
        GoogleRsaHeadline testGoogleRsaHeadline = (GoogleRsaHeadline) exampleAdFieldsCreativeHeadlinesInner.getActualInstance();

        // create a new String
        String exampleString = new String();
        // set AdFieldsCreativeHeadlinesInner to String
        exampleAdFieldsCreativeHeadlinesInner.setActualInstance(exampleString);
        // to get back the String set earlier
        String testString = (String) exampleAdFieldsCreativeHeadlinesInner.getActualInstance();
    }
}
```


