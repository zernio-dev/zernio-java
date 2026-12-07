

# CreateInboxConversation429Response

## oneOf schemas
* [ApiKeyRateLimitError](ApiKeyRateLimitError.md)
* [CreateInboxConversation429ResponseOneOf](CreateInboxConversation429ResponseOneOf.md)

## Example
```java
// Import classes:
import dev.zernio.model.CreateInboxConversation429Response;
import dev.zernio.model.ApiKeyRateLimitError;
import dev.zernio.model.CreateInboxConversation429ResponseOneOf;

public class Example {
    public static void main(String[] args) {
        CreateInboxConversation429Response exampleCreateInboxConversation429Response = new CreateInboxConversation429Response();

        // create a new ApiKeyRateLimitError
        ApiKeyRateLimitError exampleApiKeyRateLimitError = new ApiKeyRateLimitError();
        // set CreateInboxConversation429Response to ApiKeyRateLimitError
        exampleCreateInboxConversation429Response.setActualInstance(exampleApiKeyRateLimitError);
        // to get back the ApiKeyRateLimitError set earlier
        ApiKeyRateLimitError testApiKeyRateLimitError = (ApiKeyRateLimitError) exampleCreateInboxConversation429Response.getActualInstance();

        // create a new CreateInboxConversation429ResponseOneOf
        CreateInboxConversation429ResponseOneOf exampleCreateInboxConversation429ResponseOneOf = new CreateInboxConversation429ResponseOneOf();
        // set CreateInboxConversation429Response to CreateInboxConversation429ResponseOneOf
        exampleCreateInboxConversation429Response.setActualInstance(exampleCreateInboxConversation429ResponseOneOf);
        // to get back the CreateInboxConversation429ResponseOneOf set earlier
        CreateInboxConversation429ResponseOneOf testCreateInboxConversation429ResponseOneOf = (CreateInboxConversation429ResponseOneOf) exampleCreateInboxConversation429Response.getActualInstance();
    }
}
```


