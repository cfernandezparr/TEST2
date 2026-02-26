package com.example.block10_mongodb.person.infrastructure.dto.in;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PersonInputDto {
    @NotBlank(message = "firstName cant be blank")
    String firstName;

    String lastName;

    @NotBlank(message = "email cant be blank")
    String email;
}
