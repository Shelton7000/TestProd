package com.app.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.google.gson.Gson;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import com.app.model.Person;
import com.app.model.PersonService;
//import com.app.model.Pizza;
import com.app.model.Product;
import com.app.model.ProductService;
import com.app.model.Purchase;
import com.app.model.PurchaseService;
//import com.stripe.controller.ChargeRequest;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.model.checkout.Session;
import com.stripe.param.PaymentIntentCreateParams;
import com.stripe.param.checkout.SessionCreateParams;

//import com.app.model.Pizza;

//@Controller

@RestController
public class HelloController 
{
	  class Types
	  {  
		  public Types(String clientSecret) {
			super();
			this.clientSecret = clientSecret;
		}
		public String getClientSecret() {
			return clientSecret;
		}
		public void setClientSecret(String clientSecret) {
			this.clientSecret = clientSecret;
		}
		String clientSecret;
		  public Types()
		  {
			  
		  }
	  }
	static boolean rel=true;
	@Autowired
	private PersonService personService;
	@Autowired
	private ProductService productService;
	@Autowired
	private PurchaseService purchaseService;

	private static final String stripePublicKey = "pk_test_51O7OOgDr8PvB9ulUGaG9QFN1Hug58ej2MUPTK5IBBKGBhjR05IuxztWkEse3I6rPkaiTA2zmVveczhOahk02cG1700AaUWFUKx";
	 private static Gson gson = new Gson();
	 @RequestMapping(value = { "/checkComp"}, method = RequestMethod.POST)
	 public RedirectView begin(ModelMap map)
	 { RedirectView redirectView = new RedirectView();
		 redirectView.setUrl("/TestShop/checkSucc");
		 return redirectView;
	 }
	/*@RequestMapping(value="/{pizzaName}",method=RequestMethod.GET)
	public String begin(@PathVariable String pizzaName,ModelMap map)
	{  System.out.println("starrt");
	   Pizza pizza = new Pizza(pizzaName);
       map.addAttribute("pizza", pizza);
	   return "pizza";
	}*//*
@RequestMapping(value="/disp",method=RequestMethod.GET)
public ModelAndView show()
{   System.out.println("fggg");
	  return new ModelAndView("display.html");
}*/
/*@RequestMapping(value = { "/welcome"}, method = RequestMethod.GET)
public ModelAndView  home(ModelMap model)
{System.out.println("ehr");
 //if(!rel)
//	 return new ModelAndView("display.html");

  return new ModelAndView("wel.html");
}*/
	/*@RequestMapping(value = { "/out"}, method = RequestMethod.POST)
	public ModelAndView homePage(HttpSession session)
	{System.out.println("pop");
		//RedirectView redirectView = new RedirectView();
		// redirectView.setUrl("/Testp/");
	 //session.invalidate();
	// session.removeAttribute("person");
	 
	 //System.out.println(session.getAttribute("person"));
		 return new ModelAndView("redirect:/display.html");
	}*/
	@RequestMapping(value = { "/wl"}, method = RequestMethod.GET)
	public String show()
	{ 
		return "wel.html";
	}
	@RequestMapping(value = { "/start"}, method = RequestMethod.GET)
	public ModelAndView show2(HttpSession session)
	{ System.out.println("2asss "+session.getServletContext().getRealPath("/"));
		return new ModelAndView("display.html");
	}
@RequestMapping(value = { "/welcome"}, method = RequestMethod.POST)
public /*RedirectView*/ ModelAndView  home(@ModelAttribute("person") Person pers,ModelMap model,HttpServletRequest request, HttpServletResponse response,HttpSession session)
{
 // return new ModelAndView("redirect: /welcome");
   session.setAttribute("ident", pers.getId());
    System.out.println("sessid "+session.getAttribute("ident"));
    RedirectView redirectView = new RedirectView();

   rel=true;


   System.out.println(pers.getId());
//System.out.println("in "+session.getAttribute("person"));
   System.out.println("flag "+request.getAttribute("login"));
   if(!personService.exist(pers))
   {	 System.out.println("null");
	 
	   return new ModelAndView("redirect:/display.html");
   }
   System.out.println("exist");
//redirectView.setUrl("/Testp/welcome");
   session.setAttribute("person", pers);
   request.setAttribute("login", "true");
   System.out.println("in "+session.getAttribute("person"));

   return new ModelAndView("redirect:/wel.html");

}
@RequestMapping(value = { "/view/{id}"}, method = RequestMethod.GET)
 public @ResponseBody Person getPerson(@PathVariable("id") int id,ModelMap model)
 { System.out.println("contr");
	//return new Person(1,"A","b");
	return personService.get(id);
 
 }
@RequestMapping(value = { "/checkSucc"}, method = RequestMethod.GET)
public  ModelAndView /*RedirectView*/ succ(ModelMap model)
{System.out.println("sss");
	//return new Person(1,"A","b");

	return new ModelAndView("success.html");
	//return new RedirectView("success.html");

}
@RequestMapping(value = { "/canc"}, method = RequestMethod.GET)
public  ModelAndView canc(ModelMap model)
{
	//return new Person(1,"A","b");
	return new ModelAndView("cancel.html");

}
@RequestMapping(value = { "/create-payment-intent"}, method = RequestMethod.POST)
public String createPaymentIntent() throws StripeException
{   Stripe.apiKey="sk_test_51O7OOgDr8PvB9ulUvFdrvY7lVEz8Jc8vbianSDiR10P4qDe4xC0ArMl9smpAsxGo1aIbPiPxHxD4SvDJ1IZoc1qF00SQ5vFSXS";
System.out.println("ACV");
PaymentIntentCreateParams params =
		      PaymentIntentCreateParams.builder().setAmount(1099L).setCurrency("usd").build();

		    PaymentIntent paymentIntent = PaymentIntent.create(params);
				
		    Map<String, String> map = new HashMap();
		    map.put("client_secret", paymentIntent.getClientSecret());
		    System.out.println("pcl "+paymentIntent.getClientSecret());
		    return gson.toJson(paymentIntent.getClientSecret());
	
}
@RequestMapping(value = { "/"/*,"/start"*/}, method = RequestMethod.GET)
    public /*String*/ ModelAndView listEmployees(ModelMap model) //throws StripeException 
	{
       System.out.println("displl");
       Stripe.apiKey="sk_test_51O7OOgDr8PvB9ulUvFdrvY7lVEz8Jc8vbianSDiR10P4qDe4xC0ArMl9smpAsxGo1aIbPiPxHxD4SvDJ1IZoc1qF00SQ5vFSXS";
        //List<Person> people = personService.listPersons();
       // model.addAttribute("people", people);
      //return new ModelAndView("begin.html");
      //return new ModelAndView("display.html");
  //  return new ModelAndView("checkout.html");
      /*
     model.addAttribute("amount", 1 * 100); // in cents
		model.addAttribute("stripePublicKey", stripePublicKey);
		model.addAttribute("currency", ChargeRequest.Currency.USD);
		*/
    // Set your secret key. Remember to switch to your live secret key in production.
    // See your keys here: https://dashboard.stripe.com/apikeys
    

   
      return new ModelAndView("display.html");
		     //return new ModelAndView(session.getUrl());
		//return "checks";
		//return new ModelAndView("cstripe.html");
      //return new ModelAndView("3cstripe.html");
       //return new ModelAndView("success.html");
   }
	
	
	@RequestMapping(value = { "/checkCreate-payment"}, method = RequestMethod.POST)
    public /*String*/ /*ModelAndView*/ /*RedirectView*//*Map*/ResponseEntity<Types> ccs(ModelMap model, HttpSession sess) throws StripeException
	{
		System.out.println("rvs");
		/*PaymentIntentCreateParams params =
		        PaymentIntentCreateParams.builder()
		          .setAmount(1100L)
		          .setCurrency("usd")
		      // In the latest version of the API, specifying the `automatic_payment_methods` parameter is optional because Stripe enables its functionality by default.
		          .setAutomaticPaymentMethods(
		            PaymentIntentCreateParams.AutomaticPaymentMethods
		              .builder()
		              .setEnabled(true)
		              .build()
		          )
		          .build();*/
		Long amt=(Long) sess.getAttribute("price");
		System.out.println("lh "+amt);
		PaymentIntentCreateParams params =
				  PaymentIntentCreateParams.builder().setAmount(/*2099L*/amt/*Long.parseLong(sess.getAttribute("price"))*/).setCurrency("usd").build();
		PaymentIntent paymentIntent = PaymentIntent.create(params);

		   //   Map<String, String> map = new HashMap();
		   //   map.put("clientSecret", session.getRawJsonObject().getAsJsonPrimitive("client_secret").getAsString());
//map.put("clientSecret", session.getRawJsonObject().getAsJsonPrimitive("client_secret").getAsString());                                                                                                                                                                                                            );
		//System.out.println(" sgu "+session.getUrl());	
	//	Types t=new Types(session.getRawJsonObject().getAsJsonPrimitive("client_secret").getAsString());
		Types t=new Types(paymentIntent.getClientSecret());
		//System.out.println(paymentIntent.getClientSecret());
		//Types t=new Types();
		//return null;asa
		//RedirectView redirectView = new RedirectView();
		// redirectView.setUrl("/Testp/succ");
		ModelMap map =new ModelMap();
		map.put("clientSecret", t);
		//return new RedirectView(session.getUrl());
		//return new RedirectView("/Testp/succ");
		Purchase purc = new Purchase();
		purc.setCustomerId(Integer.parseInt(""+sess.getAttribute("ident")));
		purc.setItemId(Integer.parseInt(""+sess.getAttribute("prd")));
		//purchaseService.save(new Purchase(Integer.parseInt(""+sess.getAttribute("prd")),Integer.parseInt(""+sess.getAttribute("ident")),2));
	
		purchaseService.save(purc);
		return new ResponseEntity<Types>(t,HttpStatus.OK);
	//return map;
		//return redirectView;
		//return gson.toJson(paymentIntent.getClientSecret());
	}
	
	/*@RequestMapping(value = { "/out"}, method = RequestMethod.GET)
    publicRedirectView disp(ModelMap model, HttpSession session) 
	{
         System.out.println("dddppdd");
         rel =false;
       
      session.invalidate();
      return new RedirectView("/Testp/welcome");
       
    }*/
	@RequestMapping(value = { "/login"}, method = RequestMethod.POST,  headers = "Accept=application/json")
	//@PostMapping("/login")
	public ModelAndView/*RedirectView/*ResponseEntity<Person>*//* String*/ login(/* Person pers,*/HttpSession session,ModelMap model) 
    { 
		System.out.println("log");
	
		//System.out.println(pers.getLname());
		//session.setAttribute("person", pers);
        RedirectView redirectView = new RedirectView();
      
     //redirectView.setUrl("/Testp/welcome");
     //  return redirectView;
       System.out.println("hgh");
      // Person p=(Person)session.getAttribute("user");
       //System.out.println(p.getFname());
       ///session.setAttribute("user", pers);
       //return new ModelAndView("logins.html");
      //  return new ResponseEntity<Person>(pers,HttpStatus.OK);
		return null;
	 // return new ModelAndView("logins.html");
		//return "redirect:/Testp/out";
		//return "logins.html";
    }
	@RequestMapping(value = { "/login"}, method = RequestMethod.GET)
	  public ModelAndView login()
	  {System.out.println("lin");
    	 return new ModelAndView("logins.html");
	  }
	@RequestMapping(value= "/person/{id}", method = RequestMethod.POST, headers = "Accept=application/json")
	public ResponseEntity<Person>/* @ResponseBody Person */addPerson(@PathVariable("id") int id, @RequestBody Person pers,Model model)
	{
		//return new ResponseEntity<Person>(new Person(1,"A","b"), HttpStatus.OK);
		//return new Person(1,"A","b");
		
		//if(p.getId() == 0){
		/*	//new person, add it
			this.personService.addPerson(p);
		}else{
			//existing person, call update
			this.personService.updatePerson(p);
		}*/
		//
		//System.out.println(personService.get(id).getFname());
		System.out.println("ddd");
		System.out.println(pers.getId()+" ggf");
		System.out.println(id);
		//model.addAttribute("person",personService.get(id));
		this.personService.save(pers);
		return new ResponseEntity<Person>(pers,HttpStatus.OK);
	}


}
