package com.example.block10_mongodb.person.infrastructure.controller;

import com.example.block10_mongodb.person.application.PersonService;
import com.example.block10_mongodb.person.domain.Person;
import com.example.block10_mongodb.person.infrastructure.dto.in.PersonInputDto;
import com.example.block10_mongodb.person.infrastructure.dto.out.PersonOutputDto;
import com.example.block10_mongodb.person.infrastructure.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/persons")
@RequiredArgsConstructor
public class PersonController {

    @Autowired
    private final PersonService personService;

    @PostMapping
    public ResponseEntity<PersonOutputDto> createPerson(@RequestBody PersonInputDto personInputDto) {
        return ResponseEntity.created(URI.create("/persons")).body(personService.createPerson(personInputDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonOutputDto> getPersonById(@PathVariable String id) {
        return ResponseEntity.ok().body(personService.findPersonById(id));
    }

    @GetMapping
    public ResponseEntity<List<PersonOutputDto>> findAllPersons(
            @RequestParam(defaultValue = "1", required = false) int pageNumber,
            @RequestParam(defaultValue = "10", required = false) int pageSize
    ) {
        return ResponseEntity.ok().body(personService.findAllPersons(pageNumber, pageSize));
    }

    @GetMapping("/name")
    public ResponseEntity<List<PersonOutputDto>> getPersonByName(@RequestParam String name,
                                                @RequestParam(defaultValue = "1", required = false) int pageNumber,
                                                @RequestParam(defaultValue = "10", required = false) int pageSize
        ) {
        return ResponseEntity.ok().body(personService.findPersonByName(name, pageNumber, pageSize));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePersonById(@PathVariable String id) {
        personService.deletePersonById(id);
        return ResponseEntity.ok().body("Deleted person with id " + id);
    }

}
