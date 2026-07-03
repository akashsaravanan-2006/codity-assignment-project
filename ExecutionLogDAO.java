package com.scheduler.dao;

import com.scheduler.config.DBConnection;
import com.scheduler.model.ExecutionLog;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ExecutionLogDAO {

    public boolean addExecutionLog(ExecutionLog log) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql =
                    "INSERT INTO execution_logs(job_name,worker_name,start_time,end_time,status) VALUES(?,?,?,?,?)";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, log.getJobName());
            ps.setString(2, log.getWorkerName());
            ps.setTimestamp(3, log.getStartTime());
            ps.setTimestamp(4, log.getEndTime());
            ps.setString(5, log.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }
}