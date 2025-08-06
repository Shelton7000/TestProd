
# ParticipantRetrieved

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**merchantCategoryCode** | **String** | Classification of the merchant&#39;s type of business or service. The value in the response is the code passed to the network and it may be different from the value provided in the request. Details- numeric, 4. |  [optional]
**interchangeRateDesignator** | **String** | The IRD used for clearing the transaction on the Mastercard network. Details - Alphanumeric, length 2 characters. |  [optional]
**cardAcceptorId** | **String** | Code identifying the card acceptor. Please contact your Mastercard representative to enable the usage of fields in this section. Details- alphanumeric, 10-15. |  [optional]
**customerServiceContactInfo** | **String** | Customer service phone number that may be displayed on the recipient&#39;s bank or card statement. For U.S. or Canada regions, this must be a 10-digit phone number (e.g. 8005551234). For other regions, any length up to 13 digits is permitted. The phone number must be numeric without special characters such as spaces, - or ( ). To enable usage of this field, please contact your Mastercard representative. Details - numeric, 1-13. |  [optional]
**transferAcceptorAddress** | [**TransferAcceptorAddressRetrieved**](TransferAcceptorAddressRetrieved.md) |  |  [optional]



