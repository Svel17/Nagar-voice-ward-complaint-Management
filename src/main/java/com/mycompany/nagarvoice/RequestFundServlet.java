package com.mycompany.nagarvoice;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.PrintWriter;

@WebServlet("/RequestFundServlet")
public class RequestFundServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int complaintId =
                    Integer.parseInt(request.getParameter("complaintId"));

            int wardNo =
                    Integer.parseInt(request.getParameter("wardNo"));

            double amount =
                    Double.parseDouble(request.getParameter("amount"));

            String reason =
                    request.getParameter("reason");

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "INSERT INTO fund_requests(complaint_id,ward_no,amount,reason,status) VALUES(?,?,?,?,?)");

            ps.setInt(1, complaintId);
            ps.setInt(2, wardNo);
            ps.setDouble(3, amount);
            ps.setString(4, reason);
            ps.setString(5, "Pending");

            ps.executeUpdate();

           response.setContentType("text/html");


           PrintWriter out = response.getWriter();

out.println("<html>");
out.println("<head>");
out.println("<title>Success</title>");
out.println("<style>");
out.println("body{font-family:Arial;background:linear-gradient(to right,#e3f2fd,#f5f5f5);text-align:center;padding-top:150px;}");
out.println(".box{background:white;width:500px;margin:auto;padding:40px;border-radius:15px;box-shadow:0 0 15px gray;}");
out.println(".btn{background:#003366;color:white;padding:12px 25px;text-decoration:none;border-radius:5px;}");
out.println("</style>");
out.println("</head>");
out.println("<body>");

out.println("<div class='box'>");
out.println("<h1>✅ Fund Request Sent Successfully</h1>");
out.println("<br>");
out.println("<a class='btn' href='admindashboard.jsp'>Back to Dashboard</a>");
out.println("</div>");

out.println("</body>");
out.println("</html>");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}