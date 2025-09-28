<%-- 
    Document   : updateFood
    Created on : Jul 18, 2024, 12:04:00 PM
    Author     : ASUS
--%>

<%@page import="java.util.Arrays"%>
<%@page import="java.util.List"%>
<%@page import="java.util.ArrayList"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Food" %>
<!DOCTYPE html>
<html>
    <body>
        
        <h3>แก้ไขข้อมูลอาหาร</h3>
        <form action="UpdateFoodServlet" method="post">

            <%
                Food food = (Food) session.getAttribute("food");
                String foodName = food != null ? food.getName() : "ไม่ทราบชื่อ";
                String foodType = food != null ? food.getType() : "";
                String[] nutrient = food != null ? food.getNutrient() : null;
                String hotLevel = food != null ? food.getHotLevel() : "";
                int Price = (food != null) ? food.getPrice() : 0;

                List<String> selectedNutrients = nutrient != null ? Arrays.asList(nutrient) : new ArrayList<>();
            %>


            <html>
                <head>
                    <meta charset="UTF-8">
                    <title>Edit Food</title>
                </head>
                <body>
                    <h1>ข้อมูลเดิมก่อนแก้ไข</h1>
                    
                    

                    ชื่ออาหาร: <strong><%= foodName%></strong><br/>

                    ประเภทอาหาร: <strong><%= foodType%></strong><br/>
                    สารอาหาร: 
                    <strong>
                        <%= selectedNutrients.isEmpty() ? "ไม่มี" : String.join(", ", selectedNutrients)%>
                    </strong><br/>
                    รสเผ็ด: <strong><%= hotLevel%></strong><br/>
                    ราคา: <strong><%= Price%></strong><br/>

                    <p>แก้ไขข้อมูลอาหาร</p>
                   <form action="UpdateFoodServlet" method="post">
    <input type="hidden" name="id" value="<%= food.getid() %>">
    ชื่อ: <input type="text" name="foodName" value="<%= foodName %>"><br/>

    ประเภท: 
    <select name="foodType">
        <option value="ต้ม" <%= "ต้ม".equals(foodType) ? "selected" : ""%>>ต้ม</option>
        <option value="ผัด" <%= "ผัด".equals(foodType) ? "selected" : ""%>>ผัด</option>
        <option value="แกง" <%= "แกง".equals(foodType) ? "selected" : ""%>>แกง</option>
        <option value="ทอด" <%= "ทอด".equals(foodType) ? "selected" : ""%>>ทอด</option>
        <option value="ยำ" <%= "ยำ".equals(foodType) ? "selected" : ""%>>ยำ</option>
    </select><br/>

    สารอาหาร:<br/>
    <input type="checkbox" name="nutrient" value="โปรตีน" <%= selectedNutrients.contains("โปรตีน") ? "checked" : ""%>>โปรตีน<br/>
    <input type="checkbox" name="nutrient" value="ไขมัน" <%= selectedNutrients.contains("ไขมัน") ? "checked" : ""%>>ไขมัน<br/>
    <input type="checkbox" name="nutrient" value="คาโบไฮเดต" <%= selectedNutrients.contains("คาโบไฮเดต") ? "checked" : ""%>>คาโบไฮเดต<br/>
    <input type="checkbox" name="nutrient" value="วิตามิน" <%= selectedNutrients.contains("วิตามิน") ? "checked" : ""%>>วิตามิน<br/>

    รสเผ็ด:<br/>
    <input type="radio" name="hotLevel" value="ไม่เผ็ด" <%= "ไม่เผ็ด".equals(hotLevel) ? "checked" : ""%>>ไม่เผ็ด<br/>
    <input type="radio" name="hotLevel" value="เผ็ดน้อย" <%= "เผ็ดน้อย".equals(hotLevel) ? "checked" : ""%>>เผ็ดน้อย<br/>
    <input type="radio" name="hotLevel" value="เผ็ดมาก" <%= "เผ็ดมาก".equals(hotLevel) ? "checked" : ""%>>เผ็ดมาก<br/>

    ราคา: <input type="text" name="foodPrice" value="<%= Price %>"><br/>

    <input type="submit" value="ยืนยันการแก้ไข">            
</form>
