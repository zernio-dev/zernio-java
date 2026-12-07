

# BulkUploadPosts429Response

## oneOf schemas
* [ApiKeyRateLimitError](ApiKeyRateLimitError.md)
* [GetInboxVolume400Response](GetInboxVolume400Response.md)

## Example
```java
// Import classes:
import dev.zernio.model.BulkUploadPosts429Response;
import dev.zernio.model.ApiKeyRateLimitError;
import dev.zernio.model.GetInboxVolume400Response;

public class Example {
    public static void main(String[] args) {
        BulkUploadPosts429Response exampleBulkUploadPosts429Response = new BulkUploadPosts429Response();

        // create a new ApiKeyRateLimitError
        ApiKeyRateLimitError exampleApiKeyRateLimitError = new ApiKeyRateLimitError();
        // set BulkUploadPosts429Response to ApiKeyRateLimitError
        exampleBulkUploadPosts429Response.setActualInstance(exampleApiKeyRateLimitError);
        // to get back the ApiKeyRateLimitError set earlier
        ApiKeyRateLimitError testApiKeyRateLimitError = (ApiKeyRateLimitError) exampleBulkUploadPosts429Response.getActualInstance();

        // create a new GetInboxVolume400Response
        GetInboxVolume400Response exampleGetInboxVolume400Response = new GetInboxVolume400Response();
        // set BulkUploadPosts429Response to GetInboxVolume400Response
        exampleBulkUploadPosts429Response.setActualInstance(exampleGetInboxVolume400Response);
        // to get back the GetInboxVolume400Response set earlier
        GetInboxVolume400Response testGetInboxVolume400Response = (GetInboxVolume400Response) exampleBulkUploadPosts429Response.getActualInstance();
    }
}
```


