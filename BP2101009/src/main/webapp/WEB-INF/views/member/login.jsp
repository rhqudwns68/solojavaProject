<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<h2>로그인</h2>

<form action="member?cmd=login" method="post">
    아이디: <input type="text" name="id"><br>
    비밀번호: <input type="password" name="pw"><br>
    <button>로그인</button>
</form>


<a href="${pageContext.request.contextPath}/member?cmd=joinForm">회원가입</a>

<p style="color:red;">
    ${msg}
</p>
