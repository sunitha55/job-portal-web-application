<%@page import="dto.Applicant"%>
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
	<h2>Applicants List</h2>

	<%
    List<Applicant> list = (List<Applicant>) request.getAttribute("applicants");

    if(list != null && !list.isEmpty()) {
        for(Applicant a : list) {
	%>

    <p><b>Name:</b> <%= a.getName() %></p>
    <p><b>Email:</b> <%= a.getEmail() %></p>
    <p><b>Job Title:</b> <%= a.getJobTitle() %></p>
    <p><b>Applied Date:</b> <%= a.getApplyDate() %></p>
    <hr>

	<%
        }
    } else {
	%>

    <p>No Applicants Found</p>

	<%
    }
	%>
</body>
</html>