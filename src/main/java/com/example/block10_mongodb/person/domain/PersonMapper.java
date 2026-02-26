package com.example.block10_mongodb.person.domain;

import com.example.block10_mongodb.person.infrastructure.dto.in.PersonInputDto;
import com.example.block10_mongodb.person.infrastructure.dto.out.PersonOutputDto;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface PersonMapper {
    PersonOutputDto personToPersonDto(Person person);
    Person personDtoToPerson(PersonInputDto personDto);
}
