package com.app.ems.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.app.ems.model.*;

public interface EmployeeService {
	List<Employee> getAllEmployees();
    void saveEmployee(Employee employee);
    Employee getEmployeeById(long id);
    void deleteEmployeeById(long id);
    
    List<Employee> searchByFirstName(String firstName);
    
    Page<Employee> findPaginated(int pageNo, int pageSize, String sortField, String sortDirection);
    
}
