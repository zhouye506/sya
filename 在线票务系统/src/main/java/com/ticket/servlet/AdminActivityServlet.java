package com.ticket.servlet;

import com.ticket.dao.ActivityDao;
import com.ticket.entity.Activity;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

@WebServlet("/admin/activities")
public class AdminActivityServlet extends HttpServlet {
    private ActivityDao activityDao = new ActivityDao();
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        
        if ("add".equals(action)) {
            req.getRequestDispatcher("/WEB-INF/views/admin/activity_form.jsp").forward(req, resp);
            return;
        }
        
        String name = req.getParameter("name");
        List<Activity> activities;
        if (name != null && !name.isEmpty()) {
            activities = activityDao.search(name, null);
        } else {
            activities = activityDao.findAll();
        }
        
        req.setAttribute("activities", activities);
        req.setAttribute("searchName", name);
        req.getRequestDispatcher("/WEB-INF/views/admin/activities.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        
        try {
            Activity activity = new Activity();
            activity.setName(req.getParameter("name"));
            activity.setDescription(req.getParameter("description"));
            activity.setTicketType(req.getParameter("ticketType"));
            activity.setPrice(new BigDecimal(req.getParameter("price")));
            int stock = Integer.parseInt(req.getParameter("totalStock"));
            activity.setTotalStock(stock);
            activity.setRemainStock(stock);
            activity.setStartTime(sdf.parse(req.getParameter("startTime")));
            activity.setEndTime(sdf.parse(req.getParameter("endTime")));
            activity.setStatus(req.getParameter("status"));

            if (activityDao.insert(activity)) {
                resp.sendRedirect(req.getContextPath() + "/admin/activities?msg=added");
            } else {
                req.setAttribute("error", "创建活动失败");
                req.getRequestDispatcher("/WEB-INF/views/admin/activity_form.jsp").forward(req, resp);
            }
        } catch (ParseException e) {
            req.setAttribute("error", "日期格式错误");
            req.getRequestDispatcher("/WEB-INF/views/admin/activity_form.jsp").forward(req, resp);
        }
    }
}
