/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Curso;

import static Conexion.Conec.conex;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author guildoss
 */
@WebServlet(name = "Eliminar_curso", urlPatterns = {"/Eliminar_curso"})
public class Eliminar_curso extends HttpServlet {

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
            throws ServletException, IOException, ClassNotFoundException, SQLException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try {
            /* TODO output your page here. You may use following sample code. */
                
        response.setContentType("text/html");
		PrintWriter ca = response.getWriter();
        
        String u=request.getParameter("cod_curso");
        ca.println("<!DOCTYPE html>");
            ca.println("<html>");
            ca.println("<head>");
            ca.println("<title>Eliminar Curso</title>");            
            ca.println("</head>");
            ca.println("<body>");
            ca.println("<h1>Fue Eliminado Curso </h1>");
            
            Connection cn=null;
            
            cn=conex();
  

             String id = request.getParameter("cod_curso");

            ca.println("<h1>Con CODIGO="+request.getParameter("cod_curso")+"</h1>");
          
            
            
             
             PreparedStatement pst=null;
             
               // String sql="delete from usuario where cod_usuario="+id+";)";
                
                //Connection cn=null;
                //llamamos a la conexion
               
                 //actualizamos con parmetros
                 pst=cn.prepareStatement("delete from curso where cod_curso="+id+";");
                //ejecutamos
                pst.executeUpdate();
                pst.close();
                cn.close();
            
            ca.println("<h1>Elimado Correctamente</h1>"
                    +"<h1><a href=\"Mostrar_curso\"> "
                                + "Volver</a></h1>"
		+"</body>"
		+"</html>");
	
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
        try {
            processRequest(request, response);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Eliminar_curso.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(Eliminar_curso.class.getName()).log(Level.SEVERE, null, ex);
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
        try {
            processRequest(request, response);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Eliminar_curso.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(Eliminar_curso.class.getName()).log(Level.SEVERE, null, ex);
        }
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
