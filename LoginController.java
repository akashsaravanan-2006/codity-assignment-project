package com.scheduler.controller;

import com.scheduler.dao.UserDAO;

public class LoginController {

    public boolean loginUser(String email, String password) {

        UserDAO userDAO = new UserDAO();

        return userDAO.loginUser(email, password);

    }

}