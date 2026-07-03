package com.scheduler.api;

import com.scheduler.controller.WorkerController;
import com.scheduler.model.Worker;
import java.util.List;

public class WorkerAPI {

    private WorkerController controller = new WorkerController();

    public String addWorker(String workerName, String status) {

        boolean result = controller.createWorker(workerName, status);

        return result ? "SUCCESS" : "FAILED";
    }

    public List<Worker> getAllWorkers() {
        return controller.getWorkers();
    }

    public boolean updateWorker(int id, String workerName, String status) {
        return controller.updateWorker(id, workerName, status);
    }

    public boolean deleteWorker(int id) {
        return controller.deleteWorker(id);
    }

    public List<Worker> searchWorker(String keyword) {
        return controller.searchWorker(keyword);
    }
}