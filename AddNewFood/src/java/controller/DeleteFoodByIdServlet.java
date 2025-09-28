package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.sql.*;

@WebServlet(name = "DeleteFoodByIdServlet", urlPatterns = {"/DeleteFoodByIdServlet"})
public class DeleteFoodByIdServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id = request.getParameter("id");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/AddNewFood?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Bangkok",
                "root", "UBU_12345678"
            );

            // ลบแถวที่มี id ตรงกัน
            String deleteSQL = "DELETE FROM food WHERE id = ?";
            try (PreparedStatement ps = conn.prepareStatement(deleteSQL)) {
                ps.setInt(1, Integer.parseInt(id));
                ps.executeUpdate();
            }

            // จัดเรียง id ใหม่
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("SET @count = 0");
                stmt.executeUpdate("UPDATE food SET id = (@count := @count + 1) ORDER BY id");
                stmt.executeUpdate("ALTER TABLE food AUTO_INCREMENT = 1");
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // กลับไปหน้าแสดงผล
        response.sendRedirect("RetrieveAllFood");
    }
}
