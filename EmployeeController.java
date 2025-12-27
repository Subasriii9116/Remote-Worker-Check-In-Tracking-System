package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Employee;
import com.examly.springapp.service.EmployeeService;

@RestController
@RequestMapping
public class EmployeeController {
  @Autowired
  private EmployeeService employeeService;
  @PostMapping("/employees")
  public ResponseEntity<Employee>create(@RequestBody Employee employee)
  {
      
      Employee obj=employeeService.create(employee);
      return new ResponseEntity<>(obj,HttpStatus.OK);
  }
  @GetMapping("/employees/{id}")
  public ResponseEntity<Employee> getById(@PathVariable Long id)
  {
     Employee obj=employeeService.getById(id);
     if(obj==null)
     {
       return new ResponseEntity<>(HttpStatus.NOT_FOUND);
     }
     else{
      return new ResponseEntity<>(obj,HttpStatus.OK);
     }

  }
  @GetMapping("/employees")
  public ResponseEntity<List<Employee>> getAll()
  {
     List<Employee> obj=employeeService.getAll();
     return new ResponseEntity<>(obj,HttpStatus.OK);
  }
  @PutMapping("/employees/{id}")
  public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Employee employee)
  {
     Employee emp=employeeService.update(id,employee);
     if(emp==null)
     {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
     }
     else{
       return new ResponseEntity<>(emp,HttpStatus.OK);
     }

  }
  
  


}
