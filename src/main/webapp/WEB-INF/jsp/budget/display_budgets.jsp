
<!--
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>
-->

<h2 id="profile-user"><c:out value="${userProfileDto.username}"/></h3>
<div id="budget-container">
  <c:forEach var="budget" items="${userProfileDto.budgets}">
    <div class="budget-view">
      <!-- <span class="budget-name"><c:out var=""/></span> -->
      <!-- <span class="budget-amount"><c:out var=""/></span> -->
      <!-- https://www.tutorialspoint.com/jsp/jstl_core_param_tag.htm -->
    </div>
  </c:forEach> 
</div>
<!--
  # vim: ft=html:syntax=html:
-->
