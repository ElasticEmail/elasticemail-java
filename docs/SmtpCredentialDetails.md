

# SmtpCredentialDetails

An SMTP credential, without its password, which is returned only when the credential is created. An SMTP credential can only send email over SMTP.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | The SMTP username, an email address, unique across Elastic Email. Used in the credential&#39;s path. |  |
|**createdAt** | **OffsetDateTime** | When the credential was created. |  |
|**lastUsedAt** | **OffsetDateTime** | When the credential was last used, when it has been. |  [optional] |
|**expiresAt** | **OffsetDateTime** | When the credential stops working, when it was given an expiry. |  [optional] |
|**allowedIpRanges** | **List&lt;String&gt;** | IP addresses and ranges (single address, CIDR or a-b range) the credential can be used from. Empty when it can be used from any address. |  |



