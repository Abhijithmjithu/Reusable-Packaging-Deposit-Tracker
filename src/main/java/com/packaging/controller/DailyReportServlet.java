
package com.packaging.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.packaging.dao.DailyReportDAO;

@WebServlet("/DailyReportServlet")
public class DailyReportServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        if (req.getSession().getAttribute("staffId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        DailyReportDAO dao = new DailyReportDAO();

        Map<String, Object> report = dao.getDailyReport();

        req.setAttribute("dailyReport", report);
        req.setAttribute("reportDate", LocalDate.now());

        req.getRequestDispatcher("daily-report.jsp").forward(req, resp);
    }
}
