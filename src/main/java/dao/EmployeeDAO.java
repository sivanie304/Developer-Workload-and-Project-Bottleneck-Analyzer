
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Employee;
import model.WorkloadSummary;
import util.DBConnection;
import util.PasswordUtil;

public class EmployeeDAO {

    // Get all employees
    public List<Employee> getAllEmployees() {

        List<Employee> employees = new ArrayList<>();

        String sql = "SELECT * FROM Employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Employee employee = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("email"),
                    rs.getString("role"),
                    rs.getString("availability")
                );

                employees.add(employee);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return employees;
    }

    // Get employee by ID
    public Employee getEmployeeById(int employeeId) {

        Employee employee = null;

        String sql = "SELECT * FROM Employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                employee = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("email"),
                    rs.getString("role"),
                    rs.getString("availability")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return employee;
    }

    // Add a new employee
    public boolean addEmployee(Employee employee, String password) {

        String sql = "INSERT INTO Employees "
                   + "(employee_name, email, role, availability, password_hash, login_role) "
                   + "VALUES (?, ?, ?, ?, ?, 'EMPLOYEE')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String passwordHash = PasswordUtil.hashPassword(password);

            ps.setString(1, employee.getEmployeeName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getRole());
            ps.setString(4, employee.getAvailability());
            ps.setString(5, passwordHash);

            int rowsInserted = ps.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Update employee
    public boolean updateEmployee(Employee employee) {

        String sql = "UPDATE Employees SET "
                   + "employee_name = ?, "
                   + "email = ?, "
                   + "role = ?, "
                   + "availability = ? "
                   + "WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getEmployeeName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getRole());
            ps.setString(4, employee.getAvailability());
            ps.setInt(5, employee.getEmployeeId());

            int rowsUpdated = ps.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete employee
    public boolean deleteEmployee(int employeeId) {

        String sql = "DELETE FROM Employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            int rowsDeleted = ps.executeUpdate();

            return rowsDeleted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get total employee count
    public int getTotalEmployees() {

        int totalEmployees = 0;

        String sql = "SELECT COUNT(*) FROM Employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                totalEmployees = rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return totalEmployees;
    }

    // Get workload summary
public List<WorkloadSummary> getWorkloadSummary() {

    List<WorkloadSummary> workloadList = new ArrayList<>();

    String sql = "SELECT e.employee_name, "
               + "COUNT(t.task_id) AS assigned_tasks, "
               + "SUM(CASE WHEN t.progress = 100 "
               + "THEN 1 ELSE 0 END) AS completed_tasks, "
               + "SUM(CASE WHEN t.progress < 100 "
               + "THEN 1 ELSE 0 END) AS pending_tasks "
               + "FROM Employees e "
               + "LEFT JOIN Tasks t "
               + "ON e.employee_id = t.employee_id "
               + "GROUP BY e.employee_id, e.employee_name "
               + "ORDER BY e.employee_name";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            WorkloadSummary summary = new WorkloadSummary(
                rs.getString("employee_name"),
                rs.getInt("assigned_tasks"),
                rs.getInt("completed_tasks"),
                rs.getInt("pending_tasks")
            );

            workloadList.add(summary);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return workloadList;
}

    // Employee login
    public Employee login(String email) {

        Employee employee = null;

        String sql = "SELECT * FROM Employees WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                employee = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("email"),
                    rs.getString("role"),
                    rs.getString("availability")
                );

                employee.setLoginRole(rs.getString("login_role"));
                employee.setPasswordHash(rs.getString("password_hash"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return employee;
    }
}
