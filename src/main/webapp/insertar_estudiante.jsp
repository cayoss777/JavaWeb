<%-- 
    Document   : insertar_estudiante
    Created on : 09/10/2014, 12:18:29 PM
    Author     : guildoss
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Estudiante</title>
    </head>
    <body>
        <h1>Inserte Datos de Estudiante</h1>
             <form method="get" action="Nuevo_estudiante">                 
Nombres<input type="text" name="nombres" value="" ><br><br>
Apellido Paterno<input type="text" name="ape_pat" value="" ><br><br>
Apellido Materno<input type="text" name="ape_mat" value="" ><br><br>
N° de DNI<input type="text" name="num_dni" value="" ><br><br>
Fecha Nacimiento<input type="text" name="fec_nac" value="" ><br><br>
Direccion<input type="text" name="dir" value="" ><br><br>
N° de Celular<input type="text" name="fono" value="" ><br><br>
E-mail<input type="text" name="e_mail" value="" ><br><br>


<input type="submit" ><br>
 </form>
    </body>
</html>
