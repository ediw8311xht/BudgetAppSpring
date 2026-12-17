<!--
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>
  <%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
-->

<sec:authorize access="hasAnyAuthority('ROLE_USER')" var="isAuthenticated">
</sec:authorize>
<c:choose>
  <c:when test="${pageContext.request.userPrincipal.name != null}">
    <div class="auth-el"><a href="<c:url value='/logout'/>"   id="button-logout">logout</a></div>
    <div class="auth-el"><a href="<c:url value='/profile'/>"  id="button-profile"><c:out value="${pageContext.request.userPrincipal.name}"/></a></div>
  </c:when>
  <c:otherwise>
    <div class="auth-el"><a href="<c:url value='/register'/>" id="button-register">register</a></div>
    <div class="auth-el"><a href="<c:url value='/login'/>"    id="button-login">login</a></div>
  </c:otherwise>
</c:choose>

<style>
.auth-el a {
  display: inline-block;
}
</style>

<!--
  # vi: ft=html:syntax=html:
-->
