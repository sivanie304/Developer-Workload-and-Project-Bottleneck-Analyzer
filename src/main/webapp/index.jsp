<%@ page import="model.Employee" %>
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
    <title>Admin Dashboard</title>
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

        <h1>Admin Dashboard</h1>

        <p>Welcome, Administrator!</p>

        <section class="summary-cards">

            <div class="card">
                <h3>Total Employees</h3>
                <p>${totalEmployees}</p>
            </div>

            <div class="card">
                <h3>Total Projects</h3>
                <p>${totalProjects}</p>
            </div>

            <div class="card">
                <h3>Total Tasks</h3>
                <p>${totalTasks}</p>
            </div>

        </section>

        <section class="overdue-section">

            <h2>Overdue Tasks</h2>

            <table>
                <tr>
                    <th>Task Name</th>
                    <th>Due Date</th>
                    <th>Status</th>
                    <th>Days Overdue</th>
                </tr>

                <c:forEach var="task" items="${overdueList}">
                    <tr>
                        <td>${task.taskName}</td>
                        <td>${task.dueDate}</td>
                        <td>${task.status}</td>
                        <td>${task.daysOverdue}</td>
                    </tr>
                </c:forEach>
            </table>

        </section>

        <section class="progress-section">

    <h2>Project Progress</h2>

    <c:forEach var="project" items="${projectProgressList}">

        <h3>${project.projectName}</h3>

        <p>${project.progressPercentage}% Completed</p>

        <div class="progress-bar">
            <div class="progress-fill"
                 style="width: ${project.progressPercentage}%;">
            </div>
        </div>

        <p>
            ${project.completedTasks}
            out of ${project.totalTasks} tasks completed
        </p>

        <hr>

    </c:forEach>

    <c:if test="${empty projectProgressList}">
        <p>No project progress available.</p>
    </c:if>

</section>
        
<section class="workload-section">

    <h2>Employee Workload Summary</h2>

    <table>
        <tr>
            <th>Employee Name</th>
            <th>Assigned Tasks</th>
            <th>Completed Tasks</th>
            <th>Pending Tasks</th>
            <th>Workload Status</th>
        </tr>

        <c:forEach var="workload" items="${workloadList}">
            <tr>
                <td>${workload.employeeName}</td>
                <td>${workload.assignedTasks}</td>
                <td>${workload.completedTasks}</td>
                <td>${workload.pendingTasks}</td>
                <td>${workload.workloadStatus}</td>
            </tr>
        </c:forEach>
    </table>

    <c:if test="${empty workloadList}">
        <p>No employee workload data available.</p>
    </c:if>

</section>

    </main>

</body>
</html>
