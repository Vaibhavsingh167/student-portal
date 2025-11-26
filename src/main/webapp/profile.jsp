<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
  <title>Student Profile</title>
</head>
<body>
  <h1>Student Profile</h1>

  <c:choose>
    <c:when test="${not empty student}">
      <p><strong>ID:</strong> <c:out value="${student.id}"/></p>
      <p><strong>Name:</strong> <c:out value="${student.name}"/></p>
      <p><strong>Email:</strong> <c:out value="${student.email}"/></p>
      <p><strong>Phone:</strong> <c:out value="${student.phone}"/></p>

      <h3>Courses</h3>
      <ul>
        <c:forEach var="c" items="${student.courses}">
          <li><c:out value="${c}"/></li>
        </c:forEach>
      </ul>

      <p><a href="${pageContext.request.contextPath}/student?action=edit&id=${student.id}">Edit Contact Info</a></p>
    </c:when>
    <c:otherwise>
      <p>No student information to display.</p>
    </c:otherwise>
  </c:choose>

  <p><a href="${pageContext.request.contextPath}/">Home</a></p>
</body>
</html>
