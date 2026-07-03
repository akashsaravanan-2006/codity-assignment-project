package com.scheduler.controller;

import com.scheduler.dao.RetryPolicyDAO;
import com.scheduler.model.RetryPolicy;

public class RetryPolicyController {

    public boolean createRetryPolicy(int maxRetries,
                                     int retryDelay,
                                     String strategy) {

        RetryPolicy policy = new RetryPolicy();

        policy.setMaxRetries(maxRetries);
        policy.setRetryDelay(retryDelay);
        policy.setStrategy(strategy);

        RetryPolicyDAO dao = new RetryPolicyDAO();

        return dao.addRetryPolicy(policy);
    }
}