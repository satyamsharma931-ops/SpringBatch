package com.codesnippet.SpringBatchDemo.Repository;

import com.codesnippet.SpringBatchDemo.Entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepository extends JpaRepository<Person,Long> {

}
