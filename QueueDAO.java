package com.scheduler.dao;

import com.scheduler.config.DBConnection;
import com.scheduler.model.Queue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class QueueDAO {

    public boolean addQueue(Queue queue) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "INSERT INTO queues(queue_name,priority,status) VALUES(?,?,?)";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, queue.getQueueName());
            ps.setInt(2, queue.getPriority());
            ps.setString(3, queue.getStatus());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }
    public List<Queue> getAllQueues() {

        List<Queue> queueList = new ArrayList<>();

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT * FROM queues";

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            while (resultSet.next()) {

                Queue queue = new Queue();

                queue.setId(resultSet.getInt("id"));
                queue.setQueueName(resultSet.getString("queue_name"));
                queue.setPriority(resultSet.getInt("priority"));
                queue.setStatus(resultSet.getString("status"));

                queueList.add(queue);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return queueList;
    }
    public boolean updateQueue(Queue queue) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "UPDATE queues SET queue_name=?, priority=?, status=? WHERE id=?";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, queue.getQueueName());
            ps.setInt(2, queue.getPriority());
            ps.setString(3, queue.getStatus());
            ps.setInt(4, queue.getId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }
    public boolean deleteQueue(int id) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "DELETE FROM queues WHERE id=?";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }
    public Queue searchQueue(int id) {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT * FROM queues WHERE id=?";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Queue queue = new Queue();

                queue.setId(rs.getInt("id"));
                queue.setQueueName(rs.getString("queue_name"));
                queue.setPriority(rs.getInt("priority"));
                queue.setStatus(rs.getString("status"));

                return queue;
            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;
    }
}