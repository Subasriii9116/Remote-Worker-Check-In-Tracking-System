package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;

@Service
public class AdminUserService {
    @Autowired
    private AdminUserRepository adminUserRepository;
    
    public AdminUser create(AdminUser adminUser)
    {
         return adminUserRepository.save(adminUser);
    }
    public List<AdminUser> getAll()
    {
        List<AdminUser> list =adminUserRepository.findAll();
        return list;
    }
    public AdminUser getById(Long id)
    {
         Optional<AdminUser> obj=adminUserRepository.findById(id);
         if(obj.isEmpty())
         {
            return null;
         }
         else
         {
            return obj.get();
         }
    }
    public AdminUser update(Long id,AdminUser adminUser)
    {
        Optional<AdminUser> list=adminUserRepository.findById(id);
        if(list.isPresent()){
            adminUser.setAdminUserId(id);
            adminUserRepository.save(adminUser);
            return list.get();
        }
        else{
            return null;
        }
    }
}
