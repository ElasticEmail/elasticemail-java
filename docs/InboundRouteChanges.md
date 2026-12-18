

# InboundRouteChanges

Changes to an inbound route. Every field is optional: a field left out, or sent as null, keeps its current value. The route is checked as a whole after the change, as if it were added.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | New name, at most 255 characters. Left out or null keeps the current one; a blank name is refused. |  [optional] |
|**filterType** | **InboundFilterType** |  |  [optional] |
|**filter** | **String** | New pattern, as InboundRouteToAdd describes. Left out or null keeps the current one. |  [optional] |
|**action** | **InboundAction** |  |  [optional] |
|**destination** | **String** | New destination, as InboundRouteToAdd describes. Left out or null keeps the current one where it suits the action: an email address for ForwardToEmail, a URL for NotifyViaHttp and NotifyViaHttpRaw. |  [optional] |



