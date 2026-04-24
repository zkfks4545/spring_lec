<%@ page language="java" contentType="text/html; charset=utf-8"
         pageEncoding="utf-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
</head>
<body>
<h1>update loaded</h1>

<form action="update" method="post">
    <div>
        <div>No. ${menu.m_no}</div>
        <div>Name. <input type="text" name="m_name" value="${menu.m_name}"></div>
        <div>Price. <input type="text" name="m_price" value="${menu.m_price}"></div>
        <div>
            <button name="m_no" value="${menu.m_no}">done</button>
        </div>
    </div>
</form>

</body>
</html>