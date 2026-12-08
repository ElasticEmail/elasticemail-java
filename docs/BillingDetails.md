

# BillingDetails

Current account balance, pricing, and automatic credit settings.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**credit** | **BigDecimal** | Current credit in Account for Pay as you go plans.  |  [optional] |
|**emailCredits** | **Integer** | Amount of email credits |  [optional] |
|**pricePerEmail** | **BigDecimal** | Amount of emails sent from this Account |  [optional] |
|**accountPaymentUrl** | **String** | URL for making payments. |  [optional] |
|**autoCreditStatus** | **String** | Status of automatic payments configuration. |  [optional] |
|**autoCreditLevel** | **BigDecimal** | When AutoCreditStatus is Enabled, the credit level that triggers the credit to be recharged. |  [optional] |
|**autoCreditAmount** | **BigDecimal** | When AutoCreditStatus is Enabled, the amount of credit to be recharged. |  [optional] |



