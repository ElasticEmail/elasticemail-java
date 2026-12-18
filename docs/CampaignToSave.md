

# CampaignToSave

Complete definition used to create or replace a campaign.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | Campaign name. It is required when creating; on an update it must be omitted or equal the path name, because v5 does not rename campaigns. |  [optional] |
|**status** | **CampaignStatus** |  |  |
|**recipients** | [**CampaignRecipients**](CampaignRecipients.md) |  |  |
|**excludedRecipients** | [**CampaignRecipients**](CampaignRecipients.md) |  |  [optional] |
|**options** | [**CampaignOptions**](CampaignOptions.md) |  |  [optional] |
|**content** | [**List&lt;CampaignContent&gt;**](CampaignContent.md) | Email content variants. At least one item is required. |  |



