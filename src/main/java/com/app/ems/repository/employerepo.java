package com.app.ems.repository;

import com.app.ems.model.*;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface employerepo extends JpaRepository<Employee, Long> {
     
	List<Employee> findByFirstNameContainingIgnoreCase(String firstName);
}
