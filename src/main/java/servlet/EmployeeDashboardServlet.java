package servlet;

import java.io.IOException;

import dao.TaskDAO;
import model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class EmployeeDashboardServlet extends HttpServlet {

    // Display employee dashboard
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            !"EMPLOYEE".equals(session.getAttribute("loginRole"))) {

            response.sendRedirect("login.jsp");
            return;
        }

        Employee employee =
            (Employee) session.getAttribute("employee");

        TaskDAO taskDAO = new TaskDAO();

        request.setAttribute(
            "taskList",
            taskDAO.getTasksByEmployee(employee.getEmployeeId())
        );

        request.getRequestDispatcher("employee-dashboard.jsp")
               .forward(request, response);
    }


    // Update employee task progress and status
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            !"EMPLOYEE".equals(session.getAttribute("loginRole"))) {

            response.sendRedirect("login.jsp");
            return;
        }

        Employee employee =
            (Employee) session.getAttribute("employee");

        try {

            int taskId = Integer.parseInt(
                request.getParameter("taskId")
            );

            int progress = Integer.parseInt(
                request.getParameter("progress")
            );

            // Validate progress
            if (progress < 0 || progress > 100) {

                response.sendRedirect(
                    "employeeDashboard?error=invalid"
                );

                return;
            }

            TaskDAO taskDAO = new TaskDAO();

            // Automatically determine task status
            String status;

            if (progress == 100) {
                status = "Complete";
            }
            else if (progress > 0) {
                status = "In Progress";
            }
            else {
                status = "Pending";
            }

            // Update progress and status in database
            taskDAO.updateTaskProgress(
                taskId,
                employee.getEmployeeId(),
                progress,
                status
            );

            response.sendRedirect("employeeDashboard");

        }
        catch (NumberFormatException e) {

            response.sendRedirect(
                "employeeDashboard?error=invalid"
            );
        }
    }
}