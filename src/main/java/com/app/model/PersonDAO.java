package com.app.model;

import java.util.List;

public interface PersonDAO {

	public void addPerson(Person p);
	public void updatePerson(Person p);
	public Person listPerson();
	public Person getPersonById(int id);
	public void removePerson(int id);
}
