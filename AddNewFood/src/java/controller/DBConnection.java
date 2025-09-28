package controller;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Food;

public class DBConnection {
    

    public boolean insertNewFood(Food food) {
        
        
        boolean result = false;
        Connection connection = null;
        PreparedStatement pstmt = null;
        ResultSet generatedKeys = null;

        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
               "jdbc:mysql://localhost:3306/addnewfood", "root", "UBU_12345678");
   


            String nutrient = "";
            String[] nutrients = food.getNutrient();
            if (nutrients != null && nutrients.length > 0) {
                nutrient = String.join(";", nutrients);
            }

            String sql = "INSERT INTO food (name, price, type, nutrient, spicy) VALUES (?, ?, ?, ?, ?)";
            pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, food.getName());
            pstmt.setInt(2, food.getPrice());
            pstmt.setString(3, food.getType()); // type = ประเภทอาหาร เช่น "ผัด"
            pstmt.setString(4, nutrient);
            pstmt.setString(5, food.getHotLevel()); // spicy = รสเผ็ด

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                generatedKeys = pstmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    food.setid(String.valueOf(generatedKeys.getInt(1)));
                }
                result = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (generatedKeys != null) generatedKeys.close();
                if (pstmt != null) pstmt.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return result;
    }

    public List<Food> retrieveAllFood() {
        List<Food> foods = new ArrayList<>();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/AddNewFood", "root", "UBU_12345678");

            String sql = "SELECT * FROM food";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Food food = new Food();
                food.setid(String.valueOf(rs.getInt("id")));
                food.setName(rs.getString("name"));
                food.setPrice(rs.getInt("price"));
                food.setType(rs.getString("type"));
                food.setHotLevel(rs.getString("spicy"));

                String nutrients = rs.getString("nutrient");
                if (nutrients != null) {
                    food.setNutrient(nutrients.split(";"));
                }

                foods.add(food);
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return foods;
    }

    public boolean updateFood(Food food) {
        boolean result = false;
        Connection connection = null;
        PreparedStatement stmt = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/AddNewFood", "root", "UBU_12345678");

            String nutrient = "";
            if (food.getNutrient() != null && food.getNutrient().length > 0) {
                nutrient = String.join(";", food.getNutrient());
            }

            String sql = "UPDATE food SET name = ?, type = ?, nutrient = ?, spicy = ?, price = ? WHERE id = ?";
            stmt = connection.prepareStatement(sql);
            stmt.setString(1, food.getName());
            stmt.setString(2, food.getType());
            stmt.setString(3, nutrient);
            stmt.setString(4, food.getHotLevel());
            stmt.setInt(5, food.getPrice());
            stmt.setInt(6, Integer.parseInt(food.getid()));

            int rowsUpdated = stmt.executeUpdate();
            result = rowsUpdated > 0;

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return result;
    }
}
