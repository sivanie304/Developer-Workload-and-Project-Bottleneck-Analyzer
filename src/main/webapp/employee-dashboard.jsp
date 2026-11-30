<%@ page import="model.Employee" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%
    Employee employee = (Employee) session.getAttribute("employee");

    if (employee == null ||
        !"EMPLOYEE".equals(session.getAttribute("loginRole"))) {

        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Employee Dashboard</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <header>
        <h2>Developer Workload Analyzer</h2>

        <nav>
            <a href="employeeDashboard">My Dashboard</a>
            <a href="logout">Logout</a>
        </nav>
    </header>

    <main class="dashboard-content">

        <h1>Employee Dashboard</h1>

        <h3>Welcome, <%= employee.getEmployeeName() %>!</h3>

        <p>Email: <%= employee.getEmail() %></p>

        <h2>My Assigned Tasks</h2>

        <c:if test="${param.error == 'invalid'}">
            <p style="color:red;">
                Invalid progress value. Enter a number between 0 and 100.
            </p>
        </c:if>

        <table>
            <thead>
                <tr>
                    <th>Task ID</th>
                    <th>Task Name</th>
                    <th>Description</th>
                    <th>Priority</th>
                    <th>Status</th>
                    <th>Due Date</th>
                    <th>Progress</th>
                    <th>Update Progress</th>
                </tr>
            </thead>

            <tbody>
    <c:forEach var="task" items="${taskList}">
        <tr>
            <td>${task.taskId}</td>
            <td>${task.taskName}</td>
            <td>${task.description}</td>
            <td>${task.priority}</td>

            <!-- Updated Status -->
            <td>
                <c:choose>
                    <c:when test="${task.progress >= 100}">
                        <span class="completed">Complete</span>
                    </c:when>

                    <c:when test="${task.progress > 0}">
                        <span class="in-progress">In Progress</span>
                    </c:when>

                    <c:otherwise>
                        <span class="pending">Pending</span>
                    </c:otherwise>
                </c:choose>
            </td>

            <td>${task.dueDate}</td>

            <td>
                <progress value="${task.progress}" max="100"></progress>
                ${task.progress}%
            </td>

            <td>
                <form action="employeeDashboard" method="post">
                    <input type="hidden" name="taskId"
                           value="${task.taskId}">

                    <input type="number" name="progress"
                           min="0" max="100"
                           value="${task.progress}" required>

                    <button type="submit">Update Progress</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</tbody>

        </table>

        <c:if test="${empty taskList}">
            <p>No tasks have been assigned to you yet.</p>
        </c:if>

    </main>

</body>
</html>