package com.app.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class PurchaseServiceImpl implements PurchaseService{
	@Autowired
	//public PersonDAO personDAO;
	public PurchaseRepository purchaseRepo;
	@Autowired
	private PersonService personService;
	@Override
	public void save(Purchase p) {
		// TODO Auto-generated method stub
		purchaseRepo.save(p);
	}

	@Override
	public Purchase get(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		
	}

	

	@Override
	public boolean exist(Purchase pur) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<Purchase> listAll(int id) 
	{
		// TODO Auto-generated method stub
		//System.out.println("prc "+purchaseRepo.findByItemID(3).get(0).getPurchaseId());
	  return purchaseRepo.findByCustomerID(id);
		// personService.exist(null);
	  //return purchaseRepo.findAll();
		// return null;
	}

	@Override
	public List<Purchase> listAll() 
	{
		// TODO Auto-generated method stub
		return null;
	}

}
