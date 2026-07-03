package com.scheduler.dao;

import com.scheduler.config.DBConnection;
import com.scheduler.model.Project;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProjectDAO {

    public boolean addProject(Project project) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "INSERT INTO projects(project_name,description,status) VALUES(?,?,?)";

            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, project.getProjectName());
            preparedStatement.setString(2, project.getDescription());
            preparedStatement.setString(3, project.getStatus());

            int rows = preparedStatement.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public List<Project> getAllProjects() {

        List<Project> projectList = new ArrayList<>();

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT * FROM projects";

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            while(resultSet.next()){

                Project project = new Project();

                project.setId(resultSet.getInt("id"));
                project.setProjectName(resultSet.getString("project_name"));
                project.setDescription(resultSet.getString("description"));
                project.setStatus(resultSet.getString("status"));

                projectList.add(project);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return projectList;

    }
    public boolean updateProject(Project project) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "UPDATE projects SET project_name=?, description=?, status=? WHERE id=?";

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setString(1, project.getProjectName());
            preparedStatement.setString(2, project.getDescription());
            preparedStatement.setString(3, project.getStatus());
            preparedStatement.setInt(4, project.getId());

            int rows = preparedStatement.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }
    public boolean deleteProject(int id) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "DELETE FROM projects WHERE id=?";

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, id);

            int rows = preparedStatement.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }
    public Project searchProject(int id) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT * FROM projects WHERE id=?";

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, id);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                Project project = new Project();

                project.setId(resultSet.getInt("id"));
                project.setProjectName(resultSet.getString("project_name"));
                project.setDescription(resultSet.getString("description"));
                project.setStatus(resultSet.getString("status"));

                return project;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}