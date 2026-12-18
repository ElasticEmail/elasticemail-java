

# EmailSendResult

A send that was accepted. Whether it reached its recipients is known later: follow the status operation.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**transactionId** | **String** | Identifies the send; read what happened to it with the status operation. |  |
|**messageId** | **String** | Identifies the email itself, when the send has exactly one recipient; absent otherwise. |  [optional] |



