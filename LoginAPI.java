package com.scheduler.api;

import com.scheduler.controller.LoginController;

public class LoginAPI {

    private LoginController controller = new LoginController();

    public String login(String email, String password) {

        boolean status = controller.loginUser(email, password);

        if (status) {
            return "SUCCESS";
        } else {
            return "FAILED";
        }
    }
}