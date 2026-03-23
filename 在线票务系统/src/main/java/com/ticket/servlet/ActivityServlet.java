package com.ticket.servlet;

import com.ticket.dao.ActivityDao;
import com.ticket.entity.Activity;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/activities")
public class ActivityServlet extends HttpServlet {
    private ActivityDao activityDao = new ActivityDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String name = req.getParameter("name");
        String date = req.getParameter("date");

        List<Activity> activities;
        if ((name != null && !name.isEmpty()) || (date != null && !date.isEmpty())) {
            activities = activityDao.search(name, date);
        } else {
            activities = activityDao.findActiveActivities();
        }

        req.setAttribute("activities", activities);
        req.setAttribute("searchName", name);
        req.setAttribute("searchDate", date);
        req.getRequestDispatcher("/WEB-INF/views/activities.jsp").forward(req, resp);
    }
}
