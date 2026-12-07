

# SendInboxMessage429Response

## oneOf schemas
* [ApiKeyRateLimitError](ApiKeyRateLimitError.md)
* [CreateInboxConversation502Response](CreateInboxConversation502Response.md)

## Example
```java
// Import classes:
import dev.zernio.model.SendInboxMessage429Response;
import dev.zernio.model.ApiKeyRateLimitError;
import dev.zernio.model.CreateInboxConversation502Response;

public class Example {
    public static void main(String[] args) {
        SendInboxMessage429Response exampleSendInboxMessage429Response = new SendInboxMessage429Response();

        // create a new ApiKeyRateLimitError
        ApiKeyRateLimitError exampleApiKeyRateLimitError = new ApiKeyRateLimitError();
        // set SendInboxMessage429Response to ApiKeyRateLimitError
        exampleSendInboxMessage429Response.setActualInstance(exampleApiKeyRateLimitError);
        // to get back the ApiKeyRateLimitError set earlier
        ApiKeyRateLimitError testApiKeyRateLimitError = (ApiKeyRateLimitError) exampleSendInboxMessage429Response.getActualInstance();

        // create a new CreateInboxConversation502Response
        CreateInboxConversation502Response exampleCreateInboxConversation502Response = new CreateInboxConversation502Response();
        // set SendInboxMessage429Response to CreateInboxConversation502Response
        exampleSendInboxMessage429Response.setActualInstance(exampleCreateInboxConversation502Response);
        // to get back the CreateInboxConversation502Response set earlier
        CreateInboxConversation502Response testCreateInboxConversation502Response = (CreateInboxConversation502Response) exampleSendInboxMessage429Response.getActualInstance();
    }
}
```


