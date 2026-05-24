package com.qsp.person_api.service;

import com.qsp.person_api.entity.Person;
import com.qsp.person_api.exception.PersonNotFoundException;
import com.qsp.person_api.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PersonService {
    @Autowired
    PersonRepository personRepository;

    public Person savePerson(Person person){

        return personRepository.save(person);
    }

    public Person findById(Integer rol){
        Optional<Person> op = personRepository.findById(rol);

        return op.orElseThrow(()-> new RuntimeException("Person not found"));
    }

    public Person updateEmail(Integer rol, String newEmail) {
        Optional<Person> op = personRepository.findById(rol);

        if(op.isPresent()){
            Person per = op.get();
            per.setEmail(newEmail);
            return personRepository.save(per);
        }
        return null;
    }

    public Person findByEmail(String email){
        Optional<Person> op = personRepository.findByEmail(email);

        Person p = op.orElseThrow(()-> new RuntimeException("Email does not exist"));

        return p;
    }

//    public Person loginPerson(String email, String password) {
//        Optional<Person> op = personRepository.findByEmail(email);
//
//        if(op.isPresent()){
//            Person p = op.get();
//            if(p.getPassword().equals(password)){
//                return p;
//            } else {
//                throw new RuntimeException("Incorrect password");
//            }
//        } else {
//            throw new RuntimeException("Email does not exist");
//        }
//    }

    public Person loginPerson(String email, String password) {
        Person p = personRepository.findByEmail(email).orElseThrow(() -> new PersonNotFoundException("email not found"));
        if (!p.getPassword().equals(password)) {
            throw new PersonNotFoundException("Password not found");
        }
        return p;
    }
}
