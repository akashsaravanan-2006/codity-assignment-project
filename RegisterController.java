package com.scheduler.controller;

import com.scheduler.dao.UserDAO;
import com.scheduler.model.User;

public class RegisterController {

    public boolean registerUser(String fullName,
                                String email,
                                String password) {

        User user = new User();

        user.setFullName(fullName);
        user.setEmail(email);
        user.setPassword(password);

        UserDAO dao = new UserDAO();

        return dao.registerUser(user);
    }
}