# Delete Template

`deleteTemplate.java` deletes a template by name.

*Required Access Level: ModifyTemplates*

## What's a template?

A template is an email body saved under a name. You can reuse it for any number of emails and campaigns until you delete it.

## Preparation

You need Java 11 or later (the example code itself also compiles on Java 8) and the Elastic Email Java SDK on the classpath. [The examples README](../README.md) shows how to install the SDK from JitPack and build the classpath.

Create an API key with the access level above and put it in the `ELASTICEMAIL_API_KEY` environment variable:

```bash
export ELASTICEMAIL_API_KEY="your-api-key"
```

## Let's dig into the code

Create a file named `deleteTemplate.java`. Import the SDK classes:

```java
import com.elasticemail.api.TemplatesApi;
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.ApiKeyAuth;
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

Create a `TemplatesApi` and set the name of the template to delete:

```java
TemplatesApi templates = new TemplatesApi(client);

String name = "My new template";
```

Call `templatesByTemplatenameDelete`. It returns without an error when the template is deleted:

```java
try {
    templates.templatesByTemplatenameDelete(name, null);
    System.out.println("Template deleted.");
} catch (ApiException e) {
    System.err.println("Elastic Email API error " + e.getCode() + ": " + e.getResponseBody());
    System.exit(1);
}
```

On an error, the API's status code and message are printed and the program exits with status 1.

## The whole code to copy and paste

```java
/*
 * Delete Template
 * Deletes a template by name.
 *
 * Required access level: ModifyTemplates
 */

import com.elasticemail.api.TemplatesApi;
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.ApiKeyAuth;

public class deleteTemplate {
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

        TemplatesApi templates = new TemplatesApi(client);

        String name = "My new template";

        try {
            templates.templatesByTemplatenameDelete(name, null);
            System.out.println("Template deleted.");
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
java -cp "$CP" deleteTemplate.java
```
