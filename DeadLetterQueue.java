package com.scheduler.model;

import java.sql.Timestamp;

public class DeadLetterQueue {

    private int id;
    private String jobName;
    private String reason;
    private Timestamp failedTime;
    private String status;

    public DeadLetterQueue() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Timestamp getFailedTime() {
        return failedTime;
    }

    public void setFailedTime(Timestamp failedTime) {
        this.failedTime = failedTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}