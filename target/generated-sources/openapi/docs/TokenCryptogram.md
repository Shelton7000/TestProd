
# TokenCryptogram

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**type** | **String** | May be provided when the Recipient Account URI is a tokenized PAN, refer to &#39;Token Cryptogram&#39; in the documentation. Alphanumeric special, length 22. Valid values: CONTACTLESS_CHIP, CONTACTLESS_MAGSTRIPE, DSRP_UCAF, CONTACT_CHIP, DSRP_DPD, DSRP_CHIP. - CONTACTLESS_CHIP: The cryptogram in token_cryptogram.value is the result of a contactless tap and chip information is read by the terminal. - CONTACTLESS_MAGSTRIPE: The cryptogram in token_cryptogram.value is the result of a contactless tap and the magstripe information is read by the terminal and the full track data is included without alteration or truncation. - DSRP_UCAF: The cryptogram in token_cryptogram.value is the result of an in-app purchase and the chip information is included as a Universal Cardholder Authentication Field (UCAF) value. - CONTACT_CHIP: The cryptogram in token_cryptogram.value is the result of PAN auto-entry via chip. - DSRP_DPD: The cryptogram in token_cryptogram.value is used to transport the digital payment data for electronic commerce (ecommerce) transactions. - DSRP_CHIP: The cryptogram in token_cryptogram.value is the result of PAN/token entry via ecommerce containing a Digital Secure Remote Payments (DSRP) cryptogram. | 
**value** | **String** | Contains formatted chip/cryptogram data relating to the token cryptogram. Format and length depends on the cryptogram type (token_cryptogram.type): - CONTACTLESS_CHIP: Hexadecimal [A-F0-9], length 2-510 - CONTACTLESS_MAGSTRIPE: Hexadecimal [A-F0-9], length 2-510 - DSRP_UCAF: Base64 [A-Za-z0-9+/&#x3D;?:], length 1-510 - CONTACT_CHIP: Hexadecimal [A-F0-9], length 2-510 - DSRP_DPD: Base64 [A-Za-z0-9+/&#x3D;?:], length 1-510 - DSRP_CHIP: Hexadecimal [A-F0-9], length 2-510 | 
**panSequenceNumber** | **String** | The PAN Sequence Number identifies and differentiates cards with the same PAN. Processors with chip-reading capability may pass this information for Contactless Chip and Contactless Magstripe transactions. This field may be present when token_cryptogram.type contains CONTACTLESS_CHIP, CONTACTLESS_MAGSTRIPE, CONTACT_CHIP, DSRP_DPD, or DSRP_CHIP. Numeric [0-9], length 3. |  [optional]



