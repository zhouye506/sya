package com.ticket.dao;

import com.ticket.entity.TransactionLog;
import com.ticket.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionLogDao {

    public boolean insert(TransactionLog log) {
        String sql = "INSERT INTO transaction_logs (user_id, activity_id, order_no, action, result, message) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, log.getUserId());
            ps.setInt(2, log.getActivityId());
            ps.setString(3, log.getOrderNo());
            ps.setString(4, log.getAction());
            ps.setString(5, log.getResult());
            ps.setString(6, log.getMessage());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
        return false;
    }

    public List<TransactionLog> findAll() {
        String sql = "SELECT t.*, u.username, a.name as activity_name FROM transaction_logs t " +
                     "LEFT JOIN users u ON t.user_id = u.id " +
                     "LEFT JOIN activities a ON t.activity_id = a.id " +
                     "ORDER BY t.create_time DESC";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<TransactionLog> list = new ArrayList<>();
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return list;
    }

    public List<TransactionLog> findByResult(String result) {
        String sql = "SELECT t.*, u.username, a.name as activity_name FROM transaction_logs t " +
                     "LEFT JOIN users u ON t.user_id = u.id " +
                     "LEFT JOIN activities a ON t.activity_id = a.id " +
                     "WHERE t.result = ? ORDER BY t.create_time DESC";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<TransactionLog> list = new ArrayList<>();
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, result);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return list;
    }

    private TransactionLog mapRow(ResultSet rs) throws SQLException {
        TransactionLog log = new TransactionLog();
        log.setId(rs.getInt("id"));
        log.setUserId(rs.getInt("user_id"));
        log.setActivityId(rs.getInt("activity_id"));
        log.setOrderNo(rs.getString("order_no"));
        log.setAction(rs.getString("action"));
        log.setResult(rs.getString("result"));
        log.setMessage(rs.getString("message"));
        log.setCreateTime(rs.getTimestamp("create_time"));
        try {
            log.setUsername(rs.getString("username"));
            log.setActivityName(rs.getString("activity_name"));
        } catch (SQLException ignored) {}
        return log;
    }
}
