

# TemplateToSave

Complete definition used to create or replace a template. A PUT is destructive: a field left out clears the stored value, so first read the template and send every value that must remain.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | Unique name for the template. It is required for create and update; an update may rename the template by supplying a different name. Renames preserve letter case exactly. |  |
|**subject** | **String** | The email subject, or null to clear it on an update. |  [optional] |
|**body** | [**List&lt;TemplateBodyPart&gt;**](TemplateBodyPart.md) | The HTML, CSS, plain-text and AMP body parts, or null to clear the body on an update. Each ContentType may appear at most once. |  [optional] |
|**templateScope** | **TemplateScope** |  |  |



