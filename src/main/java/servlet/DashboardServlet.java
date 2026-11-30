package servlet;

import java.io.IOException;

import dao.EmployeeDAO;
import dao.ProjectDAO;
import dao.TaskDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class DashboardServlet extends HttpServlet {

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
        ProjectDAO projectDAO = new ProjectDAO();
        TaskDAO taskDAO = new TaskDAO();

        int totalEmployees = employeeDAO.getTotalEmployees();
        int totalProjects = projectDAO.getTotalProjects();
        int totalTasks = taskDAO.getTotalTasks();

        request.setAttribute("totalEmployees", totalEmployees);
        request.setAttribute("totalProjects", totalProjects);
        request.setAttribute("totalTasks", totalTasks);

        request.setAttribute("overdueList",
                             taskDAO.getOverdueTasks());

        request.setAttribute("projectProgressList",
                             projectDAO.getProjectProgress());

        // Employee workload summary
        request.setAttribute("workloadList",
                             employeeDAO.getWorkloadSummary());

        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
