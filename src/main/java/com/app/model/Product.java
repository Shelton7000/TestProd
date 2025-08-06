package com.app.model;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

@Entity
@Table(name="PRODUCT")
public class Product
{
	@Id
	@Column(name="prodId")
	 private int  prodId;
	   

	    /*@Lob
	    @Basic(fetch = FetchType.LAZY)
	    @Column(name="picImg")
	     private byte[] img;*/
	private int  price;
	    private int  quantity;
	    private String  name;
	    private String  link;
		public Product(int prodId,  int quantity, int price, String name,String link) {
			super();
			this.prodId = prodId;
		
			this.quantity = quantity;
			this.name=name;
			this.link=link;
			this.price=price;
		}
	    
	    
		public int getPrice() {
			return price;
		}


		public void setPrice(int price) {
			this.price = price;
		}


		public Product() 
		{
		}


		public int getProdId() {
			return prodId;
		}


		public void setProdId(int prodId) {
			this.prodId = prodId;
		}


		

		

		public int getQuantity() {
			return quantity;
		}


		public String getName() {
			return name;
		}


		public void setName(String name) {
			this.name = name;
		}


		public String getLink() {
			return link;
		}


		public void setLink(String link) {
			this.link = link;
		}


		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}
	    
	    
    
}
