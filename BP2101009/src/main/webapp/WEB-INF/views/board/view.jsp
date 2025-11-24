<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    String ctx = request.getContextPath();
%>

<h2>게시글 상세보기</h2>
<hr>

<p><strong>번호:</strong> ${dto.no}</p>
<p><strong>제목:</strong> ${dto.title}</p>

<p><strong>내용:</strong><br>
${dto.content}
</p>

<p><strong>작성자:</strong> ${dto.writer}</p>
<p><strong>작성일:</strong> ${dto.regdate}</p>

<hr>

<a href="<%=ctx%>/board?cmd=list">목록으로</a>
