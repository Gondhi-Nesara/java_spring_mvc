<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Book Management System</title>

<style>

body{
    margin:0;
    padding:0;
    font-family: Arial, Helvetica, sans-serif;
    background-image:url('https://img.freepik.com/premium-vector/hand-giving-book-exchange-books-hands-borrow-knowledge-swap-gift-reading-sharing-school-library-cartoon-vector-illustration_81894-8790.jpg?w=2000');
    background-size:cover;
    background-repeat:no-repeat;
}

#form{
    width:420px;
    margin:120px auto;
    padding:40px;
    background:rgba(255,255,255,0.9);
    border-radius:10px;
    text-align:center;
    box-shadow:0 0 10px rgba(0,0,0,0.3);
}

h1{
    margin-bottom:30px;
    color:#333;
}

a{
    display:block;
    text-decoration:none;
    background:#3498db;
    color:white;
    padding:12px;
    margin:10px 0;
    border-radius:5px;
    font-size:16px;
    transition:0.3s;
}

</style>
</head>

<body>

<div id="form">

<h1>Book Management System</h1>

<a href="addBook.jsp">Enter Book Details</a>
<a href="fetch.jsp">Fetch Book By ID</a>
<a href="bookList">Fetch All Books</a>
<a href="delete.jsp">Delete Book By ID</a>
<a href="dall">Delete All Data</a>

</div>

</body>
</html>