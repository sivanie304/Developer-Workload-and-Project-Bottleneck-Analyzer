package servlet;

import java.io.IOException;
import java.util.List;
import java.sql.Date;

import dao.ProjectDAO;
import model.Project;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ProjectServlet extends HttpServlet {

    // Display all projects
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        // Check Admin login
        HttpSession session = request.getSession(false);

        if (session == null ||
            !"ADMIN".equals(session.getAttribute("loginRole"))) {
            response.sendRedirect("login.jsp");
            return;
        }

        ProjectDAO projectDAO = new ProjectDAO();

        List<Project> projectList = projectDAO.getAllProjects();

        request.setAttribute("projectList", projectList);

        request.getRequestDispatcher("projects.jsp")
               .forward(request, response);
    }

    // Add a new project
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        // Check Admin login
        HttpSession session = request.getSession(false);

        if (session == null ||
            !"ADMIN".equals(session.getAttribute("loginRole"))) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {

            // Get project details
            String projectName = request.getParameter("projectName");
            String description = request.getParameter("description");

            Date startDate = Date.valueOf(
                request.getParameter("startDate")
            );

            Date endDate = Date.valueOf(
                request.getParameter("endDate")
            );

            String status = request.getParameter("status");

            // Create Project object
            Project project = new Project(
                0,
                projectName,
                description,
                startDate,
                endDate,
                status
            );

            // Save project in MySQL
            ProjectDAO projectDAO = new ProjectDAO();

            boolean success = projectDAO.addProject(project);

            if (success) {
                response.sendRedirect("projects");
            } else {
                response.sendRedirect("projects?error=add");
            }

        } catch (IllegalArgumentException e) {
            response.sendRedirect("projects?error=invalid");
        }
    }
}
