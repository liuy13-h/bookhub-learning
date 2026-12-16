<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>BookHub - 读者登录</title>
</head>
<body>
<div align="center">
    <h1>BookHub 校园图书系统</h1>

    <c:if test="${not empty requestScope.error}">
        <p style="color: red;">${requestScope.error}</p>
    </c:if>

    <form action="login" method="post">
        <table>
            <tr>
                <td>借阅证号：</td>
                <td><input type="text" name="username" value="${requestScope.username}" placeholder="试试 reader 或 frozen"/></td>
            </tr>
            <tr>
                <td>密&nbsp;&nbsp;&nbsp;&nbsp;码：</td>
                <td><input type="password" name="password" placeholder="密码 123456"/></td>
            </tr>
            <tr>
                <td></td>
                <td align="right"><input type="submit" value="登录"/></td>
            </tr>
        </table>
    </form>
</div>
</body>
</html>