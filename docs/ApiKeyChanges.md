

# ApiKeyChanges

Changes to an API key. Every field is optional: a field left out, or sent as null, keeps its current value.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | New name, unique among the account&#39;s keys. Left out or null keeps the current one. |  [optional] |
|**accessLevels** | **List&lt;AccessLevel&gt;** | Access levels the key holds from now on, replacing the current ones. Left out or null keeps the current ones. Give either AccessLevels or Preset, not both. |  [optional] |
|**preset** | **ApiKeyPreset** |  |  [optional] |
|**expiresAt** | **OffsetDateTime** | New expiry, in UTC, in the future. Left out or null keeps the current one; use RemoveExpiry to remove it. |  [optional] |
|**removeExpiry** | **Boolean** | True to remove the expiry, so the key works until it is deleted. Cannot be combined with ExpiresAt. |  [optional] |
|**allowedIpRanges** | **List&lt;String&gt;** | IP addresses and ranges the key can be used from from now on, replacing the current ones. An empty list lets the key be used from any address; left out or null keeps the current ones. |  [optional] |



