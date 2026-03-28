<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="updateResidentComplaints" method="post">
complaintId: <input type="number" name="complaintId" value="${complaints.complaintId }"readonly>
userId: <input type = "number" name="userId" value="${complaints.userId}" ><br><br>
category:<input type="text" name="category" value="${complaints.category}"><br><br>
subject: <input type="text" name="subject" value="${complaints.subject}"><br><br>
description: <input type="text" name ="description" value="${complaints.description}"><br><br>
flatNo: <input type="number" name="flatNo" value="${complaints.flatNo}"><br><br>
resId: <input type="number" name="resId" value="${complaints.resId }" readonly>
<button>Submit</button>


</form>
</body>
</html>