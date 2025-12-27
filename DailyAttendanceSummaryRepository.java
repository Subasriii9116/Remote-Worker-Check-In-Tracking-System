package com.examly.springapp.repository;

import java.time.LocalDate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.DailyAttendanceSummary;

@Repository
public interface DailyAttendanceSummaryRepository extends JpaRepository<DailyAttendanceSummary,Long> {
      @Query("SELECT d FROM DailyAttendanceSummary d WHERE d.employee.empCode=:empCode AND d.date BETWEEN :startDate AND :endDate")
      Page<DailyAttendanceSummary> findByQuery(@Param("empCode") String empCode,
      @Param("startDate") LocalDate startDate,@Param("endDate") LocalDate endDate,Pageable pg);
} 
