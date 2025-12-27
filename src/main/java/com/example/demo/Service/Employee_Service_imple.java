package com.example.demo.Service;

import com.example.demo.Model.Employee;
import com.example.demo.Repository.Employee_repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Employee_Service_imple implements Employee_Service{

    @Autowired
    private Employee_repo employee_repo;
    @Override
    public List<Employee> getAllEmployees()
    {
        return employee_repo.findAll();
    }

    @Override
    public void SaveEmployee(Employee employee){
        this.employee_repo.save(employee);
    }

    @Override
    public Employee getEmployeeById(Long id) {

        Optional<Employee> optional = employee_repo.findById(id);

        if (optional.isPresent()) {
            Employee employee = optional.get();
            return employee;
        } else {
            throw new RuntimeException("Employee id not found: " + id);
        }
    }
    public void deleteEmployeeById(Long id){
        employee_repo.deleteById(id);
    }

}
