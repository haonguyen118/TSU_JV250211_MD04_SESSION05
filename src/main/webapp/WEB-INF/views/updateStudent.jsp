<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 2025/08/11
  Time: 10:17
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <style>
        form{
            width: 500px;
            height: auto;
            border: 1px solid black;
            box-shadow: rgba(0, 0, 0, 0.16) 0px 1px 4px, rgb(51, 51, 51) 0px 0px 0px 3px;
        }
        input{
            width: 400px;
            height: 50px;
            margin-left: 50px;
        }
        label{
            margin-left: 50px;
        }
        button{
            width: 50px;
            background-color: blue;
            color: white;
        }
        a{
            text-decoration: none ;
            text-align: center;
        }
        h1{
            margin-left: 200px;
        }
    </style>
</head>
<body>
<h1>Cập nhật sinh viên</h1>
<form action="/students/update/${student.id}" method="post">
    <label for="name">Tên sinh viên</label><br>
    <input type="text" name="name" id="name" value="${student.name}"><br>
    <label for="email">Email:</label><br>
    <input type="text" name="email" id="email" value="${student.email}"><br>
    <label for="birthday">Ngày sinh</label><br>
    <input type="date" name="birthDay" id="birthDay" value="${student.birthDay}" placeholder="yyyy/MM/dd"><br>
    <label for="avgMark">Điểm trung bình</label><br>
    <input type="number" name="avgMark" id="avgMark" value="${student.avgMark}" step="0.01"><br>
    <button type="submit"> Cập nhật</button><br>
    <a href="/students">Quay lại danh sách sinh viên</a>
</form>

</body>
</html>


