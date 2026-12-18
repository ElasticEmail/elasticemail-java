

# TransactionalEmailRecipients

The recipients of a transactional email. To, CC and BCC together may hold at most 50 addresses.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**to** | **List&lt;String&gt;** | Addresses the email is sent to, e.g. anna@example.org. At least one is required. |  |
|**CC** | **List&lt;String&gt;** | Addresses copied in, visible to every recipient. |  [optional] |
|**BCC** | **List&lt;String&gt;** | Addresses copied in without the other recipients seeing them. |  [optional] |



