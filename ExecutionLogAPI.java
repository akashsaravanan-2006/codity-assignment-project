package com.scheduler.api;

import com.scheduler.controller.ExecutionLogController;

public class ExecutionLogAPI {

    private ExecutionLogController controller =
            new ExecutionLogController();

    public boolean addLog(String jobName,
                          String status,
                          String message) {

        return controller.createExecutionLog(jobName, status, message);

    }

}