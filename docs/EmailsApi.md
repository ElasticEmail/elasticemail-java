# EmailsApi

All URIs are relative to *https://api.elasticemail.com/v5*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**emailsByMessageidViewGet**](EmailsApi.md#emailsByMessageidViewGet) | **GET** /emails/{messageId}/view | View Email |
| [**emailsByTransactionidStatusGet**](EmailsApi.md#emailsByTransactionidStatusGet) | **GET** /emails/{transactionId}/status | Get Send Status |
| [**emailsMergeFilePost**](EmailsApi.md#emailsMergeFilePost) | **POST** /emails/merge-file | Send Email To A CSV File |
| [**emailsPost**](EmailsApi.md#emailsPost) | **POST** /emails | Send Bulk Email |
| [**emailsTransactionalPost**](EmailsApi.md#emailsTransactionalPost) | **POST** /emails/transactional | Send Transactional Email |
| [**emailsTransactionalWithAttachmentsPost**](EmailsApi.md#emailsTransactionalWithAttachmentsPost) | **POST** /emails/transactional/with-attachments | Send Transactional Email With Attachments |
| [**emailsWithAttachmentsPost**](EmailsApi.md#emailsWithAttachmentsPost) | **POST** /emails/with-attachments | Send Bulk Email With Attachments |


<a id="emailsByMessageidViewGet"></a>
# **emailsByMessageidViewGet**
> EmailMessageApi5Envelope emailsByMessageidViewGet(messageId, xElasticEmailImpersonateAs)

View Email

Returns one sent email: its content, the files it carried and what happened to it. The content of older emails is no longer kept. Required Access Level: ViewReports

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EmailsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EmailsApi apiInstance = new EmailsApi(defaultClient);
    String messageId = "messageId_example"; // String | The email's message id, as a single-recipient send or the status operation returns it.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      EmailMessageApi5Envelope result = apiInstance.emailsByMessageidViewGet(messageId, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EmailsApi#emailsByMessageidViewGet");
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
| **messageId** | **String**| The email&#39;s message id, as a single-recipient send or the status operation returns it. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**EmailMessageApi5Envelope**](EmailMessageApi5Envelope.md)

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

<a id="emailsByTransactionidStatusGet"></a>
# **emailsByTransactionidStatusGet**
> EmailTransactionStatusApi5Envelope emailsByTransactionidStatusGet(transactionId, includeRecipients, includeMessageIds, xElasticEmailImpersonateAs)

Get Send Status

Says what has happened to a send: how far it has got, how many emails were delivered, and which recipients were not delivered and why. While the send is still going, the response&#39;s poll says when to ask again. Required Access Level: ViewReports

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EmailsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EmailsApi apiInstance = new EmailsApi(defaultClient);
    String transactionId = "transactionId_example"; // String | The TransactionId the send returned.
    Boolean includeRecipients = false; // Boolean | Whether to list the addresses behind each count.
    Boolean includeMessageIds = false; // Boolean | Whether to list the message id of every email in the send.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      EmailTransactionStatusApi5Envelope result = apiInstance.emailsByTransactionidStatusGet(transactionId, includeRecipients, includeMessageIds, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EmailsApi#emailsByTransactionidStatusGet");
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
| **transactionId** | **String**| The TransactionId the send returned. | |
| **includeRecipients** | **Boolean**| Whether to list the addresses behind each count. | [optional] [default to false] |
| **includeMessageIds** | **Boolean**| Whether to list the message id of every email in the send. | [optional] [default to false] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**EmailTransactionStatusApi5Envelope**](EmailTransactionStatusApi5Envelope.md)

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

<a id="emailsMergeFilePost"></a>
# **emailsMergeFilePost**
> EmailSendResultApi5Envelope emailsMergeFilePost(message, files, idempotencyKey, xElasticEmailImpersonateAs)

Send Email To A CSV File

Sends the email separately to each recipient listed in a CSV file sent with the request, each copy merged with the fields of the recipient&#39;s row. The CSV is the &#39;files&#39; part whose file name the message gives as MergeFileName; any other files are attached. The response says the send was accepted; follow its poll to learn whether it was delivered. Send the request as multipart/form-data, not JSON: first a &#39;message&#39; part holding the JSON metadata, then one &#39;files&#39; part per file, carrying the file&#39;s raw bytes rather than base64. Required Access Level: SendHttp

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EmailsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EmailsApi apiInstance = new EmailsApi(defaultClient);
    MergeFileEmail message = new MergeFileEmail(); // MergeFileEmail | 
    List<File> files = Arrays.asList(); // List<File> | The CSV of recipients, then any files to attach, one part per file, each with a file name.
    String idempotencyKey = "6f1c2a7e-3b4d-4e8f-9a1b-2c3d4e5f6a7b"; // String | Makes a retry of this request safe. A repeated request with the same key and the same body gets the stored response of the first one and is not executed again. Generate a new key, e.g. a UUID v4, for each request and reuse it only to retry that request. Keys are scoped to the account and kept for 24 hours after the first request.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      EmailSendResultApi5Envelope result = apiInstance.emailsMergeFilePost(message, files, idempotencyKey, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EmailsApi#emailsMergeFilePost");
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
| **message** | [**MergeFileEmail**](MergeFileEmail.md)|  | |
| **files** | **List&lt;File&gt;**| The CSV of recipients, then any files to attach, one part per file, each with a file name. | |
| **idempotencyKey** | **String**| Makes a retry of this request safe. A repeated request with the same key and the same body gets the stored response of the first one and is not executed again. Generate a new key, e.g. a UUID v4, for each request and reuse it only to retry that request. Keys are scoped to the account and kept for 24 hours after the first request. | [optional] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**EmailSendResultApi5Envelope**](EmailSendResultApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Accepted |  * Location -  <br>  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

<a id="emailsPost"></a>
# **emailsPost**
> EmailSendResultApi5Envelope emailsPost(bulkEmail, idempotencyKey, xElasticEmailImpersonateAs)

Send Bulk Email

Sends the email separately to each recipient, each copy merged with that recipient&#39;s fields. The response says the send was accepted; follow its poll to learn whether it was delivered. To attach files sent with the request, use /emails/with-attachments, which takes the same message as multipart/form-data. Required Access Level: SendHttp

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EmailsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EmailsApi apiInstance = new EmailsApi(defaultClient);
    BulkEmail bulkEmail = new BulkEmail(); // BulkEmail | The email to send.
    String idempotencyKey = "6f1c2a7e-3b4d-4e8f-9a1b-2c3d4e5f6a7b"; // String | Makes a retry of this request safe. A repeated request with the same key and the same body gets the stored response of the first one and is not executed again. Generate a new key, e.g. a UUID v4, for each request and reuse it only to retry that request. Keys are scoped to the account and kept for 24 hours after the first request.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      EmailSendResultApi5Envelope result = apiInstance.emailsPost(bulkEmail, idempotencyKey, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EmailsApi#emailsPost");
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
| **bulkEmail** | [**BulkEmail**](BulkEmail.md)| The email to send. | |
| **idempotencyKey** | **String**| Makes a retry of this request safe. A repeated request with the same key and the same body gets the stored response of the first one and is not executed again. Generate a new key, e.g. a UUID v4, for each request and reuse it only to retry that request. Keys are scoped to the account and kept for 24 hours after the first request. | [optional] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**EmailSendResultApi5Envelope**](EmailSendResultApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Accepted |  * Location -  <br>  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

<a id="emailsTransactionalPost"></a>
# **emailsTransactionalPost**
> EmailSendResultApi5Envelope emailsTransactionalPost(transactionalEmail, idempotencyKey, xElasticEmailImpersonateAs)

Send Transactional Email

Sends one email to a few recipients who all see one another. The response says the send was accepted; follow its poll to learn whether it was delivered. To attach files sent with the request, use the operation at /emails/transactional/with-attachments, which takes the same message as multipart/form-data. Required Access Level: SendHttp

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EmailsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EmailsApi apiInstance = new EmailsApi(defaultClient);
    TransactionalEmail transactionalEmail = new TransactionalEmail(); // TransactionalEmail | The email to send.
    String idempotencyKey = "6f1c2a7e-3b4d-4e8f-9a1b-2c3d4e5f6a7b"; // String | Makes a retry of this request safe. A repeated request with the same key and the same body gets the stored response of the first one and is not executed again. Generate a new key, e.g. a UUID v4, for each request and reuse it only to retry that request. Keys are scoped to the account and kept for 24 hours after the first request.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      EmailSendResultApi5Envelope result = apiInstance.emailsTransactionalPost(transactionalEmail, idempotencyKey, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EmailsApi#emailsTransactionalPost");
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
| **transactionalEmail** | [**TransactionalEmail**](TransactionalEmail.md)| The email to send. | |
| **idempotencyKey** | **String**| Makes a retry of this request safe. A repeated request with the same key and the same body gets the stored response of the first one and is not executed again. Generate a new key, e.g. a UUID v4, for each request and reuse it only to retry that request. Keys are scoped to the account and kept for 24 hours after the first request. | [optional] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**EmailSendResultApi5Envelope**](EmailSendResultApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Accepted |  * Location -  <br>  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

<a id="emailsTransactionalWithAttachmentsPost"></a>
# **emailsTransactionalWithAttachmentsPost**
> EmailSendResultApi5Envelope emailsTransactionalWithAttachmentsPost(message, attachments, idempotencyKey, xElasticEmailImpersonateAs)

Send Transactional Email With Attachments

Sends one email to a few recipients who all see one another, with files attached. The response says the send was accepted; follow its poll to learn whether it was delivered. Without files to send, use /emails/transactional, which takes the same message as JSON. Send the request as multipart/form-data, not JSON: first a &#39;message&#39; part holding the JSON metadata, then one &#39;attachments&#39; part per file, carrying the file&#39;s raw bytes rather than base64. Required Access Level: SendHttp

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EmailsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EmailsApi apiInstance = new EmailsApi(defaultClient);
    TransactionalEmail message = new TransactionalEmail(); // TransactionalEmail | 
    List<File> attachments = Arrays.asList(); // List<File> | The files to attach, one part per file, each with a file name.
    String idempotencyKey = "6f1c2a7e-3b4d-4e8f-9a1b-2c3d4e5f6a7b"; // String | Makes a retry of this request safe. A repeated request with the same key and the same body gets the stored response of the first one and is not executed again. Generate a new key, e.g. a UUID v4, for each request and reuse it only to retry that request. Keys are scoped to the account and kept for 24 hours after the first request.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      EmailSendResultApi5Envelope result = apiInstance.emailsTransactionalWithAttachmentsPost(message, attachments, idempotencyKey, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EmailsApi#emailsTransactionalWithAttachmentsPost");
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
| **message** | [**TransactionalEmail**](TransactionalEmail.md)|  | |
| **attachments** | **List&lt;File&gt;**| The files to attach, one part per file, each with a file name. | |
| **idempotencyKey** | **String**| Makes a retry of this request safe. A repeated request with the same key and the same body gets the stored response of the first one and is not executed again. Generate a new key, e.g. a UUID v4, for each request and reuse it only to retry that request. Keys are scoped to the account and kept for 24 hours after the first request. | [optional] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**EmailSendResultApi5Envelope**](EmailSendResultApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Accepted |  * Location -  <br>  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

<a id="emailsWithAttachmentsPost"></a>
# **emailsWithAttachmentsPost**
> EmailSendResultApi5Envelope emailsWithAttachmentsPost(message, attachments, idempotencyKey, xElasticEmailImpersonateAs)

Send Bulk Email With Attachments

Sends the email separately to each recipient, each copy merged with that recipient&#39;s fields, with files attached. The response says the send was accepted; follow its poll to learn whether it was delivered. Without files to send, use /emails, which takes the same message as JSON. Send the request as multipart/form-data, not JSON: first a &#39;message&#39; part holding the JSON metadata, then one &#39;attachments&#39; part per file, carrying the file&#39;s raw bytes rather than base64. Required Access Level: SendHttp

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.EmailsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    EmailsApi apiInstance = new EmailsApi(defaultClient);
    BulkEmail message = new BulkEmail(); // BulkEmail | 
    List<File> attachments = Arrays.asList(); // List<File> | The files to attach, one part per file, each with a file name.
    String idempotencyKey = "6f1c2a7e-3b4d-4e8f-9a1b-2c3d4e5f6a7b"; // String | Makes a retry of this request safe. A repeated request with the same key and the same body gets the stored response of the first one and is not executed again. Generate a new key, e.g. a UUID v4, for each request and reuse it only to retry that request. Keys are scoped to the account and kept for 24 hours after the first request.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      EmailSendResultApi5Envelope result = apiInstance.emailsWithAttachmentsPost(message, attachments, idempotencyKey, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EmailsApi#emailsWithAttachmentsPost");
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
| **message** | [**BulkEmail**](BulkEmail.md)|  | |
| **attachments** | **List&lt;File&gt;**| The files to attach, one part per file, each with a file name. | |
| **idempotencyKey** | **String**| Makes a retry of this request safe. A repeated request with the same key and the same body gets the stored response of the first one and is not executed again. Generate a new key, e.g. a UUID v4, for each request and reuse it only to retry that request. Keys are scoped to the account and kept for 24 hours after the first request. | [optional] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**EmailSendResultApi5Envelope**](EmailSendResultApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Accepted |  * Location -  <br>  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

