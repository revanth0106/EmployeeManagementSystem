package com.example.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.model.Employee;
import com.example.repository.EmployeeRepository;
import com.example.service.EmployeeService;
import com.example.exception.ResourceNotFoundException;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	private EmployeeRepository employeeRepository;
	
	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}

	@Override
	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

	@Override
	public List<Employee> getAllEmployees() {
	
		return employeeRepository.findAll();
	}

	@Override
	public Employee getEmployeeById(long id) {
		Optional<Employee> employee=employeeRepository.findById(id);
		/*if(employee.isPresent()) {
			return employee.get();
		}
		else {
		return new ResourceNotFoundException("Employee","Id",id);
		}*/
		return employeeRepository.findById(id).orElseThrow(() ->
	                    new ResourceNotFoundException("Employee", "Id", id));
	}
	@Override
	public Employee UpdateEmployee(Employee employee, Long id) {
	    // Check whether employee with given id exists in DB
	    Employee existingEmployee = employeeRepository.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Employee", "Id", id));
	    
	    // Update fields
	    existingEmployee.setFirstName(employee.getFirstName());
	    existingEmployee.setLastName(employee.getLastName());
	    existingEmployee.setEmail(employee.getEmail());
	    
	    // Save updated employee to DB
	    return employeeRepository.save(existingEmployee);
	}


	@Override
	public void deleteEmployee(long id) {
		
		//check whether a employee exist in a DB or not
		employeeRepository.findById(id).orElseThrow(() ->
					new ResourceNotFoundException("Employee", "Id", id));
		
		employeeRepository.deleteById(id);
		
	}
}
