<%@page import="com.empmgr.model.Employee" %>
<%
 Employee e = (Employee) request.getAttribute("employee");
 if (e == null) { out.println("No employee"); return; }
%>
<form method="post" action="UpdateEmployeeServlet">
 <input type="hidden" name="id" value="<%=e.getId()%>"/>
 Name: <input name="name" value="<%=e.getName()%>" required><br>
 City: <input name="city" value="<%=e.getCity()%>"><br>
 Email: <input name="email" type="email" value="<%=e.getEmail()%>"><br>
 Mobile: <input name="mobile" pattern="\d{10}" value="<%=e.getMobileNo()%>"><br>
 <button type="submit">Update</button>
</form>
