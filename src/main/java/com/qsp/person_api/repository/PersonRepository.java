package com.qsp.person_api.repository;

import com.qsp.person_api.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Integer> {

    //    @Query("select p from Person p where p.email = ?1")
    Optional<Person> findByEmail(String email);
}
