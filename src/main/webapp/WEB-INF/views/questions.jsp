<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Question</title>
    <style>
        body{
            padding-left: 10px;
            display: flex;
            flex-direction: column;
            gap: 5px;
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
        #addQues{
            padding: 5px;
            background-color: darkgreen;
            color: white;
            width: 200px;
        }
    </style>
</head>
<body>
    <h1>List Of Question</h1>
    <h3>Exam: ${examTitle}</h3>
    <a href="/questions/exam/${examId}/add" id="addQues">Add new question</a>
    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Content</th>
            <th>Active</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="q" items="${questions}" varStatus="loop">
            <tr>
                <td>${loop.index + 1}</td>
                <td>${q.content}</td>
                <td>
                    <a href="/answers/question/${q.id}" type="button" style="border-radius: 2px;background-color: blue;color: white">See Details</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <div class="page-container">
        <ul class="container">
            <c:forEach var="p" items="${totalPages}">
                <li><a href="/questions/exam/${exmaId}?page=${p - 1}" class="${page == p - 1? "active" : "inactive"}">${p}</a></li>
            </c:forEach>
        </ul>
    </div>
</body>
</html>