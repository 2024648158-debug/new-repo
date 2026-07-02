<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Zakat Eligibility</title>
</head>
<body>
    <h1>Zakat Eligibility</h1>
    <h2>Student's Details</h2>
    
    <!-- create java bean -->
    <jsp:useBean id="zakat" class="app.bean.ApplicantBean"></jsp:useBean>
    <jsp:setProperty property="*" name="zakat"/>
    
    <!-- get the value of the property -->
    Student ID: <jsp:getProperty name="zakat" property="studentId"/><br><br>
    Name: <jsp:getProperty name="zakat" property="name"/><br><br>
    Salary: RM <jsp:getProperty name="zakat" property="salary"/><br><br>
    
    Eligibility Status: <%= zakat.check() %>

</body>
</html>