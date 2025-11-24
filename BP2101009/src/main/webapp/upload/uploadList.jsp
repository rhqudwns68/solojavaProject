<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="dto.FileDTO" %>

<html>
<head>
<meta charset="UTF-8">
<title>업로드 목록</title>
</head>
<body>

<h2>업로드된 파일 목록</h2>

<%
    List<FileDTO> list = (List<FileDTO>) request.getAttribute("list");
    if (list == null) list = java.util.Collections.emptyList();
%>

<table border="1" width="600">
    <tr>
        <th>번호</th>
        <th>원본파일명</th>
        <th>저장파일명</th>
        <th>크기</th>
        <th>다운로드</th>
    </tr>

<%
    for (FileDTO dto : list) {
%>
    <tr>
        <td><%= dto.getFno() %></td>
        <td><%= dto.getOrgName() %></td>
        <td><%= dto.getSavedName() %></td>
        <td><%= dto.getFileSize() %> byte</td>
        <td>
            <a href="<%= request.getContextPath() %>/upload/<%= dto.getSavedName() %>" download>
                다운로드
            </a>
        </td>
    </tr>
<%
    }
%>

</table>

<br>
<a href="upload?cmd=form">업로드 페이지로</a>

</body>
</html>
