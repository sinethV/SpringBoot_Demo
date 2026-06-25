package com.postgres.demo.repository;

import com.postgres.demo.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
    // JpaRepository automatically gives us save(), findAll(), findById(), deleteById()
}