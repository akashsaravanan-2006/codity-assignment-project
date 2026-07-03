package com.scheduler.controller;

import com.scheduler.dao.ExecutionLogDAO;
import com.scheduler.model.ExecutionLog;

import java.sql.Timestamp;

public class ExecutionLogController {

    public boolean createExecutionLog(String jobName,
                                      String workerName,
                                      Timestamp startTime,
                                      Timestamp endTime,
                                      String status) {

        ExecutionLog log = new ExecutionLog();

        log.setJobName(jobName);
        log.setWorkerName(workerName);
        log.setStartTime(startTime);
        log.setEndTime(endTime);
        log.setStatus(status);

        ExecutionLogDAO dao = new ExecutionLogDAO();

        return dao.addExecutionLog(log);
    }
}