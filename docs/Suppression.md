

# Suppression

A suppressed recipient and the reason it cannot receive email.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**email** | **String** | Suppressed email address. |  |
|**type** | **SuppressionType** |  |  |
|**friendlyErrorMessage** | **String** | Explanation recorded when the address was suppressed, when available. |  [optional] |
|**errorCode** | **Integer** | SMTP error code that caused a bounce, when available. |  [optional] |
|**dateUpdated** | **OffsetDateTime** | When the suppression was last changed. |  [optional] |



