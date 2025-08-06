package com.app.model;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

//@Repository
//@Transactional
public class PersonDAOImpl implements PersonDAO {
	
	//private static final Logger logger = LoggerFactory.getLogger(PersonDAOImpl.class);
   //@Autowired
   public SessionFactory sessionFactory;
	
	/*public void setSessionFactory(SessionFactory sf){
		this.sessionFactory = sf;
	}*/

	@Override
	public void addPerson(Person p)
	{
		Session session = this.sessionFactory.getCurrentSession();
		session.persist(p);
		
	}

	@Override
	public void updatePerson(Person p)
	{
		System.out.println("fff "+sessionFactory);
	    Session session = this.sessionFactory.getCurrentSession();
		session.update(p);
		
	}

	@SuppressWarnings("unchecked")
/*	@Override
	public List<Person> listPersons() {
		Session session = this.sessionFactory.getCurrentSession();
		List<Person> personsList = session.createQuery("from Person").list();

		return personsList;
	}*/
	@Override
	public Person listPerson() {
	//System.out.println(" ssd "+sessionFactory);
		Session session = this.sessionFactory.getCurrentSession();
		
		Person person= (Person)session.byId(Person.class).getReference(new Integer(1));
		//Person person = session.byId(entityName);

		return person;
	}

	@Override
	public Person getPersonById(int id) 
	{
		//System.out.println(" ssd "+sessionFactory.getCurrentSession());
		Session session = /*sessionFactory.openSession();*/this.sessionFactory.getCurrentSession();		
		
		//System.out.println(" sss "+session.l);
	Person p = (Person) session.load(Person.class, new Integer(id));
		//sessionFactory.close();
		//session.close();
		return p;
	}

	@Override
	public void removePerson(int id) {
		Session session = this.sessionFactory.getCurrentSession();
		Person p = (Person) session.load(Person.class, new Integer(id));
		if(null != p){
			session.delete(p);
		}
		
	}

}