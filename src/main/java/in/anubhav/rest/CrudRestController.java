package in.anubhav.rest;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.anubhav.RestapiApplication;
import in.anubhav.dto.Employee;
import in.anubhav.service.StoreData;

@RestController
public class CrudRestController {

	private final RestapiApplication restapiApplication;

	Logger logger = LoggerFactory.getLogger(CrudRestController.class);

	private StoreData storeService;

	// autowired by constructor injection
	public CrudRestController(StoreData storeService, RestapiApplication restapiApplication) {
		super();
		this.storeService = storeService;
		logger.info("constructor execute ", this.storeService);
		this.restapiApplication = restapiApplication;
	}

	@GetMapping("get-all-employee")
	public List<Employee> getAllEmp() {
		logger.info("********CrudRestController.getAllEmp()*****===fetch all epmoyee record====\n{}",
				storeService.getAllEmp());
		return storeService.getAllEmp();
	}

	@PostMapping("/employee")
	public Employee setEmp(@RequestBody Employee e) {
		try {
			logger.info("*****CrudRestController.setEmp()******\n user give value is {}", e);
			return storeService.addEmp(e);
		} catch (Exception err) {
			logger.error("An error occurred during processing", err);
			return null;
		}
	}

	@DeleteMapping("/delete/{empId}")
	public String deleteEmpById(@PathVariable Integer empId) {
		logger.info("*******CrudRestController.deleteEmpById()**********user gvae {}", empId);
		return storeService.deleteByEmpId(empId);
	}

	@GetMapping("/employee")
	public Optional<Optional<Employee>> getEmpById(@RequestParam Integer empId) {
		logger.info("*******CrudRestController.getEmpById()**********user gvae empÍd ::- {}", empId);
		Optional<Employee> empById = storeService.getEmpById(empId);
		return Optional.ofNullable(empById);

	}

}
