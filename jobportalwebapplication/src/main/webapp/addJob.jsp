<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="addJob" method="post">
		Title: <input type="text" name="title"><br><br>
		Description: <input type="text" name="description"><br><br>
		Company: <input type="text" name="company"><br><br>
		Location: <input type="text" name="location"><br><br>
		Salary: <input type="number" name="salary"><br><br>
		<button type="submit">Add Job</button>
	</form>
</body>
</html>