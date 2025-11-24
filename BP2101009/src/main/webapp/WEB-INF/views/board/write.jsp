<%@ page contentType="text/html; charset=UTF-8" %>

<%
    String ctx = request.getContextPath();
%>

<h2>글쓰기</h2>

<form action="<%=ctx%>/board?cmd=write" method="post">
    제목: <input type="text" name="title"><br><br>

    내용:<br>
    <textarea name="content" rows="10" cols="50"></textarea><br>

    <button type="submit">등록</button>
</form>
