

# MessageEvent

One recorded delivery or engagement event.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | **EventType** |  |  |
|**date** | **OffsetDateTime** | UTC time at which the event was recorded. |  |
|**nextTryOn** | **OffsetDateTime** | UTC time at which a temporarily failed delivery will be retried. |  [optional] |
|**message** | **String** | Error or bounce detail when the event includes one. |  [optional] |
|**to** | **String** | Recipient address associated with the event. |  [optional] |
|**messageCategory** | **EventMessageCategory** |  |  [optional] |
|**ipAddress** | **String** | Sending IP address, when the event records one. |  [optional] |
|**poolName** | **String** | Name of the sending pool, when the event records one. |  [optional] |



