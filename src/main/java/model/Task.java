package model;

import java.sql.Date;

public class Task {

    private int taskId;
    private int employeeId;
    private int projectId;
    private String taskName;
    private String description;
    private String priority;
    private String status;
    private Date dueDate;
    private int progress;

    // Constructor with project ID
    public Task(int taskId, int employeeId, int projectId,
                String taskName, String description,
                String priority, String status, Date dueDate) {

        this.taskId = taskId;
        this.employeeId = employeeId;
        this.projectId = projectId;
        this.taskName = taskName;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.dueDate = dueDate;
    }

    // Keep the old constructor to avoid breaking existing code
    public Task(int taskId, int employeeId, String taskName,
                String description, String priority,
                String status, Date dueDate) {

        this(taskId, employeeId, 0, taskName, description,
             priority, status, dueDate);
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
    public int getProgress() {
    return progress;
}

public void setProgress(int progress) {
    this.progress = progress;
}
}
