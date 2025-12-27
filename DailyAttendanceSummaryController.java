package com.examly.springapp.controller;


import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.service.DailyAttendanceSummaryService;

@RestController
@RequestMapping
public class DailyAttendanceSummaryController {
    @Autowired
    private DailyAttendanceSummaryService  dailyAttendanceSummaryService ;
 
   @PostMapping("/daily-summary/create")
    public ResponseEntity<DailyAttendanceSummary> create(@RequestBody DailyAttendanceSummary dailyAttendanceSummary )
    {
        try{
            DailyAttendanceSummary ob=dailyAttendanceSummaryService.create(dailyAttendanceSummary );
            return new ResponseEntity<>(ob,HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("daily-summary/employee/{employeeId}")
    public ResponseEntity<Page<DailyAttendanceSummary>>getByEmployeeId(@PathVariable int employeeId,@RequestParam int page,@RequestParam int size)
    {
        Page<DailyAttendanceSummary>obj=dailyAttendanceSummaryService.getPage(page, size);
        return new ResponseEntity<>(obj,HttpStatus.OK);
    }
    @GetMapping("daily-summary/employee/code/{empCode}")
    public ResponseEntity<Page<DailyAttendanceSummary>>getByEmployeeId(@PathVariable String empCode,@RequestParam LocalDate startDate,@RequestParam LocalDate endDate,@RequestParam int page,@RequestParam int size)
    {
        System.out.println(empCode+" "+startDate+" "+endDate+" "+page+" "+size);
        Page<DailyAttendanceSummary>obj=dailyAttendanceSummaryService.getPageByQuery(empCode,startDate,endDate,page,size);
        
        return new ResponseEntity<>(obj,HttpStatus.OK);
    }

    

   

  
}

