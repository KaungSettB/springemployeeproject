package com.example.controller;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.model.Department;
import com.example.model.Employee;
import com.example.repository.DepartmentDAO;
import com.example.repository.EmployeeDAO;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

	public final EmployeeDAO employeeDao;
	public final DepartmentDAO departmentDao;

	public EmployeeController(EmployeeDAO employeeDao, DepartmentDAO departmentDao) {

		this.employeeDao = employeeDao;
		this.departmentDao = departmentDao;
	}

	// SHOW ADD EMPLOYEE FORM
	@GetMapping("/add")
	public String addEmployeeForm(Model model) throws ClassNotFoundException, SQLException {

		List<Department> departments = departmentDao.getAllDepartments();

		model.addAttribute("departments", departments);

		return "addEmployee";
	}

	// SAVE EMPLOYEE
	@PostMapping("/add")
	public String addEmployee(@RequestParam("name") String name, @RequestParam("dob") String dob,
			@RequestParam("position") String position, @RequestParam("departmentId") int departmentId, Model model)
			throws ClassNotFoundException, SQLException {

		Employee employee = new Employee();

		employee.setName(name);
		employee.setDob(dob);
		employee.setPosition(position);
		employee.setDepartmentId(departmentId);

		employeeDao.addEmployee(employee);

		return "redirect:/employees/list";
	}

	// SHOW ALL EMPLOYEES
	@GetMapping("/list")
	public String list(Model model) throws ClassNotFoundException, SQLException {

		List<Employee> employees = employeeDao.getEmployee();

		model.addAttribute("employees", employees);

		return "list";
	}

	// SHOW UPDATE EMPLOYEE FORM
	@GetMapping("/edit")
	public String updateShowForm(@RequestParam("id") int id, Model model) throws ClassNotFoundException, SQLException {

		Employee employee = employeeDao.getEmployeeById(id);

		model.addAttribute("employee", employee);

		model.addAttribute("departments", departmentDao.getAllDepartments());

		return "edit";
	}

	// UPDATE EMPLOYEE
	@PostMapping("/update")
	public String editEmployee(
	        @RequestParam("id") int id,
	        @RequestParam("name") String name,
	        @RequestParam("dob") String dob,
	        @RequestParam("position") String position,
	        @RequestParam("departmentId") int departmentId)
	        throws ClassNotFoundException, SQLException {

	    Employee employee = new Employee();

	    employee.setId(id);
	    employee.setName(name);
	    employee.setDob(dob);
	    employee.setPosition(position);
	    employee.setDepartmentId(departmentId);

	    employeeDao.updateEmployee(employee);

	    return "redirect:/employees/list";
	}
	// DELETE EMPLOYEE
	@PostMapping("/delete")
	public String deleteEmployee(
	        @RequestParam("id") int id)
	        throws ClassNotFoundException, SQLException {

	    employeeDao.deleteEmployee(id);

	    return "redirect:/employees/list";
	}
}
