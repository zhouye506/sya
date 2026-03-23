package com.ticket.dao;

import com.ticket.entity.Activity;
import com.ticket.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ActivityDao {

    public List<Activity> findActiveActivities() {
        String sql = "SELECT * FROM activities WHERE status IN ('ongoing', 'upcoming') ORDER BY start_time";
        return queryList(sql);
    }

    public List<Activity> findAll() {
        String sql = "SELECT * FROM activities ORDER BY create_time DESC";
        return queryList(sql);
    }

    public List<Activity> search(String name, String date) {
        StringBuilder sql = new StringBuilder("SELECT * FROM activities WHERE status IN ('ongoing', 'upcoming')");
        List<Object> params = new ArrayList<>();
        
        if (name != null && !name.trim().isEmpty()) {
            sql.append(" AND name LIKE ?");
            params.add("%" + name.trim() + "%");
        }
        if (date != null && !date.trim().isEmpty()) {
            sql.append(" AND DATE(start_time) = ?");
            params.add(date.trim());
        }
        sql.append(" ORDER BY start_time");
        
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<Activity> list = new ArrayList<>();
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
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

    public Activity findById(Integer id) {
        String sql = "SELECT * FROM activities WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return null;
    }

    public boolean insert(Activity activity) {
        String sql = "INSERT INTO activities (name, description, ticket_type, price, total_stock, remain_stock, start_time, end_time, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, activity.getName());
            ps.setString(2, activity.getDescription());
            ps.setString(3, activity.getTicketType());
            ps.setBigDecimal(4, activity.getPrice());
            ps.setInt(5, activity.getTotalStock());
            ps.setInt(6, activity.getRemainStock());
            ps.setTimestamp(7, new Timestamp(activity.getStartTime().getTime()));
            ps.setTimestamp(8, new Timestamp(activity.getEndTime().getTime()));
            ps.setString(9, activity.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
        return false;
    }

    public boolean decreaseStock(Integer activityId, int quantity) {
        String sql = "UPDATE activities SET remain_stock = remain_stock - ? WHERE id = ? AND remain_stock >= ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, quantity);
            ps.setInt(2, activityId);
            ps.setInt(3, quantity);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
        return false;
    }

    private List<Activity> queryList(String sql) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<Activity> list = new ArrayList<>();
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

    private Activity mapRow(ResultSet rs) throws SQLException {
        Activity activity = new Activity();
        activity.setId(rs.getInt("id"));
        activity.setName(rs.getString("name"));
        activity.setDescription(rs.getString("description"));
        activity.setTicketType(rs.getString("ticket_type"));
        activity.setPrice(rs.getBigDecimal("price"));
        activity.setTotalStock(rs.getInt("total_stock"));
        activity.setRemainStock(rs.getInt("remain_stock"));
        activity.setStartTime(rs.getTimestamp("start_time"));
        activity.setEndTime(rs.getTimestamp("end_time"));
        activity.setStatus(rs.getString("status"));
        activity.setCreateTime(rs.getTimestamp("create_time"));
        return activity;
    }
}
