package servlet;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import dao.TaskDAO;
import dao.EmployeeDAO;
import dao.ProjectDAO;

import model.Task;
import model.Employee;
import model.Project;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class TaskServlet extends HttpServlet {

    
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

    TaskDAO taskDAO = new TaskDAO();
    EmployeeDAO employeeDAO = new EmployeeDAO();
    ProjectDAO projectDAO = new ProjectDAO();

    String editId = request.getParameter("editId");

    if (editId != null) {
        try {
            int taskId = Integer.parseInt(editId);
            Task editTask = taskDAO.getTaskById(taskId);
            request.setAttribute("editTask", editTask);
        } catch (NumberFormatException e) {
            response.sendRedirect("tasks?error=invalid");
            return;
        }
    }

    List<Task> taskList = taskDAO.getAllTasks();
    List<Employee> employeeList = employeeDAO.getAllEmployees();
    List<Project> projectList = projectDAO.getAllProjects();

    request.setAttribute("taskList", taskList);
    request.setAttribute("employeeList", employeeList);
    request.setAttribute("projectList", projectList);

    request.getRequestDispatcher("tasks.jsp").forward(request, response);
}

    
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

    String action = request.getParameter("action");

    TaskDAO taskDAO = new TaskDAO();

    try {

        // Delete a task
        if ("delete".equals(action)) {

            int taskId = Integer.parseInt(
                request.getParameter("taskId"));

            taskDAO.deleteTask(taskId);

            response.sendRedirect("tasks");
            return;
        }

        // Get task details from the form
        int employeeId = Integer.parseInt(
            request.getParameter("employeeId"));

        int projectId = Integer.parseInt(
            request.getParameter("projectId"));

        String taskName = request.getParameter("taskName");
        String description = request.getParameter("description");
        String priority = request.getParameter("priority");
        String status = request.getParameter("status");

        Date dueDate = Date.valueOf(
            request.getParameter("dueDate"));

        // Edit an existing task
        if ("edit".equals(action)) {

            int taskId = Integer.parseInt(
                request.getParameter("taskId"));

            Task task = new Task(
                taskId,
                employeeId,
                projectId,
                taskName,
                description,
                priority,
                status,
                dueDate
            );

            taskDAO.updateTask(task);

        } else {

            // Add a new task
            Task task = new Task(
                0,
                employeeId,
                projectId,
                taskName,
                description,
                priority,
                status,
                dueDate
            );

            taskDAO.addTask(task);
        }

        response.sendRedirect("tasks");

    } catch (Exception e) {
        e.printStackTrace();
        response.sendRedirect("tasks?error=invalid");
    }
}

}
