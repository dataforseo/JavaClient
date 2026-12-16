package io.github.dataforseo.client.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Arrays;
import org.openapitools.jackson.nullable.JsonNullable;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.github.dataforseo.client.JSON;


public class AiOptimizationLlmMentionsSearchMentionsLiveItem  {


  public static final String SERIALIZED_NAME_PLATFORM = "platform";
  @SerializedName(SERIALIZED_NAME_PLATFORM)
  private String platform;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem platform(String platform) {
    this.platform = platform;
    return this;
  }

  /**
   * platform received in a POST array
   * @return platform
   */
  @javax.annotation.Nullable
  public String getPlatform() {
    return platform;
  }

  public void setPlatform(String platform) {
    this.platform = platform;
  }


  public static final String SERIALIZED_NAME_MODEL_NAME = "model_name";
  @SerializedName(SERIALIZED_NAME_MODEL_NAME)
  private String modelName;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem modelName(String modelName) {
    this.modelName = modelName;
    return this;
  }

  /**
   * name of the AI model from which the data was retrievedNote: for the google platform type, the value is always google_ai_overview
   * @return modelName
   */
  @javax.annotation.Nullable
  public String getModelName() {
    return modelName;
  }

  public void setModelName(String modelName) {
    this.modelName = modelName;
  }


  public static final String SERIALIZED_NAME_LOCATION_CODE = "location_code";
  @SerializedName(SERIALIZED_NAME_LOCATION_CODE)
  private Integer locationCode;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem locationCode(Integer locationCode) {
    this.locationCode = locationCode;
    return this;
  }

  /**
   * location code in a POST array
   * @return locationCode
   */
  @javax.annotation.Nullable
  public Integer getLocationCode() {
    return locationCode;
  }

  public void setLocationCode(Integer locationCode) {
    this.locationCode = locationCode;
  }


  public static final String SERIALIZED_NAME_LANGUAGE_CODE = "language_code";
  @SerializedName(SERIALIZED_NAME_LANGUAGE_CODE)
  private String languageCode;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem languageCode(String languageCode) {
    this.languageCode = languageCode;
    return this;
  }

  /**
   * language code in a POST array
   * @return languageCode
   */
  @javax.annotation.Nullable
  public String getLanguageCode() {
    return languageCode;
  }

  public void setLanguageCode(String languageCode) {
    this.languageCode = languageCode;
  }


  public static final String SERIALIZED_NAME_QUESTION = "question";
  @SerializedName(SERIALIZED_NAME_QUESTION)
  private String question;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem question(String question) {
    this.question = question;
    return this;
  }

  /**
   * relevant question
   * @return question
   */
  @javax.annotation.Nullable
  public String getQuestion() {
    return question;
  }

  public void setQuestion(String question) {
    this.question = question;
  }


  public static final String SERIALIZED_NAME_ANSWER = "answer";
  @SerializedName(SERIALIZED_NAME_ANSWER)
  private String answer;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem answer(String answer) {
    this.answer = answer;
    return this;
  }

  /**
   * relevant answer in markdown formatcontent of the result formatted in the markdown markup language
   * @return answer
   */
  @javax.annotation.Nullable
  public String getAnswer() {
    return answer;
  }

  public void setAnswer(String answer) {
    this.answer = answer;
  }


  public static final String SERIALIZED_NAME_SOURCES = "sources";
  @SerializedName(SERIALIZED_NAME_SOURCES)
  private List<Sources> sources;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem sources(List<Sources> sources) {
    this.sources = sources;
    return this;
  }

  /**
   * array of sourcesthe sources the model cited or relied on in its final answerlearn more about the sources and how to retrieve LLM citation data at our Help Center
   * @return sources
   */
  @javax.annotation.Nullable
  public List<Sources> getSources() {
    return sources;
  }

  public void setSources(List<Sources> sources) {
    this.sources = sources;
  }


  public static final String SERIALIZED_NAME_SEARCH_RESULTS = "search_results";
  @SerializedName(SERIALIZED_NAME_SEARCH_RESULTS)
  private List<ItemsSearchResults> searchResults;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem searchResults(List<ItemsSearchResults> searchResults) {
    this.searchResults = searchResults;
    return this;
  }

  /**
   * array of search resultsall web search outputs the model retrieved when looking up information, including duplicates and unused entriesNote: available only for chat_gpt
   * @return searchResults
   */
  @javax.annotation.Nullable
  public List<ItemsSearchResults> getSearchResults() {
    return searchResults;
  }

  public void setSearchResults(List<ItemsSearchResults> searchResults) {
    this.searchResults = searchResults;
  }


  public static final String SERIALIZED_NAME_AI_SEARCH_VOLUME = "ai_search_volume";
  @SerializedName(SERIALIZED_NAME_AI_SEARCH_VOLUME)
  private Long aiSearchVolume;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem aiSearchVolume(Long aiSearchVolume) {
    this.aiSearchVolume = aiSearchVolume;
    return this;
  }

  /**
   * current AI search volume rate of a keywordlearn more about this metric here
   * @return aiSearchVolume
   */
  @javax.annotation.Nullable
  public Long getAiSearchVolume() {
    return aiSearchVolume;
  }

  public void setAiSearchVolume(Long aiSearchVolume) {
    this.aiSearchVolume = aiSearchVolume;
  }


  public static final String SERIALIZED_NAME_MONTHLY_SEARCHES = "monthly_searches";
  @SerializedName(SERIALIZED_NAME_MONTHLY_SEARCHES)
  private List<MonthlySearchesInfo> monthlySearches;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem monthlySearches(List<MonthlySearchesInfo> monthlySearches) {
    this.monthlySearches = monthlySearches;
    return this;
  }

  /**
   * monthly AI search volume ratesarray of objects with AI search volume rates in a certain month of a year
   * @return monthlySearches
   */
  @javax.annotation.Nullable
  public List<MonthlySearchesInfo> getMonthlySearches() {
    return monthlySearches;
  }

  public void setMonthlySearches(List<MonthlySearchesInfo> monthlySearches) {
    this.monthlySearches = monthlySearches;
  }


  public static final String SERIALIZED_NAME_FIRST_RESPONSE_AT = "first_response_at";
  @SerializedName(SERIALIZED_NAME_FIRST_RESPONSE_AT)
  private String firstResponseAt;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem firstResponseAt(String firstResponseAt) {
    this.firstResponseAt = firstResponseAt;
    return this;
  }

  /**
   * date and time when the response data was first recordedin the UTC format: “yyyy-mm-dd hh-mm-ss +00:00”example:2025-10-21 06:25:30 +00:00
   * @return firstResponseAt
   */
  @javax.annotation.Nullable
  public String getFirstResponseAt() {
    return firstResponseAt;
  }

  public void setFirstResponseAt(String firstResponseAt) {
    this.firstResponseAt = firstResponseAt;
  }


  public static final String SERIALIZED_NAME_LAST_RESPONSE_AT = "last_response_at";
  @SerializedName(SERIALIZED_NAME_LAST_RESPONSE_AT)
  private String lastResponseAt;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem lastResponseAt(String lastResponseAt) {
    this.lastResponseAt = lastResponseAt;
    return this;
  }

  /**
   * date and time when the response data was last updatedin the UTC format: “yyyy-mm-dd hh-mm-ss +00:00”example:2025-10-21 06:25:30 +00:00
   * @return lastResponseAt
   */
  @javax.annotation.Nullable
  public String getLastResponseAt() {
    return lastResponseAt;
  }

  public void setLastResponseAt(String lastResponseAt) {
    this.lastResponseAt = lastResponseAt;
  }


  public static final String SERIALIZED_NAME_BRAND_ENTITIES = "brand_entities";
  @SerializedName(SERIALIZED_NAME_BRAND_ENTITIES)
  private List<BrandEntities> brandEntities;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem brandEntities(List<BrandEntities> brandEntities) {
    this.brandEntities = brandEntities;
    return this;
  }

  /**
   * array of brand entitiescontains information on brands mentioned in the responseNote: available only for chat_gpt
   * @return brandEntities
   */
  @javax.annotation.Nullable
  public List<BrandEntities> getBrandEntities() {
    return brandEntities;
  }

  public void setBrandEntities(List<BrandEntities> brandEntities) {
    this.brandEntities = brandEntities;
  }


  public static final String SERIALIZED_NAME_FAN_OUT_QUERIES = "fan_out_queries";
  @SerializedName(SERIALIZED_NAME_FAN_OUT_QUERIES)
  private List<String> fanOutQueries;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem fanOutQueries(List<String> fanOutQueries) {
    this.fanOutQueries = fanOutQueries;
    return this;
  }

  /**
   * array of fan-out queriescontains related search queries derived from the main query to provide a more comprehensive responseNote: available only for chat_gpt
   * @return fanOutQueries
   */
  @javax.annotation.Nullable
  public List<String> getFanOutQueries() {
    return fanOutQueries;
  }

  public void setFanOutQueries(List<String> fanOutQueries) {
    this.fanOutQueries = fanOutQueries;
  }


  public static final String SERIALIZED_NAME_IS_WEB_SEARCH_BASED = "is_web_search_based";
  @SerializedName(SERIALIZED_NAME_IS_WEB_SEARCH_BASED)
  private Boolean isWebSearchBased;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem isWebSearchBased(Boolean isWebSearchBased) {
    this.isWebSearchBased = isWebSearchBased;
    return this;
  }

  /**
   * indicates whether the response was generated using web search resultsif true, the model retrieved live web search results to produce the responseif false, the response was generated from the model's internal knowledge
   * @return isWebSearchBased
   */
  @javax.annotation.Nullable
  public Boolean getIsWebSearchBased() {
    return isWebSearchBased;
  }

  public void setIsWebSearchBased(Boolean isWebSearchBased) {
    this.isWebSearchBased = isWebSearchBased;
  }



  public AiOptimizationLlmMentionsSearchMentionsLiveItem() {
  }

  
    
  private Map<String, Object> additionalProperties;

  public AiOptimizationLlmMentionsSearchMentionsLiveItem putAdditionalProperty(String key, Object value) {
    if (this.additionalProperties == null) {
        this.additionalProperties = new HashMap<String, Object>();
    }
    this.additionalProperties.put(key, value);
    return this;
  }

  public Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  public Object getAdditionalProperty(String key) {
    if (this.additionalProperties == null) {
        return null;
    }
    return this.additionalProperties.get(key);
  }

  

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }


    
    AiOptimizationLlmMentionsSearchMentionsLiveItem aiOptimizationLlmMentionsSearchMentionsLiveItem = (AiOptimizationLlmMentionsSearchMentionsLiveItem) o;
    return

        Objects.equals(this.platform, aiOptimizationLlmMentionsSearchMentionsLiveItem.platform) &&
        Objects.equals(this.modelName, aiOptimizationLlmMentionsSearchMentionsLiveItem.modelName) &&
        Objects.equals(this.locationCode, aiOptimizationLlmMentionsSearchMentionsLiveItem.locationCode) &&
        Objects.equals(this.languageCode, aiOptimizationLlmMentionsSearchMentionsLiveItem.languageCode) &&
        Objects.equals(this.question, aiOptimizationLlmMentionsSearchMentionsLiveItem.question) &&
        Objects.equals(this.answer, aiOptimizationLlmMentionsSearchMentionsLiveItem.answer) &&
        Objects.equals(this.sources, aiOptimizationLlmMentionsSearchMentionsLiveItem.sources) &&
        Objects.equals(this.searchResults, aiOptimizationLlmMentionsSearchMentionsLiveItem.searchResults) &&
        Objects.equals(this.aiSearchVolume, aiOptimizationLlmMentionsSearchMentionsLiveItem.aiSearchVolume) &&
        Objects.equals(this.monthlySearches, aiOptimizationLlmMentionsSearchMentionsLiveItem.monthlySearches) &&
        Objects.equals(this.firstResponseAt, aiOptimizationLlmMentionsSearchMentionsLiveItem.firstResponseAt) &&
        Objects.equals(this.lastResponseAt, aiOptimizationLlmMentionsSearchMentionsLiveItem.lastResponseAt) &&
        Objects.equals(this.brandEntities, aiOptimizationLlmMentionsSearchMentionsLiveItem.brandEntities) &&
        Objects.equals(this.fanOutQueries, aiOptimizationLlmMentionsSearchMentionsLiveItem.fanOutQueries) &&
        Objects.equals(this.isWebSearchBased, aiOptimizationLlmMentionsSearchMentionsLiveItem.isWebSearchBased);  
    
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
  return Objects.hash(platform, modelName, locationCode, languageCode, question, answer, sources, searchResults, aiSearchVolume, monthlySearches, firstResponseAt, lastResponseAt, brandEntities, fanOutQueries, isWebSearchBased);
  }

  private static <T> int hashCodeNullable(JsonNullable<T> a) {
    if (a == null) {
      return 1;
    }
    return a.isPresent() ? Arrays.deepHashCode(new Object[]{a.get()}) : 31;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiOptimizationLlmMentionsSearchMentionsLiveItem {\n");

    sb.append("    platform: ").append(toIndentedString(platform)).append("\n");
    sb.append("    modelName: ").append(toIndentedString(modelName)).append("\n");
    sb.append("    locationCode: ").append(toIndentedString(locationCode)).append("\n");
    sb.append("    languageCode: ").append(toIndentedString(languageCode)).append("\n");
    sb.append("    question: ").append(toIndentedString(question)).append("\n");
    sb.append("    answer: ").append(toIndentedString(answer)).append("\n");
    sb.append("    sources: ").append(toIndentedString(sources)).append("\n");
    sb.append("    searchResults: ").append(toIndentedString(searchResults)).append("\n");
    sb.append("    aiSearchVolume: ").append(toIndentedString(aiSearchVolume)).append("\n");
    sb.append("    monthlySearches: ").append(toIndentedString(monthlySearches)).append("\n");
    sb.append("    firstResponseAt: ").append(toIndentedString(firstResponseAt)).append("\n");
    sb.append("    lastResponseAt: ").append(toIndentedString(lastResponseAt)).append("\n");
    sb.append("    brandEntities: ").append(toIndentedString(brandEntities)).append("\n");
    sb.append("    fanOutQueries: ").append(toIndentedString(fanOutQueries)).append("\n");
    sb.append("    isWebSearchBased: ").append(toIndentedString(isWebSearchBased)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }


  public static HashSet<String> openapiFields;
  public static HashSet<String> openapiRequiredFields;

  static {
    // a set of all properties/fields (JSON key names)
    openapiFields = new HashSet<String>();
    
    openapiFields.add("platform");
    
    openapiFields.add("model_name");
    
    openapiFields.add("location_code");
    
    openapiFields.add("language_code");
    
    openapiFields.add("question");
    
    openapiFields.add("answer");
    
    openapiFields.add("sources");
    
    openapiFields.add("search_results");
    
    openapiFields.add("ai_search_volume");
    
    openapiFields.add("monthly_searches");
    
    openapiFields.add("first_response_at");
    
    openapiFields.add("last_response_at");
    
    openapiFields.add("brand_entities");
    
    openapiFields.add("fan_out_queries");
    
    openapiFields.add("is_web_search_based");
    

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>();
  }


  

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to AiOptimizationLlmMentionsSearchMentionsLiveItem
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!AiOptimizationLlmMentionsSearchMentionsLiveItem.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'AiOptimizationLlmMentionsSearchMentionsLiveItem' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<AiOptimizationLlmMentionsSearchMentionsLiveItem> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(AiOptimizationLlmMentionsSearchMentionsLiveItem.class));

       return (TypeAdapter<T>) new TypeAdapter<AiOptimizationLlmMentionsSearchMentionsLiveItem>() {
           @Override
           public void write(JsonWriter out, AiOptimizationLlmMentionsSearchMentionsLiveItem value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             obj.remove("additionalProperties");
             // serialize additional properties
             if (value.getAdditionalProperties() != null) {
               for (Map.Entry<String, Object> entry : value.getAdditionalProperties().entrySet()) {
                 if (entry.getValue() instanceof String)
                   obj.addProperty(entry.getKey(), (String) entry.getValue());
                 else if (entry.getValue() instanceof Number)
                   obj.addProperty(entry.getKey(), (Number) entry.getValue());
                 else if (entry.getValue() instanceof Boolean)
                   obj.addProperty(entry.getKey(), (Boolean) entry.getValue());
                 else if (entry.getValue() instanceof Character)
                   obj.addProperty(entry.getKey(), (Character) entry.getValue());
                 else {
                   JsonElement jsonElement = gson.toJsonTree(entry.getValue());
                   if (jsonElement.isJsonArray()) {
                     obj.add(entry.getKey(), jsonElement.getAsJsonArray());
                   } else {
                     obj.add(entry.getKey(), jsonElement.getAsJsonObject());
                   }
                 }
               }
             }
             elementAdapter.write(out, obj);
           }

           @Override
           public AiOptimizationLlmMentionsSearchMentionsLiveItem read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             AiOptimizationLlmMentionsSearchMentionsLiveItem instance = thisAdapter.fromJsonTree(jsonObj);
             for (Map.Entry<String, JsonElement> entry : jsonObj.entrySet()) {
               if (!openapiFields.contains(entry.getKey())) {
                 if (entry.getValue().isJsonPrimitive()) { // primitive type
                   if (entry.getValue().getAsJsonPrimitive().isString())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsString());
                   else if (entry.getValue().getAsJsonPrimitive().isNumber())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsNumber());
                   else if (entry.getValue().getAsJsonPrimitive().isBoolean())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsBoolean());
                   else
                     throw new IllegalArgumentException(String.format("The field `%s` has unknown primitive type. Value: %s", entry.getKey(), entry.getValue().toString()));
                 } else if (entry.getValue().isJsonArray()) {
                     instance.putAdditionalProperty(entry.getKey(), gson.fromJson(entry.getValue(), List.class));
                 } else { // JSON object
                     instance.putAdditionalProperty(entry.getKey(), gson.fromJson(entry.getValue(), HashMap.class));
                 }
               }
             }
             return instance;
           }

       }.nullSafe();
    }
  }


  public static AiOptimizationLlmMentionsSearchMentionsLiveItem fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, AiOptimizationLlmMentionsSearchMentionsLiveItem.class);
  }

  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}