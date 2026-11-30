
package servlet;

import java.io.IOException;

import dao.EmployeeDAO;
import model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class EditEmployeeServlet extends HttpServlet {

    @Override
protected void doGet(HttpServletRequest request,
                     HttpServletResponse response)
                     throws ServletException, IOException {

    int employeeId = Integer.parseInt(
        request.getParameter("id")
    );

    EmployeeDAO employeeDAO = new EmployeeDAO();

    Employee employee = employeeDAO.getEmployeeById(employeeId);

    request.setAttribute("editEmployee", employee);

    request.setAttribute(
        "employeeList",
        employeeDAO.getAllEmployees()
    );

    request.getRequestDispatcher("employees.jsp")
           .forward(request, response);
}
    @Override
protected void doPost(HttpServletRequest request,
                      HttpServletResponse response)
                      throws ServletException, IOException {

    int employeeId = Integer.parseInt(
        request.getParameter("employeeId")
    );

    String employeeName = request.getParameter("employeeName");
    String email = request.getParameter("email");
    String role = request.getParameter("role");
    String availability = request.getParameter("availability");

    Employee employee = new Employee(
        employeeId,
        employeeName,
        email,
        role,
        availability
    );

    EmployeeDAO employeeDAO = new EmployeeDAO();

    boolean success = employeeDAO.updateEmployee(employee);

    if (success) {
        response.sendRedirect("employees");
    } else {
        response.sendRedirect("employees?error=update");
    }
}

}
