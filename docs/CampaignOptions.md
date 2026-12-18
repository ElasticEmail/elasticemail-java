

# CampaignOptions

Scheduling, tracking and split-test options for a campaign.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**deliveryOptimization** | **CampaignDeliveryOptimization** |  |  [optional] |
|**trackOpens** | **Boolean** | Whether open tracking is enabled. Null uses the account default. |  [optional] |
|**trackClicks** | **Boolean** | Whether click tracking is enabled. Null uses the account default. |  [optional] |
|**scheduleFor** | **OffsetDateTime** | UTC date and time to send this campaign, when scheduled. |  [optional] |
|**triggerFrequency** | **Double** | Minutes between recurring sends. Defaults to 0 when omitted. |  [optional] |
|**triggerCount** | **Integer** | Number of recurring sends. Defaults to 1 when omitted. |  [optional] |
|**splitOptions** | [**CampaignSplitOptions**](CampaignSplitOptions.md) |  |  [optional] |
|**sendAtLocalTime** | **Boolean** | Whether each recipient receives the email at its local time. |  [optional] |



