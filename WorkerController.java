package com.scheduler.controller;

import com.scheduler.dao.WorkerDAO;
import com.scheduler.model.Worker;
import java.util.List;

public class WorkerController {

    public boolean createWorker(String workerName,
                                String workerType,
                                String status){

        Worker worker = new Worker();

        worker.setWorkerName(workerName);
        worker.setWorkerType(workerType);
        worker.setStatus(status);

        WorkerDAO dao = new WorkerDAO();

        return dao.addWorker(worker);

    }
    public List<Worker> getWorkers() {

        WorkerDAO dao = new WorkerDAO();

        return dao.getAllWorkers();

    }
    public boolean updateWorker(int id,
                                String workerName,
                                String workerType,
                                String status) {

        Worker worker = new Worker();

        worker.setId(id);
        worker.setWorkerName(workerName);
        worker.setWorkerType(workerType);
        worker.setStatus(status);

        WorkerDAO dao = new WorkerDAO();

        return dao.updateWorker(worker);
    }
    public boolean deleteWorker(int id) {

        WorkerDAO dao = new WorkerDAO();

        return dao.deleteWorker(id);
    }
    public Worker searchWorker(int id) {

        WorkerDAO dao = new WorkerDAO();

        return dao.searchWorker(id);
    }

}