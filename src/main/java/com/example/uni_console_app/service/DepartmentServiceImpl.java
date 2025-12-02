package com.example.uni_console_app.service;


import com.example.uni_console_app.domain.Degree;
import com.example.uni_console_app.domain.Department;
import com.example.uni_console_app.domain.Lector;
import com.example.uni_console_app.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;


@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;

    @Override
    public String getHeadOfDepartment(String name) {
        Optional<Department> departmentOptional = departmentRepository.findByName(name);

        if(departmentOptional.isEmpty()){
            throw new RuntimeException("Department not found" + name);
        }

        Department department = departmentOptional.get();
        Lector head = department.getHead();

        if (head == null) {
            return "Department " + name + " has no head assigned";
        }
        return "Head of " + name + " department is " + head.getName();
    }

    @Override
    public String getDepartmentStatistics(String name) {
        Optional<Department> departmentOptional = departmentRepository.findByName(name);

        if(departmentOptional.isEmpty()){
            throw new RuntimeException("Department not found" + name);
        }

        Department department = departmentOptional.get();
        Set<Lector> lectors = department.getLectors();

        long assistants = lectors.stream()
                .filter(l -> l.getDegree() == Degree.ASSISTANT)
                .count();

        long associateProfessors = lectors.stream()
                .filter(l -> l.getDegree() == Degree.ASSOCIATE_PROFESSOR)
                .count();

        long professors = lectors.stream()
                .filter(l -> l.getDegree() == Degree.PROFESSOR)
                .count();


        return "assistants - " + assistants + "\n" +
                "associate professors - " + associateProfessors + "\n" +
                "professors - " + professors;

    }


    @Override
    public double getAverageSalary(String name) {
        Optional<Department> departmentOptional = departmentRepository.findByName(name);

        if(departmentOptional.isEmpty()){
            throw new RuntimeException("Department not found" + name);
        }

        Department department = departmentOptional.get();
        Set<Lector> lectors = department.getLectors();

        return lectors.stream()
                .mapToDouble(Lector::getSalary)
                .average()
                .orElse(0.0);
    }


    @Override
    public long getEmployeeCount(String name){
        Optional<Department> departmentOptional = departmentRepository.findByName(name);

        if(departmentOptional.isEmpty()){
            throw new RuntimeException("Department not found" + name);
        }

        Department department = departmentOptional.get();
        Set<Lector> lectors = department.getLectors();
        return lectors.size();

    }


}
