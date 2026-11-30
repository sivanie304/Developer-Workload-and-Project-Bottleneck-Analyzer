<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%
    if (session.getAttribute("employee") == null ||
        !"ADMIN".equals(session.getAttribute("loginRole"))) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Task Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<header>
    <h2>Developer Workload Analyzer</h2>

    <nav>
        <a href="dashboard">Dashboard</a>
        <a href="employees">Employees</a>
        <a href="projects">Projects</a>
        <a href="tasks">Tasks</a>
        <a href="logout">Logout</a>
    </nav>
</header>

<main class="dashboard-content">

    <h1>Task Management</h1>
    <p>Create tasks and assign them to employees.</p>

    <h2>
        <c:choose>
            <c:when test="${not empty editTask}">
                Edit Task
            </c:when>
            <c:otherwise>
                Add New Task
            </c:otherwise>
        </c:choose>
    </h2>

    <form action="tasks" method="post">

        <c:choose>
            <c:when test="${not empty editTask}">
                <input type="hidden" name="action" value="edit">
                <input type="hidden" name="taskId"
                       value="${editTask.taskId}">
            </c:when>
            <c:otherwise>
                <input type="hidden" name="action" value="add">
            </c:otherwise>
        </c:choose>

        <label>Task Name:</label>
        <input type="text" name="taskName"
               value="${editTask.taskName}" required>

        <label>Description:</label>
        <textarea name="description" rows="3">${editTask.description}</textarea>

        <label>Select Employee:</label>
        <select name="employeeId" required>
            <option value="">Select Employee</option>

            <c:forEach var="employee" items="${employeeList}">
                <option value="${employee.employeeId}"
                    <c:if test="${editTask.employeeId == employee.employeeId}">
                        selected
                    </c:if>>
                    ${employee.employeeName}
                </option>
            </c:forEach>
        </select>

        <label>Select Project:</label>
        <select name="projectId" required>
            <option value="">Select Project</option>

            <c:forEach var="project" items="${projectList}">
                <option value="${project.projectId}"
                    <c:if test="${editTask.projectId == project.projectId}">
                        selected
                    </c:if>>
                    ${project.projectName}
                </option>
            </c:forEach>
        </select>

        <label>Priority:</label>
        <select name="priority" required>
            <option value="Low"
                <c:if test="${editTask.priority == 'Low'}">selected</c:if>>
                Low
            </option>

            <option value="Medium"
                <c:if test="${empty editTask || editTask.priority == 'Medium'}">selected</c:if>>
                Medium
            </option>

            <option value="High"
                <c:if test="${editTask.priority == 'High'}">selected</c:if>>
                High
            </option>
        </select>

        <label>Status:</label>
        <select name="status" required>
            <option value="Pending"
                <c:if test="${empty editTask || editTask.status == 'Pending'}">selected</c:if>>
                Pending
            </option>

            <option value="In Progress"
                <c:if test="${editTask.status == 'In Progress'}">selected</c:if>>
                In Progress
            </option>

            <option value="Completed"
                <c:if test="${editTask.status == 'Completed'}">selected</c:if>>
                Completed
            </option>
        </select>

        <label>Due Date:</label>
        <input type="date" name="dueDate"
               value="${editTask.dueDate}" required>

        <c:choose>
            <c:when test="${not empty editTask}">
                <button type="submit">Update Task</button>
                <a href="tasks">Cancel</a>
            </c:when>
            <c:otherwise>
                <button type="submit">Assign Task</button>
            </c:otherwise>
        </c:choose>

    </form>

    <h2>Task List</h2>

    <table>
        <thead>
            <tr>
                <th>Task ID</th>
                <th>Task Name</th>
                <th>Employee ID</th>
                <th>Project ID</th>
                <th>Priority</th>
                <th>Status</th>
                <th>Due Date</th>
                <th>Actions</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach var="task" items="${taskList}">
                <tr>
                    <td>${task.taskId}</td>
                    <td>${task.taskName}</td>
                    <td>${task.employeeId}</td>
                    <td>${task.projectId}</td>
                    <td>${task.priority}</td>
                    <td>${task.status}</td>
                    <td>${task.dueDate}</td>

                    <td>
                        
<a href="tasks?editId=${task.taskId}" class="edit-btn">
    Edit
</a>

<form action="tasks" method="post"
      style="display:inline;"
      onsubmit="return confirm('Are you sure you want to delete this task?');">

    <input type="hidden" name="action" value="delete">
    <input type="hidden" name="taskId"
           value="${task.taskId}">

    <button type="submit" class="delete-btn">
        Delete
    </button>
</form>

                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

</main>

</body>
</html>
