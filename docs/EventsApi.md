# EventsApi

All URIs are relative to *https://api.elasticemail.com/v5*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**eventsByTransactionidGet**](EventsApi.md#eventsByTransactionidGet) | **GET** /events/{transactionId} | List Transaction Events |
| [**eventsChannelsByNameExportPost**](EventsApi.md#eventsChannelsByNameExportPost) | **POST** /events/channels/{name}/export | Export Channel Events |
| [**eventsChannelsByNameGet**](EventsApi.md#eventsChannelsByNameGet) | **GET** /events/channels/{name} | List Channel Events |
| [**eventsChannelsExportByIdStatusGet**](EventsApi.md#eventsChannelsExportByIdStatusGet) | **GET** /events/channels/export/{id}/status | Get Channel Event Export Status |
| [**eventsExportByIdStatusGet**](EventsApi.md#eventsExportByIdStatusGet) | **GET** /events/export/{id}/status | Get Event Export Status |
| [**eventsExportPost**](EventsApi.md#eventsExportPost) | **POST** /events/export | Export Events |
| [**eventsGet**](EventsApi.md#eventsGet) | **GET** /events | List Events |
| [**eventsMessagesByMsgidGet**](EventsApi.md#eventsMessagesByMsgidGet) | **GET** /events/messages/{msgid} | Load Message Event History |


<a id="eventsByTransactionidGet"></a>
# **eventsByTransactionidGet**
> EventDetailsListApi5Envelope eventsByTransactionidGet(transactionId, from, to, orderBy, limit, offset, xElasticEmailImpersonateAs)

List Transaction Events

Returns a page of delivery and engagement events for one transaction. Follow the page.next operation when page.has_more is true. Required Access Level: ViewReports

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EventsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EventsApi apiInstance = new EventsApi(defaultClient);
    String transactionId = "transactionId_example"; // String | Transaction identifier returned when the email was sent.
    OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Inclusive RFC 3339 UTC timestamp ending in Z at which to start the range.
    OffsetDateTime to = OffsetDateTime.now(); // OffsetDateTime | Inclusive RFC 3339 UTC timestamp ending in Z at which to end the range.
    EventOrderBy orderBy = EventOrderBy.fromValue("DateDescending"); // EventOrderBy | Ordering for event timestamps.
    Integer limit = 50; // Integer | How many events to return.
    Integer offset = 0; // Integer | How many matching events to skip.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      EventDetailsListApi5Envelope result = apiInstance.eventsByTransactionidGet(transactionId, from, to, orderBy, limit, offset, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EventsApi#eventsByTransactionidGet");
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
| **transactionId** | **String**| Transaction identifier returned when the email was sent. | |
| **from** | **OffsetDateTime**| Inclusive RFC 3339 UTC timestamp ending in Z at which to start the range. | [optional] |
| **to** | **OffsetDateTime**| Inclusive RFC 3339 UTC timestamp ending in Z at which to end the range. | [optional] |
| **orderBy** | [**EventOrderBy**](.md)| Ordering for event timestamps. | [optional] [default to DateDescending] [enum: DateDescending, DateAscending] |
| **limit** | **Integer**| How many events to return. | [optional] [default to 50] |
| **offset** | **Integer**| How many matching events to skip. | [optional] [default to 0] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**EventDetailsListApi5Envelope**](EventDetailsListApi5Envelope.md)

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

<a id="eventsChannelsByNameExportPost"></a>
# **eventsChannelsByNameExportPost**
> EventExportApi5Envelope eventsChannelsByNameExportPost(name, eventTypes, from, to, fileFormat, compressionFormat, fileName, xElasticEmailImpersonateAs)

Export Channel Events

Starts an asynchronous export of delivery and engagement events for one channel. Poll the returned status operation until the export is Ready. Required Access Level: Export

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EventsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EventsApi apiInstance = new EventsApi(defaultClient);
    String name = "name_example"; // String | Name of the channel whose events are exported.
    List<EventType> eventTypes = Arrays.asList(); // List<EventType> | Event types to include. Omit to include every public event type.
    OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Inclusive RFC 3339 UTC timestamp ending in Z at which to start the range.
    OffsetDateTime to = OffsetDateTime.now(); // OffsetDateTime | Inclusive RFC 3339 UTC timestamp ending in Z at which to end the range.
    EventExportFileFormat fileFormat = EventExportFileFormat.fromValue("Csv"); // EventExportFileFormat | Format of the generated export file.
    EventExportCompressionFormat compressionFormat = EventExportCompressionFormat.fromValue("None"); // EventExportCompressionFormat | Compression applied to the generated export file.
    String fileName = "fileName_example"; // String | Optional name for the generated export file.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      EventExportApi5Envelope result = apiInstance.eventsChannelsByNameExportPost(name, eventTypes, from, to, fileFormat, compressionFormat, fileName, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EventsApi#eventsChannelsByNameExportPost");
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
| **name** | **String**| Name of the channel whose events are exported. | |
| **eventTypes** | [**List&lt;EventType&gt;**](EventType.md)| Event types to include. Omit to include every public event type. | [optional] |
| **from** | **OffsetDateTime**| Inclusive RFC 3339 UTC timestamp ending in Z at which to start the range. | [optional] |
| **to** | **OffsetDateTime**| Inclusive RFC 3339 UTC timestamp ending in Z at which to end the range. | [optional] |
| **fileFormat** | [**EventExportFileFormat**](.md)| Format of the generated export file. | [optional] [default to Csv] [enum: Csv, Xml, Json] |
| **compressionFormat** | [**EventExportCompressionFormat**](.md)| Compression applied to the generated export file. | [optional] [default to None] [enum: None, Zip] |
| **fileName** | **String**| Optional name for the generated export file. | [optional] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**EventExportApi5Envelope**](EventExportApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Accepted |  * Location -  <br>  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

<a id="eventsChannelsByNameGet"></a>
# **eventsChannelsByNameGet**
> EventDetailsListApi5Envelope eventsChannelsByNameGet(name, eventTypes, from, to, orderBy, limit, offset, xElasticEmailImpersonateAs)

List Channel Events

Returns a page of delivery and engagement events for one channel. Follow the page.next operation when page.has_more is true. Required Access Level: ViewReports

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EventsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EventsApi apiInstance = new EventsApi(defaultClient);
    String name = "name_example"; // String | Name of the channel whose events are returned.
    List<EventType> eventTypes = Arrays.asList(); // List<EventType> | Event types to include. Omit to include every public event type.
    OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Inclusive RFC 3339 UTC timestamp ending in Z at which to start the range.
    OffsetDateTime to = OffsetDateTime.now(); // OffsetDateTime | Inclusive RFC 3339 UTC timestamp ending in Z at which to end the range.
    EventOrderBy orderBy = EventOrderBy.fromValue("DateDescending"); // EventOrderBy | Ordering for event timestamps.
    Integer limit = 50; // Integer | How many events to return.
    Integer offset = 0; // Integer | How many matching events to skip.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      EventDetailsListApi5Envelope result = apiInstance.eventsChannelsByNameGet(name, eventTypes, from, to, orderBy, limit, offset, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EventsApi#eventsChannelsByNameGet");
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
| **name** | **String**| Name of the channel whose events are returned. | |
| **eventTypes** | [**List&lt;EventType&gt;**](EventType.md)| Event types to include. Omit to include every public event type. | [optional] |
| **from** | **OffsetDateTime**| Inclusive RFC 3339 UTC timestamp ending in Z at which to start the range. | [optional] |
| **to** | **OffsetDateTime**| Inclusive RFC 3339 UTC timestamp ending in Z at which to end the range. | [optional] |
| **orderBy** | [**EventOrderBy**](.md)| Ordering for event timestamps. | [optional] [default to DateDescending] [enum: DateDescending, DateAscending] |
| **limit** | **Integer**| How many events to return. | [optional] [default to 50] |
| **offset** | **Integer**| How many matching events to skip. | [optional] [default to 0] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**EventDetailsListApi5Envelope**](EventDetailsListApi5Envelope.md)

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

<a id="eventsChannelsExportByIdStatusGet"></a>
# **eventsChannelsExportByIdStatusGet**
> EventExportStatusApi5Envelope eventsChannelsExportByIdStatusGet(id, xElasticEmailImpersonateAs)

Get Channel Event Export Status

Returns the current status of a channel event export. Required Access Level: Export

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EventsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EventsApi apiInstance = new EventsApi(defaultClient);
    UUID id = UUID.randomUUID(); // UUID | Export identifier returned when the export was started.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      EventExportStatusApi5Envelope result = apiInstance.eventsChannelsExportByIdStatusGet(id, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EventsApi#eventsChannelsExportByIdStatusGet");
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
| **id** | **UUID**| Export identifier returned when the export was started. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**EventExportStatusApi5Envelope**](EventExportStatusApi5Envelope.md)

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

<a id="eventsExportByIdStatusGet"></a>
# **eventsExportByIdStatusGet**
> EventExportStatusApi5Envelope eventsExportByIdStatusGet(id, xElasticEmailImpersonateAs)

Get Event Export Status

Returns the current status of an account event export. Required Access Level: Export

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EventsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EventsApi apiInstance = new EventsApi(defaultClient);
    UUID id = UUID.randomUUID(); // UUID | Export identifier returned when the export was started.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      EventExportStatusApi5Envelope result = apiInstance.eventsExportByIdStatusGet(id, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EventsApi#eventsExportByIdStatusGet");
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
| **id** | **UUID**| Export identifier returned when the export was started. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**EventExportStatusApi5Envelope**](EventExportStatusApi5Envelope.md)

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

<a id="eventsExportPost"></a>
# **eventsExportPost**
> EventExportApi5Envelope eventsExportPost(eventTypes, from, to, fileFormat, compressionFormat, fileName, xElasticEmailImpersonateAs)

Export Events

Starts an asynchronous export of account delivery and engagement events. Poll the returned status operation until the export is Ready. Required Access Level: Export

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EventsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EventsApi apiInstance = new EventsApi(defaultClient);
    List<EventType> eventTypes = Arrays.asList(); // List<EventType> | Event types to include. Omit to include every public event type.
    OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Inclusive RFC 3339 UTC timestamp ending in Z at which to start the range.
    OffsetDateTime to = OffsetDateTime.now(); // OffsetDateTime | Inclusive RFC 3339 UTC timestamp ending in Z at which to end the range.
    EventExportFileFormat fileFormat = EventExportFileFormat.fromValue("Csv"); // EventExportFileFormat | Format of the generated export file.
    EventExportCompressionFormat compressionFormat = EventExportCompressionFormat.fromValue("None"); // EventExportCompressionFormat | Compression applied to the generated export file.
    String fileName = "fileName_example"; // String | Optional name for the generated export file.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      EventExportApi5Envelope result = apiInstance.eventsExportPost(eventTypes, from, to, fileFormat, compressionFormat, fileName, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EventsApi#eventsExportPost");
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
| **eventTypes** | [**List&lt;EventType&gt;**](EventType.md)| Event types to include. Omit to include every public event type. | [optional] |
| **from** | **OffsetDateTime**| Inclusive RFC 3339 UTC timestamp ending in Z at which to start the range. | [optional] |
| **to** | **OffsetDateTime**| Inclusive RFC 3339 UTC timestamp ending in Z at which to end the range. | [optional] |
| **fileFormat** | [**EventExportFileFormat**](.md)| Format of the generated export file. | [optional] [default to Csv] [enum: Csv, Xml, Json] |
| **compressionFormat** | [**EventExportCompressionFormat**](.md)| Compression applied to the generated export file. | [optional] [default to None] [enum: None, Zip] |
| **fileName** | **String**| Optional name for the generated export file. | [optional] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**EventExportApi5Envelope**](EventExportApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Accepted |  * Location -  <br>  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

<a id="eventsGet"></a>
# **eventsGet**
> EventDetailsListApi5Envelope eventsGet(eventTypes, from, to, orderBy, limit, offset, xElasticEmailImpersonateAs)

List Events

Returns a page of delivery and engagement events for the account. Follow the page.next operation when page.has_more is true. Required Access Level: ViewReports

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EventsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EventsApi apiInstance = new EventsApi(defaultClient);
    List<EventType> eventTypes = Arrays.asList(); // List<EventType> | Event types to include. Omit to include every public event type.
    OffsetDateTime from = OffsetDateTime.now(); // OffsetDateTime | Inclusive RFC 3339 UTC timestamp ending in Z at which to start the range.
    OffsetDateTime to = OffsetDateTime.now(); // OffsetDateTime | Inclusive RFC 3339 UTC timestamp ending in Z at which to end the range.
    EventOrderBy orderBy = EventOrderBy.fromValue("DateDescending"); // EventOrderBy | Ordering for event timestamps.
    Integer limit = 50; // Integer | How many events to return.
    Integer offset = 0; // Integer | How many matching events to skip.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      EventDetailsListApi5Envelope result = apiInstance.eventsGet(eventTypes, from, to, orderBy, limit, offset, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EventsApi#eventsGet");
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
| **eventTypes** | [**List&lt;EventType&gt;**](EventType.md)| Event types to include. Omit to include every public event type. | [optional] |
| **from** | **OffsetDateTime**| Inclusive RFC 3339 UTC timestamp ending in Z at which to start the range. | [optional] |
| **to** | **OffsetDateTime**| Inclusive RFC 3339 UTC timestamp ending in Z at which to end the range. | [optional] |
| **orderBy** | [**EventOrderBy**](.md)| Ordering for event timestamps. | [optional] [default to DateDescending] [enum: DateDescending, DateAscending] |
| **limit** | **Integer**| How many events to return. | [optional] [default to 50] |
| **offset** | **Integer**| How many matching events to skip. | [optional] [default to 0] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**EventDetailsListApi5Envelope**](EventDetailsListApi5Envelope.md)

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

<a id="eventsMessagesByMsgidGet"></a>
# **eventsMessagesByMsgidGet**
> MessageEventHistoryApi5Envelope eventsMessagesByMsgidGet(msgid, xElasticEmailImpersonateAs)

Load Message Event History

Returns the complete retained event history for one message ID. When the retained partition exists but no event has arrived yet, the response is Pending and its poll tells the caller how to wait. A false EventHorizon.HistoryComplete means delivery is still pending or the message&#39;s log partition has expired; inspect EventHorizon.Detail to distinguish them. Required Access Level: ViewReports

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EventsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EventsApi apiInstance = new EventsApi(defaultClient);
    String msgid = "msgid_example"; // String | Message identifier returned when the email was sent.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      MessageEventHistoryApi5Envelope result = apiInstance.eventsMessagesByMsgidGet(msgid, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EventsApi#eventsMessagesByMsgidGet");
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
| **msgid** | **String**| Message identifier returned when the email was sent. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**MessageEventHistoryApi5Envelope**](MessageEventHistoryApi5Envelope.md)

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

