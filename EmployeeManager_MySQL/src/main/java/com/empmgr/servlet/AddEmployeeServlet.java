package com.empmgr.servlet;

import com.empmgr.dao.EmployeeDAO;
import com.empmgr.model.Employee;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class AddEmployeeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("add-employee.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        String gender = req.getParameter("gender");
        String designation = req.getParameter("designation");
        String salaryStr = req.getParameter("salary");
        String city = req.getParameter("city");
        String email = req.getParameter("email");
        String mobile = req.getParameter("mobile");

        if (name == null || name.trim().isEmpty()) {
            req.setAttribute("error", "Name required");
            req.getRequestDispatcher("add-employee.jsp").forward(req, resp);
            return;
        }

        Double salary = 0.0;
        try { salary = Double.parseDouble(salaryStr); } catch (Exception ex) { salary = 0.0; }

        Employee e = new Employee();
        e.setName(name);
        e.setGender(gender);
        e.setDesignation(designation);
        e.setSalary(salary);
        e.setCity(city);
        e.setEmail(email);
        e.setMobileNo(mobile);

        Long id = new EmployeeDAO().addEmployee(e);
        req.setAttribute("message", "Employee added successfully with ID: " + id);
        req.getRequestDispatcher("message.jsp").forward(req, resp);
    }
}
