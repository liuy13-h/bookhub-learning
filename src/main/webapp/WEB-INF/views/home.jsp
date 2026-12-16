<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>BookHub - 馆藏目录</title>
</head>
<body>
<h2>欢迎你，${sessionScope.loginUser.displayName}（${sessionScope.loginUser.username}）！</h2>
<p><a href="logout">退出登录</a></p>

<h3>馆藏图书列表</h3>
<table border="1" cellpadding="6" cellspacing="0">
    <tr>
        <th>ISBN</th>
        <th>书名</th>
        <th>作者</th>
        <th>可借状态</th>
    </tr>
    <c:forEach items="${requestScope.books}" var="book">
        <tr>
            <td>${book.isbn}</td>
            <td>${book.title}</td>
            <td>${book.author}</td>
            <td>
                <c:choose>
                    <c:when test="${book.availableCopies > 0}">
                        可借（剩余 ${book.availableCopies} 本）
                    </c:when>
                    <c:otherwise>
                        <span style="color: gray;">已借完</span>
                    </c:otherwise>
                </c:choose>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>