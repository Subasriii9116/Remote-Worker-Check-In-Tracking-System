package com.examly.springapp.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;

import java.time.LocalDate;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;


@Entity
public class DailyAttendanceSummary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long summaryId;

     @ManyToOne(fetch = FetchType.EAGER)
     @JoinColumn(name="employee_id")
    private Employee employee;

    @Column(nullable=false)
    private LocalDate date=LocalDate.of(2025, 11, 9);
    private String status;

    public void setId(Long summaryId)
    {
        this.summaryId=summaryId;
    }
    public Long getId()
    {
        return summaryId;
    }
    public void setEmpCode(Employee employee)
    {
        this.employee=employee;
    }
    public Employee getEmpCode()
    {
        return employee;
    }
    public void setDate(LocalDate date)
    {
        this.date=date;
    }
    public LocalDate getDate()
    {
        return date;
    }
    public void setStatus(String status)
    {
        this.status=status;
    }
    public String getStatus()
    {
        return status;
    }
    public DailyAttendanceSummary()
    {

    }
    public DailyAttendanceSummary(Long summaryId, Employee employee, LocalDate date, String status) {
        this.summaryId = summaryId;
        this.employee = employee;
        this.date = date;
        this.status = status;
    }

}
