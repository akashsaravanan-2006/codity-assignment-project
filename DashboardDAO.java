package com.scheduler.dao;

import com.scheduler.config.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardDAO {

    public int getTotalProjects() {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM projects";

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return 0;

    }

    public int getTotalQueues() {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM queues";

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return 0;

    }

    public int getTotalJobs() {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM jobs";

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return 0;

    }

    public int getTotalWorkers() {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM workers";

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return 0;

    }

    public int getCompletedJobs() {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM jobs WHERE status='Completed'";

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return 0;

    }

    public int getFailedJobs() {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM jobs WHERE status='Failed'";

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return 0;

    }

}