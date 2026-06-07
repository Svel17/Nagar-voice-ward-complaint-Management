package com.mycompany.nagarvoice;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateFundStatusServlet")
public class UpdateFundStatusServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int requestId = Integer.parseInt(
                    request.getParameter("id"));

            String status =
                    request.getParameter("status");

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "UPDATE fund_requests SET status=? WHERE request_id=?");

            ps.setString(1, status);
            ps.setInt(2, requestId);

            ps.executeUpdate();

            response.sendRedirect("ViewFundRequestsServlet");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}