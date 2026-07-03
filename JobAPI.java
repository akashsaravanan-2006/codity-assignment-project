package com.scheduler.api;

import com.scheduler.controller.JobController;
import com.scheduler.model.Job;
import java.util.List;

public class JobAPI {

    private JobController controller = new JobController();

    public String addJob(String jobName, String status) {

        boolean result = controller.createJob(jobName, status);

        return result ? "SUCCESS" : "FAILED";
    }

    public List<Job> getAllJobs() {
        return controller.getJobs();
    }

    public boolean updateJob(int id, String jobName, String status) {
        return controller.updateJob(id, jobName, status);
    }

    public boolean deleteJob(int id) {
        return controller.deleteJob(id);
    }

    public List<Job> searchJob(String keyword) {
        return controller.searchJob(keyword);
    }
}