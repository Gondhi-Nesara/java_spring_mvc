<%@page import="bookManagment.Dto.Book"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Book List</title>
</head>
<body bgcolor="lightblue">
<center style="margin-top: 120px">

<table border="1">
<tr>
<th>Id</th>
<th>Title</th>
<th>Author</th>
<th>Price</th>
<th>Delete</th>
<th>Update</th>
</tr>
<%List<Book> list = (List<Book>) request.getAttribute("data");%>

<%if(list != null && !list.isEmpty()){%>
    <%for(Book b : list){%>
<tr>
<td><%= b.getId() %></td>
<td><%= b.getTitle() %></td>
<td><%= b.getAuthor() %></td>
<td><%= b.getPrice() %></td>
<td><a href="did?id=<%= b.getId() %>">delete</a></td>

<td>
<a href="editBook.jsp?id=<%= b.getId() %>&&title=<%= b.getTitle() %>&&author=<%= b.getAuthor() %>&&price=<%= b.getPrice() %>">
update
</a>
</td>
</tr>

<%}}else { %>

<tr>
<td colspan="6">         No Books Available</td>
</tr>

<% } %>


</table>
</center>

</body>
</html>