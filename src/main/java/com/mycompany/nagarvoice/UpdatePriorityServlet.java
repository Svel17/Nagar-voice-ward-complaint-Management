package com.mycompany.nagarvoice;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdatePriorityServlet")
public class UpdatePriorityServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        String priority =
                request.getParameter("priority");

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "UPDATE complaints SET priority=? WHERE complaint_id=?");

            ps.setString(1, priority);
            ps.setInt(2, id);

            ps.executeUpdate();

            response.sendRedirect("ViewComplaintsServlet");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}