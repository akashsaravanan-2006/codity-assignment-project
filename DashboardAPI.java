package com.scheduler.api;

import com.scheduler.controller.DashboardController;

public class DashboardAPI {

    private DashboardController controller = new DashboardController();

    public void showDashboard() {

        controller.showDashboard();

    }
}