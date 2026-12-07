

# GetTikTokCreatorInfo429Response

## oneOf schemas
* [ApiKeyRateLimitError](ApiKeyRateLimitError.md)
* [GetYouTubeDailyViews400Response](GetYouTubeDailyViews400Response.md)

## Example
```java
// Import classes:
import dev.zernio.model.GetTikTokCreatorInfo429Response;
import dev.zernio.model.ApiKeyRateLimitError;
import dev.zernio.model.GetYouTubeDailyViews400Response;

public class Example {
    public static void main(String[] args) {
        GetTikTokCreatorInfo429Response exampleGetTikTokCreatorInfo429Response = new GetTikTokCreatorInfo429Response();

        // create a new ApiKeyRateLimitError
        ApiKeyRateLimitError exampleApiKeyRateLimitError = new ApiKeyRateLimitError();
        // set GetTikTokCreatorInfo429Response to ApiKeyRateLimitError
        exampleGetTikTokCreatorInfo429Response.setActualInstance(exampleApiKeyRateLimitError);
        // to get back the ApiKeyRateLimitError set earlier
        ApiKeyRateLimitError testApiKeyRateLimitError = (ApiKeyRateLimitError) exampleGetTikTokCreatorInfo429Response.getActualInstance();

        // create a new GetYouTubeDailyViews400Response
        GetYouTubeDailyViews400Response exampleGetYouTubeDailyViews400Response = new GetYouTubeDailyViews400Response();
        // set GetTikTokCreatorInfo429Response to GetYouTubeDailyViews400Response
        exampleGetTikTokCreatorInfo429Response.setActualInstance(exampleGetYouTubeDailyViews400Response);
        // to get back the GetYouTubeDailyViews400Response set earlier
        GetYouTubeDailyViews400Response testGetYouTubeDailyViews400Response = (GetYouTubeDailyViews400Response) exampleGetTikTokCreatorInfo429Response.getActualInstance();
    }
}
```


