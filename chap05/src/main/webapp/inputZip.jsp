<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>郵便番号</title>
</head>
<body>
	<h1>郵便番号</h1>
	<form action="zipcheck" method="post">
		郵便番号を入力してください<br>
		<input type="text" name="zip" placeholder="000-0000"><br>
		<input type="submit" value="チェック">
	</form>
</body>
</html>