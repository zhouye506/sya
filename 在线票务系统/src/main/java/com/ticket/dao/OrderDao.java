package com.ticket.dao;

import com.ticket.entity.Order;
import com.ticket.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {

    public boolean insert(Order order) {
        String sql = "INSERT INTO orders (order_no, user_id, activity_id, quantity, total_price, status) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, order.getOrderNo());
            ps.setInt(2, order.getUserId());
            ps.setInt(3, order.getActivityId());
            ps.setInt(4, order.getQuantity());
            ps.setBigDecimal(5, order.getTotalPrice());
            ps.setString(6, order.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
        return false;
    }

    public List<Order> findByUserId(Integer userId) {
        String sql = "SELECT o.*, a.name as activity_name, a.ticket_type FROM orders o " +
                     "LEFT JOIN activities a ON o.activity_id = a.id " +
                     "WHERE o.user_id = ? ORDER BY o.create_time DESC";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<Order> list = new ArrayList<>();
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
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

    public List<Order> findAll() {
        String sql = "SELECT o.*, a.name as activity_name, a.ticket_type, u.username FROM orders o " +
                     "LEFT JOIN activities a ON o.activity_id = a.id " +
                     "LEFT JOIN users u ON o.user_id = u.id " +
                     "ORDER BY o.create_time DESC";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<Order> list = new ArrayList<>();
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Order order = mapRow(rs);
                order.setUsername(rs.getString("username"));
                list.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return list;
    }

    private Order mapRow(ResultSet rs) throws SQLException {
        Order order = new Order();
        order.setId(rs.getInt("id"));
        order.setOrderNo(rs.getString("order_no"));
        order.setUserId(rs.getInt("user_id"));
        order.setActivityId(rs.getInt("activity_id"));
        order.setQuantity(rs.getInt("quantity"));
        order.setTotalPrice(rs.getBigDecimal("total_price"));
        order.setStatus(rs.getString("status"));
        order.setCreateTime(rs.getTimestamp("create_time"));
        try {
            order.setActivityName(rs.getString("activity_name"));
            order.setTicketType(rs.getString("ticket_type"));
        } catch (SQLException ignored) {}
        return order;
    }
}
