/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Estudiante;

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
@WebServlet(name = "Actualizar_estudiante", urlPatterns = {"/Actualizar_estudiante"})
public class Actualizar_estudiante extends HttpServlet {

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
        out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Actualizar_estudiante</title>");            
            out.println("</head>");
            out.println("<body>");
            Connection cn=null;
                //llamamos a la conexion
                
            String te = request.getParameter("te");
             String es = request.getParameter("es");
             String pat = request.getParameter("pat");
             String mat = request.getParameter("mat");
             String dni = request.getParameter("dni");
             //String nac = request.getParameter("fec_nac");
             
             String di = request.getParameter("di");
             String fo = request.getParameter("fo");
             String em = request.getParameter("em");

            out.println("<h1>Con CODIGO="+request.getParameter("te")+"</h1>");
            out.println("<h1>Con NOMBRE="+request.getParameter("es")+"</h1>");
            out.println("<h1>Con PATERNO="+request.getParameter("pat")+"</h1>");
            out.println("<h1>Con MATERNO="+request.getParameter("mat")+"</h1>");
          
             String sql="update estudiante set nombres='"+es+"' ,ape_pat='"+pat+"',ape_mat='"+mat+"',num_dni='"+dni+"',dir='"+di+"',fono='"+fo+"',e_mail='"+em+"' where cod_estudiante="+te+"";
                PreparedStatement pst=null;
                cn=conex();
                 //actualizamos con parmetros
                 pst=cn.prepareStatement(sql);
                //ejecutamos
                pst.executeUpdate();
                pst.close();
                cn.close();
            
            out.println("<h1>Fue Actualizado  " + request.getContextPath() + "</h1>");
            out .println("<h1><a href=\"Mostrar_estudiante\"> "
                                + "Volver</a></h1>");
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
        try {
            processRequest(request, response);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Actualizar_estudiante.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(Actualizar_estudiante.class.getName()).log(Level.SEVERE, null, ex);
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
            Logger.getLogger(Actualizar_estudiante.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(Actualizar_estudiante.class.getName()).log(Level.SEVERE, null, ex);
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
