

# EmailTransactionStatus

What has happened to a send so far.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**transactionId** | **String** | The send&#39;s transaction id. |  |
|**progress** | **EmailTransactionProgress** |  |  |
|**recipientCount** | **Integer** | How many recipients the send has. |  |
|**pendingCount** | **Integer** | How many emails are still waiting to be sent or retried. |  |
|**deliveredCount** | **Integer** | How many emails were delivered. |  |
|**failedCount** | **Integer** | How many emails were not delivered; Failed says which and why. |  |
|**openedCount** | **Integer** | How many delivered emails were opened. |  |
|**clickedCount** | **Integer** | How many delivered emails had a link clicked. |  |
|**unsubscribedCount** | **Integer** | How many recipients unsubscribed. |  |
|**abuseReportCount** | **Integer** | How many recipients reported the email as spam. |  |
|**failed** | [**List&lt;EmailRecipientFailure&gt;**](EmailRecipientFailure.md) | Every recipient that was not delivered, and why. Empty when there is none. |  |
|**recipients** | [**EmailTransactionRecipients**](EmailTransactionRecipients.md) |  |  [optional] |
|**messageIds** | **List&lt;String&gt;** | The message id of every email in the send, when includeMessageIds was asked for. |  [optional] |



