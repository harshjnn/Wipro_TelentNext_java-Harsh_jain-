<%@page session="true" %>
<%
 if (session.getAttribute("username")==null) {
   response.sendRedirect("login.jsp");
 }
%>
<h2>Employee Manager</h2>
<ul>
  <li><a href="AddEmployeeServlet">ADD Employee</a></li>
  <li><a href="DeleteEmployeeServlet">DELETE Employee</a></li>
  <li><a href="ModifyServlet">MODIFY Personal details</a></li>
  <li><a href="SelectByIdServlet">SELECT Employee by id</a></li>
  <li><a href="SelectAllServlet">SELECT ALL Employee</a></li>
</ul>
<a href="LogoutServlet">Logout</a>
