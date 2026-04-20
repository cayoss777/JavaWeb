<%-- 
    Document   : dash
    Created on : 5 abr. 2026, 16:32:46
    Author     : USUARIO
--%>



<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
         <meta charset="UTF-8">
    <title>Menú Principal</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            background: #f4f4f4;
        }
        .header {
            background: #667eea;
            color: white;
            padding: 15px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .content {
            padding: 30px;
            text-align: center;
        }
        .logout-btn {
            background: #ff4757;
            color: white;
            padding: 8px 20px;
            text-decoration: none;
            border-radius: 5px;
        }
        .logout-btn:hover {
            background: #e84118;
        }
        .card {
            background: white;
            padding: 30px;
            border-radius: 10px;
            max-width: 600px;
            margin: 30px auto;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
        }
    </style>
    </head>
    <body>
        
        <h1>Hello World! menu</h1>
        <div class="header">
        <h2>Sistema Web</h2>
        <div>
            
            <span>Bienvenido, <%= (String) session.getAttribute("nombre") %></span>

        </div>
    </div>
    
    <div class="content">
        <div class="card">
            <h1>¡Login Exitoso!</h1>
            <p>Has iniciado sesión correctamente.</p>
            <p>Bienvenido al sistema.</p>
        </div>
    </div>
            
    </body>
</html>
