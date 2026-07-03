package com.scheduler.dao;

import com.scheduler.config.DBConnection;
import com.scheduler.model.Job;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class JobDAO {

    public boolean addJob(Job job) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "INSERT INTO jobs(job_name,queue_name,priority,status) VALUES(?,?,?,?)";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, job.getJobName());
            ps.setString(2, job.getQueueName());
            ps.setInt(3, job.getPriority());
            ps.setString(4, job.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }
    public List<Job> getAllJobs() {

        List<Job> jobList = new ArrayList<>();

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT * FROM jobs";

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Job job = new Job();

                job.setId(rs.getInt("id"));
                job.setJobName(rs.getString("job_name"));
                job.setQueueName(rs.getString("queue_name"));
                job.setPriority(rs.getInt("priority"));
                job.setStatus(rs.getString("status"));

                jobList.add(job);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return jobList;

    }
    public boolean updateJob(Job job){

        try{

            Connection connection = DBConnection.getConnection();

            String sql = "UPDATE jobs SET job_name=?, queue_name=?, priority=?, status=? WHERE id=?";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, job.getJobName());
            ps.setString(2, job.getQueueName());
            ps.setInt(3, job.getPriority());
            ps.setString(4, job.getStatus());
            ps.setInt(5, job.getId());

            return ps.executeUpdate() > 0;

        }catch(Exception e){

            e.printStackTrace();

        }

        return false;

    }
    public boolean deleteJob(int id){

        try{

            Connection connection = DBConnection.getConnection();

            String sql="DELETE FROM jobs WHERE id=?";

            PreparedStatement ps=connection.prepareStatement(sql);

            ps.setInt(1,id);

            return ps.executeUpdate()>0;

        }catch(Exception e){

            e.printStackTrace();

        }

        return false;

    }
    public Job searchJob(int id){

        try{

            Connection connection=DBConnection.getConnection();

            String sql="SELECT * FROM jobs WHERE id=?";

            PreparedStatement ps=connection.prepareStatement(sql);

            ps.setInt(1,id);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                Job job=new Job();

                job.setId(rs.getInt("id"));
                job.setJobName(rs.getString("job_name"));
                job.setQueueName(rs.getString("queue_name"));
                job.setPriority(rs.getInt("priority"));
                job.setStatus(rs.getString("status"));

                return job;

            }

        }catch(Exception e){

            e.printStackTrace();

        }

        return null;

    }
}