package com.app.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.app.model.ItemModel;
import com.app.model.Product;
import com.app.model.ProductService;
import com.app.model.Purchase;
import com.app.model.PurchaseService;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Payout;
import com.stripe.model.Transfer;
import com.stripe.param.PayoutCreateParams;
import com.stripe.param.TransferCreateParams;

@RestController
public class PurchaseController 
{
	@Autowired
	private PurchaseService purchaseService;
	/*public static void main(String [] args)
	{
		
	}*/
	@Autowired
	private ProductService productService;
	@RequestMapping(value = { "/items/{id}"}, method = RequestMethod.GET)
public /* ModelAndView*/ void trans(HttpSession sess)
	{ // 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
		Stripe.apiKey = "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";

		PayoutCreateParams params =
				  PayoutCreateParams.builder().setAmount(1L).setCurrency("usd").build();
				try {
					Payout payout = Payout.create(params);
				} catch (StripeException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		
	}
	@RequestMapping(value = { /*"/items/{id}"*/ "/purch"}, method = RequestMethod.GET)
	public /* ModelAndView*/ ResponseEntity<List<ItemModel>> insert(HttpSession sess)
  {
		//purchaseService.save(new Purchase(1,1,11));
	  System.out.println("bg");
	List<Purchase> lp =purchaseService.listAll(/*(Integer)sess.getAttribute("ident")*/Integer.parseInt(""+sess.getAttribute("ident")));
		
	
	//System.out.println("lp "+lp.get(0).getItemId());
	ArrayList<Integer> plist=new ArrayList<Integer>();
	for(int i=0; i<lp.size();i++)
		plist.add(lp.get(i).getItemId());
	List<String> value=productService.getUrl(plist);
	List<ItemModel> ulist=new ArrayList<ItemModel>();
	for(int i=0; i<value.size();i++)
	{
		
		ulist.add(new ItemModel(i,value.get(i)));
		
	}
	/*ArrayList<String> a = new ArrayList<String>();
	a.add("first");
	a.add("sec");
	a.add("third");*/
	System.out.println( "ps "+ulist.size()+" ul "+productService.get(lp.get(0).getItemId()).getLink());

	      // return new ModelAndView("strt.html");
	   return new ResponseEntity<List<ItemModel>>(ulist,HttpStatus.OK);
	 //  return new ResponseEntity<List<String>>(null,HttpStatus.OK);
  }
}
