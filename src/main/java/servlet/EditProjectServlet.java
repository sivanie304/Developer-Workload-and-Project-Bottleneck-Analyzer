package servlet;

import java.io.IOException;

import dao.ProjectDAO;
import model.Project;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class EditProjectServlet extends HttpServlet {

    // Display existing project details
    @Override
protected void doGet(HttpServletRequest request,
                     HttpServletResponse response)
                     throws ServletException, IOException {

    int projectId = Integer.parseInt(
        request.getParameter("id")
    );

    ProjectDAO projectDAO = new ProjectDAO();

    Project project = projectDAO.getProjectById(projectId);

    if (project == null) {
        response.sendRedirect("projects");
        return;
    }

    request.setAttribute("editProject", project);

    request.setAttribute(
        "projectList",
        projectDAO.getAllProjects()
    );

    request.getRequestDispatcher("projects.jsp")
           .forward(request, response);
    }

    // Update project details
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        int projectId = Integer.parseInt(
            request.getParameter("projectId")
        );

        String projectName = request.getParameter("projectName");

        String description = request.getParameter("description");

        java.sql.Date startDate = java.sql.Date.valueOf(
            request.getParameter("startDate")
        );

        java.sql.Date endDate = java.sql.Date.valueOf(
            request.getParameter("endDate")
        );

        String status = request.getParameter("status");


        // Create updated Project object
        Project project = new Project(
            projectId,
            projectName,
            description,
            startDate,
            endDate,
            status
        );


        // Update project in database
        ProjectDAO projectDAO = new ProjectDAO();

        boolean success = projectDAO.updateProject(project);


        if (success) {

            response.sendRedirect("projects");

        } else {

            response.sendRedirect("projects?error=update");

        }
    }
}

