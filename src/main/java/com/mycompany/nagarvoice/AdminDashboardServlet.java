package com.mycompany.nagarvoice;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AdminDashboardServlet")
public class AdminDashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        try {

            Connection con = DBConnection.getConnection();

            int total = 0;
            int pending = 0;
            int completed = 0;

            PreparedStatement ps1 =
                    con.prepareStatement(
                    "SELECT COUNT(*) FROM complaints");

            ResultSet rs1 = ps1.executeQuery();

            if(rs1.next()) {
                total = rs1.getInt(1);
            }

            PreparedStatement ps2 =
                    con.prepareStatement(
                    "SELECT COUNT(*) FROM complaints WHERE status='Pending'");

            ResultSet rs2 = ps2.executeQuery();

            if(rs2.next()) {
                pending = rs2.getInt(1);
            }

            PreparedStatement ps3 =
                    con.prepareStatement(
                    "SELECT COUNT(*) FROM complaints WHERE status='Completed'");

            ResultSet rs3 = ps3.executeQuery();

            if(rs3.next()) {
                completed = rs3.getInt(1);
            }

            out.println("<h1>Counselor Dashboard</h1>");

            out.println("<h2>Ward Complaints : " + total + "</h2>");

            out.println("<h2>Pending Complaints : " + pending + "</h2>");

            out.println("<h2>Resloved Complaints : " + completed + "</h2>");

            out.println("<br>");

            out.println("<a href='ViewComplaintsServlet'>");
            out.println("<button>View Ward Complaints</button>");
            out.println("</a>");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}