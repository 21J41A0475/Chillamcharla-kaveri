<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Form</title>
</head>
<body>
    <h1>Employee Registration</h1>
    <form action="employee" method="post">
        First Name: <input type="text" name="firstName" required><br><br>
        Last Name: <input type="text" name="lastName" required><br><br>
        Salary: <input type="number" name="salary" required><br><br>
        DOB: <input type="date" name="dob" required><br><br>
        Gender: <input type="text" name="gender" required><br><br>
        Email: <input type="email" name="email" required><br><br>
        City: <input type="text" name="city" required><br><br>
        <input type="submit" value="Save">
    </form>

    <hr>

    <h2>Export Data</h2>
    <a href="excel">Download Employee Excel</a>
</body>
</html>

