<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
	  <h2>入力</h2>
		<p>私の思い浮かべた数字を当ててください</p>
		<p>1～9の範囲です</p>
		<form action="KazuateServlet" method="post">
			<input type="text" name="user">
			<input type="submit" value="送信">
		</form>
	</main>
	
	<footer>
		<small>&copy; copyright 2026 Seiichi Nukayama</small>
	</footer>
</body>
</html>