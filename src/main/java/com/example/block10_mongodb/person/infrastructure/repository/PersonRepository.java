package com.example.block10_mongodb.person.infrastructure.repository;

import com.example.block10_mongodb.person.domain.Person;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.util.List;

@Repository
public interface PersonRepository extends MongoRepository<Person,String> {
    public List<Person> findByFirstName(String firstName, PageRequest pageRequest);
}
