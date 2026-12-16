# AiOptimizationLlmMentionsTimeseriesDeltaLiveRequestInfo


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
**target** | **List<BaseAiOptimizationLLmMentionsTargetElement>** | array of objects containing target entities<br>required field<br>you can specify up to 10 entities (objects) in the target field<br>one target entity can contain either one domain or one keyword and related parameters<br>examples:<br><br>target array with a domain entity |[optional]|
**dateFrom** | **String** | start date of the time rangerequired fieldminimal value: 2025-08-01date format: 'yyyy-mm-dd' |[optional]|
**dateTo** | **String** | end date of the time rangerequired fieldNote:the value specified in date_from cannot exceed the value in date_todate format: 'yyyy-mm-dd' |[optional]|
**groupRange** | **String** | timeseries delta rangerequired fieldpossible values:day, week, month, year |[optional]|
**locationName** | **String** | full name of search locationoptional fieldif you use this field, you don't need to specify location_code;you can receive the list of available locations of the search engine with their location_name by making a separate request to the https://api.dataforseo.com/v3/ai_optimization/llm_mentions/locations_and_languages |[optional]|
**locationCode** | **Integer** | search location codeoptional fieldif you use this field, you don't need to specify location_nameyou can receive the list of available locations of the search engine with their location_code by making a separate request to the https://api.dataforseo.com/v3/ai_optimization/llm_mentions/locations_and_languages |[optional]|
**languageName** | **String** | full name of search languageoptional fieldif you use this field, you don't need to specify language_code;you can receive the list of available languages of the search engine with their language_name by making a separate request to the https://api.dataforseo.com/v3/ai_optimization/llm_mentions/locations_and_languages |[optional]|
**languageCode** | **String** | 'search language codeoptional fieldif you use this field, you don't need to specify language_name;you can receive the list of available languages of the search engine with their language_code by making a separate request to the https://api.dataforseo.com/v3/ai_optimization/llm_mentions/locations_and_languages |[optional]|
**platform** | **String** | target platformoptional fieldpossible values:chat_gpt, googleNote: if the platform is not specified, the data is returned for both platforms |[optional]|
**tag** | **String** | user-defined task identifieroptional fieldthe character limit is 255you can use this parameter to identify the task and match it with the resultyou will find the specified tag value in the data object of the response |[optional]|