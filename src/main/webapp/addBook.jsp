<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Book</title>
</head>

<body bgcolor="lightblue">

<center>

<br><br>

<div style="border:2px solid black; width:250px; padding:25px; background:white;">

<h2>Add Book Details</h2>

<br>

<form action="addBook">

<input type="text" name="title" placeholder="Enter Book Title">

<br><br>

<input type="text" name="author" placeholder="Enter Author Name">

<br><br>

<input type="number" name="price" placeholder="Enter Book Price">

<br><br>

<button>Submit</button>

</form>

<br>

<a href="index.jsp">Back to Home</a>

</div>

</center>

</body>
</html>