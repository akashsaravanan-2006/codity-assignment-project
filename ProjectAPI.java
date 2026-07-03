package com.scheduler.api;

import com.scheduler.controller.ProjectController;
import com.scheduler.model.Project;

import java.util.List;

public class ProjectAPI {

    private ProjectController controller = new ProjectController();

    public String addProject(String name,
                             String description,
                             String status) {

        boolean result = controller.createProject(name, description, status);

        if (result) {
            return "SUCCESS";
        }

        return "FAILED";
    }

    public List<Project> getAllProjects() {

        return controller.getProjects();

    }

    public boolean updateProject(int id,
                                 String name,
                                 String description,
                                 String status) {

        return controller.updateProject(id, name, description, status);

    }

    public boolean deleteProject(int id) {

        return controller.deleteProject(id);

    }

    public List<Project> searchProject(String keyword) {

        return controller.searchProject(keyword);

    }
}