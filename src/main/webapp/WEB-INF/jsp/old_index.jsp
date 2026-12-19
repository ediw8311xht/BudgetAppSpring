
<!--
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>
-->

<!DOCTYPE html>
<html>
  <head>
    <meta charset="utf-8"/>
    <title>Quiz</title>
  </head>
  <body>
    <div id="quiz">
      <h1>Quiz</h1>
      <form id="quiz" action="<c:url value='/results' />"  method="post">
        <ul id="quiz-body">
          <input type="hidden" name="numQuestions" value = "${quiz.numQuestions}" />
          <c:forEach var="answer" items="${quiz.answers}" varStatus="status">
            <input type="hidden" name="answers[${status.index}]" value="${answer}"/>
          </c:forEach>
          <c:forEach var="question" items="${quiz.questions}" varStatus="status">
            <li>
              <label for="inputs[${status.index}]">
                <c:out value = "${question}" />
              </label>
              <input name="inputs[${status.index}]" type="number" />
            </li>
          </c:forEach>
        </ul>
        <button type="submit">submit</button>

      </form>
    </div>
  </body>
</html>

<!--
  # vim: ft=html:syntax=html:
-->
