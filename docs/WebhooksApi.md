# WebhooksApi

All URIs are relative to *https://api.elasticemail.com/v5*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**webhooksByWebhookidDelete**](WebhooksApi.md#webhooksByWebhookidDelete) | **DELETE** /webhooks/{webhookId} | Delete Webhook |
| [**webhooksByWebhookidGet**](WebhooksApi.md#webhooksByWebhookidGet) | **GET** /webhooks/{webhookId} | Load Webhook |
| [**webhooksByWebhookidPatch**](WebhooksApi.md#webhooksByWebhookidPatch) | **PATCH** /webhooks/{webhookId} | Update Webhook |
| [**webhooksByWebhookidSecretRotatePost**](WebhooksApi.md#webhooksByWebhookidSecretRotatePost) | **POST** /webhooks/{webhookId}/secret/rotate | Rotate Webhook Signing Secret |
| [**webhooksGet**](WebhooksApi.md#webhooksGet) | **GET** /webhooks | List Webhooks |
| [**webhooksPost**](WebhooksApi.md#webhooksPost) | **POST** /webhooks | Add Webhook |


<a id="webhooksByWebhookidDelete"></a>
# **webhooksByWebhookidDelete**
> Api5Envelope webhooksByWebhookidDelete(webhookId, xElasticEmailImpersonateAs)

Delete Webhook

Deletes a webhook. Notifications already queued for it may still be delivered. Required Access Level: ModifyWebNotifications

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.WebhooksApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    WebhooksApi apiInstance = new WebhooksApi(defaultClient);
    String webhookId = "webhookId_example"; // String | Identifier of the webhook (a UUID), as returned when it was added.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      Api5Envelope result = apiInstance.webhooksByWebhookidDelete(webhookId, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling WebhooksApi#webhooksByWebhookidDelete");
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
| **webhookId** | **String**| Identifier of the webhook (a UUID), as returned when it was added. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**Api5Envelope**](Api5Envelope.md)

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

<a id="webhooksByWebhookidGet"></a>
# **webhooksByWebhookidGet**
> WebhookDetailsApi5Envelope webhooksByWebhookidGet(webhookId, xElasticEmailImpersonateAs)

Load Webhook

Returns a webhook, including whether anything stops it from being notified. Its signing secret is never included. Required Access Level: ViewWebNotifications

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.WebhooksApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    WebhooksApi apiInstance = new WebhooksApi(defaultClient);
    String webhookId = "webhookId_example"; // String | Identifier of the webhook (a UUID), as returned when it was added.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      WebhookDetailsApi5Envelope result = apiInstance.webhooksByWebhookidGet(webhookId, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling WebhooksApi#webhooksByWebhookidGet");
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
| **webhookId** | **String**| Identifier of the webhook (a UUID), as returned when it was added. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**WebhookDetailsApi5Envelope**](WebhookDetailsApi5Envelope.md)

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

<a id="webhooksByWebhookidPatch"></a>
# **webhooksByWebhookidPatch**
> WebhookDetailsApi5Envelope webhooksByWebhookidPatch(webhookId, webhookChanges, xElasticEmailImpersonateAs)

Update Webhook

Changes a webhook. Only the fields in the body change: a field left out, or sent as null, keeps its current value, while false is a value and turns the setting off, so send only what should change. Events change one at a time the same way. A URL other than the current one is sent a test notification first, sent and signed the way the webhook sends, and saved only if it answers with a 2xx status; a signed webhook&#39;s endpoint already has the secret, so 401 and 403 are refused here. The current URL sent back unchanged is not tested again, so a webhook whose endpoint fails can still be disabled with the object read from Load Webhook. Signing and the delivery method cannot be changed: add a new webhook under a different URL for that, then delete this one. Required Access Level: ModifyWebNotifications

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.WebhooksApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    WebhooksApi apiInstance = new WebhooksApi(defaultClient);
    String webhookId = "webhookId_example"; // String | Identifier of the webhook (a UUID), as returned when it was added.
    WebhookChanges webhookChanges = new WebhookChanges(); // WebhookChanges | Values to change
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      WebhookDetailsApi5Envelope result = apiInstance.webhooksByWebhookidPatch(webhookId, webhookChanges, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling WebhooksApi#webhooksByWebhookidPatch");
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
| **webhookId** | **String**| Identifier of the webhook (a UUID), as returned when it was added. | |
| **webhookChanges** | [**WebhookChanges**](WebhookChanges.md)| Values to change | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**WebhookDetailsApi5Envelope**](WebhookDetailsApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

<a id="webhooksByWebhookidSecretRotatePost"></a>
# **webhooksByWebhookidSecretRotatePost**
> WebhookDetailsApi5Envelope webhooksByWebhookidSecretRotatePost(webhookId, xElasticEmailImpersonateAs)

Rotate Webhook Signing Secret

Replaces the signing secret of a webhook added with signing, and returns the new secret in this response only. The previous secret is not kept, so update the endpoint promptly: a notification it rejects meanwhile is retried and signed with the new secret. Signatures are verified as Add Webhook describes. A webhook added without signing has no secret to rotate. Required Access Level: ModifyWebNotifications

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.WebhooksApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    WebhooksApi apiInstance = new WebhooksApi(defaultClient);
    String webhookId = "webhookId_example"; // String | Identifier of the webhook (a UUID), as returned when it was added.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      WebhookDetailsApi5Envelope result = apiInstance.webhooksByWebhookidSecretRotatePost(webhookId, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling WebhooksApi#webhooksByWebhookidSecretRotatePost");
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
| **webhookId** | **String**| Identifier of the webhook (a UUID), as returned when it was added. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**WebhookDetailsApi5Envelope**](WebhookDetailsApi5Envelope.md)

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

<a id="webhooksGet"></a>
# **webhooksGet**
> WebhookDetailsListApi5Envelope webhooksGet(limit, offset, xElasticEmailImpersonateAs)

List Webhooks

Returns the account&#39;s webhooks. Signing secrets are never included. Required Access Level: ViewWebNotifications

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.WebhooksApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    WebhooksApi apiInstance = new WebhooksApi(defaultClient);
    Integer limit = 50; // Integer | How many webhooks to return.
    Integer offset = 0; // Integer | How many webhooks to skip.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      WebhookDetailsListApi5Envelope result = apiInstance.webhooksGet(limit, offset, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling WebhooksApi#webhooksGet");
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
| **limit** | **Integer**| How many webhooks to return. | [optional] [default to 50] |
| **offset** | **Integer**| How many webhooks to skip. | [optional] [default to 0] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**WebhookDetailsListApi5Envelope**](WebhookDetailsListApi5Envelope.md)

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

<a id="webhooksPost"></a>
# **webhooksPost**
> WebhookDetailsApi5Envelope webhooksPost(webhookToAdd, xElasticEmailImpersonateAs)

Add Webhook

Adds a webhook. Elastic Email first sends the URL a test notification with sample data, the way the webhook will send, and adds the webhook only if the endpoint answers with a 2xx status; for a signed webhook 401 and 403 are accepted too, because the endpoint cannot know the secret yet. A signed webhook&#39;s secret is returned in this response and never again. Signing and the delivery method cannot be changed later. Notifications: one request per event, with flat string fields, in the query string (Get) or as a JSON object body (PostJson, Content-Type application/json). Fields: transaction, to, from, date, status (the event&#39;s name as in Events: Sent, Opened, Clicked, Unsubscribed, AbuseReport or Error), channel, account, category, subject, messageid; target for a click; ip, country, state, city and useragent for opens and clicks when known; postback and the message&#39;s custom postback headers when set. In a JSON body, to, from, channel, subject and messageid may be null. Answer any notification with a 2xx status; anything else is retried with backoff for up to 24 hours. PostJson and signed webhooks do not follow redirects. Verifying a signed request: it carries X-ElasticEmail-Timestamp (Unix seconds), X-ElasticEmail-Webhook-Id and X-ElasticEmail-Signature, a comma-separated list of v1&#x3D;&lt;hex&gt; entries. Read the raw body before parsing it. Join with line feeds the timestamp, the method (GET or POST), the request target (path and query exactly as received, still URL-encoded) and the raw body (empty for GET): \&quot;{timestamp}\\n{METHOD}\\n{target}\\n{body}\&quot;. Compute HMAC-SHA256 over it, keyed with the UTF-8 bytes of the signing secret, as lowercase hex. Accept the request when any v1&#x3D; entry matches in a constant-time comparison and the timestamp is within 5 minutes of your clock; otherwise answer 401, and the notification is retried. Every retry is signed again. Required Access Level: ModifyWebNotifications

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.WebhooksApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    WebhooksApi apiInstance = new WebhooksApi(defaultClient);
    WebhookToAdd webhookToAdd = new WebhookToAdd(); // WebhookToAdd | Webhook to add
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      WebhookDetailsApi5Envelope result = apiInstance.webhooksPost(webhookToAdd, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling WebhooksApi#webhooksPost");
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
| **webhookToAdd** | [**WebhookToAdd**](WebhookToAdd.md)| Webhook to add | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**WebhookDetailsApi5Envelope**](WebhookDetailsApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Created |  * Location -  <br>  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

