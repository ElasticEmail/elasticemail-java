

# ContactActivity

The email a contact got, and what the contact did with it.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**totalSent** | **Integer** | How many emails were sent to the contact. |  |
|**totalFailed** | **Integer** | How many emails to the contact failed. |  |
|**totalOpened** | **Integer** | How many times the contact opened an email. |  |
|**totalClicked** | **Integer** | How many times the contact clicked a link in an email. |  |
|**lastSent** | **OffsetDateTime** | When an email was last sent to the contact. |  [optional] |
|**lastOpened** | **OffsetDateTime** | When the contact last opened an email. |  [optional] |
|**lastClicked** | **OffsetDateTime** | When the contact last clicked a link in an email. |  [optional] |
|**lastFailed** | **OffsetDateTime** | When an email to the contact last failed. |  [optional] |
|**lastIP** | **String** | The IP address of the contact&#39;s last open or click. |  [optional] |
|**errorCode** | **Integer** | The error code of the last failed email, when recorded. |  [optional] |
|**friendlyErrorMessage** | **String** | A readable description of the last failure, when recorded. |  [optional] |



