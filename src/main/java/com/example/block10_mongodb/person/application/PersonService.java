package com.example.block10_mongodb.person.application;

import com.example.block10_mongodb.person.infrastructure.dto.in.PersonInputDto;
import com.example.block10_mongodb.person.infrastructure.dto.out.PersonOutputDto;

import java.util.List;

public interface PersonService {
    public PersonOutputDto createPerson(PersonInputDto personInputDto);
    public PersonOutputDto findPersonById(String id);
    public List<PersonOutputDto> findPersonByName(String name, int pageNumber, int pageSize);
    public List<PersonOutputDto> findAllPersons(int pageNumber, int pageSize);
    public void deletePersonById(String id);
}
