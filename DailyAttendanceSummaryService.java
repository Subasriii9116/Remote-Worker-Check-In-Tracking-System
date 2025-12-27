package com.examly.springapp.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;

@Service

public class DailyAttendanceSummaryService {
    @Autowired
    private DailyAttendanceSummaryRepository dailyAttendanceSummaryRepository;

    public DailyAttendanceSummary create(DailyAttendanceSummary dailyAttendanceSummary )
    {
        return dailyAttendanceSummaryRepository.save(dailyAttendanceSummary);
    }
    public Page<DailyAttendanceSummary>getPage(int page,int size)
    {
        Pageable pg=PageRequest.of(page,size);
        return dailyAttendanceSummaryRepository.findAll(pg);
    }
    public Page<DailyAttendanceSummary> getPageByQuery(String empCode,LocalDate startDate,LocalDate endDate, int page,int size)
    {
        Pageable pg=PageRequest.of(page,size);
        //return dailyAttendanceSummaryRepository.findAll(pg);
        return dailyAttendanceSummaryRepository.findByQuery(empCode,startDate,endDate,pg);
        
    }

   
    
    
}
