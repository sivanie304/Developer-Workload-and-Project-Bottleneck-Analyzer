package servlet;

import java.io.IOException;
import java.util.List;

import dao.EmployeeDAO;
import model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class EmployeeServlet extends HttpServlet {

    // Display all employees
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            !"ADMIN".equals(session.getAttribute("loginRole"))) {
            response.sendRedirect("login.jsp");
            return;
        }

        EmployeeDAO employeeDAO = new EmployeeDAO();

        List<Employee> employeeList = employeeDAO.getAllEmployees();

        request.setAttribute("employeeList", employeeList);

        request.getRequestDispatcher("employees.jsp")
               .forward(request, response);
    }

    // Add a new employee
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            !"ADMIN".equals(session.getAttribute("loginRole"))) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Get employee details
        String employeeName = request.getParameter("employeeName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");
        String availability = request.getParameter("availability");

        // Check required values
        if (employeeName == null || employeeName.isBlank() ||
            email == null || email.isBlank() ||
            password == null || password.length() < 6) {

            response.sendRedirect("employees?error=invalid");
            return;
        }

        // Create Employee object
        Employee employee = new Employee(
            0, employeeName, email, role, availability
        );

        // Save employee and password
        EmployeeDAO employeeDAO = new EmployeeDAO();

        boolean success = employeeDAO.addEmployee(employee, password);

        if (success) {
            response.sendRedirect("employees");
        } else {
            response.sendRedirect("employees?error=add");
        }
    }
}
