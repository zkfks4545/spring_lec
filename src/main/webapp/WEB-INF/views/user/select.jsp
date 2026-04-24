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
<h1>user pages</h1>
<hr>
<form action="/user" method="post">
    <input type="text" name="l_id"><br>
    <input type="text" name="l_pw"><br>
    <input type="text" name="l_name"><br>
    <button>sign up</button>
</form>
<hr>
<div>
    <c:forEach items="${users}" var="user">
        <h1>ID : ${user.l_id} // Name : ${user.l_name}
            <button onclick="location.href='/user/del?id=${user.l_id}'">delete</button>
            <button onclick="location.href='/user/${user.l_id}'">mypage</button>
            <button onclick="location.href='/user/detail?l_id=${user.l_id}&l_pw=${user.l_pw}&l_name=${user.l_name}'">mypage2</button>
        </h1>

    </c:forEach>
</div>

</body>
<script>
    function updateMenu(no) {
        const price = prompt('edit price?')
        location.href = "menu/edit?m_no=" + no + "&m_price=" + price;

    }

    function deleteMenu(no) {
        let ok = confirm("삭제하시겠습니까?");
        if(ok){
            location.href = "menu/del?no=" + no;
        }
        console.log(no);
    }
</script>
</html>