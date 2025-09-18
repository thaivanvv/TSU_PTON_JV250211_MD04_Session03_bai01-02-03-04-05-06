<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Home</title>
    <style>
        body{
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            background-color: gray;
        }
        h1{
            text-align: center;
            margin-bottom: 10px;
        }
        .search_box{
            display: flex;
            gap: 5px;
        }
        input{
            border-radius: 5px;
        }
        button{
            padding: 5px;
            border-radius: 5px;
            background-color: gray;
        }
        .exam_container{
            display: grid;
            grid-gap: 10px;
            width: 90%;
            height: 450px;
        }
        .exam_box{
            width: 250px;
            height: 110px;
            display: flex;
            border-radius: 10px;
            box-shadow: 1px 2px 15px rgba(0,0,0,0.6);
            flex-direction: column;
            padding: 10px;
            background-color: white;
        }
        h3{
            color: dodgerblue;
            margin-top: 5px;
            margin-bottom: 10px;
        }
        p{
            margin-bottom: 5px;
        }
        .playBtn{
            margin-bottom: 5px;
            width: 55px;
            height: 30px;
        }
        .page_box{
            width: 35px;
            height: 35px;
            line-height: 35px;
            text-align: center;
            background-color: gray;
            border: 1px solid blue;
            color: blue;
        }
        a{
            text-decoration: none;
        }
    </style>
</head>
<body>
    <h1>List of exam</h1>
    <div class="search_box">
        <form action="/home" method="post">
            <input type="text" name="searchName" placeholder="search">
            <button type="submit">Search</button>
        </form>
    </div>
    <div class="exam_container">
        <c:forEach items="${exams}" var="e">
            <div class="exam_box">
                <h3>${e.title}</h3>
                <p>${e.description}</p>
                <a href="/home/play/${e.id}" type="button" class="playBtn">Play</a>
            </div>
        </c:forEach>
    </div>
    <div class="page_box">
        <c:forEach var="p" items="${totalPages}">
            <div class="p_box ${page == p-1 ? "active" : "inactive"}"><a href="/home?page=${p}">${p}</a></div>
        </c:forEach>
    </div>
    <c:if test="${not empty message}">
        <div class="alert">
            <script>
                alert("${message}")
            </script>
        </div>
    </c:if>
</body>
</html>