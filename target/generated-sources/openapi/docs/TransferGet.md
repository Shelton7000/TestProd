
# TransferGet

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **String** | The system-generated Transfer ID for the payment transfer. Alphanumeric and * , - . _ ~. |  [optional]
**resourceType** | **String** | The type of resource being returned: transfer. |  [optional]
**transferReference** | **String** | The partner-assigned unique reference identifier for the payment transfer. Alphanumeric and * , - . _ ~. Length 6-40. |  [optional]
**paymentType** | **String** | Payment type of the transfer: * A2A &#x3D; General Transfer to Own Account * ACO &#x3D; Agent Cash Out * C2C &#x3D; Cash to Card * CBP &#x3D; Payment of Own Credit Card Bill * P2P &#x3D; General Person-to-Person Transfer |  [optional]
**paymentOriginationCountry** | **String** | Country where the payment originated from as an ISO 3166-1 alpha-3 country code, in uppercase. Details- Alpha, Length: 3 |  [optional]
**senderAccountUri** | **String** | URI describing the sending account. It will include masked account information (e.g. \&quot;************9921\&quot; for a card account) but will not include security codes (e.g. CVC or expiration date for a card account). See [Account URIs](https://developer.mastercard.com/mastercard-send-person-to-person/documentation/field-uris-codes/account-uris/). |  [optional]
**sender** | [**P2PSender**](P2PSender.md) |  |  [optional]
**fundingSource** | **String** | Funding source must contain one of the following: CREDIT, DEBIT, PREPAID, DEPOSIT_ACCOUNT, MOBILE_MONEY_ACCOUNT, CASH or OTHER. |  [optional]
**transactionPurpose** | **String** | Purpose of the transaction. Valid values: &#39;00&#39; Family Support, &#39;01&#39; Regular Labor Transfers (expatriates), &#39;02&#39; Travel &amp; Tourism, &#39;03&#39; Education, &#39;04&#39; Hospitalization &amp; Medical Treatment, &#39;05&#39; Emergency Need, &#39;06&#39; Savings, &#39;07&#39; Gifts, &#39;08&#39; Other, &#39;09&#39; Salary, &#39;10&#39; Crowd lending, &#39;11&#39; Crypto currency, &#39;12&#39; Refund to original card, &#39;13&#39; Refund to new card. String, numeric, length 2. |  [optional]
**recipientAccountUri** | **String** | URI describing the receiving account. It will include masked account information (e.g. \&quot;************9913\&quot; for a card account) but will not include security codes (e.g. CVC or expiration date for a card account). See [Account URIs](https://developer.mastercard.com/mastercard-send-person-to-person/documentation/field-uris-codes/account-uris/). |  [optional]
**recipient** | [**P2PRecipient**](P2PRecipient.md) |  |  [optional]
**sanctionScreeningOverride** | **Boolean** | This field is not used at this time. The Sanctions Screening Service is suspended until further notice. |  [optional]
**transferAmount** | [**TransferAmount**](TransferAmount.md) |  |  [optional]
**created** | **String** | Date and time the original transfer was created, as an ISO 8601 timestamp in the format YYYY-MM-DDTHH:MM:SS±hh:mm. Refer to &#39;Date and Time Formats&#39;. |  [optional]
**transactionHistory** | [**TransactionHistoryGet**](TransactionHistoryGet.md) |  |  [optional]
**reconciliationData** | [**P2PReconciliationData**](P2PReconciliationData.md) |  |  [optional]
**statementDescriptor** | **String** | The statement descriptor is the value that will be displayed on the recipient&#39;s bank or card statement. It consists of two parts: the prefix and the content. The prefix is a short string typically used to identify the partner. The appended &lt;prefix&gt;*&lt;content&gt; will be displayed on the recipient&#39;s statement. Note: While most financial institutions display this information consistently, some may display it incorrectly or not at all. |  [optional]
**channel** | **String** | Initiation channel of the transfer request. Values: WEB, MOBILE, BANK, KIOSK. |  [optional]
**deviceId** | **String** | The serial number of a device that initiated the transfer. |  [optional]
**location** | **String** | Location where the transaction is initiated. |  [optional]
**originalStatus** | **String** | Original status of the transfer. One of APPROVED, DECLINED, UNKNOWN, ERROR, PENDING, CANCELLED. CANCELLED is possible for non-card transactions (not applicable to card). |  [optional]
**status** | **String** | Status of the transfer. One of APPROVED, DECLINED, UNKNOWN, ERROR, PENDING, REVERSED, CANCELLED. PENDING indicates the transaction is still in progress. If you get PENDING for a card transaction, retry with another GET request. CANCELLED is possible for non-card transactions (not applicable to card). |  [optional]
**statusTimestamp** | **String** | Date and time the status was changed to its current value, as an ISO 8601 timestamp in the format YYYY-MM-DDTHH:MM:SS±hh:mm. Refer to &#39;Date and Time Formats&#39;. |  [optional]
**participant** | [**ParticipantRetrieved**](ParticipantRetrieved.md) |  |  [optional]
**transferPriority** | **String** | Type of payment instruction to send. Applicable for non-card only. Values: SIP - Standard immediate payment (default), FDP - Future dated payment |  [optional]
**fasterPaymentsId** | **String** | Unique identifier of the payment within the scheme. 42 character string, in which the last five characters are almost always spaces. Applicable for non-card only. |  [optional]
**paymentUid** | **String** | Unique identifier of the payment the notification relates to. Applicable for non-card only. |  [optional]
**canadaDomesticIndicator** | **Boolean** | If a Canadian OI, TI or Reseller has elected to include Debit Mastercard in scope, the value should be &#39;true&#39;. Mastercard will decline a transaction if the value is not passed as &#39;true&#39; and it is a Canada DMC (Network Response: &#39;81&#39; Domestic Debit Transaction Not Allowed). |  [optional]



