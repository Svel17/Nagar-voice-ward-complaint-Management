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

@WebServlet("/MyComplaintsServlet")
public class MyComplaintsServlet extends HttpServlet {

protected void doGet(HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    response.setContentType("text/html");

    PrintWriter out = response.getWriter();

    out.println("<html>");
    out.println("<head>");
    out.println("<title>My Complaints</title>");

    out.println("<style>");

    out.println("body{font-family:Arial;background:linear-gradient(to right,#e3f2fd,#f5f5f5);margin:0;}");

    out.println(".header{background:#003366;color:white;text-align:center;padding:20px;}");

    out.println(".container{width:90%;margin:30px auto;background:white;padding:20px;border-radius:15px;box-shadow:0 0 15px rgba(0,0,0,0.2);}");

    out.println("table{width:100%;border-collapse:collapse;}");

    out.println("th{background:#003366;color:white;padding:12px;}");

    out.println("td{padding:10px;border:1px solid #ddd;text-align:center;}");

    out.println("tr:nth-child(even){background:#f2f2f2;}");

    out.println("</style>");

    out.println("</head>");
    out.println("<body>");

    out.println("<div class='header'>");
    out.println("<h1>My Complaints</h1>");
    out.println("<p>Track Your Complaint Status</p>");
    out.println("</div>");

    out.println("<div class='container'>");

    out.println("<table>");

    out.println("<tr>");
    out.println("<th>Complaint ID</th>");
    out.println("<th>Description</th>");
    out.println("<th>Status</th>");
    out.println("</tr>");

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(
                "SELECT * FROM complaints");

        ResultSet rs = ps.executeQuery();

        while(rs.next()) {

            out.println("<tr>");

            out.println("<td>"
                    + rs.getInt("complaint_id")
                    + "</td>");

            out.println("<td>"
                    + rs.getString("description")
                    + "</td>");

            out.println("<td>"
                    + rs.getString("status")
                    + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");

    } catch(Exception e) {
        e.printStackTrace();
    }
}

}
