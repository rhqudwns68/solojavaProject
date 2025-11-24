<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    dto.MemberDTO user = (dto.MemberDTO) session.getAttribute("loginUser");
    if (user == null) {
        response.sendRedirect("member?cmd=loginForm");
        return;
    }
%>

<h2>마이페이지</h2>
<p>아이디: <%= user.getId() %></p>
<p>이름: <%= user.getName() %></p>
<p>이메일: <%= user.getEmail() %></p>
<p>전화번호: <%= user.getPhone() %></p>

<a href="member?cmd=logout">로그아웃</a>
