package com.scheduler.dao;

import com.scheduler.config.DBConnection;
import com.scheduler.model.Worker;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class WorkerDAO {

    public boolean addWorker(Worker worker){

        try{

            Connection connection = DBConnection.getConnection();

            String sql = "INSERT INTO workers(worker_name,worker_type,status) VALUES(?,?,?)";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, worker.getWorkerName());
            ps.setString(2, worker.getWorkerType());
            ps.setString(3, worker.getStatus());

            return ps.executeUpdate() > 0;

        }catch(Exception e){

            e.printStackTrace();

        }

        return false;

    }
    public List<Worker> getAllWorkers() {

        List<Worker> workerList = new ArrayList<>();

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT * FROM workers";

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Worker worker = new Worker();

                worker.setId(rs.getInt("id"));
                worker.setWorkerName(rs.getString("worker_name"));
                worker.setWorkerType(rs.getString("worker_type"));
                worker.setStatus(rs.getString("status"));

                workerList.add(worker);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return workerList;

    }
    public boolean updateWorker(Worker worker) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "UPDATE workers SET worker_name=?, worker_type=?, status=? WHERE id=?";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, worker.getWorkerName());
            ps.setString(2, worker.getWorkerType());
            ps.setString(3, worker.getStatus());
            ps.setInt(4, worker.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }
    public boolean deleteWorker(int id) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "DELETE FROM workers WHERE id=?";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }
    public Worker searchWorker(int id) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT * FROM workers WHERE id=?";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Worker worker = new Worker();

                worker.setId(rs.getInt("id"));
                worker.setWorkerName(rs.getString("worker_name"));
                worker.setWorkerType(rs.getString("worker_type"));
                worker.setStatus(rs.getString("status"));

                return worker;
            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;
    }

}