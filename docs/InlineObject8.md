

# InlineObject8

## oneOf schemas
* [ApiKeyRateLimitError](ApiKeyRateLimitError.md)
* [ErrorResponse](ErrorResponse.md)

## Example
```java
// Import classes:
import dev.zernio.model.InlineObject8;
import dev.zernio.model.ApiKeyRateLimitError;
import dev.zernio.model.ErrorResponse;

public class Example {
    public static void main(String[] args) {
        InlineObject8 exampleInlineObject8 = new InlineObject8();

        // create a new ApiKeyRateLimitError
        ApiKeyRateLimitError exampleApiKeyRateLimitError = new ApiKeyRateLimitError();
        // set InlineObject8 to ApiKeyRateLimitError
        exampleInlineObject8.setActualInstance(exampleApiKeyRateLimitError);
        // to get back the ApiKeyRateLimitError set earlier
        ApiKeyRateLimitError testApiKeyRateLimitError = (ApiKeyRateLimitError) exampleInlineObject8.getActualInstance();

        // create a new ErrorResponse
        ErrorResponse exampleErrorResponse = new ErrorResponse();
        // set InlineObject8 to ErrorResponse
        exampleInlineObject8.setActualInstance(exampleErrorResponse);
        // to get back the ErrorResponse set earlier
        ErrorResponse testErrorResponse = (ErrorResponse) exampleInlineObject8.getActualInstance();
    }
}
```


