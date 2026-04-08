package com.mbilalozdemir.ems.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// DTO (Data Transfer Object) - A simple object used to transfer data to the outside world (frontend).
// Only contains the fields that need to be exposed, hiding sensitive or unnecessary database fields.


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto
{
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}
