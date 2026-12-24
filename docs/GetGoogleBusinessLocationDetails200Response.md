

# GetGoogleBusinessLocationDetails200Response

`success`, `accountId`, `locationId` and `location` are always present. Every other field is Google's own location data, limited to `readMask`. Google omits a field that has no value, so treat those as optional. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**success** | **Boolean** |  |  |
|**accountId** | **String** |  |  |
|**locationId** | **String** |  |  |
|**location** | [**GetGoogleBusinessLocationDetails200ResponseLocation**](GetGoogleBusinessLocationDetails200ResponseLocation.md) |  |  |
|**title** | **String** | Business name |  [optional] |
|**regularHours** | [**GetGoogleBusinessLocationDetails200ResponseRegularHours**](GetGoogleBusinessLocationDetails200ResponseRegularHours.md) |  |  [optional] |
|**specialHours** | [**GetGoogleBusinessLocationDetails200ResponseSpecialHours**](GetGoogleBusinessLocationDetails200ResponseSpecialHours.md) |  |  [optional] |
|**profile** | [**GetGoogleBusinessLocationDetails200ResponseProfile**](GetGoogleBusinessLocationDetails200ResponseProfile.md) |  |  [optional] |
|**websiteUri** | **String** |  |  [optional] |
|**phoneNumbers** | [**GetGoogleBusinessLocationDetails200ResponsePhoneNumbers**](GetGoogleBusinessLocationDetails200ResponsePhoneNumbers.md) |  |  [optional] |
|**categories** | [**GetGoogleBusinessLocationDetails200ResponseCategories**](GetGoogleBusinessLocationDetails200ResponseCategories.md) |  |  [optional] |
|**serviceItems** | [**List&lt;GetGoogleBusinessLocationDetails200ResponseServiceItemsInner&gt;**](GetGoogleBusinessLocationDetails200ResponseServiceItemsInner.md) | Services offered (returned when readMask includes &#39;serviceItems&#39;) |  [optional] |
|**name** | **String** | Google resource name, &#x60;locations/{locationId}&#x60; |  [optional] |
|**latlng** | [**GetGoogleBusinessLocationDetails200ResponseLatlng**](GetGoogleBusinessLocationDetails200ResponseLatlng.md) |  |  [optional] |
|**storefrontAddress** | [**GetGoogleBusinessLocationDetails200ResponseStorefrontAddress**](GetGoogleBusinessLocationDetails200ResponseStorefrontAddress.md) |  |  [optional] |
|**serviceArea** | [**GetGoogleBusinessLocationDetails200ResponseServiceArea**](GetGoogleBusinessLocationDetails200ResponseServiceArea.md) |  |  [optional] |
|**openInfo** | [**GetGoogleBusinessLocationDetails200ResponseOpenInfo**](GetGoogleBusinessLocationDetails200ResponseOpenInfo.md) |  |  [optional] |
|**metadata** | [**GetGoogleBusinessLocationDetails200ResponseMetadata**](GetGoogleBusinessLocationDetails200ResponseMetadata.md) |  |  [optional] |
|**moreHours** | [**List&lt;GetGoogleBusinessLocationDetails200ResponseMoreHoursInner&gt;**](GetGoogleBusinessLocationDetails200ResponseMoreHoursInner.md) | Extra hours for a department or a type of customer |  [optional] |
|**storeCode** | **String** | Your own identifier for the location (returned when readMask includes &#39;storeCode&#39;) |  [optional] |
|**languageCode** | **String** | Language of the location (returned when readMask includes &#39;languageCode&#39;) |  [optional] |
|**labels** | **List&lt;String&gt;** | Your private tags (returned when readMask includes &#39;labels&#39;) |  [optional] |
|**relationshipData** | [**GetGoogleBusinessLocationDetails200ResponseRelationshipData**](GetGoogleBusinessLocationDetails200ResponseRelationshipData.md) |  |  [optional] |
|**adWordsLocationExtensions** | [**GetGoogleBusinessLocationDetails200ResponseAdWordsLocationExtensions**](GetGoogleBusinessLocationDetails200ResponseAdWordsLocationExtensions.md) |  |  [optional] |



