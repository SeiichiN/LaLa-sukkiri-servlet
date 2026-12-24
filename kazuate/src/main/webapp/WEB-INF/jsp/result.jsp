<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="model.Com" %>
<%
Com com = (Com) request.getAttribute("com");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>数当てゲーム</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
	<header>
		<h1>数当てゲーム</h1>
	</header>
	
	<main>
		<h2>結果</h2>
		<p>あなたの数字は<%= com.getUser() %></p>
		<p>正解の数字 <%= com.getNumber() %></p>
		<p><%= com.getMsg() %></p>
		<a href="KazuateServlet">もう一度</a>
	</main>
	
	<footer>
		<small>&copy; copyright 2026 Seiichi Nukayama</small>
	</footer>
</body>
</html>