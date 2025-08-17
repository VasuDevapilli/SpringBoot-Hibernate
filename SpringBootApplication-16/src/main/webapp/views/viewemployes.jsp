<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<h1>Display All User Details</h1>
<table border="1">
    <tr>
        <th>ID</th>
        <th>NAME</th>
        <th>PASSWORD</th>
        <th>EMAIL</th>
        <th>GENDER</th>
        <th>COUNTRY</th>
        <th>ADDRESS</th>
        <th>EDIT</th>
        <th>DELETE</th>
    </tr>
    <c:forEach var="employe" items="${employes}">  
            <tr>
                <td>${employe.eid}</td>
                <td>${employe.name}</td>
                <td>${employe.password}</td>
                <td>${employe.email}</td>
                <td>${employe.gender}</td>
                <td>${employe.country}</td>
                <td>${employe.address}</td>
                <td><a href="/editEmploye/${employe.eid}">Edit</a></td>
                <td><a href="/delete/${employe.eid}">Delete</a></td>
            </tr>
    </c:forEach>
</table>