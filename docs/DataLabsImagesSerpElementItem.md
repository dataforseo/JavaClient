# DataLabsImagesSerpElementItem


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
**title** | **String** | <em>title of the result in SERP</em> |[optional]|
**url** | **String** | <em> relevant URL in SERP</em> |[optional]|
**items** | **List<AiModeImagesElementInfo>** | <em>historical SERPs and related data found in the database</em> |[optional]|
**relatedImageSearches** | **List<RelatedImageSearchesElement>** | <em>contains keywords and images related to the specified search term</em><br>            if there are none, equals <code>null</code> |[optional]|