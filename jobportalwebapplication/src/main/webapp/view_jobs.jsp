<%@page import="dto.Job"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Available Jobs</h1>
	
	<% List<Job> jobs = (List<Job>)request.getAttribute("jobs");
	
	%>
	<% for(Job job:jobs) { %>
			<div>
			<h3><%= job.getTitle() %></h3>
			<p><%= job.getDescription() %>
			<p><%= job.getCompany() %> - <%= job.getLocation() %></p>
        	<p>Salary: <%= job.getSalary() %></p>
        	
			</div>
			
			<form action="applyJob" method="post">
    		<input type="hidden" name="jobId" value="<%= job.getJobId() %>">
    		<button type="submit">Apply</button>
			</form>
			<hr>
	<% } %>
</body>
</html>