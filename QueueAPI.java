package com.scheduler.api;

import com.scheduler.controller.QueueController;
import com.scheduler.model.Queue;

import java.util.List;

public class QueueAPI {

    private QueueController controller = new QueueController();

    public String addQueue(String queueName,
                           String priority) {

        boolean result = controller.createQueue(queueName, priority);

        if (result) {
            return "SUCCESS";
        }

        return "FAILED";
    }

    public List<Queue> getAllQueues() {

        return controller.getQueues();

    }

    public boolean updateQueue(int id,
                               String queueName,
                               String priority) {

        return controller.updateQueue(id, queueName, priority);

    }

    public boolean deleteQueue(int id) {

        return controller.deleteQueue(id);

    }

    public List<Queue> searchQueue(String keyword) {

        return controller.searchQueue(keyword);

    }

}