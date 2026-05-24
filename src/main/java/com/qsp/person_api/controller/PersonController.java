package com.qsp.person_api.controller;

import com.qsp.person_api.entity.Person;
import com.qsp.person_api.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class PersonController {

    @Autowired
    PersonService personService;

    @PostMapping("/api/person")
    public Person savePerson(@RequestBody Person person){
        return personService.savePerson(person);
    }

    //findById
    @GetMapping("/api/person")
    public Person getPersonById(@RequestParam Integer rol){
        return personService.findById(rol);
    }

    @PutMapping("/api/person/email")
    public Person updateEmail(@RequestParam Integer rol, @RequestParam String newEmail){
        return personService.updateEmail(rol, newEmail);
    }

    //findByEmail
    @GetMapping("/api/person/getEmail")
    public Person getPersonByEmail(@RequestParam String email){
        return personService.findByEmail(email);
    }

    @GetMapping("/api/person/login")
    public Person login(@RequestParam String email , @RequestParam String password){
        return personService.loginPerson(email , password);
    }
}
