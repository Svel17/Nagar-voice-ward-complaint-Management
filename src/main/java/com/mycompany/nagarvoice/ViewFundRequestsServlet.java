package com.mycompany.nagarvoice;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ViewFundRequestsServlet")
public class ViewFundRequestsServlet extends HttpServlet {

protected void doGet(HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    response.setContentType("text/html");

    PrintWriter out = response.getWriter();

    out.println("<html>");
    out.println("<head>");
    out.println("<title>Fund Requests</title>");

    out.println("<style>");

    out.println("body{font-family:Arial;background:linear-gradient(to right,#e3f2fd,#f5f5f5);margin:0;}");

    out.println(".header{background:#003366;color:white;text-align:center;padding:20px;}");

    out.println(".container{width:95%;margin:30px auto;background:white;padding:20px;border-radius:15px;box-shadow:0 0 15px rgba(0,0,0,0.2);}");

    out.println("table{width:100%;border-collapse:collapse;}");

    out.println("th{background:#003366;color:white;padding:12px;}");

    out.println("td{padding:10px;border:1px solid #ddd;text-align:center;}");

    out.println("tr:nth-child(even){background:#f2f2f2;}");

    out.println(".approve{background:green;color:white;padding:8px 12px;text-decoration:none;border-radius:5px;}");

    out.println(".reject{background:red;color:white;padding:8px 12px;text-decoration:none;border-radius:5px;}");

    out.println("</style>");

    out.println("</head>");
    out.println("<body>");

    out.println("<div class='header'>");
    out.println("<h1>Fund Requests</h1>");
    out.println("<p>MLA Fund Approval Management</p>");
    out.println("</div>");

    out.println("<div class='container'>");

    out.println("<table>");

    out.println("<tr>");
    out.println("<th>ID</th>");
    out.println("<th>Complaint ID</th>");
    out.println("<th>Ward</th>");
    out.println("<th>Amount (₹)</th>");
    out.println("<th>Reason</th>");
    out.println("<th>Status</th>");
    out.println("<th>Action</th>");
    out.println("</tr>");

    try {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(
                "SELECT * FROM fund_requests");

        ResultSet rs = ps.executeQuery();

        while(rs.next()) {

            out.println("<tr>");

            out.println("<td>" +
                    rs.getInt("request_id") +
                    "</td>");

            out.println("<td>" +
                    rs.getInt("complaint_id") +
                    "</td>");

            out.println("<td>" +
                    rs.getInt("ward_no") +
                    "</td>");

            out.println("<td>" +
                    rs.getDouble("amount") +
                    "</td>");

            out.println("<td>" +
                    rs.getString("reason") +
                    "</td>");

            out.println("<td>" +
                    rs.getString("status") +
                    "</td>");

            out.println("<td>");

            out.println("<a class='approve' href='UpdateFundStatusServlet?id="
                    + rs.getInt("request_id")
                    + "&status=Approved'>Approve</a>");

            out.println("&nbsp;");

            out.println("<a class='reject' href='UpdateFundStatusServlet?id="
                    + rs.getInt("request_id")
                    + "&status=Rejected'>Reject</a>");

            out.println("</td>");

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
