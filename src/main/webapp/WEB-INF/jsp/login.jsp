<!--
  <%@taglib prefix="c" uri="jakarta.tags.core" %>
  <%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
-->

<!DOCTYPE html>
<html>
  <head>
    <meta charset="utf-8"/>
    <title>Register</title>
  </head>
  <body>
    <%@ include file="/WEB-INF/jsp/topbar.jsp" %>

    <div id="register">
      <h1>login</h1>
      <form:form method="POST" action="/login" modelAttribute="userDto">
        <form:label path="username">username:</form:label>
        <form:input path="username" type="text"/>

        <form:label path="password">password:</form:label>
        <form:input path="password" type="password"/>
        <input type="submit" value="submit"/>
        </form:form>
    </div>
  </body>
</html>

