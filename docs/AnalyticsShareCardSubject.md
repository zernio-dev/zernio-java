

# AnalyticsShareCardSubject

What the card is about. `account` for one account, `workspace` for several.

## oneOf schemas
* [AnalyticsShareCardSubjectOneOf](AnalyticsShareCardSubjectOneOf.md)
* [AnalyticsShareCardSubjectOneOf1](AnalyticsShareCardSubjectOneOf1.md)

## Example
```java
// Import classes:
import dev.zernio.model.AnalyticsShareCardSubject;
import dev.zernio.model.AnalyticsShareCardSubjectOneOf;
import dev.zernio.model.AnalyticsShareCardSubjectOneOf1;

public class Example {
    public static void main(String[] args) {
        AnalyticsShareCardSubject exampleAnalyticsShareCardSubject = new AnalyticsShareCardSubject();

        // create a new AnalyticsShareCardSubjectOneOf
        AnalyticsShareCardSubjectOneOf exampleAnalyticsShareCardSubjectOneOf = new AnalyticsShareCardSubjectOneOf();
        // set AnalyticsShareCardSubject to AnalyticsShareCardSubjectOneOf
        exampleAnalyticsShareCardSubject.setActualInstance(exampleAnalyticsShareCardSubjectOneOf);
        // to get back the AnalyticsShareCardSubjectOneOf set earlier
        AnalyticsShareCardSubjectOneOf testAnalyticsShareCardSubjectOneOf = (AnalyticsShareCardSubjectOneOf) exampleAnalyticsShareCardSubject.getActualInstance();

        // create a new AnalyticsShareCardSubjectOneOf1
        AnalyticsShareCardSubjectOneOf1 exampleAnalyticsShareCardSubjectOneOf1 = new AnalyticsShareCardSubjectOneOf1();
        // set AnalyticsShareCardSubject to AnalyticsShareCardSubjectOneOf1
        exampleAnalyticsShareCardSubject.setActualInstance(exampleAnalyticsShareCardSubjectOneOf1);
        // to get back the AnalyticsShareCardSubjectOneOf1 set earlier
        AnalyticsShareCardSubjectOneOf1 testAnalyticsShareCardSubjectOneOf1 = (AnalyticsShareCardSubjectOneOf1) exampleAnalyticsShareCardSubject.getActualInstance();
    }
}
```


