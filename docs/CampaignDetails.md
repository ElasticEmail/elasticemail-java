

# CampaignDetails

A campaign, including its recipients, content and delivery state.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | The campaign&#39;s unique name. |  |
|**status** | **CampaignStatus** |  |  |
|**recipients** | [**CampaignRecipients**](CampaignRecipients.md) |  |  |
|**excludedRecipients** | [**CampaignRecipients**](CampaignRecipients.md) |  |  [optional] |
|**options** | [**CampaignOptions**](CampaignOptions.md) |  |  |
|**content** | [**List&lt;CampaignContent&gt;**](CampaignContent.md) | Email content variants. Multiple variants create a split campaign. |  [optional] |



