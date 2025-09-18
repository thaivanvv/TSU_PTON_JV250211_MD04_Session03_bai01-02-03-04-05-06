<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>List Of Exam</title>
    <style>
        body{
            box-sizing: border-box;
            margin: 0;
            padding: 0;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
            background-color: burlywood;
        }
        form{
            background-color: lightgreen;
            border-radius: 10px;
            box-shadow: 5px 5px 15px rgba(125,125,0,0.8);
            display: flex;
            flex-direction: column;
            gap: 5px;
            padding: 10px;
            width: 300px;
            margin-top: 15px;
            margin-bottom: 10px;
        }
        #submitBtn{
            width: 80px;
            height: 30px;
        }
        input{
            border-radius: 5px;
            padding-left: 5px;
            height: 30px;
        }
        table{
            width: 100%;
        }
        th{
            background-color: darkgreen;
            color: white;
            text-align: center;
            height: 30px;
        }
        tbody tr{
            text-align: left;
            height: 35px;
            background-color: white;
        }
        td{
            padding-left: 10px;
        }
        .page-container{
            width: 100%;
            height: 35px;
            display: flex;
            justify-content: center;
        }
        .container{
            display: flex;
            gap: 10px;
            list-style-type: none;
        }
        .container li{
            width: 30px;
            height: 30px;
            border-radius: 10px;
            text-align: center;
            line-height: 30px;
            background-color: gray;
        }
        a{
            text-decoration: none;
            padding: 5px;
        }
        .active{
            color: black;
            pointer-events: none;
        }
        .inactive{
            color: blue;
        }
    </style>
</head>
<body>
    <h1>List Of Exam</h1>
    <form:form action="/exams" method="post" modelAttribute="exam">
        <form:label path="title">Title: </form:label>
        <form:input path="title"/>

        <form:label path="description">Description</form:label>
        <form:input path="description"/>

        <input type="submit" id="submitBtn" value="Save">
    </form:form>
    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Title</th>
            <th>Description</th>
            <th>Active</th>
        </tr>
        </thead>
        <tbody>
            <c:forEach var="e" items="${exams}" varStatus="loop">
                <tr>
                    <td>${loop.index + 1}</td>
                    <td>${e.title}</td>
                    <td>${e.description}</td>
                    <td>
                        <a href="/questions/exam/${e.id}" type="button" style="border-radius: 2px;background-color: blue;color: white">See Details</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <div class="page-container">
        <ul class="container">
        <c:forEach var="p" items="${totalPages}">
            <li><a href="/exams?page=${p - 1}" class="${page == p - 1? "active" : "inactive"}">${p}</a></li>
        </c:forEach>
        </ul>
    </div>
</body>
</html>