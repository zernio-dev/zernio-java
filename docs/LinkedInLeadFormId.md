

# LinkedInLeadFormId

Lead form id. Ids beyond the JavaScript safe integer range are strings.

## anyOf schemas
* [Integer](Integer.md)
* [String](String.md)

## Example
```java
// Import classes:
import dev.zernio.model.LinkedInLeadFormId;
import dev.zernio.model.Integer;
import dev.zernio.model.String;

public class Example {
    public static void main(String[] args) {
        LinkedInLeadFormId exampleLinkedInLeadFormId = new LinkedInLeadFormId();

        // create a new Integer
        Integer exampleInteger = new Integer();
        // set LinkedInLeadFormId to Integer
        exampleLinkedInLeadFormId.setActualInstance(exampleInteger);
        // to get back the Integer set earlier
        Integer testInteger = (Integer) exampleLinkedInLeadFormId.getActualInstance();

        // create a new String
        String exampleString = new String();
        // set LinkedInLeadFormId to String
        exampleLinkedInLeadFormId.setActualInstance(exampleString);
        // to get back the String set earlier
        String testString = (String) exampleLinkedInLeadFormId.getActualInstance();
    }
}
```


