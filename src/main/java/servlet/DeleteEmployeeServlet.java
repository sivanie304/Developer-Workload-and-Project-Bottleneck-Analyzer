
package servlet;

import java.io.IOException;

import dao.EmployeeDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DeleteEmployeeServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        // Get employee ID from the form
        int employeeId = Integer.parseInt(
            request.getParameter("employeeId")
        );

        // Delete employee from database
        EmployeeDAO employeeDAO = new EmployeeDAO();

        boolean success = employeeDAO.deleteEmployee(employeeId);

        // Return to employee list
        if (success) {
            response.sendRedirect("employees");
        } else {
            response.sendRedirect("employees?error=delete");
        }
    }
}

