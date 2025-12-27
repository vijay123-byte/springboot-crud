package com.example.demo.Service;

import com.example.demo.Model.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface Employee_Service {

    List<Employee> getAllEmployees();

    void SaveEmployee(Employee employee);

    Employee getEmployeeById(Long id);
    void deleteEmployeeById(Long id);

}
