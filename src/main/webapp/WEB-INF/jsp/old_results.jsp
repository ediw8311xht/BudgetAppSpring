

<!--
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>
-->

<!DOCTYPE html>
<html>
  <head>
    <meta charset="utf-8"/>
    <title>Results</title>
  </head>
  <body>
      <h1>Results</h1>
        <ul id="results-body">
          <c:forEach var="result" items="${results}" varStatus="status">
            <li>
              <span>question #<c:out value = "${status.index}" />: </span>
              <span>
                <c:choose>
                  <c:when test="${result}">right</c:when>
                  <c:otherwise>wrong</c:otherwise>
                </c:choose>
              </span
            </li>
          </c:forEach>
        </ul>
  </body>
</html>

<!--
  # vim: ft=html:syntax=html:
-->
