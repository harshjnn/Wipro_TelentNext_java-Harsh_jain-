package com.empmgr.servlet;

import com.empmgr.dao.EmployeeDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class ConfirmDeleteServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        try {
            Long id = Long.parseLong(idStr);
            new EmployeeDAO().deleteById(id);
            req.setAttribute("message", "Employee with ID " + id + " deleted successfully.");
            req.getRequestDispatcher("message.jsp").forward(req, resp);
        } catch (Exception ex) {
            req.setAttribute("error", "Error deleting: " + ex.getMessage());
            req.getRequestDispatcher("message.jsp").forward(req, resp);
        }
    }
}
