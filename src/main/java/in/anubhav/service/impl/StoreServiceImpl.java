package in.anubhav.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import in.anubhav.dto.Employee;
import in.anubhav.service.StoreData;

@Service
public class StoreServiceImpl implements StoreData {

	private static List<Employee> listEmp = new ArrayList<>();
	Logger logger = LoggerFactory.getLogger(StoreServiceImpl.class);

	@Override
	public Employee addEmp(Employee e) {
		logger.info("**** StoreServiceImpl.addEmp() execution started *****");
		boolean b = listEmp.add(e);
		if (b == true)
			return e;
		logger.info("**** StoreServiceImpl.addEmp() execution ended *****");
		return null;
	}

	@Override
	public List<Employee> getAllEmp() {
		logger.info("**** StoreServiceImpl.addEmp() execution started *****total employee are ::\n", listEmp);
		return listEmp;
	}

	@Override
	public String deleteByEmpId(Integer empId) {
		logger.info("**** StoreServiceImpl.addEmp() execution started *****");

		for (Employee e : listEmp)
			if (e.getEmpId() == empId) {
				listEmp.remove(e);
				logger.info(
						"**** StoreServiceImpl.addEmp() employee removed  *****now after reomove total employee record are\n{}",
						listEmp);
				return "record deleted\n" + e;
			}
		return null;
	}

	@Override
	public Optional<Employee> getEmpById(Integer empId) {
		logger.info("**** StoreServiceImpl.getEmpById() execution started *****user give {}", empId);

		for (Employee e : listEmp)
			if (e.getEmpId() == empId) {
				logger.info("**** StoreServiceImpl.getEmpById() inside if block *****{}", e);
				return Optional.of(e);
			}

		logger.info("**** StoreServiceImpl.getEmpById() execution ended *****");

		return null;
	}

}
