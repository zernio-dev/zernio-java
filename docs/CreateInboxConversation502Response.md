

# CreateInboxConversation502Response

## anyOf schemas
* [ErrorResponse](ErrorResponse.md)
* [WhatsAppTemplateLookupError](WhatsAppTemplateLookupError.md)

## Example
```java
// Import classes:
import dev.zernio.model.CreateInboxConversation502Response;
import dev.zernio.model.ErrorResponse;
import dev.zernio.model.WhatsAppTemplateLookupError;

public class Example {
    public static void main(String[] args) {
        CreateInboxConversation502Response exampleCreateInboxConversation502Response = new CreateInboxConversation502Response();

        // create a new ErrorResponse
        ErrorResponse exampleErrorResponse = new ErrorResponse();
        // set CreateInboxConversation502Response to ErrorResponse
        exampleCreateInboxConversation502Response.setActualInstance(exampleErrorResponse);
        // to get back the ErrorResponse set earlier
        ErrorResponse testErrorResponse = (ErrorResponse) exampleCreateInboxConversation502Response.getActualInstance();

        // create a new WhatsAppTemplateLookupError
        WhatsAppTemplateLookupError exampleWhatsAppTemplateLookupError = new WhatsAppTemplateLookupError();
        // set CreateInboxConversation502Response to WhatsAppTemplateLookupError
        exampleCreateInboxConversation502Response.setActualInstance(exampleWhatsAppTemplateLookupError);
        // to get back the WhatsAppTemplateLookupError set earlier
        WhatsAppTemplateLookupError testWhatsAppTemplateLookupError = (WhatsAppTemplateLookupError) exampleCreateInboxConversation502Response.getActualInstance();
    }
}
```


