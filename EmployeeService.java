package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.EmployeeRepository;

@Service
public class EmployeeService {
    @Autowired
    private  EmployeeRepository employeeRepository;
    public Employee create(Employee employee)
    {
        return employeeRepository.save(employee);
    }
    public Employee getById(Long employeeId)
    {
        Optional<Employee> list=employeeRepository.findById(employeeId);
        if(list.isPresent())
        {
          return list.get();   
        }
        else 
        {
            return null;
        }
    }
    public List<Employee> getAll(){
        List<Employee> list=employeeRepository.findAll();
        return list;
    }
    public Employee update(Long id,Employee employee)
    {
        Optional<Employee> list=employeeRepository.findById(id);
        if(list.isPresent())
        {
          employee.setEmployeeId(id);
          employeeRepository.save(employee);
          return list.get();
            
        }
        else{
            return null;
        }
        

    }
    


    
}
