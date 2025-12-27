package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;

@Service
public class AttendanceLogService {
   @Autowired
   private AttendanceLogRepository  attendanceLogRepository;
   public AttendanceLog create(AttendanceLog attendanceLog)
   {
       return attendanceLogRepository.save(attendanceLog);
   }
   public List<AttendanceLog> getAll()
   {
      return attendanceLogRepository.findAll();
   }
   public AttendanceLog update(Long id,AttendanceLog a)
   {
      Optional<AttendanceLog> list=attendanceLogRepository.findById(id);
      if(list.isPresent())
      {
         a.setAttendanceId(id);
         attendanceLogRepository.save(a);
         return list.get();
      }
      else{
         return null;
      }
   }
   
}
