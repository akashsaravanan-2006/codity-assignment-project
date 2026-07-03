package com.scheduler.test;

import com.scheduler.controller.WorkerController;

public class DeleteWorkerTest {

    public static void main(String[] args) {

        WorkerController controller = new WorkerController();

        boolean status = controller.deleteWorker(1);

        if (status) {

            System.out.println("Worker Deleted Successfully");

        } else {

            System.out.println("Worker Delete Failed");

        }
    }
}