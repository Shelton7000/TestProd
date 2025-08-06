package com.app.model;

import java.util.List;

public interface ProductService {
	public void save(Product p);

	public Product get(int id);
	void delete(int id);
	List<Product> listAll();
	List<Product> list(String name);

	List<String> getUrl(List<Integer> lt);
	
}
