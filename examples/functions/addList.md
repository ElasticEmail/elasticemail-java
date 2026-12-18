# Add List

`addList.java` creates a new contact list and adds existing contacts to it.

*Required Access Level: ModifyContacts*

## What's a list?

Contacts are the recipients who receive your emails. You can group them in lists and segments. Segments add contacts automatically when they meet a condition; you manage the contacts on a list yourself.

## Preparation

You need Java 11 or later (the example code itself also compiles on Java 8) and the Elastic Email Java SDK on the classpath. [The examples README](../README.md) shows how to install the SDK from JitPack and build the classpath.

Create an API key with the access level above and put it in the `ELASTICEMAIL_API_KEY` environment variable:

```bash
export ELASTICEMAIL_API_KEY="your-api-key"
```

## Let's dig into the code

Create a file named `addList.java`. Import the SDK classes:

```java
import com.elasticemail.api.ListsApi;
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.ApiKeyAuth;
import com.elasticemail.model.ListContactChangesApi5Envelope;
import com.elasticemail.model.ListToAdd;
```

Inside `main`, read the API key from the environment and stop with a clear message if it's missing:

```java
String apiKey = System.getenv("ELASTICEMAIL_API_KEY");
if (apiKey == null || apiKey.isEmpty()) {
    System.err.println("Set the ELASTICEMAIL_API_KEY environment variable to your Elastic Email API key.");
    System.exit(1);
}
```

Configure the client with the API base URL and the key:

```java
ApiClient client = Configuration.getDefaultApiClient();
client.setBasePath("https://api.elasticemail.com/v5");
ApiKeyAuth apikey = (ApiKeyAuth) client.getAuthentication("apikey");
apikey.setApiKey(apiKey);
```

Every API method takes, as its last argument, the email address of a subaccount to act for. The example passes `null`, so the call acts on your own account.

Create a `ListsApi` and describe the list. `emails` takes addresses of contacts that already exist in your account; leave it out to create an empty list:

```java
ListsApi lists = new ListsApi(client);

ListToAdd list = new ListToAdd()
    .name("Best contacts")
    .allowUnsubscribe(true)
    .addEmailsItem("johnsmith@domain.com");
```

Call `listsPost` and print the new list and its contacts from `data`:

```java
try {
    ListContactChangesApi5Envelope created = lists.listsPost(list, null);
    System.out.println(created.getData());
} catch (ApiException e) {
    System.err.println("Elastic Email API error " + e.getCode() + ": " + e.getResponseBody());
    System.exit(1);
}
```

On an error, the API's status code and message are printed and the program exits with status 1.

## The whole code to copy and paste

```java
/*
 * Add List
 * Creates a new contact list and adds existing contacts to it.
 *
 * Required access level: ModifyContacts
 */

import com.elasticemail.api.ListsApi;
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.ApiKeyAuth;
import com.elasticemail.model.ListContactChangesApi5Envelope;
import com.elasticemail.model.ListToAdd;

public class addList {
    public static void main(String[] args) {
        String apiKey = System.getenv("ELASTICEMAIL_API_KEY");
        if (apiKey == null || apiKey.isEmpty()) {
            System.err.println("Set the ELASTICEMAIL_API_KEY environment variable to your Elastic Email API key.");
            System.exit(1);
        }

        ApiClient client = Configuration.getDefaultApiClient();
        client.setBasePath("https://api.elasticemail.com/v5");
        ApiKeyAuth apikey = (ApiKeyAuth) client.getAuthentication("apikey");
        apikey.setApiKey(apiKey);

        ListsApi lists = new ListsApi(client);

        ListToAdd list = new ListToAdd()
            .name("Best contacts")
            .allowUnsubscribe(true)
            .addEmailsItem("johnsmith@domain.com");

        try {
            ListContactChangesApi5Envelope created = lists.listsPost(list, null);
            System.out.println(created.getData());
        } catch (ApiException e) {
            System.err.println("Elastic Email API error " + e.getCode() + ": " + e.getResponseBody());
            System.exit(1);
        }
    }
}
```

## Run the code

With `CP` set to the SDK classpath as shown in [the examples README](../README.md):

```bash
java -cp "$CP" addList.java
```
