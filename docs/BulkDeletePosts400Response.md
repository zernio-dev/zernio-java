

# BulkDeletePosts400Response

## oneOf schemas
* [BulkDeletePosts400ResponseOneOf](BulkDeletePosts400ResponseOneOf.md)
* [ErrorResponse](ErrorResponse.md)

## Example
```java
// Import classes:
import dev.zernio.model.BulkDeletePosts400Response;
import dev.zernio.model.BulkDeletePosts400ResponseOneOf;
import dev.zernio.model.ErrorResponse;

public class Example {
    public static void main(String[] args) {
        BulkDeletePosts400Response exampleBulkDeletePosts400Response = new BulkDeletePosts400Response();

        // create a new BulkDeletePosts400ResponseOneOf
        BulkDeletePosts400ResponseOneOf exampleBulkDeletePosts400ResponseOneOf = new BulkDeletePosts400ResponseOneOf();
        // set BulkDeletePosts400Response to BulkDeletePosts400ResponseOneOf
        exampleBulkDeletePosts400Response.setActualInstance(exampleBulkDeletePosts400ResponseOneOf);
        // to get back the BulkDeletePosts400ResponseOneOf set earlier
        BulkDeletePosts400ResponseOneOf testBulkDeletePosts400ResponseOneOf = (BulkDeletePosts400ResponseOneOf) exampleBulkDeletePosts400Response.getActualInstance();

        // create a new ErrorResponse
        ErrorResponse exampleErrorResponse = new ErrorResponse();
        // set BulkDeletePosts400Response to ErrorResponse
        exampleBulkDeletePosts400Response.setActualInstance(exampleErrorResponse);
        // to get back the ErrorResponse set earlier
        ErrorResponse testErrorResponse = (ErrorResponse) exampleBulkDeletePosts400Response.getActualInstance();
    }
}
```


