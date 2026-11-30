
package servlet;

import dao.EmployeeDAO;
import model.Employee;
import util.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        EmployeeDAO dao = new EmployeeDAO();

        Employee employee = dao.login(email);

        if (employee != null &&
            employee.getPasswordHash() != null &&
            employee.getPasswordHash().equals(
                PasswordUtil.hashPassword(password))) {

            HttpSession session = request.getSession();

            session.setAttribute("employee", employee);
            session.setAttribute("loginRole", employee.getLoginRole());

            if ("ADMIN".equals(employee.getLoginRole())) {
                response.sendRedirect("dashboard");
            } else {
                response.sendRedirect("employeeDashboard");
            }

        } else {
            request.setAttribute("error", "Invalid email or password");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}

