package com.app.controller;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.springframework.stereotype.Service;

import com.stripe.Stripe;
//import com.stripe.exception.APIConnectionException;
//import com.stripe.exception.APIException;
import com.stripe.exception.AuthenticationException;
import com.stripe.exception.CardException;
import com.stripe.exception.InvalidRequestException;
import com.stripe.model.Charge;

@Service
public class PaymentService {

	private static final String secretKey="sk_test_51O7OOgDr8PvB9ulUvFdrvY7lVEz8Jc8vbianSDiR10P4qDe4xC0ArMl9smpAsxGo1aIbPiPxHxD4SvDJ1IZoc1qF00SQ5vFSXS";//put the secret Key
    
    @PostConstruct
    public void init() {
        Stripe.apiKey = secretKey;
    }
   /* public Charge charge(ChargeRequest chargeRequest) 
      throws AuthenticationException, InvalidRequestException,
        APIConnectionException, CardException, APIException {
        Map<String, Object> chargeParams = new HashMap<String, Object>();
        chargeParams.put("amount", chargeRequest.getAmount());
        chargeParams.put("currency", chargeRequest.getCurrency());
        chargeParams.put("description", chargeRequest.getDescription());
        chargeParams.put("source", chargeRequest.getStripeToken());
       
        return Charge.create(chargeParams);
    }*/
	
}
