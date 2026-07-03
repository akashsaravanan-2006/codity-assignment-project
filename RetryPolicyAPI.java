package com.scheduler.api;

import com.scheduler.controller.RetryPolicyController;

public class RetryPolicyAPI {

    private RetryPolicyController controller =
            new RetryPolicyController();

    public boolean addRetryPolicy(String jobName,
                                  int maxRetry,
                                  int retryInterval) {

        return controller.createRetryPolicy(jobName,
                maxRetry,
                retryInterval);

    }

}