

# EmailSettingsChanges

Email settings to change. Omitted or null values retain their current values.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**requiresEmailCredits** | **Boolean** | Whether the subaccount requires email credits to send. |  [optional] |
|**monthlyRefillCredits** | **Integer** | Credits refilled each month. |  [optional] |
|**dailySendLimit** | **Integer** | Maximum messages sent per day. |  [optional] |
|**emailSizeLimit** | **Integer** | Maximum email size in megabytes, from 1 to the parent&#39;s limit; an existing value may be retained. |  [optional] |
|**maxContacts** | **Integer** | Maximum contacts, or zero to use the parent&#39;s limit. |  [optional] |
|**enablePrivateIPPurchase** | **Boolean** | Whether the subaccount may purchase a private IP. |  [optional] |
|**poolName** | **String** | The sending pool name. |  [optional] |
|**validSenderDomainOnly** | **Boolean** | Whether sending requires a verified sender domain. |  [optional] |



