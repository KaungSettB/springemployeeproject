package com.example.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.config.DBConnection;
import com.example.model.Employee;

@Repository
public class EmployeeDAO {

	// ADD EMPLOYEE
	public void addEmployee(Employee employee) throws SQLException, ClassNotFoundException {

		String sql = "INSERT INTO employee " + "(name, dob, position, department_id) " + "VALUES (?, ?, ?, ?)";

		try (Connection con = DBConnection.myConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, employee.getName());
			ps.setString(2, employee.getDob());
			ps.setString(3, employee.getPosition());
			ps.setInt(4, employee.getDepartmentId());

			int row = ps.executeUpdate();

			if (row > 0) {
				System.out.println("Employee inserted successfully!");
			} else {
				System.out.println("Employee insertion failed!");
			}
		}
	}

	// GET ALL EMPLOYEES
	public List<Employee> getEmployee() throws ClassNotFoundException, SQLException {

		List<Employee> employees = new ArrayList<>();

		String sql = "SELECT e.id, e.name, e.dob, e.position, " + "e.department_id, d.name AS department "
				+ "FROM employee e " + "LEFT JOIN departments d " + "ON e.department_id = d.id";
		try (Connection con = DBConnection.myConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				Employee emp = new Employee();

				emp.setId(rs.getInt("id"));
				emp.setName(rs.getString("name"));
				emp.setDob(rs.getString("dob"));
				emp.setPosition(rs.getString("position"));
				emp.setDepartmentId(rs.getInt("department_id"));
				emp.setDepartment(rs.getString("department"));

				employees.add(emp);
			}
		}

		return employees;
	}

	// GET ONE EMPLOYEE BY ID
	public Employee getEmployeeById(int id) throws ClassNotFoundException, SQLException {

		Employee employee = null;

		String sql = "SELECT e.id, e.name, e.dob, e.position, " + "e.department_id, d.name AS department "
				+ "FROM employee e " + "LEFT JOIN departments d " + "ON e.department_id = d.id " + "WHERE e.id = ?";

		try (Connection con = DBConnection.myConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);

			try (ResultSet rs = ps.executeQuery()) {

				if (rs.next()) {

					employee = new Employee();

					employee.setId(rs.getInt("id"));
					employee.setName(rs.getString("name"));
					employee.setDob(rs.getString("dob"));
					employee.setPosition(rs.getString("position"));
					employee.setDepartmentId(rs.getInt("department_id"));
					employee.setDepartment(rs.getString("department"));
				}
			}
		}

		return employee;
	}

	// UPDATE EMPLOYEE
	public void updateEmployee(Employee employee) throws ClassNotFoundException, SQLException {

		String sql = "UPDATE employee SET " + "name = ?, " + "dob = ?, " + "position = ?, " + "department_id = ? "
				+ "WHERE id = ?";

		try (Connection con = DBConnection.myConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, employee.getName());
			ps.setString(2, employee.getDob());
			ps.setString(3, employee.getPosition());
			ps.setInt(4, employee.getDepartmentId());
			ps.setInt(5, employee.getId());

			int row = ps.executeUpdate();

			if (row > 0) {
				System.out.println("Employee updated successfully!");
			} else {
				System.out.println("Employee update failed!");
			}
		}
	}
	// DELETE EMPLOYEE
	public void deleteEmployee(int id)
	        throws ClassNotFoundException, SQLException {

	    String sql = "DELETE FROM employee WHERE id = ?";

	    try (Connection con = DBConnection.myConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, id);

	        int row = ps.executeUpdate();

	        if (row > 0) {
	            System.out.println("Employee deleted successfully!");
	        } else {
	            System.out.println("Employee deletion failed!");
	        }
	    }
	}
}