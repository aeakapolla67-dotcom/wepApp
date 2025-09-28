<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, model.Food" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>รายการอาหารทั้งหมด</title>
</head>
<body>

    <h2>รายการอาหารทั้งหมด</h2>

    <table border="1" cellpadding="5">
        <tr>
            <th>id</th>
            <th>ชื่อ</th>
            <th>ประเภท</th>
            <th>สารอาหาร</th>
            <th>รสเผ็ด</th>
            <th>ราคา</th>
            <th>จัดการ</th> <!-- คอลัมน์ปุ่มลบแต่ละแถว -->
        </tr>

        <%
            List<Food> foods = (List<Food>) request.getAttribute("foods");
            if (foods != null && !foods.isEmpty()) {
                for (Food food : foods) {
                    String[] nutrients = food.getNutrient();
                    StringBuilder nutrientList = new StringBuilder();
                    if (nutrients != null) {
                        for (int i = 0; i < nutrients.length; i++) {
                            nutrientList.append(nutrients[i]);
                            if (i < nutrients.length - 1) {
                                nutrientList.append(", ");
                            }
                        }
                    }
        %>
        <tr>
            <td><%= food.getid() %></td>
            <td><%= food.getName() %></td>
            <td><%= food.getType() %></td>
            <td><%= nutrientList.toString() %></td>
            <td><%= food.getHotLevel() %></td>
            <td><%= food.getPrice() %></td>
            <td>
                <!-- ปุ่มลบเฉพาะรายการ -->
                <form action="DeleteFoodByIdServlet" method="post" style="display:inline;">
                    <input type="hidden" name="id" value="<%= food.getid() %>">
                    <input type="submit" value="ลบ" onclick="return confirm('ลบรายการนี้หรือไม่?');">
                </form>
            </td>
        </tr>
        <%
                }
            } else {
        %>
        <tr>
            <td colspan="7">ไม่มีข้อมูลอาหารในระบบ</td>
        </tr>
        <%
            }
        %>
    </table>

    <br>
    <a href="index.html">ไปยังหน้าแรก</a><br><br>
    <a href="addNewFood.html">เพิ่มอาหาร</a><br>
</body>
</html>
