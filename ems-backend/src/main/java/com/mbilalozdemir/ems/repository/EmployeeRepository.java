package com.mbilalozdemir.ems.repository;

import com.mbilalozdemir.ems.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long>
{

}
