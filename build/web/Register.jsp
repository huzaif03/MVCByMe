<%-- 
    Document   : View
    Created on : 06-Oct-2025, 9:49:30 pm
    Author     : huzaif
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<c:if test="${not empty error}">
    <div style="color:red;">${error}</div>
</c:if>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <form action="register" method="POST" >
            Name  :    <input type="text" name="name" /><br> 
            Email :    <input type="text" name="email" /> <br> 
            Password : <input type="password" name="password" /><br> 
                       <input type="submit" value="Submit" />
        </form>
    </body>
</html>
