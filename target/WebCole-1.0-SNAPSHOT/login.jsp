<%-- 
    Document   : login
    Created on : 5 abr. 2026, 16:30:44
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    response.setHeader("Cross-Origin-Opener-Policy", "same-origin-allow-popups");
%>


<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Login cayoff</title>
        <meta charset="UTF-8">
        <title>Login java</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                margin: 0;
                padding: 0;
                display: flex;
                justify-content: center;
                align-items: center;
                min-height: 100vh;
            }
            .login-container {
                background: white;
                padding: 30px;
                border-radius: 10px;
                box-shadow: 0 10px 25px rgba(0,0,0,0.1);
                width: 350px;
            }
            h2 {
                text-align: center;
                color: #333;
                margin-bottom: 30px;
            }
            input {
                width: 100%;
                padding: 12px;
                margin: 8px 0 20px;
                border: 1px solid #ddd;
                border-radius: 5px;
                box-sizing: border-box;
                font-size: 16px;
            }
            button {
                width: 100%;
                padding: 12px;
                background: #667eea;
                color: white;
                border: none;
                border-radius: 5px;
                font-size: 16px;
                cursor: pointer;
            }
            button:hover {
                background: #5a67d8;
            }
            .error {
                background: #fee;
                color: #c33;
                padding: 10px;
                border-radius: 5px;
                margin-bottom: 20px;
                text-align: center;
            }
            .info {
                text-align: center;
                margin-top: 20px;
                font-size: 12px;
                color: #666;
            }
            /* Estilo para el botón de Google */
            .g_id_signin {
                margin-top: 20px;
                display: flex;
                justify-content: center;
            }
            hr {
                margin: 20px 0;
                border: none;
                border-top: 1px solid #ddd;
            }
        </style>
     <script src="https://accounts.google.com/gsi/client" async defer></script>
    </head>
    <body>

        <div class="login-container">
    <h2>Iniciar Sesión</h2>
    
    <% if (request.getAttribute("error") != null) { %>
        <div class="error"><%= request.getAttribute("error") %></div>
    <% } %>
    
    <!-- Formulario tradicional -->
    <form action="LogueosServlet" method="POST">
        <label>Usuario:</label>
        <input type="text" name="nombre" required autocomplete="username">
        
        <label>Contraseña:</label>
        <input type="password" name="password" required autocomplete="current-password">
        
        <button type="submit">Ingresar</button>
    </form>
    
    <hr>
    
    <!-- Único botón de Google -->
    <div class="g_id_signin"
         data-type="standard"
         data-shape="rectangular"
         data-theme="outline"
         data-text="signin_with"
         data-size="large"
         data-logo_alignment="left">
    </div>
    
    <div class="info">
        Usuarios de prueba:<br>
        admin / admin123 | juan / 123456
    </div>
</div>


<script>
    let initialized = false;

    function handleCredentialResponse(response) {
        const idToken = response.credential;
        const contextPath = window.location.pathname.substring(0, window.location.pathname.indexOf("/", 1));
        fetch(contextPath + "/LogueosServlet?action=google",{
        //fetch("/LogueosServlet?action=google", {
       //fetch("/WebCole/LogueosServlet?action=google", {
       
            method: "POST",
            headers: { "Content-Type": "application/x-www-form-urlencoded" },
            body: "token=" + encodeURIComponent(idToken)
        })
        .then(res => {
            if (res.redirected) {
                window.location.href = res.url;
            } else {
                return res.text();
            }
        })
        .then(data => {
            if (data && data.includes("error")) {
                alert(data);
            }
        })
        .catch(err => console.error("Error:", err));
    }

    window.addEventListener('load', function() {
        if (!initialized) {
            google.accounts.id.initialize({
                client_id: "1069320298643-mbmdu0tq595b8o9mgtdh88lac5bll2ar.apps.googleusercontent.com",
                callback: handleCredentialResponse
            });
            initialized = true;
        }
        const buttonDiv = document.querySelector(".g_id_signin");
        if (buttonDiv && !buttonDiv.hasAttribute("data-rendered")) {
            google.accounts.id.renderButton(buttonDiv, { theme: "outline", size: "large" });
            buttonDiv.setAttribute("data-rendered", "true");
        }
    });
</script>
    </body>
</html>