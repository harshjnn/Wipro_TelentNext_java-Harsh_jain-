package com.empmgr.servlet;

import com.empmgr.dao.EmployeeDAO;
import com.empmgr.model.Employee;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class UpdateEmployeeServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            Long id = Long.parseLong(req.getParameter("id"));
            EmployeeDAO dao = new EmployeeDAO();
            Employee e = dao.getById(id);
            if (e == null) {
                req.setAttribute("error", "Employee not found");
                req.getRequestDispatcher("message.jsp").forward(req, resp);
                return;
            }
            e.setName(req.getParameter("name"));
            e.setCity(req.getParameter("city"));
            e.setEmail(req.getParameter("email"));
            e.setMobileNo(req.getParameter("mobile"));

            dao.updateEmployee(e);
            req.setAttribute("message", "Employee updated successfully.");
            req.getRequestDispatcher("message.jsp").forward(req, resp);
        } catch (Exception ex) {
            req.setAttribute("error", "Error updating: " + ex.getMessage());
            req.getRequestDispatcher("message.jsp").forward(req, resp);
        }
    }
}
