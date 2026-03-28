<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List" %>
    <%@ page import="java.util.*, com.model.Complaints" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%  List<Complaints> a= (List<Complaints>)session.getAttribute("ComplaintsOfResident"); 
%> 

<table border="1">
<tr>
    <th>complaintId</th>
        <th>userId</th>
        <th>category</th>
        <th>subject</th>
        <th>description</th>
        <th>status</th>
        <th>flatNo</th>
        <th>residentId</th>
        <th>Update/Cancel</th>
</tr>
<% if (a != null && !a.isEmpty()) {

    for (Complaints c : a) {
%>

<tr>
    <td><%= c.getComplaintId() %></td>
    <td><%= c.getUserId() %></td>
    <td><%= c.getCategory() %></td>
    <td><%= c.getSubject() %></td>
    <td><%= c.getDescription() %></td>
    <td><%= c.getStatus() %></td>
    <td><%= c.getFlatNo() %></td>
    <td><%= c.getResId() %></td>
    <td><a href="UpdateComplaint?complaintId=<%=c.getComplaintId() %>">Update</a>/<a href="CancelComplaint?complaintId=<%=c.getComplaintId() %>">Cancel</a></td>
    
    </tr>
    <%
    }
}
%>
</table>
<br> <br>
<form action="Home" method="post">
<button>Home</button>
</form>
</body>
</html>