<%@page import="java.util.*, com.empmgr.model.Employee" %>
<%
 List<Employee> list = (List<Employee>) request.getAttribute("employees");
 if (list==null || list.isEmpty()) { out.println("No employees"); }
 else {
%>
<table border="1"><tr><th>ID</th><th>Name</th><th>Designation</th><th>City</th><th>Email</th><th>Mobile</th></tr>
<% for(Employee e : list) { %>
<tr>
 <td><%=e.getId()%></td>
 <td><%=e.getName()%></td>
 <td><%=e.getDesignation()%></td>
 <td><%=e.getCity()%></td>
 <td><%=e.getEmail()%></td>
 <td><%=e.getMobileNo()%></td>
</tr>
<% } %>
</table>
<% } %>
<a href="menu.jsp">Back</a>
