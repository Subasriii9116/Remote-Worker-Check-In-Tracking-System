package com.examly.springapp.controller;

import java.util.List;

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

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.service.AttendanceLogService;

@RestController
@RequestMapping
public class AttendanceLogController {
  @Autowired
  private AttendanceLogService attendanceLogService;
  @PostMapping("/attendancelogs")
  public ResponseEntity<AttendanceLog> create(@RequestBody AttendanceLog attendanceLog)
  {
     AttendanceLog obj=attendanceLogService.create(attendanceLog);
     return new ResponseEntity<>(obj,HttpStatus.CREATED);
  }
  @GetMapping("/attendancelogs")
  public ResponseEntity<List<AttendanceLog>> getAll()
  {
     List<AttendanceLog> list=attendanceLogService.getAll();
     return new ResponseEntity<>(list,HttpStatus.OK);
  }
  
  @PutMapping("/attendancelogs/{id}")
  public ResponseEntity<AttendanceLog> update(@PathVariable Long id,@RequestBody AttendanceLog a)
  {
     a=attendanceLogService.update(id,a);
     if(a==null)
     {
        return new ResponseEntity<>(HttpStatus.OK);
     }
     else{
        return new ResponseEntity<>(a,HttpStatus.OK);
     }
     
  }
}
