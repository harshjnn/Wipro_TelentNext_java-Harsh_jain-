<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html><body>
<c:if test="${not empty message}"><p>${message}</p></c:if>
<c:if test="${not empty error}"><p style="color:red">${error}</p></c:if>
<a href="menu.jsp">Back to menu</a>
</body></html>
