<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
    <head>
        <title>Users</title>
    </head>
    <body>
        <table>
            <thead>
                <tr>
                    <th>Id</th>
                    <th>First Name</th>
                    <th>Last Name</th>
                    <th>Profession</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${users}" var="item">
                    <tr>
                        <td>${item.id()}</td>
                        <td>${item.firstName()}</td>
                        <td>${item.lastName()}</td>
                        <td>${item.profession()}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </body>
</html>