package com.app.model;

import java.util.UUID;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
@Entity
@Table(name="PURCHASE")
public class Purchase 
{
	//@Id
	//@Column(name="ItemID")
	//@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int ItemId;
	private int CustomerId;
	//@Column(name="PID")
	@Id
	@Column(name="PurchaseId")
	@GeneratedValue(strategy=GenerationType.AUTO, generator="seq")
	@GenericGenerator(name = "seq", strategy="increment")
	//@GeneratedValue(strategy= GenerationType.AUTO,generator="native")
	//@GenericGenerator(name = "native",strategy = "native")
	//@GeneratedValue
	
	private int PurchaseId;
	
	
	public Purchase()
	{
	 super();	
	}
	public Purchase(int ItemId,int CustomerId, int PurchaseId)
	{
		this.ItemId=ItemId;
		this.CustomerId=CustomerId;
		this.PurchaseId= PurchaseId;
	}
    
	
	public int getItemId() {
		return ItemId;
	}

	public void setItemId(int ItemId) {
		this.ItemId = ItemId;
	}
	
	public int getCustomerId() {
		return CustomerId;
	}

	public void setCustomerId(int CustomerId) {
		this.CustomerId = CustomerId;
	}
	
	
	
	public int getPurchaseId() {
		return PurchaseId;
	}

	public void setPurchaseId(int PurchaseId) {
		this.PurchaseId = PurchaseId;
	}
}
