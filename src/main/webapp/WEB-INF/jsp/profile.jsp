<!-- {{{
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>
  <%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
-->

<!DOCTYPE html>
<html>
  <head>
    <meta charset="utf-8"/>
    <title><c:out value="${userProfileDto.username}"/></title>
  </head>
  <body>
    <%@include file="/WEB-INF/jsp/topbar.jsp" %>

    <!--   https://www.tutorialspoint.com/jsp/jstl_core_param_tag.htm }}}-->
    <div id="profile">
      <h3 id="profile-username">User: <span color="green"><c:out value="${userProfileDto.username}"/></span></h3>

      <div id="profile-budgets">
        <h2>Budgets:</h2>
        <c:forEach var="budget" items="${userProfileDto.budgets}">
          <c:url value="/budget/view" var="budgetUrl">
            <c:param name="username"   value="${userProfileDto.username}"/>
            <c:param name="budgetName" value="${budget.name}"/>
          </c:url>
          <a class="budget-view" href="${budgetUrl}">
            <span id="budget-name"   class="budget-attr"><c:out value="${budget.name}"/></span>
            <span>click to view/edit</span>
            <!-- <%-- <span id="budget-amount" class="budget-attr"><c:out value="${budget.amount}"/></span> --%> -->
            <!-- <%-- <span id="budget-amount" class="budget-attr"><c:out value="${budget.amount}"/></span> --%> -->
            <!-- https://www.tutorialspoint.com/jsp/jstl_core_param_tag.htm -->
          </a>
        </c:forEach>


      </div>
      <c:if test="${userProfileDto.currentUser}">
        <form method="POST" action="/budget/new">
          <input id="new-budget-username" name="username" type="hidden"/>
          <label for="new-budget-name">name:</label>
          <input id="new-budget-name" name="name" type="text"/>
          <input type="submit" value="submit"/>
        </form>
      </c:if>
    </div>
  </body><!-- {{{ -->
</html>
<style>
.budget-view {
  display: block;
  padding: 10px;
  margin: 10px;
  background-color: green;
}
.budget-attr {
  display: inline-block;
  padding: 5px 20px;
  background-color: black;
  color: green;
}
.budget-amount {
  color: green;
}
#profile-budgets {
  background-color: #997700;
  padding: 5px 10px;
  margin-bottom: 10px;
}

#budget-add-new {
  background-color: #99FF99;
  color: black;
}


</style>
<!--
  # vim: ft=html:syntax=html:
}}}-->
