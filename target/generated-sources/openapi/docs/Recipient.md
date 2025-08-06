
# Recipient

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**firstName** | **String** | Required. The recipient&#39;s first name. Alphanumeric Special [a-zA-Z0-9 !\&quot;#$%&amp;&#39;()*+,-./&amp;#92;:;&lt;&#x3D;&gt;?@[]_&#x60;{|}~ÀÁÂÃÄÅÇÈÉÊËÌÍÎÏÑÒÓÔÕÖÙÚÛÜÝàáâãäåçèéêëìíîïñòóôõöùúûüýÿ], length 1-40. If you cannot provide the actual value, you must provide the alternative value &#39;#NOTINCLUDED&#39;. | 
**middleName** | **String** | The recipient&#39;s middle name. Alphanumeric Special [a-zA-Z0-9 !\&quot;#$%&amp;&#39;()*+,-./&amp;#92;:;&lt;&#x3D;&gt;?@[]_&#x60;{|}~ÀÁÂÃÄÅÇÈÉÊËÌÍÎÏÑÒÓÔÕÖÙÚÛÜÝàáâãäåçèéêëìíîïñòóôõöùúûüýÿ], length 1-40. |  [optional]
**lastName** | **String** | Required. The recipient&#39;s last name. Alphanumeric Special [a-zA-Z0-9 !\&quot;#$%&amp;&#39;()*+,-./&amp;#92;:;&lt;&#x3D;&gt;?@[]_&#x60;{|}~ÀÁÂÃÄÅÇÈÉÊËÌÍÎÏÑÒÓÔÕÖÙÚÛÜÝàáâãäåçèéêëìíîïñòóôõöùúûüýÿ], length 1-40. If you cannot provide the actual value, you must provide the alternative value &#39;#NOTINCLUDED&#39;. | 
**nationality** | **String** | The recipient&#39;s nationality as an ISO 3166-1 uppercase alpha-3 country code; see [Country and Currency Codes](https://developer.mastercard.com/mastercard-send-person-to-person/documentation/field-uris-codes/country-currency-codes/). For example, the United States of America is USA. |  [optional]
**dateOfBirth** | **String** | The recipient&#39;s date of birth in ISO 8601 full date format (YYYY-MM-DD). For example, 30 December 1999 is the value &#39;1999-12-30&#39;. Numeric and -, length 10. |  [optional]
**accountType** | **String** | Identifies the recipient&#39;s account number type. This field is optional. Valid values: &#39;00&#39; Other, &#39;01&#39; RTN + Bank Account, &#39;02&#39; IBAN, &#39;03&#39; Card Account, &#39;04&#39; Email, &#39;05&#39; Phone Number, &#39;06&#39; Bank account number (BAN) + Bank Identification Сode (BIC), &#39;07&#39; Wallet ID, &#39;08&#39; Social Network ID. Numeric, 2 characters. |  [optional]
**address** | [**RecipientAddress**](RecipientAddress.md) |  |  [optional]
**phone** | **String** | The recipient&#39;s phone number including country code. Numeric, length 1-15. |  [optional]
**email** | **String** | The recipient&#39;s email address. Alphanumeric Special [a-zA-Z0-9-@+.*$_], length 5-254. |  [optional]
**governmentIds** | [**GovernmentIds**](GovernmentIds.md) |  |  [optional]
**nameOnAccount** | **String** | Name on the account. Applicable for non-card only. Allowable characters are alphanumeric and - / ? : ( ) . + # &#x3D; ! % &amp; * &lt; &gt; ; { @ &#39; \&quot; characters. Details- Conditional, Required for non-card only, 1-40 |  [optional]



