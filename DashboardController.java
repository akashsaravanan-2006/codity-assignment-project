package com.scheduler.controller;

import com.scheduler.dao.DashboardDAO;

public class DashboardController {

    DashboardDAO dao = new DashboardDAO();

    public void showDashboard() {

        System.out.println("========= DASHBOARD =========");

        System.out.println("Total Projects : " + dao.getTotalProjects());

        System.out.println("Total Queues   : " + dao.getTotalQueues());

        System.out.println("Total Jobs     : " + dao.getTotalJobs());

        System.out.println("Total Workers  : " + dao.getTotalWorkers());

        System.out.println("Completed Jobs : " + dao.getCompletedJobs());

        System.out.println("Failed Jobs    : " + dao.getFailedJobs());

    }

}