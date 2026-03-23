package com.ticket.servlet;

import com.ticket.dao.TransactionLogDao;
import com.ticket.entity.TransactionLog;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.List;

@WebServlet("/admin/logs")
public class AdminLogServlet extends HttpServlet {
    private TransactionLogDao logDao = new TransactionLogDao();
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        String filter = req.getParameter("filter");

        // 导出日志
        if ("export".equals(action)) {
            exportLogs(resp, filter);
            return;
        }

        List<TransactionLog> logs;
        if ("success".equals(filter)) {
            logs = logDao.findByResult("success");
        } else if ("failed".equals(filter)) {
            logs = logDao.findByResult("failed");
        } else {
            logs = logDao.findAll();
        }

        req.setAttribute("logs", logs);
        req.setAttribute("filter", filter);
        req.getRequestDispatcher("/WEB-INF/views/admin/logs.jsp").forward(req, resp);
    }

    private void exportLogs(HttpServletResponse resp, String filter) throws IOException {
        List<TransactionLog> logs;
        String filename;
        
        if ("success".equals(filter)) {
            logs = logDao.findByResult("success");
            filename = "success_logs.csv";
        } else if ("failed".equals(filter)) {
            logs = logDao.findByResult("failed");
            filename = "failed_logs.csv";
        } else {
            logs = logDao.findAll();
            filename = "all_logs.csv";
        }

        resp.setContentType("text/csv;charset=UTF-8");
        resp.setHeader("Content-Disposition", "attachment; filename=" + filename);
        
        PrintWriter out = resp.getWriter();
        // BOM for UTF-8 Excel compatibility
        out.write('\ufeff');
        out.println("ID,用户名,活动名称,订单号,操作,结果,详情,时间");
        
        for (TransactionLog log : logs) {
            out.printf("%d,%s,%s,%s,%s,%s,%s,%s%n",
                log.getId(),
                log.getUsername() != null ? log.getUsername() : "",
                log.getActivityName() != null ? log.getActivityName() : "",
                log.getOrderNo() != null ? log.getOrderNo() : "",
                log.getAction(),
                log.getResultText(),
                log.getMessage() != null ? log.getMessage().replace(",", "，") : "",
                sdf.format(log.getCreateTime())
            );
        }
        out.flush();
    }
}
