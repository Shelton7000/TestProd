package com.app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PERSON")
public class Person {

	@Id
	@Column(name="id")
	//@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	private String fname;
	
	private String lname;
	public Person()
	{
	 super();	
	}
	public Person(int id,String fname, String lname)
	{
		this.id=id;
		this.fname=fname;
		this.lname=lname;
	}


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFname() {
		return fname;
	}

	public void setLname(String name) {
		this.lname = name;
	}

	public String getLname() {
		return lname;
	}

	public void setFname(String name) {
		this.fname = name;
	}
	
	@Override
	public String toString(){
		return "id="+id+", name="+fname;
	}
}