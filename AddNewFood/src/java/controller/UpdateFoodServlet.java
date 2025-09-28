package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Food;

@WebServlet(name = "UpdateFoodServlet", urlPatterns = {"/UpdateFoodServlet"})
public class UpdateFoodServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String id = request.getParameter("id"); // รับ id มาด้วย
        String foodName = request.getParameter("foodName");
        String foodType = request.getParameter("foodType");
        String[] nutrients = request.getParameterValues("nutrient");
        String hotLevel = request.getParameter("hotLevel");
        int price = Integer.parseInt(request.getParameter("foodPrice"));

        Food food = new Food();
        food.setid(id);
        food.setName(foodName);
        food.setType(foodType);
        food.setNutrient(nutrients);
        food.setHotLevel(hotLevel);
        food.setPrice(price);

        DBConnection db = new DBConnection();
        boolean success = db.updateFood(food);

        if (success) {
            response.sendRedirect("RetrieveAllFood");
        } else {
            response.getWriter().println("เกิดข้อผิดพลาดในการอัปเดตข้อมูล");
        }
    }
}
