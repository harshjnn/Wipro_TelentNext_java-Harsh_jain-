package com.empmgr.servlet;

import com.empmgr.dao.EmployeeDAO;
import com.empmgr.model.Employee;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class DeleteEmployeeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("delete-employee.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        try {
            Long id = Long.parseLong(idStr);
            Employee e = new EmployeeDAO().getById(id);
            if (e == null) {
                req.setAttribute("error", "No employee found with ID: " + id);
                req.getRequestDispatcher("delete-employee.jsp").forward(req, resp);
                return;
            }
            req.setAttribute("employee", e);
            req.getRequestDispatcher("delete-confirm.jsp").forward(req, resp);
        } catch (NumberFormatException ex) {
            req.setAttribute("error", "Invalid ID");
            req.getRequestDispatcher("delete-employee.jsp").forward(req, resp);
        }
    }
}
