

# ApiKeyDetails

An API key, without its token, which is returned only when the key is created.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | Name of the key, unique on the account, used in its path. |  |
|**accessLevels** | **List&lt;AccessLevel&gt;** | Access levels the key holds. An operation the key calls is refused with forbidden unless the key holds the access level the operation names in x-access-level. |  |
|**createdAt** | **OffsetDateTime** | When the key was created. |  |
|**lastUsedAt** | **OffsetDateTime** | When the key was last used, when it has been. |  [optional] |
|**expiresAt** | **OffsetDateTime** | When the key stops working, when it was given an expiry. A key without one works until it is deleted. |  [optional] |
|**allowedIpRanges** | **List&lt;String&gt;** | IP addresses and ranges (single address, CIDR or a-b range) the key can be used from. Empty when it can be used from any address. |  |



