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
    <title>Employee Management</title>
    <link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">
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

    <h1>Employee Management</h1>
    <p>View and manage all employees in your project.</p>

    <h2>
        <c:choose>
            <c:when test="${not empty editEmployee}">
                Edit Employee
            </c:when>
            <c:otherwise>
                Add New Employee
            </c:otherwise>
        </c:choose>
    </h2>

    <form action="${pageContext.request.contextPath}/${empty editEmployee ? 'employees' : 'editEmployee'}"
      method="post">

        <c:if test="${not empty editEmployee}">
            <input type="hidden" name="employeeId"
                   value="${editEmployee.employeeId}">
        </c:if>

        <label>Employee Name:</label>
        <input type="text" name="employeeName"
               value="${editEmployee.employeeName}" required>

        <label>Email:</label>
        <input type="email" name="email"
               value="${editEmployee.email}" required>

        <c:if test="${empty editEmployee}">
            <label>Login Password:</label>
            <input type="password" name="password"
                   minlength="6" required>
        </c:if>

        <label>Role:</label>
        <select name="role" required>

            <option value="">Select Role</option>

            <option value="Backend Developer"
                <c:if test="${editEmployee.role == 'Backend Developer'}">selected</c:if>>
                Backend Developer
            </option>

            <option value="Frontend Developer"
                <c:if test="${editEmployee.role == 'Frontend Developer'}">selected</c:if>>
                Frontend Developer
            </option>

            <option value="Database Developer"
                <c:if test="${editEmployee.role == 'Database Developer'}">selected</c:if>>
                Database Developer
            </option>

            <option value="Tester"
                <c:if test="${editEmployee.role == 'Tester'}">selected</c:if>>
                Tester
            </option>

            <option value="UI Developer"
                <c:if test="${editEmployee.role == 'UI Developer'}">selected</c:if>>
                UI Developer
            </option>

        </select>

        <label>Availability:</label>
        <select name="availability" required>

            <option value="Available"
                <c:if test="${empty editEmployee || editEmployee.availability == 'Available'}">selected</c:if>>
                Available
            </option>

            <option value="Busy"
                <c:if test="${editEmployee.availability == 'Busy'}">selected</c:if>>
                Busy
            </option>

        </select>

        <c:choose>
            <c:when test="${not empty editEmployee}">
                <button type="submit">Update Employee</button>
                <a href="employees">Cancel</a>
            </c:when>
            <c:otherwise>
                <button type="submit">Add Employee</button>
            </c:otherwise>
        </c:choose>

    </form>

    <h2>Employee List</h2>

    <table>
        <thead>
            <tr>
                <th>Employee ID</th>
                <th>Employee Name</th>
                <th>Email</th>
                <th>Role</th>
                <th>Availability</th>
                <th>Action</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach var="emp" items="${employeeList}">
                <tr>
                    <td>${emp.employeeId}</td>
                    <td>${emp.employeeName}</td>
                    <td>${emp.email}</td>
                    <td>${emp.role}</td>
                    <td>${emp.availability}</td>

                    <td>
                        <a href="editEmployee?id=${emp.employeeId}"
   class="edit-btn">
    Edit
</a>

<form action="deleteEmployee" method="post"
      style="display:inline;"
      onsubmit="return confirm('Are you sure you want to delete this employee?');">

    <input type="hidden" name="employeeId"
           value="${emp.employeeId}">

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
