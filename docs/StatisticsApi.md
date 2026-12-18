# StatisticsApi

All URIs are relative to *https://api.elasticemail.com/v5*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**statisticsCampaignsByNameGet**](StatisticsApi.md#statisticsCampaignsByNameGet) | **GET** /statistics/campaigns/{name} | Load Campaign Statistics |
| [**statisticsCampaignsGet**](StatisticsApi.md#statisticsCampaignsGet) | **GET** /statistics/campaigns | List Campaign Statistics |
| [**statisticsChannelsByNameGet**](StatisticsApi.md#statisticsChannelsByNameGet) | **GET** /statistics/channels/{name} | Load Channel Statistics |
| [**statisticsChannelsGet**](StatisticsApi.md#statisticsChannelsGet) | **GET** /statistics/channels | List Channel Statistics |
| [**statisticsGet**](StatisticsApi.md#statisticsGet) | **GET** /statistics | Load Account Statistics |


<a id="statisticsCampaignsByNameGet"></a>
# **statisticsCampaignsByNameGet**
> ChannelStatisticsSummaryApi5Envelope statisticsCampaignsByNameGet(name, xElasticEmailImpersonateAs)

Load Campaign Statistics

Returns delivery and engagement totals for one campaign. Required Access Level: ViewChannels

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.StatisticsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    StatisticsApi apiInstance = new StatisticsApi(defaultClient);
    String name = "name_example"; // String | Name of the campaign to retrieve.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ChannelStatisticsSummaryApi5Envelope result = apiInstance.statisticsCampaignsByNameGet(name, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling StatisticsApi#statisticsCampaignsByNameGet");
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
| **name** | **String**| Name of the campaign to retrieve. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ChannelStatisticsSummaryApi5Envelope**](ChannelStatisticsSummaryApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

<a id="statisticsCampaignsGet"></a>
# **statisticsCampaignsGet**
> ChannelStatisticsSummaryListApi5Envelope statisticsCampaignsGet(limit, offset, xElasticEmailImpersonateAs)

List Campaign Statistics

Returns statistics for the account&#39;s campaigns. Follow the page.next operation when page.has_more is true. Required Access Level: ViewChannels

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.StatisticsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    StatisticsApi apiInstance = new StatisticsApi(defaultClient);
    Integer limit = 50; // Integer | How many campaign statistics to return.
    Integer offset = 0; // Integer | How many campaign statistics to skip.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ChannelStatisticsSummaryListApi5Envelope result = apiInstance.statisticsCampaignsGet(limit, offset, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling StatisticsApi#statisticsCampaignsGet");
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
| **limit** | **Integer**| How many campaign statistics to return. | [optional] [default to 50] |
| **offset** | **Integer**| How many campaign statistics to skip. | [optional] [default to 0] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ChannelStatisticsSummaryListApi5Envelope**](ChannelStatisticsSummaryListApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

<a id="statisticsChannelsByNameGet"></a>
# **statisticsChannelsByNameGet**
> ChannelStatisticsSummaryApi5Envelope statisticsChannelsByNameGet(name, xElasticEmailImpersonateAs)

Load Channel Statistics

Returns delivery and engagement totals for one named channel. Required Access Level: ViewChannels

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.StatisticsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    StatisticsApi apiInstance = new StatisticsApi(defaultClient);
    String name = "name_example"; // String | Name of the channel to retrieve.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ChannelStatisticsSummaryApi5Envelope result = apiInstance.statisticsChannelsByNameGet(name, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling StatisticsApi#statisticsChannelsByNameGet");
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
| **name** | **String**| Name of the channel to retrieve. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ChannelStatisticsSummaryApi5Envelope**](ChannelStatisticsSummaryApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

<a id="statisticsChannelsGet"></a>
# **statisticsChannelsGet**
> ChannelStatisticsSummaryListApi5Envelope statisticsChannelsGet(limit, offset, xElasticEmailImpersonateAs)

List Channel Statistics

Returns statistics for the account&#39;s active non-campaign channels. Follow the page.next operation when page.has_more is true. Required Access Level: ViewChannels

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.StatisticsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    StatisticsApi apiInstance = new StatisticsApi(defaultClient);
    Integer limit = 50; // Integer | How many channel statistics to return.
    Integer offset = 0; // Integer | How many channel statistics to skip.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ChannelStatisticsSummaryListApi5Envelope result = apiInstance.statisticsChannelsGet(limit, offset, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling StatisticsApi#statisticsChannelsGet");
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
| **limit** | **Integer**| How many channel statistics to return. | [optional] [default to 50] |
| **offset** | **Integer**| How many channel statistics to skip. | [optional] [default to 0] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ChannelStatisticsSummaryListApi5Envelope**](ChannelStatisticsSummaryListApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

<a id="statisticsGet"></a>
# **statisticsGet**
> StatisticsSummaryApi5Envelope statisticsGet(from, to, xElasticEmailImpersonateAs)

Load Account Statistics

Returns aggregate account statistics for whole UTC calendar days from from through to, inclusive. When to is omitted, the range ends on the current UTC day. Required Access Level: ViewReports

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.StatisticsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    StatisticsApi apiInstance = new StatisticsApi(defaultClient);
    OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | UTC date and time. Its UTC calendar day is included as the first day in the range.
    OffsetDateTime to = OffsetDateTime.now(); // OffsetDateTime | Optional UTC date and time. Its UTC calendar day is included as the last day in the range; it must be later than from.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      StatisticsSummaryApi5Envelope result = apiInstance.statisticsGet(from, to, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling StatisticsApi#statisticsGet");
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
| **from** | **OffsetDateTime**| UTC date and time. Its UTC calendar day is included as the first day in the range. | |
| **to** | **OffsetDateTime**| Optional UTC date and time. Its UTC calendar day is included as the last day in the range; it must be later than from. | [optional] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**StatisticsSummaryApi5Envelope**](StatisticsSummaryApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

