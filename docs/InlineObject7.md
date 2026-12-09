

# InlineObject7

## oneOf schemas
* [ApiKeyRateLimitError](ApiKeyRateLimitError.md)
* [ErrorResponse](ErrorResponse.md)

## Example
```java
// Import classes:
import dev.zernio.model.InlineObject7;
import dev.zernio.model.ApiKeyRateLimitError;
import dev.zernio.model.ErrorResponse;

public class Example {
    public static void main(String[] args) {
        InlineObject7 exampleInlineObject7 = new InlineObject7();

        // create a new ApiKeyRateLimitError
        ApiKeyRateLimitError exampleApiKeyRateLimitError = new ApiKeyRateLimitError();
        // set InlineObject7 to ApiKeyRateLimitError
        exampleInlineObject7.setActualInstance(exampleApiKeyRateLimitError);
        // to get back the ApiKeyRateLimitError set earlier
        ApiKeyRateLimitError testApiKeyRateLimitError = (ApiKeyRateLimitError) exampleInlineObject7.getActualInstance();

        // create a new ErrorResponse
        ErrorResponse exampleErrorResponse = new ErrorResponse();
        // set InlineObject7 to ErrorResponse
        exampleInlineObject7.setActualInstance(exampleErrorResponse);
        // to get back the ErrorResponse set earlier
        ErrorResponse testErrorResponse = (ErrorResponse) exampleInlineObject7.getActualInstance();
    }
}
```


