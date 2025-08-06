package com.app.model;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
//@Transactional

public class PersonServiceImpl implements PersonService 
{
	@Autowired
	//public PersonDAO personDAO;
	public PersonRepository personRepo;

	/*public void setPersonDAO(PersonDAO personDAO) {
		this.personDAO = personDAO;
	}*/

	//@Override
	//@Transactional
	/*public void addPerson(Person p) {
		this.personDAO.addPerson(p);
	}*/
    @Override
	public void save(Person p)
	{System.out.println(p.getId()+" iff");
		personRepo.save(p);
	}

	@Override
	//@Transactional
	public List<Person> listAll()
	{
		return (List<Person>) personRepo.findAll();
	}

	@Override
	//@Transactional
	public Person get(int id) 
	{
	 //personRepo.
	//	System.out.println("kkk "+personRepo.findById(id).get());
	    System.out.println("ppp");
		/*if(personRepo.findById(id)==null)
		{	 
			 System.out.println("nn");
			return null;
		
		}*/
		return personRepo.findById(id).get();
		//return null;
	}

	@Override
	@Transactional
	public void delete(int id) 
	{
		this.personRepo.deleteById(id);
	}

	@Override
	public boolean exist(Person per) 
	{
		// TODO Auto-generated method stub
		//System.out.println( "cast "+personRepo.exists((Example<Person>) per));
		//return personRepo.exists((Example<Person>) per);
		List<Person> lp=personRepo.findByIdAndFnameAndLname(per.getId(), per.getFname(), per.getLname());
		System.out.println (" find "+personRepo.findByIdAndFnameAndLname(per.getId(), per.getFname(), per.getLname()));
		if(lp.size()>0)
			return true;
		return false;
		
		
		//personRepo.exists(example);
		//return personRepo.findById(id);
	}

/*	@Override
	public <Person> boolean exist(Person per) {
		// TODO Auto-generated method stub
		//return personRepo.existsById(id);
		return personRepo.exists((Example<Person>) per);
		//return personRepo.exists(per);
	}*/
}
