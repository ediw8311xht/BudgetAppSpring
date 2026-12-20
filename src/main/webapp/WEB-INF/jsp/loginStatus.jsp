<!-- {{{
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>
  <%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
}}} -->
<!-- <%--  <sec:authorize access="hasAnyAuthority('ROLE_USER')" var="isAuthenticated">  --%> -->
<!-- <%--  </sec:authorize>  --%> -->
<div class="auth-el" id="button-home-wrapper"><a href="/" >home</a></div>
<c:choose>
  <c:when test="${pageContext.request.userPrincipal.name != null}">
    <c:url value="/profile" var="profileUrl">
      <c:param name="username" value="${pageContext.request.userPrincipal.name}"/>
    </c:url>
    <div class="auth-el"><a href="<c:url value='/logout'/>"   id="button-logout">logout</a></div>
    <div class="auth-el"><a href="${profileUrl}"  id="button-profile"><c:out value="${pageContext.request.userPrincipal.name}"/></a></div>
  </c:when>
  <c:otherwise>
    <div class="auth-el"><a href="<c:url value='/register'/>" id="button-register">register</a></div>
    <div class="auth-el"><a href="<c:url value='/login'/>"    id="button-login">login</a></div>
  </c:otherwise>
</c:choose>
<style> /* {{{ */
#button-home-wrapper {
  float: left !important;
}
.auth-el a {
  display: inline-block;
}
</style>

<!--
  # vim: ft=html:syntax=html:
}}}-->
