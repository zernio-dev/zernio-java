

# CreatePost429Response

## oneOf schemas
* [ApiKeyRateLimitError](ApiKeyRateLimitError.md)
* [CreatePost429ResponseOneOf](CreatePost429ResponseOneOf.md)

## Example
```java
// Import classes:
import dev.zernio.model.CreatePost429Response;
import dev.zernio.model.ApiKeyRateLimitError;
import dev.zernio.model.CreatePost429ResponseOneOf;

public class Example {
    public static void main(String[] args) {
        CreatePost429Response exampleCreatePost429Response = new CreatePost429Response();

        // create a new ApiKeyRateLimitError
        ApiKeyRateLimitError exampleApiKeyRateLimitError = new ApiKeyRateLimitError();
        // set CreatePost429Response to ApiKeyRateLimitError
        exampleCreatePost429Response.setActualInstance(exampleApiKeyRateLimitError);
        // to get back the ApiKeyRateLimitError set earlier
        ApiKeyRateLimitError testApiKeyRateLimitError = (ApiKeyRateLimitError) exampleCreatePost429Response.getActualInstance();

        // create a new CreatePost429ResponseOneOf
        CreatePost429ResponseOneOf exampleCreatePost429ResponseOneOf = new CreatePost429ResponseOneOf();
        // set CreatePost429Response to CreatePost429ResponseOneOf
        exampleCreatePost429Response.setActualInstance(exampleCreatePost429ResponseOneOf);
        // to get back the CreatePost429ResponseOneOf set earlier
        CreatePost429ResponseOneOf testCreatePost429ResponseOneOf = (CreatePost429ResponseOneOf) exampleCreatePost429Response.getActualInstance();
    }
}
```


