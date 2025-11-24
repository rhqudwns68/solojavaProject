<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.CartItem" %>

<%
    String ctx = request.getContextPath();
    List<CartItem> cart = (List<CartItem>) request.getAttribute("cart");
%>

<html>
<head>
<meta charset="UTF-8">
<title>장바구니</title>
</head>
<body>

<h2>장바구니</h2>

<%
    if(cart == null || cart.size() == 0){
%>
        <p>장바구니가 비어 있습니다.</p>
<%
    } else {
%>

<table border="1" width="600">
    <tr>
        <th>상품명</th>
        <th>가격</th>
        <th>수량</th>
        <th>합계</th>
        <th>삭제</th>
    </tr>

<%
    int i = 0;
    for(CartItem item : cart){
%>
    <tr>
        <td><%= item.getName() %></td>
        <td><%= item.getPrice() %>원</td>
        <td><%= item.getQty() %></td>
        <td><%= item.getPrice() * item.getQty() %>원</td>
        <td>
            <a href="<%=ctx%>/shop?cmd=deleteCart&index=<%= i %>">삭제</a>
        </td>
    </tr>
<%
        i++;
    }
%>
</table>

<% } %>

<br>
<a href="<%=ctx%>/shop?cmd=productList">상품 계속 둘러보기</a>

</body>
</html>
