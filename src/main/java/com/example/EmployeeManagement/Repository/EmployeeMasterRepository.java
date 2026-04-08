package com.example.EmployeeManagement.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.EmployeeManagement.Models.EmployeeMaster;

public interface EmployeeMasterRepository extends  JpaRepository<EmployeeMaster,Integer>{
    @Query(value  = "SELECT e.name, d.dept_name " +
                   "FROM employees e " +
                   "JOIN dept_emp_map dm ON e.id = dm.id " +
                   "JOIN department d ON d.did = dm.did " +
                   "WHERE d.dept_name = :deptName",
           nativeQuery = true)


List<Object[]> getEmployeeNamesByDept(@Param("deptName")String deptName);
}
