<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 2025/08/11
  Time: 10:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Students</title>
    <style>
        table {
            width: 60%;
            height: auto;
            border: 1px solid black;
            text-align: center;
            margin-left: 20%;
            box-shadow: rgba(0, 0, 0, 0.16) 0px 1px 4px, rgb(51, 51, 51) 0px 0px 0px 3px;
        }

        thead {
            background-color: blue;
            color: white;
        }

        th, td {
            border: 1px solid black;
            width: 50px;
        }

        a {
            background-color: blue;
            color: white;
            text-decoration: none;
            text-align: center;
            margin-left: 20%;
        }

        #formSearch {
            display: flex;
            justify-content: center;
            gap: 20px;
        }
        input{
            height: 50px;
        }
    </style>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/7.0.0/css/all.min.css"
          integrity="sha512-DxV+EoADOkOygM4IR9yXP8Sb2qwgidEmeqAEmDKIOfPRQZOWbXCzLC6vjbZyy0vPisbH2SyW27+ddLVCN+OMzQ=="
          crossorigin="anonymous" referrerpolicy="no-referrer"/>
</head>
<body>

<c:if test="${not empty message }" > <script>alert('${message}')</script></c:if>
<h1>Danh sách sinh viên</h1>
<form action="students" method="get" id="formSearch">
    <input style="width: 300px;" type="text" name="search" value="${search}" placeholder="Tìm kiếm..."/>
    <select style="width: 200px" name="sort">
        <option value="ASC" selected="${sort == 'ASC'}">Tăng dần</option>
        <option value="DESC" selected="${sort == 'DESC'}">Giảm dần</option>
    </select>
    <button style="width: 50px" type="submit">Lọc</button>
</form>
<table>
    <thead>
    <th>STT</th>
    <th>TÊN SINH VIÊN</th>
    <th>EMAIL</th>
    <th>NGÀY SINH</th>
    <th>ĐIỂM TRUNG BÌNH</th>
    <TH>HOẠT ĐỘNG</TH>
    </thead>
    <tbody>
    <c:forEach varStatus="loof" var="s" items="${studentList}">
        <tr>
            <td>${loof.index+1}</td>
            <td>${s.name}</td>
            <td>${s.email}</td>
            <td>${s.birthDay}</td>
            <td>${s.avgMark}</td>
            <td>
                <a href="/students/delete/${s.id}" onclick="return confirm('Bạn có chắc chắn muốn xóa sinh viên này?')"><i class="fa-solid fa-trash-can"></i></a>
                <a href="/students/update/${s.id}"><i class="fa-solid fa-file-pen"></i></a>
            </td>


        </tr>
    </c:forEach>
    </tbody>
</table>
<br>
<a href="students/addStudent">Thêm sinh viên</a><br>
</body>
</html>
