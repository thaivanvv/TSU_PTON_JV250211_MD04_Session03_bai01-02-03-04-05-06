<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Add Question</title>
    <style>
        body{
            display: flex;
            justify-content: center;
            align-items: center;
        }
        form{
            display: flex;
            flex-direction: column;
            gap: 10px;
            padding: 10px;
            width: 250px;
            background-color: darkgreen;
            box-shadow: 5px 10px 15px rgba(125,125,0,0.6);
        }
        input{
            height: 35px;
            padding-left: 5px;
            border-radius: 5px;
        }
        input[type="submit"]{
            background-color: lightgreen;
        }
    </style>
</head>
<body>
    <h1>Add New Question</h1>
    <form:form action="/questions/exam/${examId}/add" modelAttribute="quesDto" method="post">
        <form:label path="content">Content</form:label>
        <form:input path="content"/>

        <input type="submit" value="Submit">
        <a href="/questions/exam/${examId}">Come Back</a>
    </form:form>
</body>
</html>