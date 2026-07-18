package com.itccloud.finalExam.mapper;

import com.itccloud.finalExam.model.Employee;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface EmployeeMapper {
    List<Employee> getAllEmployees();
    Employee getEmployeeById(Integer employee_id);
    void insertEmployee(Employee employee);
    void updateEmployee(Employee employee);
    void deleteEmployee(Integer employee_id);
}