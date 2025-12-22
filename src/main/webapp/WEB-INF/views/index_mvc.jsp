<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

 <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<p>ここにメッセージが表示されます</p>
	<p>${msg}</p>
	
	<form:form action="result" modelAttribute="test">
		<form:input path="text" />
		<form:button>送信</form:button>
	</form:form>
</body>
</html>