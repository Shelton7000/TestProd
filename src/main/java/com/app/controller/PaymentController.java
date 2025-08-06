package com.app.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.app.dto.CreatePayment;
import com.app.model.Person;
import com.google.gson.Gson;
import com.stripe.sample.CreatePaymentResponse;
//import com.stripe.param.PaymentIntentCreateParams;


//import com.stripe.net.ApiRequestParams;
//import com.stripe.param.common.EmptyParam;
import com.stripe.Stripe;
//import com.stripe.controller.PaymentService;
//import com.stripe.controller.ChargeRequest.Currency;
import com.app.controller.ChargeRequest;
import com.app.controller.ChargeRequest.Currency;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
//import com.stripe.model.PaymentIntent;
import com.stripe.net.*;

@RestController
public class PaymentController 
{
	private static Gson gson = new Gson();
	@Autowired
	private PaymentService paymentService;
	private static final String stripePublicKey = "pk_test_51O7OOgDr8PvB9ulUGaG9QFN1Hug58ej2MUPTK5IBBKGBhjR05IuxztWkEse3I6rPkaiTA2zmVveczhOahk02cG1700AaUWFUKx";// Put the public Key
	 //  private static final ApiRequestParamsConverter PARAMS_CONVERTER = new ApiRequestParamsConverter();
	@RequestMapping(value = { "/crete-payment-intent"}, method = RequestMethod.POST)
	public String/*CreatePaymentResponse*/ /*ResponseEntity<String>*/ /*ModelAndView*/ /*String*/ creatPaymentIntent(CreatePayment cp) throws StripeException
	{
		System.out.println("cpi");
		 

Stripe.apiKey="sk_test_51O7OOgDr8PvB9ulUvFdrvY7lVEz8Jc8vbianSDiR10P4qDe4xC0ArMl9smpAsxGo1aIbPiPxHxD4SvDJ1IZoc1qF00SQ5vFSXS";

	 /*

		      PaymentIntentCreateParams params=
		       PaymentIntentCreateParams.builder().setCurrency("usd")
		       .setAmount(15*100L).build();
		          
		     

		      // Create a PaymentIntent with the order amount and currency
		      PaymentIntent paymentIntent = PaymentIntent.create(params);

		     // CreatePaymentResponse paymentResponse =
		    		return  new CreatePaymentResponse(paymentIntent.getClientSecret());*/
		      return gson.toJson(new Person(11,"s","x"));
		   // return null; 
		  //  return 	 new ModelAndView("strt.html");
		//return "strt.html";
		//return new ResponseEntity<String>("strt",HttpStatus.OK);
	}
	/*@RequestMapping(value = { "/create-payment-intent"}, method = RequestMethod.POST)
	public CreatePaymentResponse createPaymentIntent(Request request) throws StripeException
	{
		response.type("application/json");
	     CreatePayment postBody = gson.fromJson(request.body(), CreatePayment.class);

	      PaymentIntentCreateParams params =
	        PaymentIntentCreateParams.builder()    .setCurrency("usd") .setAmount(15*100L).//build();
	         .setAmount(new Long(calculateOrderAmount(postBody.getItems())))
	      
	      // In the latest version of the API, specifying the `automatic_payment_methods` parameter is optional because Stripe enables its functionality by default.
	          .setAutomaticPaymentMethods(
	            PaymentIntentCreateParams.AutomaticPaymentMethods
	              .builder()
	              .setEnabled(true)
	              .build()
	          )
	          .build();

	      // Create a PaymentIntent with the order amount and currency
	      PaymentIntent paymentIntent = PaymentIntent.create(params);

	      CreatePaymentResponse paymentResponse = new CreatePaymentResponse(paymentIntent.getClientSecret());
	      return gson.toJson(paymentResponse);
	}*/
	@RequestMapping(value ="/checkout",method = RequestMethod.GET)
	public ModelAndView payment(Model model,HttpSession sess)
	{ System.out.println("co");
	 if(sess.getAttribute("person") !=null)
  	 return new ModelAndView("3cstripe.html");
	return  new ModelAndView("display.html");
	}
	/*
	@RequestMapping("/checkout")
	public ModelAndView checkout(Model model)
	{
		model.addAttribute("amount", 1 * 100); // in cents
		model.addAttribute("stripePublicKey", stripePublicKey);
		model.addAttribute("currency", ChargeRequest.Currency.USD);
		//return "checkout";
		return new ModelAndView("checks.jsp");
	}*/
	@RequestMapping(value = "/charge", method = RequestMethod.POST)
	public String charge(ChargeRequest chargeRequest, Model model) throws StripeException {
		chargeRequest.setDescription("Example charge");
		chargeRequest.setCurrency(Currency.EUR);
		
		/*Charge charge = paymentService.charge(chargeRequest);
		
		model.addAttribute("id", charge.getId());
		model.addAttribute("status", charge.getStatus());
		model.addAttribute("chargeId", charge.getId());
		model.addAttribute("balance_transaction", charge.getBalanceTransaction());
		*/return "res";
	}

}
