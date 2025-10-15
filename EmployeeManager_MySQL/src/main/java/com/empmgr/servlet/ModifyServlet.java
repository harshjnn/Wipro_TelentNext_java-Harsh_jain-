package com.empmgr.servlet;

import com.empmgr.dao.EmployeeDAO;
import com.empmgr.model.Employee;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class ModifyServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Object empIdObj = (session!=null)? session.getAttribute("empId") : null;

        if (empIdObj == null) {
            req.setAttribute("error", "No employee id in session. Enter id below.");
            req.getRequestDispatcher("modify-lookup.jsp").forward(req, resp);
            return;
        }

        Long empId = Long.parseLong(empIdObj.toString());
        Employee e = new EmployeeDAO().getById(empId);
        req.setAttribute("employee", e);
        req.getRequestDispatcher("modify-employee.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        try {
            Long empId = Long.parseLong(id);
            Employee e = new EmployeeDAO().getById(empId);
            if (e == null) {
                req.setAttribute("error", "No employee with id " + id);
                req.getRequestDispatcher("modify-lookup.jsp").forward(req, resp);
                return;
            }
            req.setAttribute("employee", e);
            req.getRequestDispatcher("modify-employee.jsp").forward(req, resp);
        } catch (NumberFormatException ex) {
            req.setAttribute("error", "Invalid id");
            req.getRequestDispatcher("modify-lookup.jsp").forward(req, resp);
        }
    }
}
