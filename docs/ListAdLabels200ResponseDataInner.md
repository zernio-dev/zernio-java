

# ListAdLabels200ResponseDataInner

## anyOf schemas
* [GoogleAdLabel](GoogleAdLabel.md)
* [ListAdLabels200ResponseDataInnerAnyOf](ListAdLabels200ResponseDataInnerAnyOf.md)

## Example
```java
// Import classes:
import dev.zernio.model.ListAdLabels200ResponseDataInner;
import dev.zernio.model.GoogleAdLabel;
import dev.zernio.model.ListAdLabels200ResponseDataInnerAnyOf;

public class Example {
    public static void main(String[] args) {
        ListAdLabels200ResponseDataInner exampleListAdLabels200ResponseDataInner = new ListAdLabels200ResponseDataInner();

        // create a new GoogleAdLabel
        GoogleAdLabel exampleGoogleAdLabel = new GoogleAdLabel();
        // set ListAdLabels200ResponseDataInner to GoogleAdLabel
        exampleListAdLabels200ResponseDataInner.setActualInstance(exampleGoogleAdLabel);
        // to get back the GoogleAdLabel set earlier
        GoogleAdLabel testGoogleAdLabel = (GoogleAdLabel) exampleListAdLabels200ResponseDataInner.getActualInstance();

        // create a new ListAdLabels200ResponseDataInnerAnyOf
        ListAdLabels200ResponseDataInnerAnyOf exampleListAdLabels200ResponseDataInnerAnyOf = new ListAdLabels200ResponseDataInnerAnyOf();
        // set ListAdLabels200ResponseDataInner to ListAdLabels200ResponseDataInnerAnyOf
        exampleListAdLabels200ResponseDataInner.setActualInstance(exampleListAdLabels200ResponseDataInnerAnyOf);
        // to get back the ListAdLabels200ResponseDataInnerAnyOf set earlier
        ListAdLabels200ResponseDataInnerAnyOf testListAdLabels200ResponseDataInnerAnyOf = (ListAdLabels200ResponseDataInnerAnyOf) exampleListAdLabels200ResponseDataInner.getActualInstance();
    }
}
```


