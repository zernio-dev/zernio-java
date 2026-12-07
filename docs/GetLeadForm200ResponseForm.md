

# GetLeadForm200ResponseForm

## anyOf schemas
* [LinkedInLeadForm](LinkedInLeadForm.md)
* [MetaLeadForm](MetaLeadForm.md)

## Example
```java
// Import classes:
import dev.zernio.model.GetLeadForm200ResponseForm;
import dev.zernio.model.LinkedInLeadForm;
import dev.zernio.model.MetaLeadForm;

public class Example {
    public static void main(String[] args) {
        GetLeadForm200ResponseForm exampleGetLeadForm200ResponseForm = new GetLeadForm200ResponseForm();

        // create a new LinkedInLeadForm
        LinkedInLeadForm exampleLinkedInLeadForm = new LinkedInLeadForm();
        // set GetLeadForm200ResponseForm to LinkedInLeadForm
        exampleGetLeadForm200ResponseForm.setActualInstance(exampleLinkedInLeadForm);
        // to get back the LinkedInLeadForm set earlier
        LinkedInLeadForm testLinkedInLeadForm = (LinkedInLeadForm) exampleGetLeadForm200ResponseForm.getActualInstance();

        // create a new MetaLeadForm
        MetaLeadForm exampleMetaLeadForm = new MetaLeadForm();
        // set GetLeadForm200ResponseForm to MetaLeadForm
        exampleGetLeadForm200ResponseForm.setActualInstance(exampleMetaLeadForm);
        // to get back the MetaLeadForm set earlier
        MetaLeadForm testMetaLeadForm = (MetaLeadForm) exampleGetLeadForm200ResponseForm.getActualInstance();
    }
}
```


