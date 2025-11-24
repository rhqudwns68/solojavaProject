<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<h2>회원가입</h2>

<form action="member?cmd=join" method="post">
    아이디: <input type="text" name="id"><br>
    비밀번호: <input type="password" name="pw"><br>
    이름: <input type="text" name="name"><br>
    이메일: <input type="text" name="email"><br>
    전화번호: <input type="text" name="phone"><br>
    <button type="submit">가입</button>
</form>

