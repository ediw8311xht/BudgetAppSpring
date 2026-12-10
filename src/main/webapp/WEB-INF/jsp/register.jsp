<!--
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>
-->

<!DOCTYPE html>
<html>
  <head>
    <meta charset="utf-8"/>
    <title>Register</title>
  </head>
  <body>
    <div id="register">
      <h1>Register</h1>
      <form id="register" action="<c:url value='/register' />"  method="post">
        <label for="username">username: </label>
        <input name="username" type="string" />

        <label for="password">password: </label>
        <input name="password" type="password" />

        <!-- <label for="password">password: </label> -->
        <!-- <input name="password" type="string" /> -->

        <button type="submit">submit</button>

      </form>
    </div>
  </body>
</html>

<!--
  # vi: ft=html:syntax=html:
-->
