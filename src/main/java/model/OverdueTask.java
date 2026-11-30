package model;

import java.sql.Date;

public class OverdueTask {

    private String taskName;
    private Date dueDate;
    private String status;
    private int daysOverdue;

    public OverdueTask(String taskName, Date dueDate,
                       String status, int daysOverdue) {

        this.taskName = taskName;
        this.dueDate = dueDate;
        this.status = status;
        this.daysOverdue = daysOverdue;
    }

    public String getTaskName() {
        return taskName;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public String getStatus() {
        return status;
    }

    public int getDaysOverdue() {
        return daysOverdue;
    }
}
