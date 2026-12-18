

# TemplateDetails

A stored email template.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**templateType** | **TemplateType** |  |  |
|**name** | **String** | The unique template name on this account. |  |
|**dateAdded** | **OffsetDateTime** | When the template was created. |  |
|**subject** | **String** | The email subject, when one is set. |  [optional] |
|**body** | [**List&lt;TemplateBodyPart&gt;**](TemplateBodyPart.md) | The HTML, CSS, plain-text and AMP body parts, when set. |  [optional] |
|**templateScope** | **TemplateScope** |  |  |



