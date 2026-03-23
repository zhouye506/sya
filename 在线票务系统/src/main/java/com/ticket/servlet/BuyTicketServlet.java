package com.ticket.servlet;

import com.ticket.dao.ActivityDao;
import com.ticket.entity.Activity;
import com.ticket.entity.User;
import com.ticket.service.TicketService;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/buy")
public class BuyTicketServlet extends HttpServlet {
    private ActivityDao activityDao = new ActivityDao();
    private TicketService ticketService = TicketService.getInstance();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        if (idStr == null) {
            resp.sendRedirect(req.getContextPath() + "/activities");
            return;
        }
        
        Activity activity = activityDao.findById(Integer.parseInt(idStr));
        req.setAttribute("activity", activity);
        req.getRequestDispatcher("/WEB-INF/views/buy.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        req.setCharacterEncoding("UTF-8");
        
        User user = (User) req.getSession().getAttribute("user");
        String activityIdStr = req.getParameter("activityId");
        String quantityStr = req.getParameter("quantity");
        String simulateStr = req.getParameter("simulate");
        String threadCountStr = req.getParameter("threadCount");

        Map<String, Object> result = new HashMap<>();
        PrintWriter out = resp.getWriter();

        try {
            int activityId = Integer.parseInt(activityIdStr);
            int quantity = quantityStr != null ? Integer.parseInt(quantityStr) : 1;

            // 判断是否是模拟并发购票
            if ("true".equals(simulateStr)) {
                int threadCount = threadCountStr != null ? Integer.parseInt(threadCountStr) : 10;
                TicketService.ConcurrentResult concurrentResult = 
                    ticketService.simulateConcurrentBuy(user.getId(), activityId, threadCount);
                
                result.put("success", true);
                result.put("message", "并发模拟完成");
                result.put("successCount", concurrentResult.successCount);
                result.put("failCount", concurrentResult.failCount);
                result.put("timeMs", concurrentResult.timeMs);
            } else {
                String buyResult = ticketService.buyTicket(user.getId(), activityId, quantity);
                if (buyResult.startsWith("success:")) {
                    String orderNo = buyResult.substring(8);
                    result.put("success", true);
                    result.put("message", "购票成功！订单号：" + orderNo);
                    result.put("orderNo", orderNo);
                } else {
                    result.put("success", false);
                    result.put("message", buyResult);
                }
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "系统错误：" + e.getMessage());
        }

        out.print(gson.toJson(result));
        out.flush();
    }
}
