

# GetTrackingSiteDnsSetup200Response

## oneOf schemas
* [NotSupported](NotSupported.md)
* [Supported](Supported.md)

## Example
```java
// Import classes:
import dev.zernio.model.GetTrackingSiteDnsSetup200Response;
import dev.zernio.model.NotSupported;
import dev.zernio.model.Supported;

public class Example {
    public static void main(String[] args) {
        GetTrackingSiteDnsSetup200Response exampleGetTrackingSiteDnsSetup200Response = new GetTrackingSiteDnsSetup200Response();

        // create a new NotSupported
        NotSupported exampleNotSupported = new NotSupported();
        // set GetTrackingSiteDnsSetup200Response to NotSupported
        exampleGetTrackingSiteDnsSetup200Response.setActualInstance(exampleNotSupported);
        // to get back the NotSupported set earlier
        NotSupported testNotSupported = (NotSupported) exampleGetTrackingSiteDnsSetup200Response.getActualInstance();

        // create a new Supported
        Supported exampleSupported = new Supported();
        // set GetTrackingSiteDnsSetup200Response to Supported
        exampleGetTrackingSiteDnsSetup200Response.setActualInstance(exampleSupported);
        // to get back the Supported set earlier
        Supported testSupported = (Supported) exampleGetTrackingSiteDnsSetup200Response.getActualInstance();
    }
}
```


