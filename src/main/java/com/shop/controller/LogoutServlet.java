package com.shop.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    protected void doGet(HttpServletRequest q, HttpServletResponse p) throws IOException {
        HttpSession s = q.getSession(false);
        if (s != null) s.invalidate();
        p.sendRedirect(q.getContextPath() + "/login");
    }
}
