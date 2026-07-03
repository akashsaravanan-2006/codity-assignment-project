package com.scheduler.dao;

import com.scheduler.config.DBConnection;
import com.scheduler.model.DeadLetterQueue;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeadLetterQueueDAO {

    public boolean addDeadLetter(DeadLetterQueue deadLetter) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "INSERT INTO dead_letter_queue(job_name,reason,failed_time,status) VALUES(?,?,?,?)";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, deadLetter.getJobName());
            ps.setString(2, deadLetter.getReason());
            ps.setTimestamp(3, deadLetter.getFailedTime());
            ps.setString(4, deadLetter.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }
}