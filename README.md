<!-- BEGIN GENERATED:logo -->
<div align="center">

<img src=".github/ee-logo.png" alt="Elastic Email" width="96" />
<!-- END GENERATED:logo -->

# Elastic Email Java SDK

<!-- BEGIN GENERATED:header -->
The official Java client library for the [Elastic Email](https://elasticemail.com) REST API v5.

[![Maven Central](https://img.shields.io/maven-central/v/com.elasticemail/elasticemail?logo=apachemaven&label=Maven%20Central)](https://central.sonatype.com/artifact/com.elasticemail/elasticemail)
[![Java](https://img.shields.io/badge/Java-8%2B-ED8B00?logo=openjdk&logoColor=white)](https://adoptium.net)
[![API](https://img.shields.io/badge/API-v5-0A7BBB)](https://docs.elasticemail.com/docs/api-reference/v5)
[![OpenAPI Generator](https://img.shields.io/badge/generated%20by-OpenAPI%20Generator-6BA539?logo=openapiinitiative&logoColor=white)](https://openapi-generator.tech)
[![MCP](https://img.shields.io/badge/MCP-compatible-5A45FF)](#use-with-ai-agents)
[![License: MIT](https://img.shields.io/github/license/ElasticEmail/elasticemail-java?color=yellow)](LICENSE)

[![Latest release](https://img.shields.io/github/v/release/ElasticEmail/elasticemail-java?logo=github&label=release)](https://github.com/ElasticEmail/elasticemail-java/releases)
[![Last commit](https://img.shields.io/github/last-commit/ElasticEmail/elasticemail-java?logo=github)](https://github.com/ElasticEmail/elasticemail-java/commits/master)
[![Open issues](https://img.shields.io/github/issues/ElasticEmail/elasticemail-java?logo=github)](https://github.com/ElasticEmail/elasticemail-java/issues)
[![GitHub stars](https://img.shields.io/github/stars/ElasticEmail/elasticemail-java?style=flat&logo=github)](https://github.com/ElasticEmail/elasticemail-java/stargazers)

[What it does](#what-it-does) •
[Installation](#installation) •
[Quick start](#quick-start) •
[Examples](#more-examples) •
[API reference](#api-reference) •
[Models](#models) •
[Contributing](#contributing)

</div>

---
<!-- END GENERATED:header -->

<p align="center">
  <img src=".github/quickstart.gif" alt="Sending a transactional email and loading delivery statistics with the Elastic Email Java SDK" width="820" />
</p>

## What it does

Elastic Email sends email for businesses: the receipts, password resets and other messages an app sends one at a time, and the newsletters and campaigns that go out to a whole contact list.

This library lets your own software use Elastic Email without anyone opening the Elastic Email app. It could send an order confirmation the moment someone buys, add every new sign-up to a mailing list, pause a campaign when a product sells out, or put last week's open and click numbers on your company dashboard.

You'll need an Elastic Email account with an API key, and someone comfortable writing Java. If you'd rather have an AI assistant such as Claude do this work, see [Use with AI agents](#use-with-ai-agents). That route needs no programming.

## What you can do

You can send one email or thousands, with your own content or a saved template, and attach files. Every send gets a transaction ID that you can use later to see what happened to it.

Contacts can be added, updated, imported from a CSV file and exported. You can group them into lists, or into segments that follow a rule, such as everyone who opened an email in the last 30 days. Campaigns go out to those lists and segments, and you can schedule them, pause them or split-test versions against each other.

Statistics show how many emails were delivered, opened, clicked or bounced, for the whole account or for one campaign, and the event log has the same detail for each message. Addresses that bounced or unsubscribed go on a suppression list, so you don't email them again by mistake. You can also check that addresses are valid before you send to them.

Elastic Email can tell your software when something happens to a message, such as a delivery, an open or a bounce, by posting it to a web address you choose (a webhook). Email that arrives at your domain can be forwarded or passed to your server too.

Setup is covered as well: verifying your sending domains, managing API keys, and running sub-accounts for clients or teams.

### For Java developers

- **Transactional and bulk email.** Send single messages, bulk campaigns or CSV merge-file sends.
- **Safe retries.** Pass an `Idempotency-Key` to the send methods so a retried send is delivered and charged only once.
- **Contacts, lists and segments.** Add, update, import, export and bulk-delete contacts.
- **Campaigns and automations.** Create, update, pause and trigger automations for a contact.
- **Templates, files and attachments.** Manage templates and uploaded files.
- **Domains.** Verify sending domains and check SPF, DKIM, tracking and certificate status.
- **Webhooks and inbound routes.** Receive delivery events, optionally signed with HMAC-SHA256 and sent as JSON, and route incoming mail.
- **Statistics, events and suppressions.** Track delivery, bounces, complaints and unsubscribes.
- **Subaccounts and security.** Manage subaccounts and API keys.
- **Sync and async.** Every endpoint has a blocking method, a `…WithHttpInfo` variant that returns status code and headers, and an `…Async` method that takes an `ApiCallback`.

## How it works

<p align="center">
  <img src=".github/how-it-works.svg" alt="Your app calls the Elastic Email REST API through this SDK, AI agents use the hosted MCP server, and Elastic Email posts message events to your webhook endpoint" width="900" />
</p>

Your program talks to Elastic Email through this library, using an API key. AI assistants such as Claude can do many of the same things through the Elastic Email MCP server. When something happens to a message you sent, Elastic Email can post the news straight to your server as a webhook, or your program can read it from the event log later. Webhooks can be signed, so your server can check they really came from Elastic Email.

## Requirements

| Tool | Version |
| --- | --- |
| Java | 8 or later |
| Maven | 3.8.3 or later (or Gradle 7.2 or later) |

You'll also need an Elastic Email **API key**. You can create one in your [API settings](https://app.elasticemail.com/marketing/settings/new/manage-api). Each endpoint's documentation lists the access level it needs.

## Installation

The SDK is published on [Maven Central](https://central.sonatype.com/artifact/com.elasticemail/elasticemail) as `com.elasticemail:elasticemail`. Add the dependency to your build.

**Maven** (`pom.xml`):

<!-- BEGIN GENERATED:install -->
```xml
<dependency>
  <groupId>com.elasticemail</groupId>
  <artifactId>elasticemail</artifactId>
  <version>5.0.0</version>
</dependency>
```
<!-- END GENERATED:install -->

**Gradle** (`build.gradle`):

<!-- BEGIN GENERATED:install-gradle -->
```groovy
repositories {
    mavenCentral()
}

dependencies {
    implementation 'com.elasticemail:elasticemail:5.0.0'
}
```
<!-- END GENERATED:install-gradle -->

Maven or Gradle pulls in the dependencies ([OkHttp](https://square.github.io/okhttp/), [Gson](https://github.com/google/gson) and [gson-fire](https://github.com/julman99/gson-fire)) for you.

<details>
<summary>Build from source instead</summary>

```bash
git clone https://github.com/ElasticEmail/elasticemail-java.git
cd elasticemail-java
mvn clean install
```

<!-- BEGIN GENERATED:install-source -->
This installs `com.elasticemail:elasticemail:5.0.0` to your local Maven repository. To get a single JAR, run `mvn clean package` and use `target/elasticemail-5.0.0.jar` together with the JARs in `target/lib/`.
<!-- END GENERATED:install-source -->

</details>

## Quick start

> [!IMPORTANT]
> Elastic Email only sends from verified domains. Before your first send, [verify your sending domain](https://docs.elasticemail.com/docs/verify-domain) and use an address on that domain as the sender.

### Configure the client

```java
import com.elasticemail.api.EmailsApi;
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.ApiKeyAuth;
import com.elasticemail.model.*;

ApiClient client = Configuration.getDefaultApiClient();
client.setBasePath("https://api.elasticemail.com/v5");

ApiKeyAuth apikey = (ApiKeyAuth) client.getAuthentication("apikey");
apikey.setApiKey(System.getenv("ELASTICEMAIL_API_KEY"));
```

> [!TIP]
> Keep your API key out of source code. Load it from an environment variable, a system property or a secrets manager.

### Send a transactional email

```java
EmailsApi emails = new EmailsApi(client);

TransactionalEmail message = new TransactionalEmail()
    .recipients(new TransactionalEmailRecipients().addToItem("john.doe@example.com"))
    .content(new EmailContent()
        .from("My App <no-reply@yourdomain.com>")
        .subject("Welcome aboard!")
        .addBodyItem(new EmailBodyPart()
            .contentType(EmailBodyType.HTML)
            .content("<h1>Hello!</h1><p>Thanks for signing up.</p>"))
        .addBodyItem(new EmailBodyPart()
            .contentType(EmailBodyType.PLAIN_TEXT)
            .content("Hello! Thanks for signing up.")));

try {
    // The optional headers: Idempotency-Key, and a subaccount to send as.
    EmailSendResult result = emails.emailsTransactionalPost(message, null, null).getData();
    System.out.println("Sent. TransactionID: " + result.getTransactionId()
        + ", MessageID: " + result.getMessageId());
} catch (ApiException e) {
    System.err.println("Elastic Email API error " + e.getCode() + ": " + e.getResponseBody());
}
```

Every response wraps its result in an envelope: `getData()` returns it, and `getNextSteps()` and `getPoll()` say what to do next. Errors come back as `application/problem+json` with a stable `code` (such as `validation_failed` or `domain_not_found`), a `title` and a `detail`; `Api5Problem.fromJson(e.getResponseBody())` reads them. The `from` address must use a domain you've [verified in your Elastic Email account](https://docs.elasticemail.com/docs/verify-domain).

### Retry a send safely (Idempotency-Key)

Pass an `Idempotency-Key` to `emailsPost`, `emailsTransactionalPost`, `emailsMergeFilePost` or the `…WithAttachmentsPost` methods so a retry after a timeout or a dropped connection can't send the same email twice. If Elastic Email already processed the key, it returns the stored response (same `TransactionID` and `MessageID`) and sends nothing again.

```java
import java.util.List;
import java.util.UUID;

// One key per logical send; reuse it only to retry that same send.
String idempotencyKey = UUID.randomUUID().toString();

EmailSendResult result = null;
for (int attempt = 1; result == null; attempt++) {
    try {
        result = emails.emailsTransactionalPost(message, idempotencyKey, null).getData();
    } catch (ApiException e) {
        // Retry network errors (code 0), 409 and 5xx with the same key and the same message.
        boolean retryable = e.getCode() == 0 || e.getCode() == 409 || e.getCode() >= 500;
        if (!retryable || attempt == 3) {
            throw e;
        }
        List<String> retryAfter = e.getResponseHeaders() == null ? null : e.getResponseHeaders().get("retry-after");
        Thread.sleep(1000L * (retryAfter == null ? 2 : Long.parseLong(retryAfter.get(0))));
    }
}
```

Keys are kept for 24 hours per account, and a retry must send the same body: reusing a key with a different request returns `422` with the code `idempotency_key_reused`. A `409` (`idempotency_key_in_progress`) means the first request with that key is still running, and a `503` (`idempotency_key_unconfirmed`) means the key couldn't be checked, so wait for `Retry-After` and retry with the same key. The header is optional: pass `null` as the key to send none.

### Send from a template with merge fields

```java
TransactionalEmail message = new TransactionalEmail()
    .recipients(new TransactionalEmailRecipients().addToItem("john.doe@example.com"))
    .content(new EmailContent()
        .from("My App <no-reply@yourdomain.com>")
        .templateName("welcome-template")
        .addMergeItem(new EmailMergeField().name("firstname").value("John")));

emails.emailsTransactionalPost(message, null, null);
```

### Using a proxy or custom timeouts

The client uses [OkHttp](https://square.github.io/okhttp/). Pass your own `OkHttpClient` to configure a proxy, timeouts or interceptors:

```java
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

OkHttpClient http = client.getHttpClient().newBuilder()
    .proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("myProxyUrl", 80)))
    .readTimeout(600, TimeUnit.SECONDS)
    .build();
client.setHttpClient(http);
```

> [!NOTE]
> In a multithreaded application, create one `ApiClient` instance per thread.

### Create a signed webhook

Webhooks can sign every request with HMAC-SHA256 and send events as a `POST` with a JSON body. Both options are set when you create the webhook and can't be changed later. Webhooks created without them keep working as unsigned `GET` requests.

```java
import com.elasticemail.api.WebhooksApi;

WebhooksApi webhooks = new WebhooksApi(client);

WebhookToAdd webhook = new WebhookToAdd()
    .name("my-webhook")
    .url("https://your-app.example.com/webhook")
    .events(new WebhookEventsToAdd()
        .sent(true)
        .opened(true)
        .clicked(true))
    .signingEnabled(true)
    .deliveryMethod(WebhookDelivery.POST_JSON);

WebhookDetails created = webhooks.webhooksPost(webhook, null).getData();
// Returned only now: store it, e.g. as ELASTICEMAIL_WEBHOOK_SECRET.
System.out.println(created.getSigningSecret());
```

`SigningSecret` is returned only when the webhook is created and when you rotate it with `webhooksByWebhookidSecretRotatePost`, so store it right away. Each signed request carries `X-ElasticEmail-Timestamp`, `X-ElasticEmail-Webhook-Id` and `X-ElasticEmail-Signature: v1=<hex>`, where the signature is `hex(HMAC-SHA256(secret, "{timestamp}\n{METHOD}\n{path and query}\n{raw body}"))`. Verify it against the raw body before you parse the JSON, reject timestamps more than 5 minutes old, and compare in constant time. The [webhooks guide](https://github.com/ElasticEmail/elasticemail-examples/blob/main/docs/webhooks.md) and the [examples repository](https://github.com/ElasticEmail/elasticemail-examples) have ready-made handlers.

## More examples

More complete, runnable samples are in the **[Elastic Email examples repository](https://github.com/ElasticEmail/elasticemail-examples)**. It covers transactional email, SMTP, webhooks, inbound email, contacts and serverless platforms across 20+ languages and frameworks.

- ☕ [Java examples](https://github.com/ElasticEmail/elasticemail-examples/tree/main/java-elasticemail-examples)
- 📂 [All examples](https://github.com/ElasticEmail/elasticemail-examples)

This repository also has single-file snippets in [examples/](examples). Each one runs straight from source with `java -cp <classpath> <name>.java`; [examples/README.md](examples/README.md) shows how to get the classpath.

<details>
<summary><strong>Snippets in this repository</strong></summary>

| Function | |
| --- | --- |
| [addCampaign](examples/functions/addCampaign.java) | [readme](examples/functions/addCampaign.md) |
| [addContacts](examples/functions/addContacts.java) | [readme](examples/functions/addContacts.md) |
| [addList](examples/functions/addList.java) | [readme](examples/functions/addList.md) |
| [addTemplate](examples/functions/addTemplate.java) | [readme](examples/functions/addTemplate.md) |
| [deleteCampaign](examples/functions/deleteCampaign.java) | [readme](examples/functions/deleteCampaign.md) |
| [deleteContact](examples/functions/deleteContact.java) | [readme](examples/functions/deleteContact.md) |
| [deleteContacts](examples/functions/deleteContacts.java) | [readme](examples/functions/deleteContacts.md) |
| [deleteList](examples/functions/deleteList.java) | [readme](examples/functions/deleteList.md) |
| [deleteTemplate](examples/functions/deleteTemplate.java) | [readme](examples/functions/deleteTemplate.md) |
| [exportContacts](examples/functions/exportContacts.java) | [readme](examples/functions/exportContacts.md) |
| [loadCampaign](examples/functions/loadCampaign.java) | [readme](examples/functions/loadCampaign.md) |
| [loadCampaignsStats](examples/functions/loadCampaignsStats.java) | [readme](examples/functions/loadCampaignsStats.md) |
| [loadChannelsStats](examples/functions/loadChannelsStats.java) | [readme](examples/functions/loadChannelsStats.md) |
| [loadList](examples/functions/loadList.java) | [readme](examples/functions/loadList.md) |
| [loadStatistics](examples/functions/loadStatistics.java) | [readme](examples/functions/loadStatistics.md) |
| [loadTemplate](examples/functions/loadTemplate.java) | [readme](examples/functions/loadTemplate.md) |
| [sendBulkEmails](examples/functions/sendBulkEmails.java) | [readme](examples/functions/sendBulkEmails.md) |
| [sendTransactionalEmails](examples/functions/sendTransactionalEmails.java) | [readme](examples/functions/sendTransactionalEmails.md) |
| [sendTransactionalEmailsWithAttachment](examples/functions/sendTransactionalEmailsWithAttachment.java) | [readme](examples/functions/sendTransactionalEmailsWithAttachment.md) |
| [updateCampaign](examples/functions/updateCampaign.java) | [readme](examples/functions/updateCampaign.md) |
| [uploadContacts](examples/functions/uploadContacts.java) | [readme](examples/functions/uploadContacts.md) |

</details>

## Authentication

| Scheme | Header | Used for |
| --- | --- | --- |
| `apikey` | `X-Auth-Token` | All API calls |

## Use with AI agents

Elastic Email hosts an MCP server at `https://mcp.elasticemail.com`. Connect Claude, Cursor, VS Code or another MCP client to it and sign in with your Elastic Email account, or send an API key in the `X-Auth-Token` header. The assistant can then send email, manage contacts, lists, segments and campaigns, and read campaign statistics for you. Setup for each client is in [elasticemail-mcp-server](https://github.com/ElasticEmail/elasticemail-mcp-server).

Things to ask an agent once it's connected:

- "How did my campaigns do this month? Rank them by click rate."
- "Add jane@example.com and tom@example.com to the Newsletter list."
- "Send a test of the Spring Sale template to me at me@example.com."
- "Pause the Black Friday campaign and tell me how many people it has reached so far."

## API limits

<!-- BEGIN GENERATED:api-limits -->
- Up to **20 concurrent connections** per account. Past the rate limit the API returns `429` with the code `rate_limited`: wait the `poll.after_seconds` it gives and retry
- A request with no response for about **50 seconds** fails with a gateway error (`5xx`)
- Up to **50 recipients** per `POST /emails/transactional` and **1000 contacts or suppressions** per upload (`413` above that). For more recipients, send one bulk `POST /emails`
<!-- END GENERATED:api-limits -->

## API reference

<!-- BEGIN GENERATED:api-reference -->
All URIs are relative to `https://api.elasticemail.com/v5`. The SDK covers **130 endpoints** across 16 API classes: `CampaignsApi`, `ContactsApi`, `DomainsApi`, `EmailsApi`, `EventsApi`, `FilesApi`, `InboundRoutesApi`, `ListsApi`, `SecurityApi`, `SegmentsApi`, `StatisticsApi`, `SubAccountsApi`, `SuppressionsApi`, `TemplatesApi`, `VerificationsApi` and `WebhooksApi`.

<details>
<summary><strong>Show all endpoints</strong></summary>

Class | Method | HTTP request | Description
------------ | ------------- | ------------- | -------------
*CampaignsApi* | [**campaignsAutomationByAutomationnameTriggerPost**](docs/CampaignsApi.md#campaignsAutomationByAutomationnameTriggerPost) | **POST** /campaigns/automation/{automationName}/trigger | Trigger Automation for Contact
*CampaignsApi* | [**campaignsByCampaignnameDelete**](docs/CampaignsApi.md#campaignsByCampaignnameDelete) | **DELETE** /campaigns/{campaignName} | Delete Campaign
*CampaignsApi* | [**campaignsByCampaignnameGet**](docs/CampaignsApi.md#campaignsByCampaignnameGet) | **GET** /campaigns/{campaignName} | Load Campaign
*CampaignsApi* | [**campaignsByCampaignnamePausePut**](docs/CampaignsApi.md#campaignsByCampaignnamePausePut) | **PUT** /campaigns/{campaignName}/pause | Pause Campaign
*CampaignsApi* | [**campaignsByCampaignnamePut**](docs/CampaignsApi.md#campaignsByCampaignnamePut) | **PUT** /campaigns/{campaignName} | Update Campaign
*CampaignsApi* | [**campaignsGet**](docs/CampaignsApi.md#campaignsGet) | **GET** /campaigns | List Campaigns
*CampaignsApi* | [**campaignsPost**](docs/CampaignsApi.md#campaignsPost) | **POST** /campaigns | Add Campaign
*ContactsApi* | [**contactsByEmailDelete**](docs/ContactsApi.md#contactsByEmailDelete) | **DELETE** /contacts/{email} | Delete Contact
*ContactsApi* | [**contactsByEmailGet**](docs/ContactsApi.md#contactsByEmailGet) | **GET** /contacts/{email} | Get Contact
*ContactsApi* | [**contactsByEmailHistoryGet**](docs/ContactsApi.md#contactsByEmailHistoryGet) | **GET** /contacts/{email}/history | Load Contact History
*ContactsApi* | [**contactsByEmailPatch**](docs/ContactsApi.md#contactsByEmailPatch) | **PATCH** /contacts/{email} | Update Contact
*ContactsApi* | [**contactsDeleteBy-rulePost**](docs/ContactsApi.md#contactsDeleteBy-rulePost) | **POST** /contacts/delete/by-rule | Delete Contacts by Rule
*ContactsApi* | [**contactsDeletePost**](docs/ContactsApi.md#contactsDeletePost) | **POST** /contacts/delete | Delete Contacts
*ContactsApi* | [**contactsExportAllPost**](docs/ContactsApi.md#contactsExportAllPost) | **POST** /contacts/export/all | Export All Contacts
*ContactsApi* | [**contactsExportBy-rulePost**](docs/ContactsApi.md#contactsExportBy-rulePost) | **POST** /contacts/export/by-rule | Export Contacts by Rule
*ContactsApi* | [**contactsExportByIdStatusGet**](docs/ContactsApi.md#contactsExportByIdStatusGet) | **GET** /contacts/export/{id}/status | Get Contact Export Status
*ContactsApi* | [**contactsExportPost**](docs/ContactsApi.md#contactsExportPost) | **POST** /contacts/export | Export Contacts
*ContactsApi* | [**contactsGet**](docs/ContactsApi.md#contactsGet) | **GET** /contacts | List Contacts
*ContactsApi* | [**contactsImportFrom-urlPost**](docs/ContactsApi.md#contactsImportFrom-urlPost) | **POST** /contacts/import/from-url | Import Contacts from URL
*ContactsApi* | [**contactsImportPost**](docs/ContactsApi.md#contactsImportPost) | **POST** /contacts/import | Import Contacts
*ContactsApi* | [**contactsPost**](docs/ContactsApi.md#contactsPost) | **POST** /contacts | Add Contacts
*DomainsApi* | [**domainsByDomainDelete**](docs/DomainsApi.md#domainsByDomainDelete) | **DELETE** /domains/{domain} | Delete Domain
*DomainsApi* | [**domainsByDomainDkimPost**](docs/DomainsApi.md#domainsByDomainDkimPost) | **POST** /domains/{domain}/dkim | Generate DKIM Keys
*DomainsApi* | [**domainsByDomainGet**](docs/DomainsApi.md#domainsByDomainGet) | **GET** /domains/{domain} | Load Domain
*DomainsApi* | [**domainsByDomainPut**](docs/DomainsApi.md#domainsByDomainPut) | **PUT** /domains/{domain} | Update Domain
*DomainsApi* | [**domainsByDomainRestrictedGet**](docs/DomainsApi.md#domainsByDomainRestrictedGet) | **GET** /domains/{domain}/restricted | Check Domain Restriction
*DomainsApi* | [**domainsByDomainVerificationPut**](docs/DomainsApi.md#domainsByDomainVerificationPut) | **PUT** /domains/{domain}/verification | Verify Domain
*DomainsApi* | [**domainsByEmailDefaultPatch**](docs/DomainsApi.md#domainsByEmailDefaultPatch) | **PATCH** /domains/{email}/default | Set Default Sender
*DomainsApi* | [**domainsGet**](docs/DomainsApi.md#domainsGet) | **GET** /domains | List Domains
*DomainsApi* | [**domainsPost**](docs/DomainsApi.md#domainsPost) | **POST** /domains | Add Domain
*EmailsApi* | [**emailsByMessageidViewGet**](docs/EmailsApi.md#emailsByMessageidViewGet) | **GET** /emails/{messageId}/view | View Email
*EmailsApi* | [**emailsByTransactionidStatusGet**](docs/EmailsApi.md#emailsByTransactionidStatusGet) | **GET** /emails/{transactionId}/status | Get Send Status
*EmailsApi* | [**emailsMerge-filePost**](docs/EmailsApi.md#emailsMerge-filePost) | **POST** /emails/merge-file | Send Email To A CSV File
*EmailsApi* | [**emailsPost**](docs/EmailsApi.md#emailsPost) | **POST** /emails | Send Bulk Email
*EmailsApi* | [**emailsTransactionalPost**](docs/EmailsApi.md#emailsTransactionalPost) | **POST** /emails/transactional | Send Transactional Email
*EmailsApi* | [**emailsTransactionalWith-attachmentsPost**](docs/EmailsApi.md#emailsTransactionalWith-attachmentsPost) | **POST** /emails/transactional/with-attachments | Send Transactional Email With Attachments
*EmailsApi* | [**emailsWith-attachmentsPost**](docs/EmailsApi.md#emailsWith-attachmentsPost) | **POST** /emails/with-attachments | Send Bulk Email With Attachments
*EventsApi* | [**eventsByTransactionidGet**](docs/EventsApi.md#eventsByTransactionidGet) | **GET** /events/{transactionId} | List Transaction Events
*EventsApi* | [**eventsChannelsByNameExportPost**](docs/EventsApi.md#eventsChannelsByNameExportPost) | **POST** /events/channels/{name}/export | Export Channel Events
*EventsApi* | [**eventsChannelsByNameGet**](docs/EventsApi.md#eventsChannelsByNameGet) | **GET** /events/channels/{name} | List Channel Events
*EventsApi* | [**eventsChannelsExportByIdStatusGet**](docs/EventsApi.md#eventsChannelsExportByIdStatusGet) | **GET** /events/channels/export/{id}/status | Get Channel Event Export Status
*EventsApi* | [**eventsExportByIdStatusGet**](docs/EventsApi.md#eventsExportByIdStatusGet) | **GET** /events/export/{id}/status | Get Event Export Status
*EventsApi* | [**eventsExportPost**](docs/EventsApi.md#eventsExportPost) | **POST** /events/export | Export Events
*EventsApi* | [**eventsGet**](docs/EventsApi.md#eventsGet) | **GET** /events | List Events
*EventsApi* | [**eventsMessagesByMsgidGet**](docs/EventsApi.md#eventsMessagesByMsgidGet) | **GET** /events/messages/{msgid} | Load Message Event History
*FilesApi* | [**filesByNameDelete**](docs/FilesApi.md#filesByNameDelete) | **DELETE** /files/{name} | Delete File
*FilesApi* | [**filesByNameGet**](docs/FilesApi.md#filesByNameGet) | **GET** /files/{name} | Download File
*FilesApi* | [**filesByNameInfoGet**](docs/FilesApi.md#filesByNameInfoGet) | **GET** /files/{name}/info | Load File Details
*FilesApi* | [**filesGet**](docs/FilesApi.md#filesGet) | **GET** /files | List Files
*FilesApi* | [**filesPost**](docs/FilesApi.md#filesPost) | **POST** /files | Upload File
*InboundRoutesApi* | [**inboundroutesByRouteidDelete**](docs/InboundRoutesApi.md#inboundroutesByRouteidDelete) | **DELETE** /inbound-routes/{routeId} | Delete Inbound Route
*InboundRoutesApi* | [**inboundroutesByRouteidGet**](docs/InboundRoutesApi.md#inboundroutesByRouteidGet) | **GET** /inbound-routes/{routeId} | Load Inbound Route
*InboundRoutesApi* | [**inboundroutesByRouteidPatch**](docs/InboundRoutesApi.md#inboundroutesByRouteidPatch) | **PATCH** /inbound-routes/{routeId} | Update Inbound Route
*InboundRoutesApi* | [**inboundroutesGet**](docs/InboundRoutesApi.md#inboundroutesGet) | **GET** /inbound-routes | List Inbound Routes
*InboundRoutesApi* | [**inboundroutesOrderPut**](docs/InboundRoutesApi.md#inboundroutesOrderPut) | **PUT** /inbound-routes/order | Change Inbound Route Order
*InboundRoutesApi* | [**inboundroutesPost**](docs/InboundRoutesApi.md#inboundroutesPost) | **POST** /inbound-routes | Add Inbound Route
*ListsApi* | [**listsByListnameContactsAllPost**](docs/ListsApi.md#listsByListnameContactsAllPost) | **POST** /lists/{listName}/contacts/all | Add All Contacts to List
*ListsApi* | [**listsByListnameContactsBy-rulePost**](docs/ListsApi.md#listsByListnameContactsBy-rulePost) | **POST** /lists/{listName}/contacts/by-rule | Add Contacts to List by Rule
*ListsApi* | [**listsByListnameContactsGet**](docs/ListsApi.md#listsByListnameContactsGet) | **GET** /lists/{listName}/contacts | List Contacts in List
*ListsApi* | [**listsByListnameContactsPost**](docs/ListsApi.md#listsByListnameContactsPost) | **POST** /lists/{listName}/contacts | Add Contacts to List
*ListsApi* | [**listsByListnameContactsRemoveAllPost**](docs/ListsApi.md#listsByListnameContactsRemoveAllPost) | **POST** /lists/{listName}/contacts/remove/all | Remove All Contacts from List
*ListsApi* | [**listsByListnameContactsRemoveBy-rulePost**](docs/ListsApi.md#listsByListnameContactsRemoveBy-rulePost) | **POST** /lists/{listName}/contacts/remove/by-rule | Remove Contacts from List by Rule
*ListsApi* | [**listsByListnameContactsRemovePost**](docs/ListsApi.md#listsByListnameContactsRemovePost) | **POST** /lists/{listName}/contacts/remove | Remove Contacts from List
*ListsApi* | [**listsByListnameDelete**](docs/ListsApi.md#listsByListnameDelete) | **DELETE** /lists/{listName} | Delete List
*ListsApi* | [**listsByListnameGet**](docs/ListsApi.md#listsByListnameGet) | **GET** /lists/{listName} | Get List
*ListsApi* | [**listsByListnamePatch**](docs/ListsApi.md#listsByListnamePatch) | **PATCH** /lists/{listName} | Update List
*ListsApi* | [**listsGet**](docs/ListsApi.md#listsGet) | **GET** /lists | List Lists
*ListsApi* | [**listsPost**](docs/ListsApi.md#listsPost) | **POST** /lists | Add List
*SecurityApi* | [**securityApikeysByNameDelete**](docs/SecurityApi.md#securityApikeysByNameDelete) | **DELETE** /security/apikeys/{name} | Delete API Key
*SecurityApi* | [**securityApikeysByNameGet**](docs/SecurityApi.md#securityApikeysByNameGet) | **GET** /security/apikeys/{name} | Load API Key
*SecurityApi* | [**securityApikeysByNamePatch**](docs/SecurityApi.md#securityApikeysByNamePatch) | **PATCH** /security/apikeys/{name} | Update API Key
*SecurityApi* | [**securityApikeysGet**](docs/SecurityApi.md#securityApikeysGet) | **GET** /security/apikeys | List API Keys
*SecurityApi* | [**securityApikeysPost**](docs/SecurityApi.md#securityApikeysPost) | **POST** /security/apikeys | Add API Key
*SecurityApi* | [**securitySmtpByNameDelete**](docs/SecurityApi.md#securitySmtpByNameDelete) | **DELETE** /security/smtp/{name} | Delete SMTP Credential
*SecurityApi* | [**securitySmtpByNameGet**](docs/SecurityApi.md#securitySmtpByNameGet) | **GET** /security/smtp/{name} | Load SMTP Credential
*SecurityApi* | [**securitySmtpByNamePatch**](docs/SecurityApi.md#securitySmtpByNamePatch) | **PATCH** /security/smtp/{name} | Update SMTP Credential
*SecurityApi* | [**securitySmtpGet**](docs/SecurityApi.md#securitySmtpGet) | **GET** /security/smtp | List SMTP Credentials
*SecurityApi* | [**securitySmtpPost**](docs/SecurityApi.md#securitySmtpPost) | **POST** /security/smtp | Add SMTP Credential
*SegmentsApi* | [**segmentsBySegmentnameDelete**](docs/SegmentsApi.md#segmentsBySegmentnameDelete) | **DELETE** /segments/{segmentName} | Delete Segment
*SegmentsApi* | [**segmentsBySegmentnameGet**](docs/SegmentsApi.md#segmentsBySegmentnameGet) | **GET** /segments/{segmentName} | Get Segment
*SegmentsApi* | [**segmentsBySegmentnamePatch**](docs/SegmentsApi.md#segmentsBySegmentnamePatch) | **PATCH** /segments/{segmentName} | Update Segment
*SegmentsApi* | [**segmentsGet**](docs/SegmentsApi.md#segmentsGet) | **GET** /segments | List Segments
*SegmentsApi* | [**segmentsPost**](docs/SegmentsApi.md#segmentsPost) | **POST** /segments | Add Segment
*StatisticsApi* | [**statisticsCampaignsByNameGet**](docs/StatisticsApi.md#statisticsCampaignsByNameGet) | **GET** /statistics/campaigns/{name} | Load Campaign Statistics
*StatisticsApi* | [**statisticsCampaignsGet**](docs/StatisticsApi.md#statisticsCampaignsGet) | **GET** /statistics/campaigns | List Campaign Statistics
*StatisticsApi* | [**statisticsChannelsByNameGet**](docs/StatisticsApi.md#statisticsChannelsByNameGet) | **GET** /statistics/channels/{name} | Load Channel Statistics
*StatisticsApi* | [**statisticsChannelsGet**](docs/StatisticsApi.md#statisticsChannelsGet) | **GET** /statistics/channels | List Channel Statistics
*StatisticsApi* | [**statisticsGet**](docs/StatisticsApi.md#statisticsGet) | **GET** /statistics | Load Account Statistics
*SubAccountsApi* | [**subaccountsByEmailCreditsPatch**](docs/SubAccountsApi.md#subaccountsByEmailCreditsPatch) | **PATCH** /subaccounts/{email}/credits | Change Subaccount Credits
*SubAccountsApi* | [**subaccountsByEmailDelete**](docs/SubAccountsApi.md#subaccountsByEmailDelete) | **DELETE** /subaccounts/{email} | Request Subaccount Deletion
*SubAccountsApi* | [**subaccountsByEmailGet**](docs/SubAccountsApi.md#subaccountsByEmailGet) | **GET** /subaccounts/{email} | Load Subaccount
*SubAccountsApi* | [**subaccountsByEmailSettingsEmailPatch**](docs/SubAccountsApi.md#subaccountsByEmailSettingsEmailPatch) | **PATCH** /subaccounts/{email}/settings/email | Update Subaccount Email Settings
*SubAccountsApi* | [**subaccountsGet**](docs/SubAccountsApi.md#subaccountsGet) | **GET** /subaccounts | List Subaccounts
*SubAccountsApi* | [**subaccountsPost**](docs/SubAccountsApi.md#subaccountsPost) | **POST** /subaccounts | Add Subaccount
*SuppressionsApi* | [**suppressionsBouncesGet**](docs/SuppressionsApi.md#suppressionsBouncesGet) | **GET** /suppressions/bounces | List Bounced Suppressions
*SuppressionsApi* | [**suppressionsBouncesImportPost**](docs/SuppressionsApi.md#suppressionsBouncesImportPost) | **POST** /suppressions/bounces/import | Import Bounced Suppressions
*SuppressionsApi* | [**suppressionsBouncesPost**](docs/SuppressionsApi.md#suppressionsBouncesPost) | **POST** /suppressions/bounces | Add Bounced Suppressions
*SuppressionsApi* | [**suppressionsByEmailDelete**](docs/SuppressionsApi.md#suppressionsByEmailDelete) | **DELETE** /suppressions/{email} | Delete Suppression
*SuppressionsApi* | [**suppressionsByEmailGet**](docs/SuppressionsApi.md#suppressionsByEmailGet) | **GET** /suppressions/{email} | Get Suppression
*SuppressionsApi* | [**suppressionsComplaintsGet**](docs/SuppressionsApi.md#suppressionsComplaintsGet) | **GET** /suppressions/complaints | List Complaint Suppressions
*SuppressionsApi* | [**suppressionsComplaintsImportPost**](docs/SuppressionsApi.md#suppressionsComplaintsImportPost) | **POST** /suppressions/complaints/import | Import Complaint Suppressions
*SuppressionsApi* | [**suppressionsComplaintsPost**](docs/SuppressionsApi.md#suppressionsComplaintsPost) | **POST** /suppressions/complaints | Add Complaint Suppressions
*SuppressionsApi* | [**suppressionsGet**](docs/SuppressionsApi.md#suppressionsGet) | **GET** /suppressions | List Suppressions
*SuppressionsApi* | [**suppressionsPost**](docs/SuppressionsApi.md#suppressionsPost) | **POST** /suppressions | Add Suppressions
*SuppressionsApi* | [**suppressionsUnsubscribesGet**](docs/SuppressionsApi.md#suppressionsUnsubscribesGet) | **GET** /suppressions/unsubscribes | List Unsubscribed Suppressions
*SuppressionsApi* | [**suppressionsUnsubscribesImportPost**](docs/SuppressionsApi.md#suppressionsUnsubscribesImportPost) | **POST** /suppressions/unsubscribes/import | Import Unsubscribed Suppressions
*SuppressionsApi* | [**suppressionsUnsubscribesPost**](docs/SuppressionsApi.md#suppressionsUnsubscribesPost) | **POST** /suppressions/unsubscribes | Add Unsubscribed Suppressions
*TemplatesApi* | [**templatesByTemplatenameDelete**](docs/TemplatesApi.md#templatesByTemplatenameDelete) | **DELETE** /templates/{templateName} | Delete Template
*TemplatesApi* | [**templatesByTemplatenameGet**](docs/TemplatesApi.md#templatesByTemplatenameGet) | **GET** /templates/{templateName} | Get Template
*TemplatesApi* | [**templatesByTemplatenamePut**](docs/TemplatesApi.md#templatesByTemplatenamePut) | **PUT** /templates/{templateName} | Update Template
*TemplatesApi* | [**templatesCategoriesListGet**](docs/TemplatesApi.md#templatesCategoriesListGet) | **GET** /templates/categories/list | List Templates by Category
*TemplatesApi* | [**templatesGet**](docs/TemplatesApi.md#templatesGet) | **GET** /templates | List Templates
*TemplatesApi* | [**templatesPost**](docs/TemplatesApi.md#templatesPost) | **POST** /templates | Add Template
*VerificationsApi* | [**verificationsByEmailDelete**](docs/VerificationsApi.md#verificationsByEmailDelete) | **DELETE** /verifications/{email} | Delete Email Verification
*VerificationsApi* | [**verificationsByEmailGet**](docs/VerificationsApi.md#verificationsByEmailGet) | **GET** /verifications/{email} | Get Email Verification
*VerificationsApi* | [**verificationsByEmailPost**](docs/VerificationsApi.md#verificationsByEmailPost) | **POST** /verifications/{email} | Verify Email
*VerificationsApi* | [**verificationsFilesByIdDelete**](docs/VerificationsApi.md#verificationsFilesByIdDelete) | **DELETE** /verifications/files/{id} | Delete Verification File
*VerificationsApi* | [**verificationsFilesByIdDownloadGet**](docs/VerificationsApi.md#verificationsFilesByIdDownloadGet) | **GET** /verifications/files/{id}/download | Get Verification File Download
*VerificationsApi* | [**verificationsFilesByIdGet**](docs/VerificationsApi.md#verificationsFilesByIdGet) | **GET** /verifications/files/{id} | Get Verification File
*VerificationsApi* | [**verificationsFilesByIdResultsGet**](docs/VerificationsApi.md#verificationsFilesByIdResultsGet) | **GET** /verifications/files/{id}/results | List Verification File Results
*VerificationsApi* | [**verificationsFilesByIdStartPost**](docs/VerificationsApi.md#verificationsFilesByIdStartPost) | **POST** /verifications/files/{id}/start | Start Verification File
*VerificationsApi* | [**verificationsFilesGet**](docs/VerificationsApi.md#verificationsFilesGet) | **GET** /verifications/files | List Verification Files
*VerificationsApi* | [**verificationsFilesPost**](docs/VerificationsApi.md#verificationsFilesPost) | **POST** /verifications/files | Upload Verification File
*VerificationsApi* | [**verificationsGet**](docs/VerificationsApi.md#verificationsGet) | **GET** /verifications | List Email Verifications
*WebhooksApi* | [**webhooksByWebhookidDelete**](docs/WebhooksApi.md#webhooksByWebhookidDelete) | **DELETE** /webhooks/{webhookId} | Delete Webhook
*WebhooksApi* | [**webhooksByWebhookidGet**](docs/WebhooksApi.md#webhooksByWebhookidGet) | **GET** /webhooks/{webhookId} | Load Webhook
*WebhooksApi* | [**webhooksByWebhookidPatch**](docs/WebhooksApi.md#webhooksByWebhookidPatch) | **PATCH** /webhooks/{webhookId} | Update Webhook
*WebhooksApi* | [**webhooksByWebhookidSecretRotatePost**](docs/WebhooksApi.md#webhooksByWebhookidSecretRotatePost) | **POST** /webhooks/{webhookId}/secret/rotate | Rotate Webhook Signing Secret
*WebhooksApi* | [**webhooksGet**](docs/WebhooksApi.md#webhooksGet) | **GET** /webhooks | List Webhooks
*WebhooksApi* | [**webhooksPost**](docs/WebhooksApi.md#webhooksPost) | **POST** /webhooks | Add Webhook



</details>
<!-- END GENERATED:api-reference -->

## Models

<!-- BEGIN GENERATED:models -->
<details>
<summary><strong>Show all 221 models</strong></summary>

 - [AccessLevel](docs/AccessLevel.md)
 - [Api5Actor](docs/Api5Actor.md)
 - [Api5AgentNote](docs/Api5AgentNote.md)
 - [Api5Blocker](docs/Api5Blocker.md)
 - [Api5DnsRecord](docs/Api5DnsRecord.md)
 - [Api5Envelope](docs/Api5Envelope.md)
 - [Api5Meta](docs/Api5Meta.md)
 - [Api5NextStep](docs/Api5NextStep.md)
 - [Api5Operation](docs/Api5Operation.md)
 - [Api5Page](docs/Api5Page.md)
 - [Api5Poll](docs/Api5Poll.md)
 - [Api5Problem](docs/Api5Problem.md)
 - [Api5RequestBody](docs/Api5RequestBody.md)
 - [Api5RequestPart](docs/Api5RequestPart.md)
 - [Api5State](docs/Api5State.md)
 - [ApiKeyChanges](docs/ApiKeyChanges.md)
 - [ApiKeyDetails](docs/ApiKeyDetails.md)
 - [ApiKeyDetailsApi5Envelope](docs/ApiKeyDetailsApi5Envelope.md)
 - [ApiKeyDetailsListApi5Envelope](docs/ApiKeyDetailsListApi5Envelope.md)
 - [ApiKeyPreset](docs/ApiKeyPreset.md)
 - [ApiKeyToAdd](docs/ApiKeyToAdd.md)
 - [BulkEmail](docs/BulkEmail.md)
 - [BulkEmailRecipient](docs/BulkEmailRecipient.md)
 - [CampaignContent](docs/CampaignContent.md)
 - [CampaignDeliveryOptimization](docs/CampaignDeliveryOptimization.md)
 - [CampaignDetails](docs/CampaignDetails.md)
 - [CampaignDetailsApi5Envelope](docs/CampaignDetailsApi5Envelope.md)
 - [CampaignDetailsListApi5Envelope](docs/CampaignDetailsListApi5Envelope.md)
 - [CampaignOptions](docs/CampaignOptions.md)
 - [CampaignRecipients](docs/CampaignRecipients.md)
 - [CampaignSplitOptimization](docs/CampaignSplitOptimization.md)
 - [CampaignSplitOptions](docs/CampaignSplitOptions.md)
 - [CampaignStatus](docs/CampaignStatus.md)
 - [CampaignToSave](docs/CampaignToSave.md)
 - [CampaignUtm](docs/CampaignUtm.md)
 - [ChannelStatisticsSummary](docs/ChannelStatisticsSummary.md)
 - [ChannelStatisticsSummaryApi5Envelope](docs/ChannelStatisticsSummaryApi5Envelope.md)
 - [ChannelStatisticsSummaryListApi5Envelope](docs/ChannelStatisticsSummaryListApi5Envelope.md)
 - [ConsentTracking](docs/ConsentTracking.md)
 - [ContactActivity](docs/ContactActivity.md)
 - [ContactAddOutcome](docs/ContactAddOutcome.md)
 - [ContactAddition](docs/ContactAddition.md)
 - [ContactAdditions](docs/ContactAdditions.md)
 - [ContactAdditionsApi5Envelope](docs/ContactAdditionsApi5Envelope.md)
 - [ContactChanges](docs/ContactChanges.md)
 - [ContactConsent](docs/ContactConsent.md)
 - [ContactCustomField](docs/ContactCustomField.md)
 - [ContactDeleteOutcome](docs/ContactDeleteOutcome.md)
 - [ContactDeletion](docs/ContactDeletion.md)
 - [ContactDeletions](docs/ContactDeletions.md)
 - [ContactDeletionsApi5Envelope](docs/ContactDeletionsApi5Envelope.md)
 - [ContactDetails](docs/ContactDetails.md)
 - [ContactDetailsApi5Envelope](docs/ContactDetailsApi5Envelope.md)
 - [ContactDetailsListApi5Envelope](docs/ContactDetailsListApi5Envelope.md)
 - [ContactExport](docs/ContactExport.md)
 - [ContactExportApi5Envelope](docs/ContactExportApi5Envelope.md)
 - [ContactExportCompressionFormat](docs/ContactExportCompressionFormat.md)
 - [ContactExportFileFormat](docs/ContactExportFileFormat.md)
 - [ContactExportStatus](docs/ContactExportStatus.md)
 - [ContactExportStatusApi5Envelope](docs/ContactExportStatusApi5Envelope.md)
 - [ContactHistoryEvent](docs/ContactHistoryEvent.md)
 - [ContactHistoryEventListApi5Envelope](docs/ContactHistoryEventListApi5Envelope.md)
 - [ContactHistoryEventType](docs/ContactHistoryEventType.md)
 - [ContactImport](docs/ContactImport.md)
 - [ContactImportApi5Envelope](docs/ContactImportApi5Envelope.md)
 - [ContactImportFromUrl](docs/ContactImportFromUrl.md)
 - [ContactSelectionByEmails](docs/ContactSelectionByEmails.md)
 - [ContactSelectionByRule](docs/ContactSelectionByRule.md)
 - [ContactSource](docs/ContactSource.md)
 - [ContactStatus](docs/ContactStatus.md)
 - [ContactToAdd](docs/ContactToAdd.md)
 - [ContactsDeleted](docs/ContactsDeleted.md)
 - [ContactsDeletedApi5Envelope](docs/ContactsDeletedApi5Envelope.md)
 - [ContactsToAdd](docs/ContactsToAdd.md)
 - [CreditChange](docs/CreditChange.md)
 - [DomainBounces](docs/DomainBounces.md)
 - [DomainCertificate](docs/DomainCertificate.md)
 - [DomainCertificateStatus](docs/DomainCertificateStatus.md)
 - [DomainDetails](docs/DomainDetails.md)
 - [DomainDetailsApi5Envelope](docs/DomainDetailsApi5Envelope.md)
 - [DomainDetailsListApi5Envelope](docs/DomainDetailsListApi5Envelope.md)
 - [DomainDkimRecord](docs/DomainDkimRecord.md)
 - [DomainDkimRecordApi5Envelope](docs/DomainDkimRecordApi5Envelope.md)
 - [DomainDnsChecks](docs/DomainDnsChecks.md)
 - [DomainRestriction](docs/DomainRestriction.md)
 - [DomainRestrictionApi5Envelope](docs/DomainRestrictionApi5Envelope.md)
 - [DomainToAdd](docs/DomainToAdd.md)
 - [DomainToUpdate](docs/DomainToUpdate.md)
 - [DomainTracking](docs/DomainTracking.md)
 - [DomainTrackingStatus](docs/DomainTrackingStatus.md)
 - [DomainTrackingType](docs/DomainTrackingType.md)
 - [EmailBodyPart](docs/EmailBodyPart.md)
 - [EmailBodyType](docs/EmailBodyType.md)
 - [EmailContent](docs/EmailContent.md)
 - [EmailEncoding](docs/EmailEncoding.md)
 - [EmailFailureReason](docs/EmailFailureReason.md)
 - [EmailHeader](docs/EmailHeader.md)
 - [EmailMergeField](docs/EmailMergeField.md)
 - [EmailMessage](docs/EmailMessage.md)
 - [EmailMessageApi5Envelope](docs/EmailMessageApi5Envelope.md)
 - [EmailMessageAttachment](docs/EmailMessageAttachment.md)
 - [EmailMessageStatus](docs/EmailMessageStatus.md)
 - [EmailOptions](docs/EmailOptions.md)
 - [EmailPredictedVerificationStatus](docs/EmailPredictedVerificationStatus.md)
 - [EmailRecipientFailure](docs/EmailRecipientFailure.md)
 - [EmailSendResult](docs/EmailSendResult.md)
 - [EmailSendResultApi5Envelope](docs/EmailSendResultApi5Envelope.md)
 - [EmailSettings](docs/EmailSettings.md)
 - [EmailSettingsChanges](docs/EmailSettingsChanges.md)
 - [EmailTransactionProgress](docs/EmailTransactionProgress.md)
 - [EmailTransactionRecipients](docs/EmailTransactionRecipients.md)
 - [EmailTransactionStatus](docs/EmailTransactionStatus.md)
 - [EmailTransactionStatusApi5Envelope](docs/EmailTransactionStatusApi5Envelope.md)
 - [EmailUtm](docs/EmailUtm.md)
 - [EmailVerification](docs/EmailVerification.md)
 - [EmailVerificationApi5Envelope](docs/EmailVerificationApi5Envelope.md)
 - [EmailVerificationListApi5Envelope](docs/EmailVerificationListApi5Envelope.md)
 - [EmailVerificationStatus](docs/EmailVerificationStatus.md)
 - [EmailsToSuppress](docs/EmailsToSuppress.md)
 - [EventDetails](docs/EventDetails.md)
 - [EventDetailsListApi5Envelope](docs/EventDetailsListApi5Envelope.md)
 - [EventExport](docs/EventExport.md)
 - [EventExportApi5Envelope](docs/EventExportApi5Envelope.md)
 - [EventExportCompressionFormat](docs/EventExportCompressionFormat.md)
 - [EventExportFileFormat](docs/EventExportFileFormat.md)
 - [EventExportStatus](docs/EventExportStatus.md)
 - [EventExportStatusApi5Envelope](docs/EventExportStatusApi5Envelope.md)
 - [EventHorizon](docs/EventHorizon.md)
 - [EventMessageCategory](docs/EventMessageCategory.md)
 - [EventOrderBy](docs/EventOrderBy.md)
 - [EventType](docs/EventType.md)
 - [InboundAction](docs/InboundAction.md)
 - [InboundFilterType](docs/InboundFilterType.md)
 - [InboundRouteChanges](docs/InboundRouteChanges.md)
 - [InboundRouteDetails](docs/InboundRouteDetails.md)
 - [InboundRouteDetailsApi5Envelope](docs/InboundRouteDetailsApi5Envelope.md)
 - [InboundRouteDetailsListApi5Envelope](docs/InboundRouteDetailsListApi5Envelope.md)
 - [InboundRouteOrder](docs/InboundRouteOrder.md)
 - [InboundRouteToAdd](docs/InboundRouteToAdd.md)
 - [ListChanges](docs/ListChanges.md)
 - [ListContactChange](docs/ListContactChange.md)
 - [ListContactChanges](docs/ListContactChanges.md)
 - [ListContactChangesApi5Envelope](docs/ListContactChangesApi5Envelope.md)
 - [ListContactEmails](docs/ListContactEmails.md)
 - [ListContactOutcome](docs/ListContactOutcome.md)
 - [ListContactRule](docs/ListContactRule.md)
 - [ListDetails](docs/ListDetails.md)
 - [ListDetailsApi5Envelope](docs/ListDetailsApi5Envelope.md)
 - [ListDetailsListApi5Envelope](docs/ListDetailsListApi5Envelope.md)
 - [ListToAdd](docs/ListToAdd.md)
 - [ListedTemplateScope](docs/ListedTemplateScope.md)
 - [MergeFileEmail](docs/MergeFileEmail.md)
 - [MessageEvent](docs/MessageEvent.md)
 - [MessageEventHistory](docs/MessageEventHistory.md)
 - [MessageEventHistoryApi5Envelope](docs/MessageEventHistoryApi5Envelope.md)
 - [NewApiKey](docs/NewApiKey.md)
 - [NewApiKeyApi5Envelope](docs/NewApiKeyApi5Envelope.md)
 - [NewSmtpCredential](docs/NewSmtpCredential.md)
 - [NewSmtpCredentialApi5Envelope](docs/NewSmtpCredentialApi5Envelope.md)
 - [SegmentChanges](docs/SegmentChanges.md)
 - [SegmentDetails](docs/SegmentDetails.md)
 - [SegmentDetailsApi5Envelope](docs/SegmentDetailsApi5Envelope.md)
 - [SegmentDetailsListApi5Envelope](docs/SegmentDetailsListApi5Envelope.md)
 - [SegmentToAdd](docs/SegmentToAdd.md)
 - [SmtpCredentialChanges](docs/SmtpCredentialChanges.md)
 - [SmtpCredentialDetails](docs/SmtpCredentialDetails.md)
 - [SmtpCredentialDetailsApi5Envelope](docs/SmtpCredentialDetailsApi5Envelope.md)
 - [SmtpCredentialDetailsListApi5Envelope](docs/SmtpCredentialDetailsListApi5Envelope.md)
 - [SmtpCredentialToAdd](docs/SmtpCredentialToAdd.md)
 - [StatisticsSummary](docs/StatisticsSummary.md)
 - [StatisticsSummaryApi5Envelope](docs/StatisticsSummaryApi5Envelope.md)
 - [StoredFile](docs/StoredFile.md)
 - [StoredFileApi5Envelope](docs/StoredFileApi5Envelope.md)
 - [StoredFileListApi5Envelope](docs/StoredFileListApi5Envelope.md)
 - [SubaccountCreated](docs/SubaccountCreated.md)
 - [SubaccountCreatedApi5Envelope](docs/SubaccountCreatedApi5Envelope.md)
 - [SubaccountDetails](docs/SubaccountDetails.md)
 - [SubaccountDetailsApi5Envelope](docs/SubaccountDetailsApi5Envelope.md)
 - [SubaccountDetailsListApi5Envelope](docs/SubaccountDetailsListApi5Envelope.md)
 - [SubaccountStatus](docs/SubaccountStatus.md)
 - [SubaccountToAdd](docs/SubaccountToAdd.md)
 - [Suppression](docs/Suppression.md)
 - [SuppressionApi5Envelope](docs/SuppressionApi5Envelope.md)
 - [SuppressionImport](docs/SuppressionImport.md)
 - [SuppressionImportApi5Envelope](docs/SuppressionImportApi5Envelope.md)
 - [SuppressionListApi5Envelope](docs/SuppressionListApi5Envelope.md)
 - [SuppressionType](docs/SuppressionType.md)
 - [SuppressionsAdded](docs/SuppressionsAdded.md)
 - [SuppressionsAddedApi5Envelope](docs/SuppressionsAddedApi5Envelope.md)
 - [SuppressionsToAdd](docs/SuppressionsToAdd.md)
 - [TemplateBodyPart](docs/TemplateBodyPart.md)
 - [TemplateBodyType](docs/TemplateBodyType.md)
 - [TemplateCategoryItem](docs/TemplateCategoryItem.md)
 - [TemplateCategoryItemListApi5Envelope](docs/TemplateCategoryItemListApi5Envelope.md)
 - [TemplateDetails](docs/TemplateDetails.md)
 - [TemplateDetailsApi5Envelope](docs/TemplateDetailsApi5Envelope.md)
 - [TemplateDetailsListApi5Envelope](docs/TemplateDetailsListApi5Envelope.md)
 - [TemplateListCategory](docs/TemplateListCategory.md)
 - [TemplateScope](docs/TemplateScope.md)
 - [TemplateToSave](docs/TemplateToSave.md)
 - [TemplateType](docs/TemplateType.md)
 - [TransactionalEmail](docs/TransactionalEmail.md)
 - [TransactionalEmailRecipients](docs/TransactionalEmailRecipients.md)
 - [VerificationFile](docs/VerificationFile.md)
 - [VerificationFileApi5Envelope](docs/VerificationFileApi5Envelope.md)
 - [VerificationFileDownload](docs/VerificationFileDownload.md)
 - [VerificationFileDownloadApi5Envelope](docs/VerificationFileDownloadApi5Envelope.md)
 - [VerificationFileListApi5Envelope](docs/VerificationFileListApi5Envelope.md)
 - [VerificationFileStart](docs/VerificationFileStart.md)
 - [VerificationFileStartApi5Envelope](docs/VerificationFileStartApi5Envelope.md)
 - [VerificationFileState](docs/VerificationFileState.md)
 - [VerificationFileUpload](docs/VerificationFileUpload.md)
 - [WebhookChanges](docs/WebhookChanges.md)
 - [WebhookDelivery](docs/WebhookDelivery.md)
 - [WebhookDetails](docs/WebhookDetails.md)
 - [WebhookDetailsApi5Envelope](docs/WebhookDetailsApi5Envelope.md)
 - [WebhookDetailsListApi5Envelope](docs/WebhookDetailsListApi5Envelope.md)
 - [WebhookEventChanges](docs/WebhookEventChanges.md)
 - [WebhookEvents](docs/WebhookEvents.md)
 - [WebhookEventsToAdd](docs/WebhookEventsToAdd.md)
 - [WebhookToAdd](docs/WebhookToAdd.md)

</details>
<!-- END GENERATED:models -->

## Tests

The `src/test` directory holds generated JUnit 5 test stubs for every API class and model. The API tests are marked `@Disabled` because they call the live API. Run the suite with:

```bash
mvn test
```

## Versioning

<!-- BEGIN GENERATED:versioning -->
The SDK follows the Elastic Email API v5. Versions and release notes are listed on [Maven Central](https://central.sonatype.com/artifact/com.elasticemail/elasticemail) and in [GitHub Releases](https://github.com/ElasticEmail/elasticemail-java/releases).

<details>
<summary>Build details</summary>

- API version: 5.0.0
- SDK version: 5.0.0
- Generator version: 7.27.0
- Build package: `org.openapitools.codegen.languages.JavaClientCodegen`

</details>
<!-- END GENERATED:versioning -->

## Contributing

<!-- BEGIN GENERATED:contributing -->
Contributions are welcome! Most of this SDK is generated from the Elastic Email OpenAPI specification, so please read [CONTRIBUTING.md](CONTRIBUTING.md) before opening a pull request.

- 🐛 [Report a bug](https://github.com/ElasticEmail/elasticemail-java/issues/new?template=bug_report.md)
- 💡 [Request a feature](https://github.com/ElasticEmail/elasticemail-java/issues/new?template=feature_request.md)
- 🔒 [Report a security issue](SECURITY.md)

This project follows the [Contributor Covenant Code of Conduct](CODE_OF_CONDUCT.md).
<!-- END GENERATED:contributing -->

## Support

<!-- BEGIN GENERATED:support -->
> [!IMPORTANT]
> The fastest way to get help is the **chat widget on [elasticemail.com](https://elasticemail.com)**. Our support team can help with your account, sending, deliverability and API questions.

- 💬 [Chat with support on elasticemail.com](https://elasticemail.com) (preferred)
- 📚 [API documentation](https://docs.elasticemail.com/docs/api-reference/v5)
- 🧪 [Examples repository](https://github.com/ElasticEmail/elasticemail-examples)
- 🐛 [GitHub issues](https://github.com/ElasticEmail/elasticemail-java/issues), for bugs in this SDK only
<!-- END GENERATED:support -->

## License

<!-- BEGIN GENERATED:license -->
Released under the [MIT License](LICENSE). Copyright © 2021–2026 Elastic Email.
<!-- END GENERATED:license -->
