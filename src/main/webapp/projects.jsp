
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Project Management</title>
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

        <h1>Project Management</h1>
        <p>View and manage all projects.</p>

        <h2>
            <c:choose>
                <c:when test="${not empty editProject}">
                    Edit Project
                </c:when>
                <c:otherwise>
                    Add New Project
                </c:otherwise>
            </c:choose>
        </h2>

        <form action="${pageContext.request.contextPath}${not empty editProject ? '/editProject' : '/projects'}"
              method="post">

            <c:if test="${not empty editProject}">
                <input type="hidden" name="projectId"
                       value="${editProject.projectId}">
            </c:if>

            <label>Project Name:</label>
            <input type="text" name="projectName"
                   value="${editProject.projectName}" required>

            <label>Description:</label>
            <textarea name="description" rows="4">${editProject.description}</textarea>

            <label>Start Date:</label>
            <input type="date" name="startDate"
                   value="${editProject.startDate}" required>

            <label>End Date:</label>
            <input type="date" name="endDate"
                   value="${editProject.endDate}" required>

            <label>Status:</label>
            <select name="status" required>

                <option value="Not Started"
                    <c:if test="${empty editProject || editProject.status == 'Not Started'}">selected</c:if>>
                    Not Started
                </option>

                <option value="In Progress"
                    <c:if test="${editProject.status == 'In Progress'}">selected</c:if>>
                    In Progress
                </option>

                <option value="Completed"
                    <c:if test="${editProject.status == 'Completed'}">selected</c:if>>
                    Completed
                </option>

                <option value="On Hold"
                    <c:if test="${editProject.status == 'On Hold'}">selected</c:if>>
                    On Hold
                </option>

            </select>

            <c:choose>
                <c:when test="${not empty editProject}">
                    <button type="submit">Update Project</button>
                    <a href="projects">Cancel</a>
                </c:when>

                <c:otherwise>
                    <button type="submit">Add Project</button>
                </c:otherwise>
            </c:choose>

        </form>

        <h2>Project List</h2>

        <table>
            <thead>
                <tr>
                    <th>Project ID</th>
                    <th>Project Name</th>
                    <th>Description</th>
                    <th>Start Date</th>
                    <th>End Date</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
            </thead>

            <tbody>
                <c:forEach var="project" items="${projectList}">
                    <tr>
                        <td>${project.projectId}</td>
                        <td>${project.projectName}</td>
                        <td>${project.description}</td>
                        <td>${project.startDate}</td>
                        <td>${project.endDate}</td>
                        <td>${project.status}</td>

                        <td>
                            
<a href="editProject?id=${project.projectId}" class="edit-btn">
    Edit
</a>

<form action="deleteProject" method="post"
      style="display:inline;"
      onsubmit="return confirm('Are you sure you want to delete this project?');">

    <input type="hidden"
           name="projectId"
           value="${project.projectId}">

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
