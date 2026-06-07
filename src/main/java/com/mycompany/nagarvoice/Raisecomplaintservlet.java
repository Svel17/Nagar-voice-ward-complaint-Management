package com.mycompany.nagarvoice;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/Raisecomplaintservlet")
@MultipartConfig
public class Raisecomplaintservlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    String wardNo = request.getParameter("ward_no");
    String description = request.getParameter("description");

    Part filePart = request.getPart("image");

    String fileName = filePart.getSubmittedFileName();

    String uploadPath =
            getServletContext().getRealPath("") +
            File.separator + "uploads";

    File uploadDir = new File(uploadPath);

    if (!uploadDir.exists()) {
        uploadDir.mkdir();
    }

    filePart.write(uploadPath + File.separator + fileName);
    String category = request.getParameter("category");
    try {

        Connection con = DBConnection.getConnection();

       PreparedStatement ps =
con.prepareStatement(
"INSERT INTO complaints(user_id,ward_no,image,description,status,image_path,category,priority) VALUES(?,?,?,?,?,?,?,?)",
PreparedStatement.RETURN_GENERATED_KEYS);

        

        ps.setInt(1, 1); // temporary user_id

ps.setInt(2, Integer.parseInt(wardNo));

ps.setString(3, fileName);

ps.setString(4, description);

ps.setString(5, "Pending");

ps.setString(6, fileName);

ps.setString(7, category);

ps.setString(8, "Low");
       ps.executeUpdate();

       ResultSet rs = ps.getGeneratedKeys();

if(rs.next()) {

    int complaintId = rs.getInt(1);

    String trackingNo = "CMP" + (1000 + complaintId);

    PreparedStatement ps2 =
            con.prepareStatement(
            "UPDATE complaints SET tracking_no=? WHERE complaint_id=?");

    ps2.setString(1, trackingNo);
    ps2.setInt(2, complaintId);

    ps2.executeUpdate();
}

response.sendRedirect("userdashboard.jsp");

    } catch (Exception e) {

    response.getWriter().println("Error: " + e.getMessage());

    e.printStackTrace();

    }
}}


