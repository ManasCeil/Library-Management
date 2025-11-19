<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>


<html>
<head>
    <title>Edit Book</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" />
</head>
<body>
<div class="table-container">
<h2>Edit Book</h2>

<c:if test="${not empty errorMessage}">
    <div style="color:red">${errorMessage}</div>
</c:if>

<form action="${pageContext.request.contextPath}/books/update" method="post">
    <input type="hidden" name="id" value="${book.id}"/>

    <label>Title:</label>
    <input type="text" name="title" value="${book.title}" required/><br/><br/>

    <label>Author:</label>
    <select name="authorId" required>
        <c:forEach var="a" items="${authors}">
            <option value="${a.id}" <c:if test="${a.id == book.author.id}">selected</c:if>>
                ${a.name}
            </option>
        </c:forEach>
    </select><br/><br/>

    <label>Category:</label>
    <select name="categoryId" required>
        <c:forEach var="categ" items="${categories}">
            <option value="${categ.id}" <c:if test="${categ.id == book.category.id}">selected</c:if>>
                ${categ.name}
            </option>
        </c:forEach>
    </select><br/><br/>

    <label>Published Date (YYYY-MM-DD):</label>
    <input type="text" name="publishedDate" value="${book.publishedDate}"/><br/><br/>

    <label>ISBN:</label>
    <input type="text" name="isbn" value="${book.isbn}"/><br/><br/>

    <button type="submit">Update</button>
</form>

<br/>
<a href="${pageContext.request.contextPath}/books">Back to List</a>
</div>
</body>
</html>
