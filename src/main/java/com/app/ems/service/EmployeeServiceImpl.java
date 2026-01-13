package com.app.ems.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.app.ems.model.Employee;
import com.app.ems.repository.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    
	@Autowired
    private employerepo employeeRepository;
	
	
	// CORRECT VERSION
	@Override
	public List<Employee> getAllEmployees() {
	    return employeeRepository.findAll(); // This fetches data from MySQL
	}
	
	@Override
	public void saveEmployee(Employee employee) {
		// TODO Auto-generated method stub
		this.employeeRepository.save(employee);
	}

	@Override
	public Employee getEmployeeById(long id) {
	    Optional<Employee> optional = employeeRepository.findById(id);
	    Employee employee = null;
	    if (optional.isPresent()) {
	        employee = optional.get();
	    } else {
	        throw new RuntimeException(" Employee not found for id :: " + id);
	    }
	    return employee;
	}
	@Override
	public void deleteEmployeeById(long id) {
	    this.employeeRepository.deleteById(id);
	}
	
	@Override
	public List<Employee> searchByFirstName(String firstName) {
	    return employeeRepository.findByFirstNameContainingIgnoreCase(firstName);
	}
	@Override
	public Page<Employee> findPaginated(int pageNo, int pageSize, String sortField, String sortDirection) {
	    // This logic decides if we sort A-Z (Ascending) or Z-A (Descending)
	    Sort sort = sortDirection.equalsIgnoreCase(Sort.Direction.ASC.name()) ? 
	                Sort.by(sortField).ascending() : Sort.by(sortField).descending();
	    
	    // This creates the 'request' for the database
	    Pageable pageable = PageRequest.of(pageNo - 1, pageSize, sort);
	    
	    // This fetches the specific page AND sorts it
	    return this.employeeRepository.findAll(pageable);
	}
}
