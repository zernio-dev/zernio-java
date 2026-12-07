

# AdFieldsPostId

Boosted Zernio posts only. The post id; on GET /v1/ads/{adId} the post itself (`_id`, `content`, `mediaItems`), or null when that post no longer exists.

## anyOf schemas
* [AdFieldsPostIdAnyOf](AdFieldsPostIdAnyOf.md)
* [String](String.md)

NOTE: this class is nullable.

## Example
```java
// Import classes:
import dev.zernio.model.AdFieldsPostId;
import dev.zernio.model.AdFieldsPostIdAnyOf;
import dev.zernio.model.String;

public class Example {
    public static void main(String[] args) {
        AdFieldsPostId exampleAdFieldsPostId = new AdFieldsPostId();

        // create a new AdFieldsPostIdAnyOf
        AdFieldsPostIdAnyOf exampleAdFieldsPostIdAnyOf = new AdFieldsPostIdAnyOf();
        // set AdFieldsPostId to AdFieldsPostIdAnyOf
        exampleAdFieldsPostId.setActualInstance(exampleAdFieldsPostIdAnyOf);
        // to get back the AdFieldsPostIdAnyOf set earlier
        AdFieldsPostIdAnyOf testAdFieldsPostIdAnyOf = (AdFieldsPostIdAnyOf) exampleAdFieldsPostId.getActualInstance();

        // create a new String
        String exampleString = new String();
        // set AdFieldsPostId to String
        exampleAdFieldsPostId.setActualInstance(exampleString);
        // to get back the String set earlier
        String testString = (String) exampleAdFieldsPostId.getActualInstance();
    }
}
```


