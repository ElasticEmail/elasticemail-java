

# InboundRouteDetails

An inbound route: which mail it matches, and what is done with it.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Identifier of the route, a UUID, used in its path. |  |
|**name** | **String** | Name the route is listed under, unique on the account. |  |
|**filterType** | **InboundFilterType** |  |  |
|**filter** | **String** | Pattern the recipient address or subject is matched against, ignoring case. See FilterType for the patterns. |  |
|**action** | **InboundAction** |  |  |
|**destination** | **String** | Email address mail is forwarded to (ForwardToEmail) or URL it is posted to (NotifyViaHttp, NotifyViaHttpRaw). Absent for Stop. |  [optional] |
|**position** | **Integer** | Where the route runs among the account&#39;s routes, 1 being first. Every route whose filter matches runs, in this order, until a matching Stop route ends the run. |  |



