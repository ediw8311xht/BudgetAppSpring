<!-- {{{
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>
-->

<!DOCTYPE html>
<html>
  <head>
    <meta charset="utf-8"/>
    <title>View</title>
  </head>
  <body>
    <%@include file="/WEB-INF/jsp/topbar.jsp" %><!-- }}} -->

    <c:forEach var="${budgetDto.items()}">
    </c:forEach>
  </body> <!-- {{{ -->
</html>


<!--
 vim: ft=html:syntax=html:
-->
<!-- }}} -->
