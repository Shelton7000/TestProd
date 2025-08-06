package com.app.model;

public interface ProductDAO 
{
	public void addProduct(Product p);
	public void updateProduct(Product p);
	public Product listProduct();
	public Product getProductById(int id);
	public void removeProduct(int id);
}
