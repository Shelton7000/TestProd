package com.app.model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class ProductDAOImpl implements ProductDAO{
	   public SessionFactory sessionFactory;
	@Override
	public void addProduct(Product p) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateProduct(Product p) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Product listProduct() {
		// TODO Auto-generated method stub
Session session = this.sessionFactory.getCurrentSession();
		
		Product prod= (Product)session.byId(Product.class).getReference(new Integer(1));
		//Person person = session.byId(entityName);

		return prod;
	}

	@Override
	public Product getProductById(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void removeProduct(int id) {
		// TODO Auto-generated method stub
		
	}

}
