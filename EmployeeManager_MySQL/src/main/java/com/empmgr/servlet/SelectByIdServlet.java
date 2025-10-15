package com.empmgr.servlet;

import com.empmgr.dao.EmployeeDAO;
import com.empmgr.model.Employee;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class SelectByIdServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("select-by-id.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        try {
            Long id = Long.parseLong(idStr);
            Employee e = new EmployeeDAO().getById(id);
            req.setAttribute("employee", e);
            req.getRequestDispatcher("select-result.jsp").forward(req, resp);
        } catch (NumberFormatException ex) {
            req.setAttribute("error", "Invalid ID");
            req.getRequestDispatcher("select-by-id.jsp").forward(req, resp);
        }
    }
}
