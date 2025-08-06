# PaymentTransferApi

All URIs are relative to *https://sandbox.api.mastercard.com/send*

Method | HTTP request | Description
------------- | ------------- | -------------
[**createPayment**](PaymentTransferApi.md#createPayment) | **POST** /v1/partners/{partnerId}/transfers/payment | Create a payment transfer (Payment Transaction) to send funds to a recipient
[**getTransferById**](PaymentTransferApi.md#getTransferById) | **GET** /v1/partners/{partnerId}/transfers/{transferId} | Retrieve details of a payment transfer, including latest status, by using the transfer ID that was returned when you created the transfer
[**getTransferByRef**](PaymentTransferApi.md#getTransferByRef) | **GET** /v1/partners/{partnerId}/transfers | Retrieve details of a payment transfer, including latest status, by using the transfer_reference value you provided when you created the transfer


<a name="createPayment"></a>
# **createPayment**
> TransferParent createPayment(partnerId, paymentTransferParent, declineDetails)

Create a payment transfer (Payment Transaction) to send funds to a recipient

Each payment transfer has a unique &#x60;transfer_reference&#x60; ID, which you must provide in the request, and it will be assigned a unique system-generated ID (&#x60;id&#x60;), which is returned in the response. This API service supports the optional extra Idempotency feature. If you have that feature enabled (contact your Mastercard representative), you can make the same payment transfer request multiple times without worrying about the transaction being processed multiple times; see the Mastercard Send Person-to-Person documentation.

### Example
```java
// Import classes:
//import org.openapitools.client.ApiException;
//import org.openapitools.client.api.PaymentTransferApi;


PaymentTransferApi apiInstance = new PaymentTransferApi();
String partnerId = ptnr_BEeCrYJHh2BXTXPy_PEtp-8DBOo; // String | The Mastercard-assigned unique ID for the partner registered to use Mastercard Send. String, length 32.
PaymentTransferParent paymentTransferParent = new PaymentTransferParent(); // PaymentTransferParent | Contains the details of the request message.
Boolean declineDetails = true; // Boolean | Determines the type of API response when a transaction is declined. If set to 'true', a 201 response is returned with full transaction details. Otherwise, a 402 error response is returned (the default).
try {
    TransferParent result = apiInstance.createPayment(partnerId, paymentTransferParent, declineDetails);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PaymentTransferApi#createPayment");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **partnerId** | **String**| The Mastercard-assigned unique ID for the partner registered to use Mastercard Send. String, length 32. |
 **paymentTransferParent** | [**PaymentTransferParent**](PaymentTransferParent.md)| Contains the details of the request message. |
 **declineDetails** | **Boolean**| Determines the type of API response when a transaction is declined. If set to &#39;true&#39;, a 201 response is returned with full transaction details. Otherwise, a 402 error response is returned (the default). | [optional]

### Return type

[**TransferParent**](TransferParent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="getTransferById"></a>
# **getTransferById**
> TransferGetParent getTransferById(partnerId, transferId)

Retrieve details of a payment transfer, including latest status, by using the transfer ID that was returned when you created the transfer

Example uses for this API call:   - Get the network decline code and description when a transaction is declined — useful when the &#x60;decline_details&#x60; query parameter was not used to return those fields in the POST response   - Get the latest status when a transaction response was &#39;UNKNOWN&#39;   - Transaction history and research purposes

### Example
```java
// Import classes:
//import org.openapitools.client.ApiException;
//import org.openapitools.client.api.PaymentTransferApi;


PaymentTransferApi apiInstance = new PaymentTransferApi();
String partnerId = ptnr_BEeCrYJHh2BXTXPy_PEtp-8DBOo; // String | The Mastercard-assigned unique ID for the partner registered to use Mastercard Send. String, length 32.
String transferId = trn_tN3S2cKGNt4hSmPwknYaiJd2BJrM; // String | Required. The system-generated Transfer ID (`id`) that was returned when you created the payment transfer. Alphanumeric and * , - . _ ~.
try {
    TransferGetParent result = apiInstance.getTransferById(partnerId, transferId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PaymentTransferApi#getTransferById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **partnerId** | **String**| The Mastercard-assigned unique ID for the partner registered to use Mastercard Send. String, length 32. |
 **transferId** | **String**| Required. The system-generated Transfer ID (&#x60;id&#x60;) that was returned when you created the payment transfer. Alphanumeric and * , - . _ ~. |

### Return type

[**TransferGetParent**](TransferGetParent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getTransferByRef"></a>
# **getTransferByRef**
> TransfersParent getTransferByRef(partnerId, ref)

Retrieve details of a payment transfer, including latest status, by using the transfer_reference value you provided when you created the transfer

Example uses for this API call:   - Get the network decline code and description when a transaction is declined — useful when the &#x60;decline_details&#x60; query parameter was not used to return those fields in the POST response   - Get the latest status when a transaction response was &#39;UNKNOWN&#39;   - Transaction history and research purposes

### Example
```java
// Import classes:
//import org.openapitools.client.ApiException;
//import org.openapitools.client.api.PaymentTransferApi;


PaymentTransferApi apiInstance = new PaymentTransferApi();
String partnerId = ptnr_BEeCrYJHh2BXTXPy_PEtp-8DBOo; // String | The Mastercard-assigned unique ID for the partner registered to use Mastercard Send. String, length 32.
String ref = DEF123456; // String | Query parameter - Required. The unique `transfer_reference` that you provided when creating the payment transfer. Alphanumeric and * , - . _ ~. Length 6-40.
try {
    TransfersParent result = apiInstance.getTransferByRef(partnerId, ref);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PaymentTransferApi#getTransferByRef");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **partnerId** | **String**| The Mastercard-assigned unique ID for the partner registered to use Mastercard Send. String, length 32. |
 **ref** | **String**| Query parameter - Required. The unique &#x60;transfer_reference&#x60; that you provided when creating the payment transfer. Alphanumeric and * , - . _ ~. Length 6-40. |

### Return type

[**TransfersParent**](TransfersParent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

