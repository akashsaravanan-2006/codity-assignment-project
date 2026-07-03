package com.scheduler.api;

import com.scheduler.controller.DeadLetterQueueController;

import java.sql.Timestamp;

public class DeadLetterQueueAPI {

    private DeadLetterQueueController controller =
            new DeadLetterQueueController();

    public boolean addDeadLetter(String jobName,
                                 String reason,
                                 Timestamp failedTime,
                                 String status) {

        return controller.createDeadLetter(jobName,
                reason,
                failedTime,
                status);

    }

}