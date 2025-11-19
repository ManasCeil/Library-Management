<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>


<html>
<head>
    <title>Add Book</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" />

</head>
<body>
<div class="table-container">
<h2>Add New Book</h2>

<c:if test="${not empty errorMessage}">
    <div style="color:red">${errorMessage}</div>
</c:if>

<form action="${pageContext.request.contextPath}/books/save" method="post">
    <label>Title:</label>
    <input type="text" name="title" required/><br/><br/>

    <label>Author:</label>
    <select name="authorId" required>
        <option value="">-- Select Author --</option>
        <c:forEach var="a" items="${authors}">
            <option value="${a.id}">${a.name}</option>
        </c:forEach>
    </select><br/><br/>

    <label>Category:</label>
    <select name="categoryId" required>
        <option value="">-- Select Category --</option>
        <c:forEach var="categ" items="${categories}">
            <option value="${categ.id}">${categ.name}</option>
        </c:forEach>
    </select><br/><br/>

    <label>Published Date (YYYY-MM-DD):</label>
    <input type="text" name="publishedDate"/><br/><br/>

    <label>ISBN:</label>
    <input type="text" name="isbn"/><br/><br/>

    <button type="submit">Save</button>
</form>

<br/>
<a href="${pageContext.request.contextPath}/books">Back to List</a>
</div>
</body>
</html>
