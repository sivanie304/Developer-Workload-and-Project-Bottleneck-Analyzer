package model;

public class ProjectProgress {

    private String projectName;
    private int totalTasks;
    private int completedTasks;
    private double progressPercentage;

    public ProjectProgress(String projectName,
                           int totalTasks,
                           int completedTasks,
                           double progressPercentage) {

        this.projectName = projectName;
        this.totalTasks = totalTasks;
        this.completedTasks = completedTasks;
        this.progressPercentage = progressPercentage;
    }

    public String getProjectName() {
        return projectName;
    }

    public int getTotalTasks() {
        return totalTasks;
    }

    public int getCompletedTasks() {
        return completedTasks;
    }

    public double getProgressPercentage() {
        return progressPercentage;
    }
}