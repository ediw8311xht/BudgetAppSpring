<button class="remove-button-line">

<!DOCTYPE html>
<html>
  <head>
    <meta charset="utf-8"/>
    <title>View</title>
  </head>
  <body>
    <%@include file="/WEB-INF/jsp/topbar.jsp" %><!-- }}} -->

    <table id="budget-line-table">
      <tr>
        <th>category</th> 
        <th>amount</th> 
        <th>name</th> 
        <th></th>
      </tr>
    <c:forEach var="line" items="${budgetDto.items()}">
      <tr class="budget-line">
        <td   class="button-line-category"><c:out value="${line.category()}"/></td> 
        <td   class="button-line-amount"><c:out value="${line.amount()}"/></td> 
        <td   class="button-line-name"><c:out value="${line.name()}"/></td> 
        <td>
          <form id="remove-budget-line" method="POST" action="">
          </form>
        </td>
      </tr>
    </c:forEach>

    <c:url value="/budget/newLine" var="budgetAddLineUrl">
      <c:param name="username"   value="${userProfileDto.username}"/>
      <c:param name="budgetName" value="${budget.name}"/>
    </c:url>

    <tr>
      <form id="new-budget-line" method="POST"  action="${budgetAddLineUrl}" >
        <td><input id="new-budget-amount"   name="amount"   type="number" /></td>
        <td><input id="new-budget-category" name="category" type="text"   /></td>
        <td><input id="new-budget-name"     name="name"     type="name"   /></td> 
        <td><input type="submit"/></td>
      </form>
    </tr>
    </table>
  </body> <!-- {{{ -->
</html>

<style>
table {
  table-layout: fixed;
  width: 100%;
  border-collapse: collapse;
}

th, td {
  border: 1px solid #ccc;
  padding: 8px;
  text-align: left;
  overflow-wrap: break-word;
}

/* Prevents inputs from overflowing equal-width cells */
td input, td select, td textarea {
  width: 100%;
  box-sizing: border-box;
}
</style>

<!--
 vim: ft=html:syntax=html:
-->
<!-- }}} -->
