package com.app.model;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import org.springframework.context.annotation.Bean;

import com.fasterxml.jackson.annotation.JsonGetter;

@XmlRootElement(name = "pizza")
public class Pizza{
	
	private String name;
	
	private String flavor;
	
	private List<String> toppings = new ArrayList<String>();
	public Class className;
	public Pizza()
	{
		
	}
	
	public Pizza(String name){
		this.name = name;
		this.flavor = "spicy";
		this.toppings.add("Cheese");
		this.toppings.add("bakon");
		this.className=Pizza.class;
	}
	//@XmlElement
	public void setClassName()
	{
		this.className=Pizza.class;
	}
	public Class getClassName()
	{
		return this.className;
		
	}
	@XmlElement
	public void setName(String name) {
		this.name = name;
	}
	//@JsonGetter("name")
	public String getName() {
		return name;
	}

	@XmlElement
	public void setFlavor(String flavor) {
		this.flavor = flavor;
	}
	//@JsonGetter("flavor")
	public String getFlavor() {
		return flavor;
	}

	public List<String> getToppings() {
		return toppings;
	}
	
	@XmlElement
	public void setToppings(List<String> toppings) {
		this.toppings = toppings;
	}
	
}
