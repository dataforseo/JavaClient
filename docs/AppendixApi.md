# AppendixApi

All URIs are relative to *https://api.dataforseo.com*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**userData**](AppendixApi.md#userData) | **GET**  /v3/appendix/user_data  |
| [**errors**](AppendixApi.md#errors) | **GET**  /v3/appendix/errors  |
| [**webhookResend**](AppendixApi.md#webhookResend) | **POST**  /v3/appendix/webhook_resend  |
| [**appendixStatus**](AppendixApi.md#appendixStatus) | **GET**  /v3/appendix/status  |
| [**gotoUrlConverter**](AppendixApi.md#gotoUrlConverter) | **POST**  /v3/appendix/goto_url_converter  |

<a id="userData"></a>
# **userData**
> AppendixUserDataResponseInfo userData()


### Example
```java
    
import io.github.dataforseo.client.ApiClient;
import io.github.dataforseo.client.ApiException;
import io.github.dataforseo.client.Configuration;
import io.github.dataforseo.client.auth.*;
import io.github.dataforseo.client.model.*;
import io.github.dataforseo.client.api.SerpApi;
import java.util.List;
import java.util.Map;

public class Example {
  public static void main(String[] args) {
  try {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.dataforseo.com");


    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("USERNAME");
    basicAuth.setPassword("PASSWORD");
    AppendixApi apiInstance = new AppendixApi(defaultClient);

    AppendixUserDataResponseInfo response = apiInstance.userData();
    System.out.println(result);
  } catch (ApiException e) {
      System.err.println("Exception when calling AppendixApi#userData");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters


    
This endpoint does not need any parameter.
    


### Return type

[**AppendixUserDataResponseInfo**](AppendixUserDataResponseInfo.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful operation |  -  |

<a id="errors"></a>
# **errors**
> AppendixErrorsResponseInfo errors()


### Example
```java
    
import io.github.dataforseo.client.ApiClient;
import io.github.dataforseo.client.ApiException;
import io.github.dataforseo.client.Configuration;
import io.github.dataforseo.client.auth.*;
import io.github.dataforseo.client.model.*;
import io.github.dataforseo.client.api.SerpApi;
import java.util.List;
import java.util.Map;

public class Example {
  public static void main(String[] args) {
  try {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.dataforseo.com");


    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("USERNAME");
    basicAuth.setPassword("PASSWORD");
    AppendixApi apiInstance = new AppendixApi(defaultClient);

    AppendixErrorsResponseInfo response = apiInstance.errors();
    System.out.println(result);
  } catch (ApiException e) {
      System.err.println("Exception when calling AppendixApi#errors");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters


    
This endpoint does not need any parameter.
    


### Return type

[**AppendixErrorsResponseInfo**](AppendixErrorsResponseInfo.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful operation |  -  |

<a id="webhookResend"></a>
# **webhookResend**
> AppendixWebhookResendResponseInfo webhookResend()


### Example
```java
    
import io.github.dataforseo.client.ApiClient;
import io.github.dataforseo.client.ApiException;
import io.github.dataforseo.client.Configuration;
import io.github.dataforseo.client.auth.*;
import io.github.dataforseo.client.model.*;
import io.github.dataforseo.client.api.SerpApi;
import java.util.List;
import java.util.Map;

public class Example {
  public static void main(String[] args) {
  try {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.dataforseo.com");


    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("USERNAME");
    basicAuth.setPassword("PASSWORD");
    AppendixApi apiInstance = new AppendixApi(defaultClient);
    AppendixWebhookResendRequestInfo model = new AppendixWebhookResendRequestInfo()
        .id("08161139-0001-0066-1000-06491d097ed5");
    AppendixWebhookResendResponseInfo response = apiInstance.webhookResend(List.of(model));
    System.out.println(result);
  } catch (ApiException e) {
      System.err.println("Exception when calling AppendixApi#webhookResend");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

    | Name | Type | Description  | Notes |
    |------------- | ------------- | ------------- | -------------|
    | **** | [**List&lt;List<AppendixWebhookResendRequestInfo>&gt;**](List<AppendixWebhookResendRequestInfo>.md)|  | [optional] |



### Return type

[**AppendixWebhookResendResponseInfo**](AppendixWebhookResendResponseInfo.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful operation |  -  |

<a id="appendixStatus"></a>
# **appendixStatus**
> AppendixStatusResponseInfo appendixStatus()


### Example
```java
    
import io.github.dataforseo.client.ApiClient;
import io.github.dataforseo.client.ApiException;
import io.github.dataforseo.client.Configuration;
import io.github.dataforseo.client.auth.*;
import io.github.dataforseo.client.model.*;
import io.github.dataforseo.client.api.SerpApi;
import java.util.List;
import java.util.Map;

public class Example {
  public static void main(String[] args) {
  try {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.dataforseo.com");


    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("USERNAME");
    basicAuth.setPassword("PASSWORD");
    AppendixApi apiInstance = new AppendixApi(defaultClient);

    AppendixStatusResponseInfo response = apiInstance.appendixStatus();
    System.out.println(result);
  } catch (ApiException e) {
      System.err.println("Exception when calling AppendixApi#appendixStatus");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters


    
This endpoint does not need any parameter.
    


### Return type

[**AppendixStatusResponseInfo**](AppendixStatusResponseInfo.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful operation |  -  |

<a id="gotoUrlConverter"></a>
# **gotoUrlConverter**
> AppendixGotoUrlConverterResponseInfo gotoUrlConverter()


### Example
```java
    
import io.github.dataforseo.client.ApiClient;
import io.github.dataforseo.client.ApiException;
import io.github.dataforseo.client.Configuration;
import io.github.dataforseo.client.auth.*;
import io.github.dataforseo.client.model.*;
import io.github.dataforseo.client.api.SerpApi;
import java.util.List;
import java.util.Map;

public class Example {
  public static void main(String[] args) {
  try {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.dataforseo.com");


    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("USERNAME");
    basicAuth.setPassword("PASSWORD");
    AppendixApi apiInstance = new AppendixApi(defaultClient);
    AppendixGotoUrlConverterRequestInfo model = new AppendixGotoUrlConverterRequestInfo()
        .gotoUrls(List.of(
            "https://google.com/goto?url=CAESzQEBxCJF16V04Pb-tcXAl05OtigBoKA1J3lVpfpzf09QOcqcQEvdCKlf94UJ6F4o_7naFKGaLy05DLlzRwmDBACWmsRwtv9Gn1XrwC_cB-4PVBvXlbtrrTHvgzoGDEK86Wx6vnACdTlQBORXRigBVXFH0HWFf3BKDOvZ47xsJiqRVhw-kP-w5jutgPFB74b9dXASP7NX2WuNgmlrsD2-URUlzOpeg86_xxPSzy9aazBdu_DLBbmNQIdmv5jO2QNZ9cjyxasjYoVTEJLllXxC&gsessionid=SudRKTC2r02VMqz3G2elfb71GwWNS_XTjKR0nEs9IXj1MD7drIatdg"
        ));
    AppendixGotoUrlConverterResponseInfo response = apiInstance.gotoUrlConverter(List.of(model));
    System.out.println(result);
  } catch (ApiException e) {
      System.err.println("Exception when calling AppendixApi#gotoUrlConverter");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

    | Name | Type | Description  | Notes |
    |------------- | ------------- | ------------- | -------------|
    | **** | [**List&lt;List<AppendixGotoUrlConverterRequestInfo>&gt;**](List<AppendixGotoUrlConverterRequestInfo>.md)|  | [optional] |



### Return type

[**AppendixGotoUrlConverterResponseInfo**](AppendixGotoUrlConverterResponseInfo.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful operation |  -  |