<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="dto.ProductDTO" %>

<%
    String ctx = request.getContextPath();
    ProductDTO dto = (ProductDTO) request.getAttribute("dto");
%>

<html>
<head>
<meta charset="UTF-8">
<title>상품 상세</title>
</head>
<body>

<h2>상품 상세보기</h2>

<table border="1" width="600">
    <tr>
        <th>상품명</th>
        <td><%= dto.getName() %></td>
    </tr>
    <tr>
        <th>가격</th>
        <td><%= dto.getPrice() %>원</td>
    </tr>
    <tr>
        <th>재고</th>
        <td><%= dto.getStock() %></td>
    </tr>
    <tr>
        <th>설명</th>
        <td><%= dto.getDescription() %></td>
    </tr>
</table>

<br>

<a href="<%=ctx%>/shop?cmd=productList">← 목록으로</a>

<br><br>

<form action="<%=ctx%>/shop?cmd=addCart" method="post">
    <input type="hidden" name="pno" value="<%= dto.getPno() %>">
    수량: <input type="number" name="qty" value="1" min="1">
    <button type="submit">장바구니 담기</button>
</form>

</body>
</html>
