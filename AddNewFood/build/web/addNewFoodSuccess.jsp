<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Food" %>
<!DOCTYPE html>
<html>
    <body>
        <!-- get session object movie -->
        <% Food food = (Food) session.getAttribute("food");%>
        <h1>อาหารที่เพิ่มได้แล้ว</h1><br/>
        id: <%=food.getid() %><br/>
        ชื่อ: <%= food.getName() %><br/>
        ประเภท :<%= food.getType() %> <br/>
         สารอาหาร : <%= String.join(", ", food.getNutrient()) %><br/>
         รสเผ็ด :<%=food.getHotLevel() %> <br/>
         ราคา : <%= food.getPrice() %> <br/>
          <a href="addNewFood.html">เพิ่มอาหาร</a><br/>
        <a href="updateFood.jsp">แก้ไขข้อมูลอาหาร</a><br/>
        <a href="RetrieveAllFood">ข้อมูลอาหารทั้งหมด</a><br/>
        <a href="index.html">หน้าหลัก</a>
    </body>
</html>
