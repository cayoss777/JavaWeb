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

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try {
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

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if ("logout".equals(request.getParameter("action"))) {
            HttpSession session = request.getSession();
            session.invalidate();
            System.out.println("✅ Sesión cerrada");
            response.sendRedirect("login.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("=== PROCESANDO LOGIN ===");

        String action = request.getParameter("action");
        System.out.println("Action recibido: '" + action + "'");

        if ("google".equals(action)) {
            // Procesar OAuth con Google
            String idTokenString = request.getParameter("token");
            if (idTokenString == null || idTokenString.isEmpty()) {
                response.getWriter().print("error: No se recibió token");
                return;
            }

            String clientId = "1069320298643-mbmdu0tq595b8o9mgtdh88lac5bll2ar.apps.googleusercontent.com";

            GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(
                    new NetHttpTransport(),
                    new GsonFactory())
                    .setAudience(Collections.singletonList(clientId))
                    .build();

            try {
                GoogleIdToken idToken = verifier.verify(idTokenString);
                if (idToken != null) {
                    GoogleIdToken.Payload payload = idToken.getPayload();

                    // Obtener datos básicos
                    String email = payload.getEmail();
                    String name = (String) payload.get("name");
                    String pictureUrl = (String) payload.get("picture");
                    String googleId = payload.getSubject();   // ID único de Google

                    // ⬇️ Guardar en la base de datos
                    OAuthUserDAO oauthDao = new OAuthUserDAO();
                    User user = oauthDao.findOrCreate(email, name, googleId, pictureUrl);

                    if (user != null) {
                        // Guardar en sesión
                        HttpSession session = request.getSession();
                        session.setAttribute("nombre", name);
                        session.setAttribute("email", email);
                        session.setAttribute("fotoUrl", pictureUrl);
                        session.setAttribute("userId", user.getId());

                        // Redirigir al dashboard
                        response.sendRedirect(request.getContextPath() + "/dash/index.jsp");
                    } else {
                        // Error al guardar en BD
                        response.setStatus(500);
                        response.getWriter().print("Error al guardar usuario en la base de datos");
                    }
                    return;
                } else {
                    response.setStatus(401);
                    response.getWriter().print("Token inválido");
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                response.setStatus(500);
                response.getWriter().print("Error al verificar token: " + e.getMessage());
                return;
            }
        }

        // Aquí iría el login tradicional (nombre/password) si lo tienes
        // ...
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}