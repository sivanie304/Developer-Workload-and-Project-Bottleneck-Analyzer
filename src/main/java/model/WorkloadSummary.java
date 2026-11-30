package model;

public class WorkloadSummary {

    private String employeeName;
    private int assignedTasks;
    private int completedTasks;
    private int pendingTasks;

    public WorkloadSummary(String employeeName,
                           int assignedTasks,
                           int completedTasks,
                           int pendingTasks) {

        this.employeeName = employeeName;
        this.assignedTasks = assignedTasks;
        this.completedTasks = completedTasks;
        this.pendingTasks = pendingTasks;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getAssignedTasks() {
        return assignedTasks;
    }

    public int getCompletedTasks() {
        return completedTasks;
    }

    public int getPendingTasks() {
        return pendingTasks;
    }

    public String getWorkloadStatus() {

        if (assignedTasks >= 4) {
            return "High";
        } else if (assignedTasks >= 2) {
            return "Moderate";
        } else {
            return "Normal";
        }
    }
}