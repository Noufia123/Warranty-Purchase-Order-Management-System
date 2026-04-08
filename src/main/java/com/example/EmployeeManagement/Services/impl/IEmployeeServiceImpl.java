package com.example.EmployeeManagement.Services.impl;

import java.util.List;
// import java.util.stream.Collectors;

// import org.apache.catalina.startup.ClassLoaderFactory.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.EmployeeManagement.Repository.EmployeeMasterRepository;
import com.example.EmployeeManagement.Services.IEmployeeService;

@Service
public class IEmployeeServiceImpl implements IEmployeeService {
    @Autowired
    private EmployeeMasterRepository repo;

    @Override
    public List<Object[]> getEmployeeNamesByDept(String deptName) {
    return repo.getEmployeeNamesByDept(deptName);
    }
}
