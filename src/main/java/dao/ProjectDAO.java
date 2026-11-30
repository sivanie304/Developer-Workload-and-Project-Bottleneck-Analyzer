package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Project;
import model.ProjectProgress;
import util.DBConnection;
public class ProjectDAO {
    public List<Project> getAllProjects() {

    List<Project> projects = new ArrayList<>();

    String sql = "SELECT * FROM Projects";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Project project = new Project(
                rs.getInt("project_id"),
                rs.getString("project_name"),
                rs.getString("description"),
                rs.getDate("start_date"),
                rs.getDate("end_date"),
                rs.getString("status")
            );

            projects.add(project);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return projects;
   }
   
public Project getProjectById(int projectId) {

    Project project = null;

    String sql = "SELECT * FROM Projects WHERE project_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, projectId);

        ResultSet resultSet = statement.executeQuery();

        if (resultSet.next()) {

            project = new Project(
                resultSet.getInt("project_id"),
                resultSet.getString("project_name"),
                resultSet.getString("description"),
                resultSet.getDate("start_date"),
                resultSet.getDate("end_date"),
                resultSet.getString("status")
            );
        }

    } catch (SQLException e) {

        e.printStackTrace();
    }

    return project;
    }

   public boolean addProject(Project project) {

    String sql = "INSERT INTO Projects "
               + "(project_name, description, start_date, end_date, status) "
               + "VALUES (?, ?, ?, ?, ?)";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, project.getProjectName());
        ps.setString(2, project.getDescription());
        ps.setDate(3, project.getStartDate());
        ps.setDate(4, project.getEndDate());
        ps.setString(5, project.getStatus());

        int rowsInserted = ps.executeUpdate();

        return rowsInserted > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
   }
   public boolean updateProject(Project project) {

    String sql = "UPDATE Projects SET "
               + "project_name = ?, "
               + "description = ?, "
               + "start_date = ?, "
               + "end_date = ?, "
               + "status = ? "
               + "WHERE project_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, project.getProjectName());
        ps.setString(2, project.getDescription());
        ps.setDate(3, project.getStartDate());
        ps.setDate(4, project.getEndDate());
        ps.setString(5, project.getStatus());
        ps.setInt(6, project.getProjectId());

        int rowsUpdated = ps.executeUpdate();

        return rowsUpdated > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
    }
    public boolean deleteProject(int projectId) {

    String sql = "DELETE FROM Projects WHERE project_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, projectId);

        int rowsDeleted = ps.executeUpdate();

        return rowsDeleted > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
   }
   public int getTotalProjects() {

    int totalProjects = 0;

    String sql = "SELECT COUNT(*) FROM Projects";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            totalProjects = rs.getInt(1);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return totalProjects;
    }
    public List<ProjectProgress> getProjectProgress() {

    List<ProjectProgress> progressList = new ArrayList<>();

    String sql = "SELECT p.project_name, "
               + "COUNT(t.task_id) AS total_tasks, "
               + "SUM(CASE WHEN t.progress = 100 "
               + "THEN 1 ELSE 0 END) AS completed_tasks, "
               + "ROUND(COALESCE(AVG(t.progress), 0), 2) "
               + "AS progress_percentage "
               + "FROM Projects p "
               + "LEFT JOIN Tasks t ON p.project_id = t.project_id "
               + "GROUP BY p.project_id, p.project_name "
               + "ORDER BY p.project_id";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            ProjectProgress progress = new ProjectProgress(
                rs.getString("project_name"),
                rs.getInt("total_tasks"),
                rs.getInt("completed_tasks"),
                rs.getDouble("progress_percentage")
            );

            progressList.add(progress);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return progressList;
    }
}
