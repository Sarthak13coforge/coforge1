package com.coforge.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteCustomerServlet")
public class DeleteCustomerServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    static Connection con = null;

    @Override
    public void init() throws ServletException {
        super.init();

        ServletContext context = getServletContext();

        try {
            Class.forName(context.getInitParameter("driver"));

            con = DriverManager.getConnection(
                    context.getInitParameter("url"),
                    context.getInitParameter("uname"),
                    context.getInitParameter("pwd"));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String query = "delete from customer where cid=?";

        try {

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1,
                    Integer.parseInt(request.getParameter("cid")));

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        RequestDispatcher rd =
                request.getRequestDispatcher("CustomerDetailsServlet");
        rd.forward(request, response);

    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }

}