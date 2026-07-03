package com.scheduler.controller;

import com.scheduler.dao.QueueDAO;
import com.scheduler.model.Queue;
import java.util.List;

public class QueueController {

    public boolean createQueue(String queueName,
                               int priority,
                               String status) {

        Queue queue = new Queue();

        queue.setQueueName(queueName);
        queue.setPriority(priority);
        queue.setStatus(status);

        QueueDAO dao = new QueueDAO();

        return dao.addQueue(queue);
    }
    public List<Queue> getQueues() {

        QueueDAO dao = new QueueDAO();

        return dao.getAllQueues();

    }
    public boolean updateQueue(int id,
                               String queueName,
                               int priority,
                               String status) {

        Queue queue = new Queue();

        queue.setId(id);
        queue.setQueueName(queueName);
        queue.setPriority(priority);
        queue.setStatus(status);

        QueueDAO dao = new QueueDAO();

        return dao.updateQueue(queue);
    }
    public boolean deleteQueue(int id) {

        QueueDAO dao = new QueueDAO();

        return dao.deleteQueue(id);

    }
    public Queue searchQueue(int id){

        QueueDAO dao = new QueueDAO();

        return dao.searchQueue(id);

    }
}