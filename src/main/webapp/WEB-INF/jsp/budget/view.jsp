<!-- 
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>
  <%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
-->
<!DOCTYPE html>
<html>
  <head>
    <meta charset="utf-8"/>
    <title>View</title>
  </head>
  <body>
    <%@include file="/WEB-INF/jsp/topbar.jsp" %>

    <h3 id="budget-name"><c:out value="${budgetDto.name}"/></h3>
    <table id="budget-line-table">
      <tr>
        <th>category</th>
        <th>name</th>
        <th>amount</th>
        <th></th>
      </tr>
    <c:forEach var="line" items="${budgetDto.items()}">
      <c:url value="/budget/removeLine" var="budgetRemoveLine">
        <c:param name="username"   value="${pageContext.request.userPrincipal.name}"/>
        <c:param name="budgetName" value="${budgetDto.name}"/>
      </c:url>
      <tr class="budget-line">
        <td   class="button-line-category"><c:out value="${line.category()}"/></td>
        <td   class="button-line-name"><c:out value="${line.name()}"/></td>
        <td   class="button-line-amount"><c:out value="${line.amount()}"/></td>
        <td>
          <form id="remove-budget-line" method="POST" action="${budgetRemoveLine}">
            <input  name="category" value="${line.category()}" type="hidden"/>
            <input  name="name"     value="${line.name()}"    type="hidden"/>
            <input  name="amount"   value="${line.amount()}"  type="hidden"/>
            <input type="submit" value="remove"/>
          </form>
        </td>
      </tr>
    </c:forEach>

    <c:url value="/budget/newLine" var="budgetAddLineUrl">
      <c:param name="username"   value="${pageContext.request.userPrincipal.name}"/>
      <c:param name="budgetName" value="${budgetDto.name}"/>
    </c:url>

    <tr>
      <form id="new-budget-line" method="POST"  action="${budgetAddLineUrl}" model>
        <td><input id="new-budget-category" name="category" type="text" /></td>
        <td><input id="new-budget-name"     name="name"     type="text"   /></td>
        <td><input id="new-budget-amount"   name="amount"   type="number"   /></td>
        <td><input type="submit" /></td>
      </form>
    </tr>
    </table>

    <div id="category-totals" style="margin-top: 10px;">
      <c:forEach var="category" items="${budgetDto.totalByCategory()}">
      <div class="category-upper">
          <div class="category-lower" style="float: left;">
            <span style="color: #99FF99;">category: </span>
            <span style="float: right;"><c:out value="${category.key}"/></span>
          </div>
          <div class="category-lower" style="float: right;">
            <span style="color: #FFFF99;">amount: </span>
            <span style="float: right;"><c:out value="${category.value}"/></span>
          </div>
      </div>
      </c:forEach>

      <div id="category-upper-total" class="category-upper">
          <div class="category-lower" style="float: left; margin-top: 50px;">
            <span style="color: #00FFFF;">overall total: </span>
          </div>
          <div class="category-lower" style="float: right; margin-top: 50px;">
            <span style="float: right; color: #FFFF00"><c:out value="${budgetDto.getTotal()}"/></span>
          </div>
      </div>
    </div>
  </body> 
</html>

<style>
table {
  width:           100%;
  table-layout:    fixed;
  border-collapse: collapse;
}
th, td {
  text-align: left;
  padding:    8px;
  border:     1px solid #cccccccc;
}
td input, td select, td textarea {
  width:      100%;
  box-sizing: border-box;
}
.category-lower {
  background-color: #222;
  padding: 5px;
  width: 48%;
  display: inline-block;
}
.category-lower span {
  color: #AAA;
  display: inline-block;
}

</style>

<!--
 vim: ft=html:syntax=html:
-->

