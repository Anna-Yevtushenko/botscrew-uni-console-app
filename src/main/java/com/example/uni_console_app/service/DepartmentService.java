package com.example.uni_console_app.service;

public interface DepartmentService {

    String getHeadOfDepartment(String name);
    String getDepartmentStatistics(String name);
    double getAverageSalary(String name);
    long getEmployeeCount(String name);

}