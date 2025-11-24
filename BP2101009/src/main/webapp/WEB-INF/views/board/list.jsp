<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, dto.BoardDTO" %>

<%
    List<BoardDTO> list = (List<BoardDTO>) request.getAttribute("list");
    Integer pageObj = (Integer) request.getAttribute("page");
    Integer totalPageObj = (Integer) request.getAttribute("totalPage");
    String type = (String) request.getAttribute("type");
    String keyword = (String) request.getAttribute("keyword");
    Integer totalCountObj = (Integer) request.getAttribute("totalCount");

    int pageNum = (pageObj == null) ? 1 : pageObj;
    int totalPage = (totalPageObj == null) ? 1 : totalPageObj;
    int totalCount = (totalCountObj == null) ? 0 : totalCountObj;


    String ctx = request.getContextPath();
%>

<h2>게시판 목록</h2>
<p>총 글 수: <%= totalCount %></p>

<a href="<%=ctx%>/board?cmd=writeForm">글쓰기</a>
<hr>

<table border="1" width="700">
    <tr>
        <th>번호</th>
        <th>제목</th>
        <th>작성자</th>
        <th>작성일</th>
    </tr>

<%
    if (list != null && !list.isEmpty()) {
        for (BoardDTO dto : list) {
%>
    <tr>
        <td><%= dto.getNo() %></td>
        <td>
            <a href="<%=ctx%>/board?cmd=view&no=<%=dto.getNo()%>">
                <%= dto.getTitle() %>
            </a>
        </td>
        <td><%= dto.getWriter() %></td>
        <td><%= dto.getRegdate() %></td>
    </tr>
<%
        }
    } else {
%>
    <tr>
        <td colspan="4">등록된 글이 없습니다.</td>
    </tr>
<%
    }
%>
</table>

<!-- 검색 -->
<hr>
<form action="<%=ctx%>/board" method="get">
    <input type="hidden" name="cmd" value="list">
    <select name="type">
        <option value="title"   <%= "title".equals(type) ? "selected" : "" %>>제목</option>
        <option value="content" <%= "content".equals(type) ? "selected" : "" %>>내용</option>
        <option value="writer"  <%= "writer".equals(type) ? "selected" : "" %>>작성자</option>
    </select>
    <input type="text" name="keyword" value="<%= (keyword == null ? "" : keyword) %>">
    <button type="submit">검색</button>
</form>

<!-- 페이징 -->
<hr>
<%
    // 쿼리스트링에 검색조건 유지
    String extra = "";
    if (type != null && keyword != null) {
        extra = "&type=" + type + "&keyword=" + java.net.URLEncoder.encode(keyword, "UTF-8");
    }
    if (pageNum > 1) {
    	%>
    	    <a href="<%=ctx%>/board?cmd=list&page=<%=pageNum-1%><%=extra%>">이전</a>
    	<%
    	    }

    	    for (int i = 1; i <= totalPage; i++) {
    	        if (i == pageNum) {
    	%>
    	    <strong>[<%=i%>]</strong>
    	<%
    	        } else {
    	%>
    	    <a href="<%=ctx%>/board?cmd=list&page=<%=i%><%=extra%>">[<%=i%>]</a>
    	<%
    	        }
    	    }

    	    if (pageNum < totalPage) {
    	%>
    	    <a href="<%=ctx%>/board?cmd=list&page=<%=pageNum+1%><%=extra%>">다음</a>
    	<%
    	    }
    	%>
