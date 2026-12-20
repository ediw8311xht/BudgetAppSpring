
<!--{{{
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>
  <%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
}}}-->
<div id="topbar-container">
  <div id="topbar">
    <%@include file="/WEB-INF/jsp/loginStatus.jsp" %>
  </div>
</div>
<style> /* ----- style ----- {{{ */ 
#topbar-container: {
  padding: 0px;
  overflow: none;
  width: 100%;
  margin: 0 auto;
  position: absolute;
  top: 0;
  left: 0;
  background-color: #000000;
  display:          block;
}
#topbar {
  background-color: #000000;
  text-align: right;
  padding: 5px min(10vw, 20px);
}
#topbar > div {
  display: inline-block;
}
#topbar a {
  display: inline-block;
  color:     #4499FF;
  border:    2px solid #000000;
  padding:   1px 5px;
  font-size: 1.1em;
}
body {
  padding: 20px 20vw;
  margin: 0 auto;
}
</style>
<!--
 vim: ft=html:syntax=html:
  }}} -->
