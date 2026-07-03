package com.scheduler.dao;

import com.scheduler.config.DBConnection;
import com.scheduler.model.RetryPolicy;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RetryPolicyDAO {

    public boolean addRetryPolicy(RetryPolicy policy) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql =
                    "INSERT INTO retry_policy(max_retries,retry_delay,strategy) VALUES(?,?,?)";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setInt(1, policy.getMaxRetries());
            ps.setInt(2, policy.getRetryDelay());
            ps.setString(3, policy.getStrategy());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }
}