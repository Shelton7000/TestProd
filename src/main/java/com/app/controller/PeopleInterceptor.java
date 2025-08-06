package com.app.controller;

import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;
import org.springframework.web.servlet.view.RedirectView;

import com.app.model.Person;

public class PeopleInterceptor  extends HandlerInterceptorAdapter 
{   static boolean start=false;

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception 
	{
		// TODO Auto-generated method stub
		System.out.println("preprocess");
     //response.sendRedirect("/Testp/w2");
		  String uri = request.getRequestURI();
		  System.out.println("abc "+uri);
		// request.setAttribute("login", "true");
	//return super.preHandle(request, response, handler);
		//
		
		  //System.out.println(uri.contains());
			HttpSession sess=request.getSession();  
			System.out.println("sess "+sess.getAttribute("person"));
			System.out.println(uri);
			//System.out.println(" ou "+request.getAttribute("login"));
			//System.out.println("y "+request.getAttribute("login").equals("false"));
	/*	System.out.println(" p "+request.getSession(false));
	HttpSession sess=request.getSession();
			System.out.println("b "+sess.getAttribute("person")+" e");
			if(sess.getAttribute("person")!=null)
				response.sendRedirect("/Testp/wl");
			else
			{*/
			
			  if(!start)
			  {  //start=true;
			    System.out.println("ssstt "+uri.toString());
			    start=true;
			    request.setAttribute("login", "false");
			//	response.sendRedirect("/Testp/login");
			
			  }
			 
		 else
			 {
				 //System.out.println("tt "+uri.toString()+" "+Pattern.matches("\\w\\W", uri.toString())+" "+uri.endsWith("soccer"));
			// System.out.println("pat  "+Pattern.matches(".+", "agfd79je")+"edgedoggod".endsWith("edgedoggod")); 
			
			 if(sess.getAttribute("person")==null&&(uri.endsWith("wel.html")||uri.contains("item")||uri.contains("/prod/")||uri.contains("check")))
			  {   System.out.println("back");
				  response.sendRedirect("/TestShop/start");
			  }
			 else
			 {
				 System.out.println("gbk "+sess.getAttribute("person")+" "+uri);
			 }
			 
			 /* if(uri.endsWith("welcome"))
				 {
					 return true;
					 
				 }
				 
				 else if((sess.getAttribute("person")==null&&(!uri.endsWith("display.html")&&uri.endsWith(".html"))))
				 {
					 //return true;
					 System.out.println("back");
					 response.sendRedirect("/Testp/start");
				 }*/
			/* if(uri.endsWith("display")||uri.contains("start"))
			 {System.out.println("bss");
				 return true;
			 }
		 else */
			/*	 
				if(sess.getAttribute("person")==null &&(uri.contains("welcome")||uri.contains("prod")))
				 {System.out.println("prw"); 
				 response.sendRedirect("/Testp/start");
				 }*/
				 
			 }
			  System.out.println("first");
		return super.preHandle(request, response, handler);
		//return false;
	}

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			ModelAndView modelAndView) throws Exception 
	{
		// TODO Auto-generated method stub
	super.postHandle(request, response, handler, modelAndView);
		System.out.println("after process");
		HttpSession sess=request.getSession();
		String uri = request.getRequestURI();
		//response.sendRedirect("/Testp/w2");
		//System.out.println(handler.getClass());
		//request.setAttribute("person", new Person());
		 // System.out.println("req "+request.getAttribute("person"));
		//System.out.println(" p "+request.getSession(false));
		//HttpSession sess=request.getSession();
		//System.out.println(sess.getAttribute("person"));
	//super.postHandle(request, response, handler, modelAndView);
		//
	/*	RedirectView redirectView = new RedirectView();
		redirectView.setUrl("/Testp/display.html");
		modelAndView= new ModelAndView();
		System.out.println(" sec "+modelAndView);
		if(sess.getAttribute("person")==null &&(uri.contains("wel")||uri.contains("prod")))
		 {System.out.println("prw"); 
		 System.out.println(request.getRequestURI());
			 response.sendRedirect("/Testp/start");
			
			 //modelAndView.setView(redirectView);
		// modelAndView= new ModelAndView(redirectView );
		 //super.postHandle(request, response, handler, modelAndView);
		 //modelAndView.setViewName("display.html");
		// System.out.println(" insec "+modelAndView);
		// super.postHandle(request, response, handler, modelAndView);
			 
		 }
		else
		{
			System.out.println(" in aft");
		}*/
		//super.postHandle(request, response, handler, modelAndView);
	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex)
			throws Exception {
		// TODO Auto-generated method stub
		super.afterCompletion(request, response, handler, ex);
		System.out.println("after completion");
		 // System.out.println("req "+request.getAttribute("person"));
		//HttpSession session=request.getSession(true)
		
	/*	HttpSession sess=request.getSession();
		String uri = request.getRequestURI();
		System.out.println(" thr ");
		if(sess.getAttribute("person")==null &&(uri.contains("wel")||uri.contains("prod")))
		 {System.out.println("pafpw"); 
		 System.out.println(request.getRequestURI());
			 response.sendRedirect("/Testp/start");
			
		 }
		else
		{
			
		}
		super.afterCompletion(request, response, handler, ex);*/
		//
		super.afterCompletion(request, response, handler, ex);
	}

}
