package com.app.model;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person,Integer>
{
  List<Person> findByIdAndFnameAndLname(int id,  String fname, String lname);
}
