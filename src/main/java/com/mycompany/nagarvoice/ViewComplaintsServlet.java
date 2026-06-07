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

@WebServlet("/ViewComplaintsServlet")
public class ViewComplaintsServlet extends HttpServlet {

protected void doGet(HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    response.setContentType("text/html");

    PrintWriter out = response.getWriter();

    out.println("<html>");
    out.println("<head>");
    out.println("<title>All Complaints</title>");

    out.println("<style>");
    out.println("body{font-family:Arial;background:linear-gradient(to right,#e3f2fd,#f5f5f5);margin:0;}");
    out.println(".header{background:#003366;color:white;text-align:center;padding:20px;}");
    out.println(".container{width:98%;margin:20px auto;background:white;padding:20px;border-radius:15px;box-shadow:0 0 15px rgba(0,0,0,0.2);}");
    out.println("table{width:100%;border-collapse:collapse;}");
    out.println("th{background:#003366;color:white;padding:12px;}");
    out.println("td{padding:10px;border:1px solid #ddd;text-align:center;}");
    out.println("tr:nth-child(even){background:#f2f2f2;}");
    out.println(".btn{background:#003366;color:white;padding:8px 12px;text-decoration:none;border-radius:5px;}");
    out.println(".low{background:green;color:white;padding:5px 10px;text-decoration:none;border-radius:5px;}");
    out.println(".medium{background:orange;color:white;padding:5px 10px;text-decoration:none;border-radius:5px;}");
    out.println(".high{background:red;color:white;padding:5px 10px;text-decoration:none;border-radius:5px;}");
    out.println("img{border-radius:10px;}");
    out.println("</style>");

    out.println("</head>");
    out.println("<body>");

    out.println("<div class='header'>");
    out.println("<h1>All Complaints</h1>");
    out.println("<p>NagarVoice Complaint Management</p>");
    out.println("</div>");

    out.println("<div class='container'>");

    out.println("<form action='ViewComplaintsServlet' method='get'>");
    out.println("<b>Select Ward :</b> ");

    out.println("<select name='ward'>");
    out.println("<option value=''>All Wards</option>");

    for(int i=1;i<=12;i++){
        out.println("<option value='"+i+"'>Ward "+i+"</option>");
    }

    out.println("</select>");
    out.println("&nbsp;");
    out.println("<input type='submit' value='Filter'>");
    out.println("</form>");

    out.println("<br>");

    out.println("<table>");

    out.println("<tr>");
    out.println("<th>ID</th>");
    out.println("<th>Ward</th>");
    out.println("<th width='500'>Description</th>");
    out.println("<th>Status</th>");
    out.println("<th>Complaint Image</th>");
    out.println("<th width='180'>Action</th>");
    out.println("<th width='220'>Set Priority</th>");
    out.println("<th>Set Priority</th>");
    out.println("</tr>");

    try {

        Connection con = DBConnection.getConnection();

        String ward = request.getParameter("ward");

        PreparedStatement ps;

        if(ward != null && !ward.equals("")) {

            ps = con.prepareStatement(
                    "SELECT * FROM complaints WHERE ward_no=?");

            ps.setInt(1, Integer.parseInt(ward));

        } else {

            ps = con.prepareStatement(
                    "SELECT * FROM complaints");
        }

        ResultSet rs = ps.executeQuery();

        while(rs.next()) {

            out.println("<tr>");

            out.println("<td>"
                    + rs.getInt("complaint_id")
                    + "</td>");

            out.println("<td>"
                    + rs.getInt("ward_no")
                    + "</td>");

           out.println("<td style='padding:20px;line-height:25px;'>" +
rs.getString("description") +
"</td>");
            out.println("<td>"
                    + rs.getString("status")
                    + "</td>");

            String imageName = rs.getString("image_path");

            out.println("<td>");
            out.println("<img src='uploads/" + imageName +
                    "' width='250' height='180'>");
            out.println("</td>");

            out.println("<td>");
            out.println("<a class='btn' href='UpdateStatusServlet?id="
                    + rs.getInt("complaint_id")
                    + "'>Mark Completed</a>");
            out.println("</td>");

            out.println("<td>"
                    + rs.getString("priority")
                    + "</td>");

            out.println("<td>");

            out.println("<a class='low' href='UpdatePriorityServlet?id="
                    + rs.getInt("complaint_id")
                    + "&priority=Low'>Low</a> ");

            out.println("<a style='background:red;color:white;padding:6px 12px;text-decoration:none;border-radius:5px;margin:5px;' href='UpdatePriorityServlet?id="
+ rs.getInt("complaint_id")
+ "&priority=High'>High</a>");

            out.println("<a style='background:green;color:white;padding:6px 12px;text-decoration:none;border-radius:5px;margin:5px;' href='UpdatePriorityServlet?id="
+ rs.getInt("complaint_id")
+ "&priority=Low'>Low</a>");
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
