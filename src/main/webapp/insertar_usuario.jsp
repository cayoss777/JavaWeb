<%-- 
    Document   : insertar_usuario
    Created on : 02/10/2014, 02:33:38 PM
    Author     : guildoss
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Usuarios</title>
    </head>
    <body>
        <%java.text.DateFormat fecha = new java.text.SimpleDateFormat("dd/MM/yyyy"); %>
        <h1>Inserte nuevo usuario</h1>
        
        <form method="get" action="Nuevo_usuario">                 
<input type="text" name="nombre" value="" ><br><br>
<input type="text" name="password" value="" ><br><br>
<input type="text" name="fecha" value="<%= fecha.format(new java.util.Date()) %>" ><br><br>
<input type="submit" ><br>
 </form>
    </body>
</html>
