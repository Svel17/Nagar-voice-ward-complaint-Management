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

@WebServlet("/MLADashboardServlet")
public class MLADashboardServlet extends HttpServlet {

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

       out.println("</html>");
out.println("<head>");
out.println("<title>MLA Dashboard</title>");

out.println("<style>");

out.println("body{font-family:Arial;background:#ffff00;margin:0;text-align:center;}");

out.println(".header{background:black;color:white;text-align:center;padding:20px;}");

out.println(".container{width:80%;margin:40px auto;text-align:center;}");

out.println(".card{display:inline-block;width:250px;height:170px;margin:20px;background:white;border-radius:15px;padding:20px;box-shadow:2px 2px 10px gray;}");

out.println(".card h3{color:black;}");

out.println(".btn{text-decoration:none;background:black;color:white;padding:10px 20px;border-radius:5px;}");

out.println(".btn:hover");

out.println("</style>");

out.println("</head>");
out.println("<body>");

out.println("<div class='header'>");
out.println("<h1>MLA Dashboard</h1>");
out.println("<h3>Ward Development & Fund Management</h3>");
out.println("</div>");

out.println("<div class='container'>");

out.println("<div class='card'>");
out.println("<h3>Total Complaints</h3>");
out.println("<h2>" + total + "</h2>");
out.println("</div>");

out.println("<div class='card'>");
out.println("<h3>Pending Complaints</h3>");
out.println("<h2>" + pending + "</h2>");
out.println("</div>");

out.println("<div class='card'>");
out.println("<h3>Resolved Complaints</h3>");
out.println("<h2>" + completed + "</h2>");
out.println("</div>");

out.println("<br><br>");

out.println("<a class='btn' href='ViewComplaintsServlet'>View All Complaints</a>");

out.println("   ");

out.println("<a class='btn' href='ViewFundRequestsServlet'>View Fund Requests</a>");
out.println("<br><br>");
out.println("<a class='btn' href='LogoutServlet'>Logout</a>");

out.println("</div>");

out.println("</body>");
out.println("</html>");


    } catch(Exception e) {
        e.printStackTrace();
    }
}


}
