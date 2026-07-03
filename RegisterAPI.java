package com.scheduler.api;

import com.scheduler.controller.RegisterController;

public class RegisterAPI {

    private final RegisterController controller = new RegisterController();

    public String register(String fullName,
                           String email,
                           String password) {

        boolean status = controller.registerUser(fullName, email, password);

        if (status) {
            return "SUCCESS";
        } else {
            return "FAILED";
        }
    }
}