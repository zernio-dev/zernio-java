

# PrefillManagedAdsEnrollment200ResponsePrefillWebsite

Only when `website` was sent; null when it could not be checked.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**verdict** | [**VerdictEnum**](#VerdictEnum) |  |  |
|**platform** | **String** | The site builder, e.g. Shopify. |  |
|**suggestedWebsite** | **String** | The public address an admin URL names. |  |
|**industry** | [**IndustryEnum**](#IndustryEnum) |  |  |



## Enum: VerdictEnum

| Name | Value |
|---- | -----|
| OK | &quot;ok&quot; |
| PLATFORM_ADMIN | &quot;platform_admin&quot; |
| PASSWORD_PROTECTED | &quot;password_protected&quot; |
| COMING_SOON | &quot;coming_soon&quot; |
| UNREACHABLE | &quot;unreachable&quot; |



## Enum: IndustryEnum

| Name | Value |
|---- | -----|
| ECOMMERCE | &quot;ecommerce&quot; |



