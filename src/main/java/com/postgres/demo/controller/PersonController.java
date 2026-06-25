package com.postgres.demo.controller;

import com.postgres.demo.model.Person;
import com.postgres.demo.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;

@RestController
@RequestMapping("/api/persons")
public class PersonController {

    @Autowired
    private PersonRepository personRepository;

    // 1. CREATE (Post)
    // CREATE Multiple Persons at once
    // Update your create endpoint
    @PostMapping
    public Person createPerson(@Valid @RequestBody Person person) {
        return personRepository.save(person);
    }

    // Update your bulk endpoint
    @PostMapping("/bulk")
    public List<Person> createMultiplePersons(@Valid @RequestBody List<Person> persons) {
        return personRepository.saveAll(persons);
    }

    // 2. READ ALL (Get)
    @GetMapping
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    // 3. READ ONE BY ID (Get)
    @GetMapping("/{id}")
    public ResponseEntity<Person> getPersonById(@PathVariable Long id) {
        return personRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. UPDATE (Put)
    @PutMapping("/{id}")
    public ResponseEntity<Person> updatePerson(@PathVariable Long id, @RequestBody Person personDetails) {
        return personRepository.findById(id)
                .map(existingPerson -> {
                    existingPerson.setName(personDetails.getName());
                    existingPerson.setEmail(personDetails.getEmail());
                    Person updatedPerson = personRepository.save(existingPerson);
                    return ResponseEntity.ok(updatedPerson);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. DELETE (Delete)

}