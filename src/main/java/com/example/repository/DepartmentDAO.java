package com.example.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.config.DBConnection;
import com.example.model.Department;

@Repository
public class DepartmentDAO {

	public void addDepartment(Department department)
            throws SQLException, ClassNotFoundException {

        String sql = "INSERT INTO departments(name, description) VALUES(?, ?)";

        try (Connection con = DBConnection.myConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department.getName());
            ps.setString(2, department.getDescription());

            ps.executeUpdate();
        }
    }

	public List<Department> getAllDepartments()
            throws SQLException, ClassNotFoundException {

        List<Department> departments = new ArrayList<>();

        String sql = "SELECT * FROM departments";

        try (Connection con = DBConnection.myConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Department department = new Department();

                department.setId(rs.getInt("id"));
                department.setName(rs.getString("name"));
                department.setDescription(rs.getString("description"));

                departments.add(department);
            }
        }

        return departments;
    }
}
