package com.example.block10_mongodb.person.application;

import com.example.block10_mongodb.person.domain.Person;
import com.example.block10_mongodb.person.domain.PersonMapper;
import com.example.block10_mongodb.person.infrastructure.dto.in.PersonInputDto;
import com.example.block10_mongodb.person.infrastructure.dto.out.PersonOutputDto;
import com.example.block10_mongodb.person.infrastructure.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService{
    @Autowired
    PersonMapper personMapper;

    @Autowired
    PersonRepository personRepository;

    @Override
    public PersonOutputDto createPerson(PersonInputDto personInputDto) {
        Person person = personMapper.personDtoToPerson(personInputDto);
        Person savedPerson = personRepository.save(person);
        return personMapper.personToPersonDto(savedPerson);
    }

    @Override
    public PersonOutputDto findPersonById(String id) {
        Person person = personRepository.findById(id).orElseThrow(()-> new RuntimeException("Person not found with id " + id));
        return personMapper.personToPersonDto(person);
    }

    @Override
    public List<PersonOutputDto> findPersonByName(String name, int pageNumber, int pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNumber-1, pageSize);
        List<Person> persons = personRepository.findByFirstName(name, pageRequest);
        List<PersonOutputDto> personsDto = persons.stream()
                .map(p -> personMapper.personToPersonDto(p))
                .toList();
        return personsDto;
    }

    @Override
    public List<PersonOutputDto> findAllPersons(int pageNumber, int pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNumber-1, pageSize);
        List<Person> persons = personRepository.findAll(pageRequest).getContent();
        List<PersonOutputDto> personsDto = persons.stream()
                .map(p -> personMapper.personToPersonDto(p))
                .toList();
        return personsDto;
    }

    @Override
    public void deletePersonById(String id) {
        Person person = personRepository.findById(id).orElseThrow(()-> new RuntimeException("Person not found with id " + id));
        personRepository.delete(person);
    }
}
