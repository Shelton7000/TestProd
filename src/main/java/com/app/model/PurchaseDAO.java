package com.app.model;

public interface PurchaseDAO
{
	public void addPurchase(Purchase p);
	//public void updateProduct(Product p);
	//public Product listProduct();
	public Purchase getProductById(int id);
	public void removeProduct(int id);

}
