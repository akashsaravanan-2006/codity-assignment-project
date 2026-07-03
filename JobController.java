package com.scheduler.controller;

import com.scheduler.dao.JobDAO;
import com.scheduler.model.Job;
import java.util.List;
public class JobController {

    public boolean createJob(String jobName,
                             String queueName,
                             int priority,
                             String status) {

        Job job = new Job();

        job.setJobName(jobName);
        job.setQueueName(queueName);
        job.setPriority(priority);
        job.setStatus(status);

        JobDAO dao = new JobDAO();

        return dao.addJob(job);
    }
    public List<Job> getJobs() {

        JobDAO dao = new JobDAO();

        return dao.getAllJobs();

    }
    public boolean updateJob(int id,
                             String jobName,
                             String queueName,
                             int priority,
                             String status){

        Job job = new Job();

        job.setId(id);
        job.setJobName(jobName);
        job.setQueueName(queueName);
        job.setPriority(priority);
        job.setStatus(status);

        JobDAO dao = new JobDAO();

        return dao.updateJob(job);

    }
    public boolean deleteJob(int id){

        JobDAO dao=new JobDAO();

        return dao.deleteJob(id);

    }
    public Job searchJob(int id){

        JobDAO dao=new JobDAO();

        return dao.searchJob(id);

    }
}