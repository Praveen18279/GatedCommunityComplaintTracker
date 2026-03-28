<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="RaiseComplaints" method="post">

		UserId: <input type="number" name="userId"
			placeholder="enter the UserId"><br> <br> flatNo: <input
			type="number" name="flatNo" placeholder="enter the flatNo"> <br><br>
			resId: <input type="number" name="resId" placeholder="enter the resId">
		Category: <input type="text" name="category"
			placeholder="enter the Category"><br> <br> Subject:
		<input type="text" name="subject" placeholder="enter the Subject"><br>
		<br> Description: <input type="text" name="description"
			placeholder="enter the Description"><br> <br>
		<button>Submit</button>


	</form>
</body>
</html>