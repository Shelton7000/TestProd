package com.app.model;

import java.util.List;

public interface PurchaseService {

	public void save(Purchase p);

	public Purchase get(int id);
	void delete(int id);
	List<Purchase> listAll();
	//public boolean exist(Person per);

	public boolean exist(Purchase  pur);

	List<Purchase> listAll(int id);

}
