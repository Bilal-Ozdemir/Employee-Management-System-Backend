package com.mbilalozdemir.ems.mapper;

import com.mbilalozdemir.ems.dto.EmployeeDto;
import com.mbilalozdemir.ems.entity.Employee;

// Mapper - Acts as a bridge between the Employee entity and EmployeeDto.
// mapToEmployeeDto: Converts the Entity from the database into a DTO (to send to the frontend).
// mapToEmployee: Converts the DTO from the frontend into an Entity (to save to the database).

public class EmployeeMapper
{
    public static EmployeeDto mapToEmployeeDto (Employee employee) {

        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );


    }

    public static Employee mapToEmployee(EmployeeDto employeeDto) {
        return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }
}
