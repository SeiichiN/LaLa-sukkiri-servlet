<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="model.Human" %>
<%
Human h = (Human) session.getAttribute("human");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>サンプル</title>
</head>
<body>
	<h1>サンプル</h1>
	<p><%= h.getName() %>さんは<%= h.getAge() %>歳です</p>
	<p><a href="sample2">サンプル2</a></p>
</body>
</html>