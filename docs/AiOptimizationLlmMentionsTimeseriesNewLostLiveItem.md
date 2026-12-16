# AiOptimizationLlmMentionsTimeseriesNewLostLiveItem


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
**date** | **String** | date timestamp date format: 'yyyy-mm-dd' |[optional]|
**newMentions** | **Integer** | new LLM mentionsindicates the LLM responses that contain the target at the date_to timestamp, did not contain it at the date_from timestamp |[optional]|
**lostMentions** | **Integer** | lost LLM mentionsindicates the LLM responses that contained the specified target at the date_from timestamp, do not contain it at the date_to timestamp |[optional]|
**newAiSearchVolume** | **Long** | ai_search_volume incrementindicates the increase of ai_search_volume values between the current timestamp and the previous onelearn more about this metric here |[optional]|
**lostAiSearchVolume** | **Long** | ai_search_volume decrementindicates the decrease of ai_search_volume values between the current timestamp and the previous onelearn more about this metric here |[optional]|