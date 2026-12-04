

# CreateManagedAdsEnrollment201ResponseBillingSwitch

Only with `switchBilling: true` on a per-seat workspace: the switch to usage-based billing that ran (`status: active`).

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) |  |  [optional] |
|**mode** | **String** |  |  [optional] |
|**migratesAt** | **String** |  |  [optional] |
|**switchUrl** | **String** |  |  [optional] |
|**pricing** | **Map&lt;String, Object&gt;** | The plan paid today compared with usage-based billing. Null when it cannot be read. |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| ACTIVE | &quot;active&quot; |
| SCHEDULED | &quot;scheduled&quot; |
| PENDING | &quot;pending&quot; |
| NEEDS_CARD | &quot;needs_card&quot; |



