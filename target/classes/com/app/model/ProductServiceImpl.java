package com.app.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class ProductServiceImpl implements ProductService 
{
	@Autowired
	//public PersonDAO personDAO;
	public ProductRepository productRepo;

	/*public void setPersonDAO(PersonDAO personDAO) {
		this.personDAO = personDAO;
	}*/

	//@Override
	//@Transactional
	/*public void addPerson(Person p) {
		this.personDAO.addPerson(p);
	}*/
    @Override
	public void save(Product p)
	{//System.out.println(p.getId()+" iff");
		productRepo.save(p);
	}
    @Override
   	public List<String> getUrl(List<Integer> lt)
   	{
    	 ArrayList<String> ulist=new ArrayList<String>();
    	 
    	 for(int i=0; i<lt.size();i++)
    	 {
    		 ulist.add(productRepo.findByProdId(lt.get(i)).getLink());
    	 }
    	 return ulist;
   	}

	@Override
	//@Transactional
	public List<Product> listAll()
	{
		return (List<Product>) productRepo.findAll();
	}

	@Override
	//@Transactional
	public Product get(int id) 
	{
	    
		//personRepo.
		
		
		System.out.println("kkk ");
		
		
		return productRepo.findById(id).get();
		//return productRepo.findDistinctProductByName("soccer ball");
	}


	@Override
	public List<Product> list(String name) {
		// TODO Auto-generated method stub
		return productRepo.findDistinctProductByName(name);
	}

	@Override
	@Transactional
	public void delete(int id) 
	{
		this.productRepo.deleteById(id);
	}
}
