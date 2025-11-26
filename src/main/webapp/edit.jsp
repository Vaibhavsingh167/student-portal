<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
  <title>Edit Contact Info</title>
</head>
<body>
  <h1>Edit Contact Info</h1>

  <c:if test="${not empty formError}">
    <div style="color: red;"><c:out value="${formError}"/></div>
  </c:if>

  <c:if test="${not empty student}">
    <form action="${pageContext.request.contextPath}/student?action=update&id=${student.id}" method="post">
      <input type="hidden" name="id" value="${student.id}" />
      <p>
        <label>ID: <strong><c:out value="${student.id}"/></strong></label>
      </p>
      <p>
        <label>Name: <strong><c:out value="${student.name}"/></strong></label>
      </p>
      <p>
        <label>Email: <input type="text" name="email" value="${student.email}" /></label>
      </p>
      <p>
        <label>Phone: <input type="text" name="phone" value="${student.phone}" /></label>
      </p>
      <p>
        <button type="submit">Save</button>
        <a href="${pageContext.request.contextPath}/student?action=view&id=${student.id}">Cancel</a>
      </p>
    </form>
  </c:if>

</body>
</html>
