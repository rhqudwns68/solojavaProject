<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="dto.ProductDTO" %>

<%
    String ctx = request.getContextPath();
    List<ProductDTO> list = (List<ProductDTO>) request.getAttribute("list");
%>

<html>
<head>
<meta charset="UTF-8">
<title>상품 목록</title>
</head>
<body>

<h2>상품 목록</h2>

<table border="1" width="600">
    <tr>
        <th>번호</th>
        <th>상품명</th>
        <th>가격</th>
        <th>재고</th>
        <th>보기</th>
    </tr>

<%
    for(ProductDTO dto : list){
%>
    <tr>
        <td><%= dto.getPno() %></td>
        <td><%= dto.getName() %></td>
        <td><%= dto.getPrice() %>원</td>
        <td><%= dto.getStock() %></td>
        <td>
            <a href="<%=ctx%>/shop?cmd=productDetail&pno=<%= dto.getPno() %>">상세</a>
        </td>
    </tr>
<%
    }
%>

</table>

</body>
</html>
