
# Transaction

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **String** | The ID for the Payment Transaction. Alphanumeric and * , - . _ ~. |  [optional]
**resourceType** | **String** | The type of resource being returned: transaction. |  [optional]
**accountUri** | **String** | URI describing the receiving account. It will include masked account information (e.g. \&quot;************9913\&quot; for a card account) but will not include security codes (e.g. CVC or expiration date for a card account). See [Account URIs](https://developer.mastercard.com/mastercard-send-person-to-person/documentation/field-uris-codes/account-uris/). |  [optional]
**transactionAmount** | [**TransactionAmount**](TransactionAmount.md) |  |  [optional]
**network** | **String** | Name of the network that processed this transaction. |  [optional]
**networkStatusCode** | **String** | The Response Code from the network that processed this transaction. See [Network Response Codes](https://developer.mastercard.com/mastercard-send-person-to-person/documentation/response-error-codes/network-response-codes/). This field is only present when the &#x60;decline_details&#x60; query parameter is set to &#39;true&#39; and the transaction is declined. |  [optional]
**networkStatusDescription** | **String** | The Response Code description. See [Network Response Codes](https://developer.mastercard.com/mastercard-send-person-to-person/documentation/response-error-codes/network-response-codes/). This field is only present when the &#x60;decline_details&#x60; query parameter is set to &#39;true&#39; and the transaction is declined. |  [optional]
**networkDecisionCode** | **String** | The action taken by the Mastercard Network. This field is only present when the &#x60;decline_details&#x60; query parameter is set to &#39;true&#39; and the transaction is declined by the Mastercard Network instead of the issuer. This information supplements the &#x60;network_status_code&#x60; and can help you determine whether to retry a declined transaction. Valid values: * 00 &#x3D; Mastercard on-behalf decision when primary authorization system or communication network of a payment network is unavailable or experiencing issues. * 01 &#x3D; Mastercard processing decision or issuer not available. Can retry. * 02 &#x3D; For future use (DO NOT USE) * 03 &#x3D; For future use (DO NOT USE) |  [optional]
**fundsAvailability** | **String** | An estimate of when the funds might be available. Actual Deposit Availability is determined by the financial institution. One of: IMMEDIATE, SAME_DAY, NEXT_CALENDAR_DAY, NEXT_BUSINESS_DAY, TWO_TO_FIVE_BUSINESS_DAYS, or UNKNOWN. |  [optional]
**type** | **String** | Type of the transaction. One of: FUNDING, PAYMENT, FUNDING_REVERSAL, or PAYMENT_REVERSAL. |  [optional]
**createTimestamp** | **String** | Date and time the transaction was created, as an ISO 8601 timestamp in the format YYYY-MM-DDTHH:MM:SS±hh:mm. Refer to &#39;Date and Time Formats&#39;. |  [optional]
**status** | **String** | Status of the transfer. One of APPROVED, DECLINED, UNKNOWN, ERROR, PENDING. PENDING is possible for non-card transactions (not applicable to card). |  [optional]
**statusReason** | **String** | Reason for status. One of APPROVED, DECLINED, UNKNOWN, ERROR, PENDING, FRAUD, CARD_EXPIRED, LIMIT_EXCEEDED. PENDING is possible for non-card transactions (not applicable to card). |  [optional]
**statusTimestamp** | **String** | Date and time the status was changed to its current value, as an ISO 8601 timestamp in the format YYYY-MM-DDTHH:MM:SS±hh:mm. Refer to &#39;Date and Time Formats&#39;. |  [optional]
**retrievalReference** | **String** | Unique reference number that identifies the transaction at the network. Details- maximum length 24 |  [optional]
**systemTraceAuditNumber** | **String** | Unique system trace audit number for the transaction, the STAN (system trace audit number). Details- maximum length 6 |  [optional]
**uniqueReferenceNumber** | **String** | Unique reference number for the transaction. Type: Alphanumeric [a-zA-Z 0-9], Maximum Length: 19 |  [optional]



