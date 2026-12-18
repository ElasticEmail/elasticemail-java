

# ContactHistoryEvent

One event of a contact's history.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**eventType** | **ContactHistoryEventType** |  |  |
|**eventDate** | **OffsetDateTime** | When it happened. |  |
|**channelName** | **String** | The name of the channel or campaign of the email the event concerns, when there is one. |  [optional] |
|**templateName** | **String** | The name of the template of the email the event concerns, when it is known. |  [optional] |
|**ipAddress** | **String** | The IP address the event came from, when recorded. |  [optional] |
|**country** | **String** | The country the event came from, when known. |  [optional] |
|**data** | **String** | More about the event, when recorded. |  [optional] |



