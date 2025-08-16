package in.anubhav.service;

import java.util.List;
import java.util.Optional;

import in.anubhav.dto.Employee;

public interface StoreData {
	
	Employee addEmp(Employee e);
	Optional<Employee> getEmpById(Integer empId);
	List<Employee> getAllEmp();
	String deleteByEmpId(Integer empId);

}
