

# VerificationFile

A verification file and its current state.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** | Identifier used by the file operations. |  |
|**fileName** | **String** | Original file name. |  |
|**source** | **String** | Extension of the uploaded file, without the dot. |  |
|**state** | **VerificationFileState** |  |  |
|**upload** | [**VerificationFileUpload**](VerificationFileUpload.md) |  |  [optional] |
|**dateAdded** | **OffsetDateTime** | UTC time at which the file was uploaded. |  |



