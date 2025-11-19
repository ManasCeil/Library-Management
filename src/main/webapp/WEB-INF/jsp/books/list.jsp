<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>


<html>
<head>
    <title>Books List</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" />
</head>
<body>
<div class="table-container">
<h2>Books</h2>

<c:if test="${not empty errorMessage}">
    <div style="color:red">${errorMessage}</div>
</c:if>

<a href="${pageContext.request.contextPath}/books/add">Add New Book</a>
<br/><br/>

<table border="1" cellpadding="5" cellspacing="0">
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Author</th>
        <th>Category</th>
        <th>Published Date</th>
        <th>ISBN</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="book" items="${books}">
        <tr>
            <td>${book.id}</td>
            <td>${book.title}</td>
            <td><c:out value="${book.author.name}"/></td>
            <td><c:out value="${book.category.name}"/></td>
            <td><c:out value="${book.publishedDate}"/></td>
            <td><c:out value="${book.isbn}"/></td>
            <td>
                <a href="${pageContext.request.contextPath}/books/edit/${book.id}">Edit</a> |
                <a href="${pageContext.request.contextPath}/books/delete/${book.id}"
                   onclick="return confirm('Are you sure you want to delete this book?');">
                    Delete
                </a>
            </td>
        </tr>
    </c:forEach>
</table>
</div>
</body>
</html>
