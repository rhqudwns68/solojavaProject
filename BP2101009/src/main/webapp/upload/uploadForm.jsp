<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
<meta charset="UTF-8">
<title>파일 업로드</title>
</head>
<body>

<h2>파일 업로드</h2>

<form action="upload" method="post" enctype="multipart/form-data">
    <input type="file" name="uploadFile">
    <button type="submit">업로드</button>
</form>

<br>
<a href="upload?cmd=list">업로드 목록 보기</a>

</body>
</html>
