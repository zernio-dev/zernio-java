

# GetUsage429Response

## oneOf schemas
* [ApiKeyRateLimitError](ApiKeyRateLimitError.md)
* [ErrorResponse](ErrorResponse.md)

## Example
```java
// Import classes:
import dev.zernio.model.GetUsage429Response;
import dev.zernio.model.ApiKeyRateLimitError;
import dev.zernio.model.ErrorResponse;

public class Example {
    public static void main(String[] args) {
        GetUsage429Response exampleGetUsage429Response = new GetUsage429Response();

        // create a new ApiKeyRateLimitError
        ApiKeyRateLimitError exampleApiKeyRateLimitError = new ApiKeyRateLimitError();
        // set GetUsage429Response to ApiKeyRateLimitError
        exampleGetUsage429Response.setActualInstance(exampleApiKeyRateLimitError);
        // to get back the ApiKeyRateLimitError set earlier
        ApiKeyRateLimitError testApiKeyRateLimitError = (ApiKeyRateLimitError) exampleGetUsage429Response.getActualInstance();

        // create a new ErrorResponse
        ErrorResponse exampleErrorResponse = new ErrorResponse();
        // set GetUsage429Response to ErrorResponse
        exampleGetUsage429Response.setActualInstance(exampleErrorResponse);
        // to get back the ErrorResponse set earlier
        ErrorResponse testErrorResponse = (ErrorResponse) exampleGetUsage429Response.getActualInstance();
    }
}
```


