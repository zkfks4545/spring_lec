<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=utf-8"
         pageEncoding="utf-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
</head>
<body>
<h1>mypages</h1>

<div>
    <div>ID. ${user.l_id}</div>
    <div>PW. ${user.l_pw}</div>
    <div>NAME. ${user.l_name}</div>
</div>
<hr>
${userVO}

</body>

</html>