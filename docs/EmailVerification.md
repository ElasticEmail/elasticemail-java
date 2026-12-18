

# EmailVerification

The outcome of verifying one email address.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**account** | **String** | Local part of the verified address. |  |
|**domain** | **String** | Domain part of the verified address. |  |
|**email** | **String** | Full address that was verified. |  |
|**suggestedSpelling** | **String** | Suggested correction when the address may contain a spelling mistake. |  [optional] |
|**disposable** | **Boolean** | Whether the address has a temporary domain. |  |
|**role** | **Boolean** | Whether the address is a role address, such as info@. |  |
|**reason** | **String** | Reasons contributing to the verification result. |  |
|**dateAdded** | **OffsetDateTime** | UTC time at which the verification was recorded. |  |
|**result** | **EmailVerificationStatus** |  |  |
|**predictedScore** | **Float** | Predicted deliverability score. |  |
|**predictedStatus** | **EmailPredictedVerificationStatus** |  |  |



