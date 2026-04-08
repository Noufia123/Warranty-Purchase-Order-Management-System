package com.example.EmployeeManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.EmployeeManagement.Models.EmployeeMaster;
import com.example.EmployeeManagement.Services.IEmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeManagementController {
    
    @Autowired
    private IEmployeeService service;

    @GetMapping("/dept_emp_map/{dept_name}")
    public List<Object[]> getByDeptName(@PathVariable("dept_name") String deptName){
        return service.getEmployeeNamesByDept(deptName);
        }

    @PostMapping("/employee")
public String addEmployee(@RequestBody EmployeeMaster employee){
    service.saveEmployee(employee);
    return "Employee added successfully";
}

}
