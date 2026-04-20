/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package LoginDAO;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collections;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

//0Aouth
//0Aouth


//0Aouth


/**
 *
 * @author USUARIO
 */
@WebServlet(name = "LogueosServlet", urlPatterns = {"/LogueosServlet"})
public class LogueosServlet extends HttpServlet {

    
      private UsuarioDAO usuarioDAO;
    
    @Override
    public void init() {
        usuarioDAO = new UsuarioDAO();
        System.out.println("LoginServlet iniciado");
    }
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet LogueosServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet LogueosServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        } finally {
            out.close();
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       // processRequest(request, response);
    
       
           // Cerrar sesión (logout)
        if ("logout".equals(request.getParameter("action"))) {
            HttpSession session = request.getSession();
            session.invalidate();
            System.out.println("✅ Sesión cerrada");
            response.sendRedirect("login.jsp");
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);
        
        
          System.out.println("=== PROCESANDO LOGIN ===");
        
        // 1. RECIBIR DATOS DEL FORMULARIO
        String nombre = request.getParameter("nombre");
        String password = request.getParameter("password");
        
        System.out.println("Nombre: " + nombre);
        System.out.println("Password: " + password);
        
        // 2. VALIDAR CAMPOS VACÍOS
        if (nombre == null || nombre.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            
            System.out.println("❌ Campos vacíos");
            request.setAttribute("error", "Nombre y contraseña son requeridos");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }
        
        // 3. VALIDAR CONTRA BASE DE DATOS
        boolean valido = usuarioDAO.validarLogin(nombre, password);
        
        System.out.println("Login válido: " + valido);
        
        if (valido) {
            // 4. LOGIN EXITOSO - Crear sesión
            HttpSession session = request.getSession();
            session.setAttribute("nombre", nombre);
            session.setAttribute("logueado", true);
            
            System.out.println("✅ Redirigiendo a menu.jsp");
            //Funciona YA response.sendRedirect("dash.jsp");
            response.sendRedirect("./dash/index.jsp");
        } else {
            // 5. LOGIN FALLIDO
            System.out.println("❌ Redirigiendo a login.jsp con error");
            request.setAttribute("error", "Nombre o contraseña incorrectos");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
        
        
        //0Aouth
        String action = request.getParameter("action");
System.out.println("Action recibido: '" + action + "'"); // Para depurar
        if ("google".equals(action)) {
    String idTokenString = request.getParameter("token");
    if (idTokenString == null || idTokenString.isEmpty()) {
        response.getWriter().print("error: No se recibió token");
        return;
    }

    // Client ID unificado (debe coincidir con el del login.jsp)
    String clientId = "1000610537964-e99bho2ro019kos00sd5b2lgvp89d3u8.apps.googleusercontent.com";
    
    GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(
            new NetHttpTransport(),
            new GsonFactory())
        .setAudience(Collections.singletonList(clientId))
        .build();
    
    try {
        GoogleIdToken idToken = verifier.verify(idTokenString);
        if (idToken != null) {
            GoogleIdToken.Payload payload = idToken.getPayload();
            String email = payload.getEmail();
            String name = (String) payload.get("name");
            
            // Guardar en sesión
            request.getSession().setAttribute("nombre", name);
            request.getSession().setAttribute("email", email);
            
            // Redirigir (asegúrate de que 'prueba.jsp' exista)
            response.sendRedirect(request.getContextPath() + "/prueba.jsp");
            return;
        } else {
            response.setStatus(401);
            response.getWriter().print("Token inválido");
        }
    } catch (Exception e) {
        // Registrar error en el log del servidor
        e.printStackTrace();
        response.setStatus(500);
        response.getWriter().print("Error al verificar token: " + e.getMessage());
    }
    return;
}// Fin de OAuth

    }
    
    

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
