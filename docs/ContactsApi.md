# ContactsApi

All URIs are relative to *https://api.elasticemail.com/v5*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**contactsByEmailDelete**](ContactsApi.md#contactsByEmailDelete) | **DELETE** /contacts/{email} | Delete Contact |
| [**contactsByEmailGet**](ContactsApi.md#contactsByEmailGet) | **GET** /contacts/{email} | Get Contact |
| [**contactsByEmailHistoryGet**](ContactsApi.md#contactsByEmailHistoryGet) | **GET** /contacts/{email}/history | Load Contact History |
| [**contactsByEmailPatch**](ContactsApi.md#contactsByEmailPatch) | **PATCH** /contacts/{email} | Update Contact |
| [**contactsDeleteByRulePost**](ContactsApi.md#contactsDeleteByRulePost) | **POST** /contacts/delete/by-rule | Delete Contacts by Rule |
| [**contactsDeletePost**](ContactsApi.md#contactsDeletePost) | **POST** /contacts/delete | Delete Contacts |
| [**contactsExportAllPost**](ContactsApi.md#contactsExportAllPost) | **POST** /contacts/export/all | Export All Contacts |
| [**contactsExportByIdStatusGet**](ContactsApi.md#contactsExportByIdStatusGet) | **GET** /contacts/export/{id}/status | Get Contact Export Status |
| [**contactsExportByRulePost**](ContactsApi.md#contactsExportByRulePost) | **POST** /contacts/export/by-rule | Export Contacts by Rule |
| [**contactsExportPost**](ContactsApi.md#contactsExportPost) | **POST** /contacts/export | Export Contacts |
| [**contactsGet**](ContactsApi.md#contactsGet) | **GET** /contacts | List Contacts |
| [**contactsImportFromUrlPost**](ContactsApi.md#contactsImportFromUrlPost) | **POST** /contacts/import/from-url | Import Contacts from URL |
| [**contactsImportPost**](ContactsApi.md#contactsImportPost) | **POST** /contacts/import | Import Contacts |
| [**contactsPost**](ContactsApi.md#contactsPost) | **POST** /contacts | Add Contacts |


<a id="contactsByEmailDelete"></a>
# **contactsByEmailDelete**
> ContactDetailsApi5Envelope contactsByEmailDelete(email, xElasticEmailImpersonateAs)

Delete Contact

Deletes a contact and returns it as it was. The contact leaves its automations, and email still waiting to be sent to it is cancelled. Required Access Level: ModifyContacts

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.ContactsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    ContactsApi apiInstance = new ContactsApi(defaultClient);
    String email = "email_example"; // String | The contact's email address.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ContactDetailsApi5Envelope result = apiInstance.contactsByEmailDelete(email, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ContactsApi#contactsByEmailDelete");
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
| **email** | **String**| The contact&#39;s email address. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ContactDetailsApi5Envelope**](ContactDetailsApi5Envelope.md)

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

<a id="contactsByEmailGet"></a>
# **contactsByEmailGet**
> ContactDetailsApi5Envelope contactsByEmailGet(email, xElasticEmailImpersonateAs)

Get Contact

Returns one contact, with the reasons its status stops marketing or transactional email, if it does. Required Access Level: ViewContacts

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.ContactsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    ContactsApi apiInstance = new ContactsApi(defaultClient);
    String email = "email_example"; // String | The contact's email address.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ContactDetailsApi5Envelope result = apiInstance.contactsByEmailGet(email, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ContactsApi#contactsByEmailGet");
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
| **email** | **String**| The contact&#39;s email address. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ContactDetailsApi5Envelope**](ContactDetailsApi5Envelope.md)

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

<a id="contactsByEmailHistoryGet"></a>
# **contactsByEmailHistoryGet**
> ContactHistoryEventListApi5Envelope contactsByEmailHistoryGet(email, limit, offset, xElasticEmailImpersonateAs)

Load Contact History

Returns a contact&#39;s history, newest first: opens, clicks, bounces, unsubscribes, status changes and the like. The account keeps it only while its contact history option is on. Required Access Level: ViewContacts

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.ContactsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    ContactsApi apiInstance = new ContactsApi(defaultClient);
    String email = "email_example"; // String | The contact's email address.
    Integer limit = 50; // Integer | How many events to return.
    Integer offset = 0; // Integer | How many events to skip.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ContactHistoryEventListApi5Envelope result = apiInstance.contactsByEmailHistoryGet(email, limit, offset, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ContactsApi#contactsByEmailHistoryGet");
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
| **email** | **String**| The contact&#39;s email address. | |
| **limit** | **Integer**| How many events to return. | [optional] [default to 50] |
| **offset** | **Integer**| How many events to skip. | [optional] [default to 0] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ContactHistoryEventListApi5Envelope**](ContactHistoryEventListApi5Envelope.md)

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

<a id="contactsByEmailPatch"></a>
# **contactsByEmailPatch**
> ContactDetailsApi5Envelope contactsByEmailPatch(email, contactChanges, xElasticEmailImpersonateAs)

Update Contact

Changes a contact&#39;s first name, last name or custom field values. Only the fields given change: a field left out keeps its value, and an empty value clears it. Custom fields the account does not have are ignored, and a note names them. The status and consent do not change here. Required Access Level: ModifyContacts

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.ContactsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    ContactsApi apiInstance = new ContactsApi(defaultClient);
    String email = "email_example"; // String | The contact's email address.
    ContactChanges contactChanges = new ContactChanges(); // ContactChanges | The fields to change.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ContactDetailsApi5Envelope result = apiInstance.contactsByEmailPatch(email, contactChanges, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ContactsApi#contactsByEmailPatch");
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
| **email** | **String**| The contact&#39;s email address. | |
| **contactChanges** | [**ContactChanges**](ContactChanges.md)| The fields to change. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ContactDetailsApi5Envelope**](ContactDetailsApi5Envelope.md)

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

<a id="contactsDeleteByRulePost"></a>
# **contactsDeleteByRulePost**
> ContactsDeletedApi5Envelope contactsDeleteByRulePost(contactSelectionByRule, xElasticEmailImpersonateAs)

Delete Contacts by Rule

Deletes the contacts that match a rule, and returns how many it deleted. The rule needs at least one complete condition; no operation deletes every contact. Deleted contacts leave their automations, but email already waiting to be sent to them is still sent; delete contacts by address to cancel it. Required Access Level: ModifyContacts

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.ContactsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    ContactsApi apiInstance = new ContactsApi(defaultClient);
    ContactSelectionByRule contactSelectionByRule = new ContactSelectionByRule(); // ContactSelectionByRule | The rule that selects the contacts to delete.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ContactsDeletedApi5Envelope result = apiInstance.contactsDeleteByRulePost(contactSelectionByRule, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ContactsApi#contactsDeleteByRulePost");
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
| **contactSelectionByRule** | [**ContactSelectionByRule**](ContactSelectionByRule.md)| The rule that selects the contacts to delete. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ContactsDeletedApi5Envelope**](ContactsDeletedApi5Envelope.md)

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

<a id="contactsDeletePost"></a>
# **contactsDeletePost**
> ContactDeletionsApi5Envelope contactsDeletePost(contactSelectionByEmails, xElasticEmailImpersonateAs)

Delete Contacts

Deletes contacts by address, up to 1,000. The response says, for each address, whether its contact was deleted or does not exist. Deleted contacts leave their automations. Email still waiting to be sent to every address given is cancelled, whether or not the account has a contact with it. No operation deletes every contact. Required Access Level: ModifyContacts

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.ContactsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    ContactsApi apiInstance = new ContactsApi(defaultClient);
    ContactSelectionByEmails contactSelectionByEmails = new ContactSelectionByEmails(); // ContactSelectionByEmails | Addresses of the contacts to delete.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ContactDeletionsApi5Envelope result = apiInstance.contactsDeletePost(contactSelectionByEmails, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ContactsApi#contactsDeletePost");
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
| **contactSelectionByEmails** | [**ContactSelectionByEmails**](ContactSelectionByEmails.md)| Addresses of the contacts to delete. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ContactDeletionsApi5Envelope**](ContactDeletionsApi5Envelope.md)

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

<a id="contactsExportAllPost"></a>
# **contactsExportAllPost**
> ContactExportApi5Envelope contactsExportAllPost(fileFormat, compressionFormat, fileName, xElasticEmailImpersonateAs)

Export All Contacts

Starts an export of every contact on the account to a file. Poll the export&#39;s status until it is Ready, then download the file. Required Access Level: Export

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.ContactsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    ContactsApi apiInstance = new ContactsApi(defaultClient);
    ContactExportFileFormat fileFormat = ContactExportFileFormat.fromValue("Csv"); // ContactExportFileFormat | The file's format.
    ContactExportCompressionFormat compressionFormat = ContactExportCompressionFormat.fromValue("None"); // ContactExportCompressionFormat | The file's compression.
    String fileName = "fileName_example"; // String | The file's name; the format's extension is added when missing. contacts.csv, for example, when left out.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ContactExportApi5Envelope result = apiInstance.contactsExportAllPost(fileFormat, compressionFormat, fileName, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ContactsApi#contactsExportAllPost");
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
| **fileFormat** | [**ContactExportFileFormat**](.md)| The file&#39;s format. | [optional] [default to Csv] [enum: Csv, Xml, Json] |
| **compressionFormat** | [**ContactExportCompressionFormat**](.md)| The file&#39;s compression. | [optional] [default to None] [enum: None, Zip] |
| **fileName** | **String**| The file&#39;s name; the format&#39;s extension is added when missing. contacts.csv, for example, when left out. | [optional] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ContactExportApi5Envelope**](ContactExportApi5Envelope.md)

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

<a id="contactsExportByIdStatusGet"></a>
# **contactsExportByIdStatusGet**
> ContactExportStatusApi5Envelope contactsExportByIdStatusGet(id, xElasticEmailImpersonateAs)

Get Contact Export Status

Returns where a contact export is. Its file can be downloaded once it is Ready. Required Access Level: Export

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.ContactsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    ContactsApi apiInstance = new ContactsApi(defaultClient);
    UUID id = UUID.randomUUID(); // UUID | The export's id, as the export operation returned it.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ContactExportStatusApi5Envelope result = apiInstance.contactsExportByIdStatusGet(id, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ContactsApi#contactsExportByIdStatusGet");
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
| **id** | **UUID**| The export&#39;s id, as the export operation returned it. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ContactExportStatusApi5Envelope**](ContactExportStatusApi5Envelope.md)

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

<a id="contactsExportByRulePost"></a>
# **contactsExportByRulePost**
> ContactExportApi5Envelope contactsExportByRulePost(contactSelectionByRule, fileFormat, compressionFormat, fileName, xElasticEmailImpersonateAs)

Export Contacts by Rule

Starts an export of the contacts that match a rule to a file. The rule needs at least one complete condition; to export every contact, use the operation for all contacts. Poll the export&#39;s status until it is Ready, then download the file. Required Access Level: Export

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.ContactsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    ContactsApi apiInstance = new ContactsApi(defaultClient);
    ContactSelectionByRule contactSelectionByRule = new ContactSelectionByRule(); // ContactSelectionByRule | The rule that selects the contacts to export.
    ContactExportFileFormat fileFormat = ContactExportFileFormat.fromValue("Csv"); // ContactExportFileFormat | The file's format.
    ContactExportCompressionFormat compressionFormat = ContactExportCompressionFormat.fromValue("None"); // ContactExportCompressionFormat | The file's compression.
    String fileName = "fileName_example"; // String | The file's name; the format's extension is added when missing. contacts.csv, for example, when left out.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ContactExportApi5Envelope result = apiInstance.contactsExportByRulePost(contactSelectionByRule, fileFormat, compressionFormat, fileName, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ContactsApi#contactsExportByRulePost");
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
| **contactSelectionByRule** | [**ContactSelectionByRule**](ContactSelectionByRule.md)| The rule that selects the contacts to export. | |
| **fileFormat** | [**ContactExportFileFormat**](.md)| The file&#39;s format. | [optional] [default to Csv] [enum: Csv, Xml, Json] |
| **compressionFormat** | [**ContactExportCompressionFormat**](.md)| The file&#39;s compression. | [optional] [default to None] [enum: None, Zip] |
| **fileName** | **String**| The file&#39;s name; the format&#39;s extension is added when missing. contacts.csv, for example, when left out. | [optional] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ContactExportApi5Envelope**](ContactExportApi5Envelope.md)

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

<a id="contactsExportPost"></a>
# **contactsExportPost**
> ContactExportApi5Envelope contactsExportPost(contactSelectionByEmails, fileFormat, compressionFormat, fileName, xElasticEmailImpersonateAs)

Export Contacts

Starts an export of contacts given by address, up to 1,000, to a file. Poll the export&#39;s status until it is Ready, then download the file. Required Access Level: Export

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.ContactsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    ContactsApi apiInstance = new ContactsApi(defaultClient);
    ContactSelectionByEmails contactSelectionByEmails = new ContactSelectionByEmails(); // ContactSelectionByEmails | Addresses of the contacts to export.
    ContactExportFileFormat fileFormat = ContactExportFileFormat.fromValue("Csv"); // ContactExportFileFormat | The file's format.
    ContactExportCompressionFormat compressionFormat = ContactExportCompressionFormat.fromValue("None"); // ContactExportCompressionFormat | The file's compression.
    String fileName = "fileName_example"; // String | The file's name; the format's extension is added when missing. contacts.csv, for example, when left out.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ContactExportApi5Envelope result = apiInstance.contactsExportPost(contactSelectionByEmails, fileFormat, compressionFormat, fileName, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ContactsApi#contactsExportPost");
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
| **contactSelectionByEmails** | [**ContactSelectionByEmails**](ContactSelectionByEmails.md)| Addresses of the contacts to export. | |
| **fileFormat** | [**ContactExportFileFormat**](.md)| The file&#39;s format. | [optional] [default to Csv] [enum: Csv, Xml, Json] |
| **compressionFormat** | [**ContactExportCompressionFormat**](.md)| The file&#39;s compression. | [optional] [default to None] [enum: None, Zip] |
| **fileName** | **String**| The file&#39;s name; the format&#39;s extension is added when missing. contacts.csv, for example, when left out. | [optional] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ContactExportApi5Envelope**](ContactExportApi5Envelope.md)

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

<a id="contactsGet"></a>
# **contactsGet**
> ContactDetailsListApi5Envelope contactsGet(limit, offset, xElasticEmailImpersonateAs)

List Contacts

Returns the account&#39;s contacts, newest first. Each contact says why its status stops marketing or transactional email, if it does. Pages reach 100,000 contacts deep (offset + limit); export the contacts to read further. Required Access Level: ViewContacts

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.ContactsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    ContactsApi apiInstance = new ContactsApi(defaultClient);
    Integer limit = 50; // Integer | How many contacts to return.
    Integer offset = 0; // Integer | How many contacts to skip. offset + limit can be at most 100,000.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ContactDetailsListApi5Envelope result = apiInstance.contactsGet(limit, offset, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ContactsApi#contactsGet");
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
| **limit** | **Integer**| How many contacts to return. | [optional] [default to 50] |
| **offset** | **Integer**| How many contacts to skip. offset + limit can be at most 100,000. | [optional] [default to 0] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ContactDetailsListApi5Envelope**](ContactDetailsListApi5Envelope.md)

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

<a id="contactsImportFromUrlPost"></a>
# **contactsImportFromUrlPost**
> ContactImportApi5Envelope contactsImportFromUrlPost(contactImportFromUrl, xElasticEmailImpersonateAs)

Import Contacts from URL

Imports contacts from a CSV file, or from a ZIP archive holding one, that the service downloads from a public http or https URL, in the background. The file needs an Email column; its other columns that match contact fields are saved too. Required Access Level: ModifyContacts

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.ContactsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    ContactsApi apiInstance = new ContactsApi(defaultClient);
    ContactImportFromUrl contactImportFromUrl = new ContactImportFromUrl(); // ContactImportFromUrl | Where to download the file from, and the list to add its contacts to.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ContactImportApi5Envelope result = apiInstance.contactsImportFromUrlPost(contactImportFromUrl, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ContactsApi#contactsImportFromUrlPost");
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
| **contactImportFromUrl** | [**ContactImportFromUrl**](ContactImportFromUrl.md)| Where to download the file from, and the list to add its contacts to. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ContactImportApi5Envelope**](ContactImportApi5Envelope.md)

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

<a id="contactsImportPost"></a>
# **contactsImportPost**
> ContactImportApi5Envelope contactsImportPost(body, contentDisposition, listName, encodingName, xElasticEmailImpersonateAs)

Import Contacts

Imports contacts from a CSV file, or from a ZIP archive holding one, sent as the raw request body with its name in Content-Disposition, such as attachment; filename&#x3D;\&quot;contacts.csv\&quot;. The file needs an Email column; its other columns that match contact fields are saved too. The contacts are saved before the response. Send the file&#39;s raw bytes as the whole body, not JSON or multipart, with the file&#39;s own Content-Type (such as application/pdf, or application/octet-stream) and its name in a Content-Disposition header; give the operation&#39;s other values as query parameters. A file that is itself JSON goes as application/octet-stream, since a JSON body is taken for a mistake, such as base64 in JSON. Required Access Level: ModifyContacts

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.ContactsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    ContactsApi apiInstance = new ContactsApi(defaultClient);
    File body = new File("/path/to/file"); // File | Send the file's raw bytes as the whole body, not JSON or multipart, with the file's own Content-Type (such as application/pdf, or application/octet-stream) and its name in a Content-Disposition header; give the operation's other values as query parameters. A file that is itself JSON goes as application/octet-stream, since a JSON body is taken for a mistake, such as base64 in JSON. The file to import, sent as the whole body.
    String contentDisposition = "contentDisposition_example"; // String | The file's name, as attachment; filename=\"name.ext\" (or filename*= for a non-ASCII name).
    String listName = "listName_example"; // String | The exact name of an existing list to add the contacts to. Leave out to add them to no list.
    String encodingName = "encodingName_example"; // String | The file's text encoding, such as utf-8 or iso-8859-1; utf-8 when left out.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ContactImportApi5Envelope result = apiInstance.contactsImportPost(body, contentDisposition, listName, encodingName, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ContactsApi#contactsImportPost");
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
| **body** | **File**| Send the file&#39;s raw bytes as the whole body, not JSON or multipart, with the file&#39;s own Content-Type (such as application/pdf, or application/octet-stream) and its name in a Content-Disposition header; give the operation&#39;s other values as query parameters. A file that is itself JSON goes as application/octet-stream, since a JSON body is taken for a mistake, such as base64 in JSON. The file to import, sent as the whole body. | |
| **contentDisposition** | **String**| The file&#39;s name, as attachment; filename&#x3D;\&quot;name.ext\&quot; (or filename*&#x3D; for a non-ASCII name). | [optional] |
| **listName** | **String**| The exact name of an existing list to add the contacts to. Leave out to add them to no list. | [optional] |
| **encodingName** | **String**| The file&#39;s text encoding, such as utf-8 or iso-8859-1; utf-8 when left out. | [optional] |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ContactImportApi5Envelope**](ContactImportApi5Envelope.md)

### Authorization

[apikey](../README.md#apikey)

### HTTP request headers

 - **Content-Type**: application/octet-stream
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Accepted |  * Location -  <br>  |
| **0** | The call could not be completed. See &#x60;code&#x60; for the reason and &#x60;type&#x60; for its documentation. |  -  |

<a id="contactsPost"></a>
# **contactsPost**
> ContactAdditionsApi5Envelope contactsPost(contactsToAdd, xElasticEmailImpersonateAs)

Add Contacts

Adds up to 1,000 contacts, or updates the account&#39;s contacts that already have these addresses, and returns once they are saved. The response gives each contact as stored, and says whether it was created, updated, or kept the status it had: an existing contact&#39;s status changes only from Active, Engaged or Transactional to a status that stops some email, and a deleted contact comes back under the same rule. As in v4, an existing contact is replaced with the values given: its names, custom fields and consent that the request leaves out are cleared. To change only some fields of a contact, update it instead. Engaged, Bounced and NotConfirmed are refused for every contact, and so is an address the contact database would take for a stored contact&#39;s address with other accents. Custom fields the account does not have are ignored, and a note names them. A custom-field value its field cannot hold (one of the wrong type, or one too long) is refused when one contact is sent; when more are sent it is stored blank, or cut to the field&#39;s length, as in v4, and the response gives the contact as stored. Contacts that join a list start its on-add campaigns and automations. On an account that sells paid newsletters, an existing contact left with the status Transactional, Inactive, Unsubscribed or Abuse, given or kept, has its paid subscriptions cancelled. Required Access Level: ModifyContacts

### Example
```java
// Import classes:
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.*;
import com.elasticemail.client.models.*;
import com.elasticemail.api.ContactsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.elasticemail.com/v5");
    
    // Configure API key authorization: apikey
    ApiKeyAuth apikey = (ApiKeyAuth) defaultClient.getAuthentication("apikey");
    apikey.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //apikey.setApiKeyPrefix("Token");

    ContactsApi apiInstance = new ContactsApi(defaultClient);
    ContactsToAdd contactsToAdd = new ContactsToAdd(); // ContactsToAdd | The contacts to add, and the lists to add them to.
    String xElasticEmailImpersonateAs = "xElasticEmailImpersonateAs_example"; // String | Email of a sub-account of the API key's account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key's own account.
    try {
      ContactAdditionsApi5Envelope result = apiInstance.contactsPost(contactsToAdd, xElasticEmailImpersonateAs);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ContactsApi#contactsPost");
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
| **contactsToAdd** | [**ContactsToAdd**](ContactsToAdd.md)| The contacts to add, and the lists to add them to. | |
| **xElasticEmailImpersonateAs** | **String**| Email of a sub-account of the API key&#39;s account. The call then acts on that sub-account, as if made with its own key: for example, an email is sent from the sub-account. Leave it out to act on the key&#39;s own account. | [optional] |

### Return type

[**ContactAdditionsApi5Envelope**](ContactAdditionsApi5Envelope.md)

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

