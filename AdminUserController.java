package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;

@RestController
@RequestMapping
public class AdminUserController {
    @Autowired
    private AdminUserService adminUserService;
    @PostMapping("/admin/create")
    public ResponseEntity<AdminUser> create(@RequestBody AdminUser adminuser)
    {
        adminuser=adminUserService.create(adminuser);
        return new ResponseEntity<>(adminuser,HttpStatus.OK);
    }
   @GetMapping("/admin")
   public ResponseEntity<List<AdminUser>> getAll()
   {
       List<AdminUser> list=adminUserService.getAll();
       return new ResponseEntity<>(list,HttpStatus.OK);
       
   }
   
   @GetMapping("/admin/{id}")
   public ResponseEntity<?> getById(@PathVariable Long id)
   {
      AdminUser list=adminUserService.getById(id);
      return new ResponseEntity<>(list,HttpStatus.OK);
      
   }
   @PutMapping("/admin/{id}")
   public ResponseEntity<?> update(@PathVariable Long id,@RequestBody AdminUser a)
   {
       AdminUser list=adminUserService.update(id, a);
       return new ResponseEntity<>(list,HttpStatus.OK);
   }
}
