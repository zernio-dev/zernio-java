

# UpdateAdRequestTargetingInterestsInner

## oneOf schemas
* [String](String.md)
* [UpdateAdRequestTargetingInterestsInnerOneOf](UpdateAdRequestTargetingInterestsInnerOneOf.md)

## Example
```java
// Import classes:
import dev.zernio.model.UpdateAdRequestTargetingInterestsInner;
import dev.zernio.model.String;
import dev.zernio.model.UpdateAdRequestTargetingInterestsInnerOneOf;

public class Example {
    public static void main(String[] args) {
        UpdateAdRequestTargetingInterestsInner exampleUpdateAdRequestTargetingInterestsInner = new UpdateAdRequestTargetingInterestsInner();

        // create a new String
        String exampleString = new String();
        // set UpdateAdRequestTargetingInterestsInner to String
        exampleUpdateAdRequestTargetingInterestsInner.setActualInstance(exampleString);
        // to get back the String set earlier
        String testString = (String) exampleUpdateAdRequestTargetingInterestsInner.getActualInstance();

        // create a new UpdateAdRequestTargetingInterestsInnerOneOf
        UpdateAdRequestTargetingInterestsInnerOneOf exampleUpdateAdRequestTargetingInterestsInnerOneOf = new UpdateAdRequestTargetingInterestsInnerOneOf();
        // set UpdateAdRequestTargetingInterestsInner to UpdateAdRequestTargetingInterestsInnerOneOf
        exampleUpdateAdRequestTargetingInterestsInner.setActualInstance(exampleUpdateAdRequestTargetingInterestsInnerOneOf);
        // to get back the UpdateAdRequestTargetingInterestsInnerOneOf set earlier
        UpdateAdRequestTargetingInterestsInnerOneOf testUpdateAdRequestTargetingInterestsInnerOneOf = (UpdateAdRequestTargetingInterestsInnerOneOf) exampleUpdateAdRequestTargetingInterestsInner.getActualInstance();
    }
}
```


