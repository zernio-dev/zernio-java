

# CommerceMessageRef

Connected-store product, cart, or checkout reference. On WhatsApp renders a native product or product_list when a Meta catalog is linked, otherwise a cta_url interactive card (or media carousel). On Instagram and Facebook renders a DM link card with the untouched store or checkout URL.

## oneOf schemas
* [CommerceMessageRefOneOf](CommerceMessageRefOneOf.md)
* [CommerceMessageRefOneOf1](CommerceMessageRefOneOf1.md)
* [CommerceMessageRefOneOf2](CommerceMessageRefOneOf2.md)

## Example
```java
// Import classes:
import dev.zernio.model.CommerceMessageRef;
import dev.zernio.model.CommerceMessageRefOneOf;
import dev.zernio.model.CommerceMessageRefOneOf1;
import dev.zernio.model.CommerceMessageRefOneOf2;

public class Example {
    public static void main(String[] args) {
        CommerceMessageRef exampleCommerceMessageRef = new CommerceMessageRef();

        // create a new CommerceMessageRefOneOf
        CommerceMessageRefOneOf exampleCommerceMessageRefOneOf = new CommerceMessageRefOneOf();
        // set CommerceMessageRef to CommerceMessageRefOneOf
        exampleCommerceMessageRef.setActualInstance(exampleCommerceMessageRefOneOf);
        // to get back the CommerceMessageRefOneOf set earlier
        CommerceMessageRefOneOf testCommerceMessageRefOneOf = (CommerceMessageRefOneOf) exampleCommerceMessageRef.getActualInstance();

        // create a new CommerceMessageRefOneOf1
        CommerceMessageRefOneOf1 exampleCommerceMessageRefOneOf1 = new CommerceMessageRefOneOf1();
        // set CommerceMessageRef to CommerceMessageRefOneOf1
        exampleCommerceMessageRef.setActualInstance(exampleCommerceMessageRefOneOf1);
        // to get back the CommerceMessageRefOneOf1 set earlier
        CommerceMessageRefOneOf1 testCommerceMessageRefOneOf1 = (CommerceMessageRefOneOf1) exampleCommerceMessageRef.getActualInstance();

        // create a new CommerceMessageRefOneOf2
        CommerceMessageRefOneOf2 exampleCommerceMessageRefOneOf2 = new CommerceMessageRefOneOf2();
        // set CommerceMessageRef to CommerceMessageRefOneOf2
        exampleCommerceMessageRef.setActualInstance(exampleCommerceMessageRefOneOf2);
        // to get back the CommerceMessageRefOneOf2 set earlier
        CommerceMessageRefOneOf2 testCommerceMessageRefOneOf2 = (CommerceMessageRefOneOf2) exampleCommerceMessageRef.getActualInstance();
    }
}
```


