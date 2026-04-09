<%@page import="java.util.List"%>
<%@page import="dto.Application"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<% List<Application> apps = (List<Application>)request.getAttribute("applications"); %>
	
	<%for(Application app : apps) { %>
		 <p>Job ID: <%= app.getJobId() %></p>
    	<p>Date: <%= app.getApplyDate() %></p>
    	<hr>
	<% } %>
	
</body>
</html>