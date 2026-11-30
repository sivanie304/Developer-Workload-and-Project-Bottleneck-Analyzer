package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.OverdueTask;
import model.Task;
import util.DBConnection;

public class TaskDAO {

    // Get all tasks
    public List<Task> getAllTasks() {

        List<Task> tasks = new ArrayList<>();

        String sql = "SELECT * FROM Tasks";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Task task = new Task(
                    rs.getInt("task_id"),
                    rs.getInt("employee_id"),
                    rs.getInt("project_id"),
                    rs.getString("task_name"),
                    rs.getString("description"),
                    rs.getString("priority"),
                    rs.getString("status"),
                    rs.getDate("due_date")
                );

                task.setProgress(rs.getInt("progress"));
                tasks.add(task);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tasks;
    }


    // Get one task using its ID
    public Task getTaskById(int taskId) {

        String sql = "SELECT * FROM Tasks WHERE task_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, taskId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Task task = new Task(
                        rs.getInt("task_id"),
                        rs.getInt("employee_id"),
                        rs.getInt("project_id"),
                        rs.getString("task_name"),
                        rs.getString("description"),
                        rs.getString("priority"),
                        rs.getString("status"),
                        rs.getDate("due_date")
                    );

                    task.setProgress(rs.getInt("progress"));

                    return task;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


    // Add a new task
    public boolean addTask(Task task) {

        String sql = "INSERT INTO Tasks "
                   + "(employee_id, project_id, task_name, description, "
                   + "priority, status, due_date) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, task.getEmployeeId());
            ps.setInt(2, task.getProjectId());
            ps.setString(3, task.getTaskName());
            ps.setString(4, task.getDescription());
            ps.setString(5, task.getPriority());
            ps.setString(6, task.getStatus());
            ps.setDate(7, task.getDueDate());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    // Update a task
    public boolean updateTask(Task task) {

        String sql = "UPDATE Tasks SET "
                   + "employee_id = ?, "
                   + "project_id = ?, "
                   + "task_name = ?, "
                   + "description = ?, "
                   + "priority = ?, "
                   + "status = ?, "
                   + "due_date = ? "
                   + "WHERE task_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, task.getEmployeeId());
            ps.setInt(2, task.getProjectId());
            ps.setString(3, task.getTaskName());
            ps.setString(4, task.getDescription());
            ps.setString(5, task.getPriority());
            ps.setString(6, task.getStatus());
            ps.setDate(7, task.getDueDate());
            ps.setInt(8, task.getTaskId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    // Delete a task
    public boolean deleteTask(int taskId) {

        String sql = "DELETE FROM Tasks WHERE task_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, taskId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    // Get total number of tasks
    public int getTotalTasks() {

        int totalTasks = 0;

        String sql = "SELECT COUNT(*) FROM Tasks";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                totalTasks = rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return totalTasks;
    }


    // Get overdue tasks
    public List<OverdueTask> getOverdueTasks() {

        List<OverdueTask> overdueList = new ArrayList<>();

        String sql = "SELECT task_name, due_date, status, "
                   + "DATEDIFF(CURDATE(), due_date) AS days_overdue "
                   + "FROM Tasks "
                   + "WHERE due_date < CURDATE() "
                   + "AND status NOT IN ('Complete', 'Completed') "
                   + "ORDER BY due_date";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                OverdueTask task = new OverdueTask(
                    rs.getString("task_name"),
                    rs.getDate("due_date"),
                    rs.getString("status"),
                    rs.getInt("days_overdue")
                );

                overdueList.add(task);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return overdueList;
    }


    // Get tasks assigned to one employee
    public List<Task> getTasksByEmployee(int employeeId) {

        List<Task> tasks = new ArrayList<>();

        String sql = "SELECT * FROM Tasks WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Task task = new Task(
                        rs.getInt("task_id"),
                        rs.getInt("employee_id"),
                        rs.getInt("project_id"),
                        rs.getString("task_name"),
                        rs.getString("description"),
                        rs.getString("priority"),
                        rs.getString("status"),
                        rs.getDate("due_date")
                    );

                    task.setProgress(rs.getInt("progress"));
                    tasks.add(task);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tasks;
    }


    // Update task progress and status by employee
    public boolean updateTaskProgress(int taskId, int employeeId,
                                      int progress, String status) {

        String sql = "UPDATE Tasks SET progress = ?, status = ? "
                   + "WHERE task_id = ? AND employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, progress);
            ps.setString(2, status);
            ps.setInt(3, taskId);
            ps.setInt(4, employeeId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

}