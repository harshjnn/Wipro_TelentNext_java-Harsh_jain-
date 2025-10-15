<%@page import="com.empmgr.model.Employee" %>
<%
 Employee e = (Employee) request.getAttribute("employee");
 if (e == null) {
   out.println("No employee to display");
 } else {
%>
<h3>Confirm Delete</h3>
<p>ID: <%=e.getId()%></p>
<p>Name: <%=e.getName()%></p>
<p>Designation: <%=e.getDesignation()%></p>
<form method="post" action="ConfirmDeleteServlet">
 <input type="hidden" name="id" value="<%=e.getId()%>"/>
 <button type="submit">Delete</button>
</form>
<a href="menu.jsp">Cancel</a>
<% } %>
