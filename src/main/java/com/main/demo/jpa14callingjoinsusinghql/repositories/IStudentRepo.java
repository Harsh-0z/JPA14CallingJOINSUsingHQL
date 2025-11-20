package com.main.demo.jpa14callingjoinsusinghql.repositories;

import com.main.demo.jpa14callingjoinsusinghql.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {

}
