

# ApiKeyToAdd

An API key to create. Give either AccessLevels or Preset, not both.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | Name to create the key under, unique among the account&#39;s keys, at most 100 characters and without /, \\, tab or line feed. |  |
|**accessLevels** | **List&lt;AccessLevel&gt;** | Access levels to grant. Each must be on the account&#39;s plan and held by the key making this call. SendSmtp cannot be granted to an API key: create an SMTP credential for that. |  [optional] |
|**preset** | **ApiKeyPreset** |  |  [optional] |
|**expiresAt** | **OffsetDateTime** | When the key stops working, in UTC; it must be in the future. Left out, the key works until it is deleted. |  [optional] |
|**allowedIpRanges** | **List&lt;String&gt;** | IP addresses and ranges (single address, CIDR or a-b range) the key can be used from. Left out or empty, the key can be used from any address. |  [optional] |



