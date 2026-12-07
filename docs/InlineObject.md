

# InlineObject

## oneOf schemas
* [ApiKeyRateLimitError](ApiKeyRateLimitError.md)
* [InlineObjectOneOf](InlineObjectOneOf.md)

## Example
```java
// Import classes:
import dev.zernio.model.InlineObject;
import dev.zernio.model.ApiKeyRateLimitError;
import dev.zernio.model.InlineObjectOneOf;

public class Example {
    public static void main(String[] args) {
        InlineObject exampleInlineObject = new InlineObject();

        // create a new ApiKeyRateLimitError
        ApiKeyRateLimitError exampleApiKeyRateLimitError = new ApiKeyRateLimitError();
        // set InlineObject to ApiKeyRateLimitError
        exampleInlineObject.setActualInstance(exampleApiKeyRateLimitError);
        // to get back the ApiKeyRateLimitError set earlier
        ApiKeyRateLimitError testApiKeyRateLimitError = (ApiKeyRateLimitError) exampleInlineObject.getActualInstance();

        // create a new InlineObjectOneOf
        InlineObjectOneOf exampleInlineObjectOneOf = new InlineObjectOneOf();
        // set InlineObject to InlineObjectOneOf
        exampleInlineObject.setActualInstance(exampleInlineObjectOneOf);
        // to get back the InlineObjectOneOf set earlier
        InlineObjectOneOf testInlineObjectOneOf = (InlineObjectOneOf) exampleInlineObject.getActualInstance();
    }
}
```


