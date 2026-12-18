

# EventDetails

One delivery or engagement event recorded for a recipient.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**transactionId** | **String** | Transaction identifier of the send that produced this event. |  |
|**messageId** | **String** | Message identifier for the recipient that produced this event. |  |
|**from** | **String** | Sender email address, when retained in the delivery log. |  |
|**to** | **String** | Recipient email address, when retained in the delivery log. |  |
|**subject** | **String** | Email subject, when retained in the delivery log. |  |
|**type** | **EventType** |  |  |
|**date** | **OffsetDateTime** | UTC timestamp at which the event was recorded. |  |
|**channelName** | **String** | Name of the channel that sent the message, when one was recorded. |  |
|**messageCategory** | **EventMessageCategory** |  |  [optional] |
|**nextTryOn** | **OffsetDateTime** | UTC timestamp at which a temporarily failed delivery will be retried. |  [optional] |
|**message** | **String** | Error or bounce detail, when the event includes one. |  |
|**ipAddress** | **String** | Sending IP address, when the event records one. |  |
|**poolName** | **String** | Name of the sending IP pool, when the event records one. |  |



