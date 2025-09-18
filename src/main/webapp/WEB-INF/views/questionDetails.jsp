<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Question's Details</title>
</head>
<body>
    <h1>Question's Details</h1>
    <h2>${quesContent}</h2>
    <h4>Content: ${quesContent}</h4>
    <h3>List of Answer</h3>
    <div class="answer-container">
        <ul class="answers">
            <c:forEach var="ans" items="${answers}">
                <li>${ans.content}<strong>${ans.correct? "(True Answer)" : ""}</strong></li>
            </c:forEach>
        </ul>
    </div>
    <div class="addAnswer_box">
        <form:form method="post" modelAttribute="answerDto" action="/answers/question/${quesId}">
            <form:label path="content">Answer Content: </form:label>
            <form:input path="content"/>

            <form:label path="correct">Is Correct</form:label>
            <form:select path="correct">
                <form:option value="true">True</form:option>
                <form:option value="false">False</form:option>
            </form:select>


            <input type="submit" value="Add">
        </form:form>
    </div>

    <c:if test="${not empty message}">
        <script>
            alert("${message}");
        </script>
    </c:if>
</body>
</html>