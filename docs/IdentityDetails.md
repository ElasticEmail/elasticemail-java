

# IdentityDetails

Public identity and lifecycle state of the account.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**publicAccountID** | **String** | Public key for limited access to your Account such as contact/add so you can use it safely on public websites. |  [optional] |
|**isSub** | **Boolean** | True, if Account is a Sub-Account. Otherwise, false |  [optional] |
|**isUser** | **Boolean** |  |  [optional] |
|**subAccountsCount** | **Long** | The number of Sub-Accounts this Account has. |  [optional] |
|**statusNumber** | **Integer** | Number of status: 1 - Active |  [optional] |
|**statusFormatted** | **String** | Account status: Active |  [optional] |
|**dateCreated** | **OffsetDateTime** | Creation date. |  [optional] |



