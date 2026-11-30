
package servlet;

import java.io.IOException;

import dao.ProjectDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DeleteProjectServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        // Get the project ID from the form
        int projectId = Integer.parseInt(
            request.getParameter("projectId")
        );

        // Create ProjectDAO object
        ProjectDAO projectDAO = new ProjectDAO();

        // Delete the selected project
        boolean success = projectDAO.deleteProject(projectId);

        // Redirect based on the result
        if (success) {

            response.sendRedirect("projects");

        } else {

            response.sendRedirect("projects?error=delete");

        }
    }
}

