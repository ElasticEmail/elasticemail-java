

# MessageEventHistory

All events recorded for one message, together with whether the account's retained log partition contains its complete history.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**messageId** | **String** | The message identifier that was read. |  |
|**transactionId** | **String** | The transaction that sent this message, when retained event records identify it. |  [optional] |
|**events** | [**List&lt;MessageEvent&gt;**](MessageEvent.md) | Every retained public event for this recipient, in chronological order. |  |
|**eventHorizon** | [**EventHorizon**](EventHorizon.md) |  |  |



