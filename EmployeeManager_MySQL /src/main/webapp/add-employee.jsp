\
<!DOCTYPE html>
<html>
<head><title>Add Employee</title></head>
<body>
<h3>Add Employee</h3>
<form method="post" action="AddEmployeeServlet">
 Name: <input name="name" required><br>
 Gender:
   <select name="gender"><option>Male</option><option>Female</option><option>Other</option></select><br>
 Designation: <input name="designation"><br>
 Salary: <input name="salary" type="number" step="0.01" min="0"><br>
 City: <input name="city"><br>
 Email: <input name="email" type="email"><br>
 Mobile: <input name="mobile" pattern="\d{10}" title="10 digits"><br>
 <button type="submit">Add</button>
</form>
<a href="menu.jsp">Back to menu</a>
</body>
</html>
