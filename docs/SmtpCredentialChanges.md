

# SmtpCredentialChanges

Changes to an SMTP credential. Every field is optional: a field left out, or sent as null, keeps its current value. The password cannot be changed: create a new credential and delete this one.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | New SMTP username, a valid email address no credential anywhere on Elastic Email uses yet. SMTP clients must be reconfigured with it. Left out or null keeps the current one. |  [optional] |
|**expiresAt** | **OffsetDateTime** | New expiry, in UTC, in the future. Left out or null keeps the current one; use RemoveExpiry to remove it. |  [optional] |
|**removeExpiry** | **Boolean** | True to remove the expiry, so the credential works until it is deleted. Cannot be combined with ExpiresAt. |  [optional] |
|**allowedIpRanges** | **List&lt;String&gt;** | IP addresses and ranges the credential can be used from from now on, replacing the current ones. An empty list lets it be used from any address; left out or null keeps the current ones. |  [optional] |



