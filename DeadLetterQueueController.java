package com.scheduler.controller;

import com.scheduler.dao.DeadLetterQueueDAO;
import com.scheduler.model.DeadLetterQueue;

import java.sql.Timestamp;

public class DeadLetterQueueController {

    public boolean createDeadLetter(String jobName,
                                    String reason,
                                    Timestamp failedTime,
                                    String status) {

        DeadLetterQueue deadLetter = new DeadLetterQueue();

        deadLetter.setJobName(jobName);
        deadLetter.setReason(reason);
        deadLetter.setFailedTime(failedTime);
        deadLetter.setStatus(status);

        DeadLetterQueueDAO dao = new DeadLetterQueueDAO();

        return dao.addDeadLetter(deadLetter);
    }
}