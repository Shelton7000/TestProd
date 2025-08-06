package com.app.controller;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.commons.CommonsMultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import com.app.model.Person;
import com.app.model.Product;
import com.app.model.ProductService;
@RestController
public class ProductController 
{ 	@Autowired
	private ProductService productService;
	@RequestMapping(value = { "/prod/{item}"}, method = RequestMethod.GET)
	public ResponseEntity<List<Product>> getProd(HttpSession sess,@PathVariable("item") String item)
 	{  System.out.println("fgh "+item);
		//System.out.println("prod "+productService.get(1).getImg()[1]);
 	
 	   System.out.println("dd "+productService.list(item).get(0).getName()+" "+productService.list(item).get(1).getLink());
		//if(sess.getAttribute("person")!=null)
 	   return new ResponseEntity<List<Product>>(productService.list(item),HttpStatus.OK);
		//return null;
	}
	@RequestMapping(value = { "/check"}, method = RequestMethod.POST)
	public /*String *//*ModelAndView*/RedirectView purchase(/*@RequestParam(value="price", required=false)*//*@PathVariable */ String price,String pid,HttpSession session,HttpServletRequest request)
	{  System.out.println("asd "+pid+" "+price);
		//return new ModelAndView("redirect/checkoutBuy.html");
		//return "checkoutBuy.html";
	session.setAttribute("price", new Long(price+"00"));
	System.out.println("sid "+session.getAttribute("ident"));
	session.setAttribute("prd", pid);
		RedirectView redirectView = new RedirectView();
		 redirectView.setUrl("/TestShop/checkOut");
		 return redirectView;
	}
	@RequestMapping(value = { "/checkOut"}, method = RequestMethod.GET)
	public /*String */ ModelAndView purch(HttpSession session,HttpServletRequest request)
	{  System.out.println("cccout ");
	
		return new ModelAndView("checkoutBuy.html");
	}
	
	
	
	@RequestMapping(value = { "/out"}, method = RequestMethod.POST)
	public ModelAndView homePage(HttpSession session,HttpServletRequest request)
	{System.out.println("pop");
		//RedirectView redirectView = new RedirectView();
		// redirectView.setUrl("/Testp/");
	 //session.invalidate();
	request.setAttribute("login", "false");
	session.removeAttribute("person");
	session.invalidate();
	session=null;
	 
	 //System.out.println(session.getAttribute("person"));
		 return new ModelAndView("redirect:/display.html");
	}
	
	
	@RequestMapping(value="/savefile",method=RequestMethod.POST)  
	public ModelAndView upload(@RequestParam CommonsMultipartFile file,HttpSession session)
	{  
	        String path="C:\\Users\\shelton\\workspace\\TestProj\\WebContent\\WEB-INF\\pics";   //session.getServletContext().getRealPath("/");  
	        String filename=file.getOriginalFilename();  
	          
	        System.out.println(path+" sp "+filename);  
	        try
	        {  
	        byte barr[]=file.getBytes();  
	          System.out.println("a "+path+"/"+filename);
	        BufferedOutputStream bout=new BufferedOutputStream(  
	                 new FileOutputStream(path+"/"+filename));  
	        bout.write(barr);  
	        bout.flush();  
	        bout.close();  
	          
	        }catch(Exception e){System.out.println(e);}  
	        return new ModelAndView("upload-success","filename",path+"/"+filename);  
	    }  
}
