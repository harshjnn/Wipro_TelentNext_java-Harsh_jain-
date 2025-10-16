package com.empmgr.servlet;

import com.empmgr.dao.EmployeeDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import com.empmgr.model.Employee;

public class SelectAllServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Employee> list = new EmployeeDAO().getAll();
        req.setAttribute("employees", list);
        req.getRequestDispatcher("all-employees.jsp").forward(req, resp);
    }
}
