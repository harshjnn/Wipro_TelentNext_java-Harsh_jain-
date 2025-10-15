package com.empmgr.servlet;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class LoginServlet extends HttpServlet {
    private static final String USER = "admin";
    private static final String PASS = "abc";

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String u = req.getParameter("username");
        String p = req.getParameter("password");

        if (USER.equals(u) && PASS.equals(p)) {
            HttpSession session = req.getSession(true);
            session.setAttribute("username", u);
            // For demo: set empId to 1 (replace with real login mapping)
            session.setAttribute("empId", "1");
            resp.sendRedirect("menu.jsp");
        } else {
            req.setAttribute("error", "Invalid credentials");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }
}
