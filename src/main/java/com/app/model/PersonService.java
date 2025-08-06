package com.app.model;

import java.util.List;
import java.util.Optional;

public interface PersonService {


	public void save(Person p);

	public Person get(int id);
	void delete(int id);
	List<Person> listAll();
	//public boolean exist(Person per);

	public boolean exist(Person  per);

	//boolean exist(Person per);
}
