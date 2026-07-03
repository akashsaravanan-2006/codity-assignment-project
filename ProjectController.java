package com.scheduler.controller;

import com.scheduler.dao.ProjectDAO;
import com.scheduler.model.Project;
import java.util.List;

public class ProjectController {
    public List<Project> getProjects(){

        ProjectDAO dao = new ProjectDAO();

        return dao.getAllProjects();

    }
    public boolean updateProject(int id,
                                 String name,
                                 String description,
                                 String status) {

        Project project = new Project();

        project.setId(id);
        project.setProjectName(name);
        project.setDescription(description);
        project.setStatus(status);

        ProjectDAO dao = new ProjectDAO();

        return dao.updateProject(project);
    }
    public boolean createProject(String name,
                                 String description,
                                 String status) {

        Project project = new Project();

        project.setProjectName(name);
        project.setDescription(description);
        project.setStatus(status);

        ProjectDAO dao = new ProjectDAO();

        return dao.addProject(project);
    }
    public boolean deleteProject(int id) {

        ProjectDAO dao = new ProjectDAO();

        return dao.deleteProject(id);

    }
    public Project searchProject(int id) {

        ProjectDAO dao = new ProjectDAO();

        return dao.searchProject(id);
    }
}