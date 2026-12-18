

# WebhookEventChanges

Events to turn on or off. Each event left out, or sent as null, keeps its current setting; false turns it off.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**sent** | **Boolean** | An email was delivered. |  [optional] |
|**opened** | **Boolean** | A recipient opened an email. |  [optional] |
|**clicked** | **Boolean** | A recipient clicked a link in an email. |  [optional] |
|**unsubscribed** | **Boolean** | A recipient unsubscribed. |  [optional] |
|**abuseReport** | **Boolean** | A recipient reported an email as spam. |  [optional] |
|**error** | **Boolean** | An email could not be delivered. |  [optional] |



