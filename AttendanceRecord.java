package com.examly.springapp.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class AttendanceRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attendanceRecordId;

    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    @JoinColumn(name="empCode")
    private Employee empCode;

    private LocalDate date;
    private String status;

    public void setAttendanceId(Long attendanceRecordId)
    {
        this.attendanceRecordId=attendanceRecordId;
    }
    public Long getAttendanceId()
    {
        return attendanceRecordId;
    }
    public void setEmpCode(Employee empCode)
    {
        this.empCode=empCode;
    }
    public Employee getEmpCode()
    {
        return empCode;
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
    public AttendanceRecord()
    {

    }
    public AttendanceRecord(Long attendanceRecordId, Employee empCode, LocalDate date, String status) {
        this.attendanceRecordId = attendanceRecordId;
        this.empCode = empCode;
        this.date = date;
        this.status = status;
    }

    
    






}
