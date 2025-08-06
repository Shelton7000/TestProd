package com.app.model;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer>
{
	
	List<Product> findDistinctProductByName(String name);
	           Product findByProdId(int id);

}
