

# EmailTransactionRecipients

The addresses of a send's recipients, by what has happened to them.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**pending** | **List&lt;String&gt;** | Recipients still waiting to be sent or retried. |  |
|**delivered** | **List&lt;String&gt;** | Recipients that were delivered. |  |
|**opened** | **List&lt;String&gt;** | Recipients that opened the email. |  |
|**clicked** | **List&lt;String&gt;** | Recipients that clicked a link. |  |
|**unsubscribed** | **List&lt;String&gt;** | Recipients that unsubscribed. |  |
|**abuseReports** | **List&lt;String&gt;** | Recipients that reported the email as spam. |  |



