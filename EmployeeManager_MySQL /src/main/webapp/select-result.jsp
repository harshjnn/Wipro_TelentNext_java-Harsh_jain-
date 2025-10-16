<%@page import="com.empmgr.model.Employee" %>
<%
 Employee e = (Employee) request.getAttribute("employee");
 if (e == null) {
   out.println("No employee found");
 } else {
%>
<h3>Employee Details</h3>
<p>ID: <%=e.getId()%></p>
<p>Name: <%=e.getName()%></p>
<p>Designation: <%=e.getDesignation()%></p>
<p>City: <%=e.getCity()%></p>
<p>Email: <%=e.getEmail()%></p>
<p>Mobile: <%=e.getMobileNo()%></p>
<% } %>
<a href="menu.jsp">Back</a>
